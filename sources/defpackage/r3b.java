package defpackage;

import android.animation.ValueAnimator;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
public final class r3b extends View {
    public float E;
    public ValueAnimator F;
    public long G;
    public float H;
    public final q3b I;
    public boolean J;
    public final ArrayList K;
    public final int[] L;
    public final hw1 a;
    public rg0 b;
    public int c;
    public final int[] d;
    public final int[] e;
    public final RectF f;
    public final RectF h;
    public final Paint n;
    public boolean r;
    public final fn s;
    public final ho w;
    public boolean x;
    public final zpa y;

    public r3b(hw1 hw1Var) {
        super(hw1Var.getParentActivity());
        this.d = new int[2];
        this.e = new int[2];
        this.f = new RectF();
        this.h = new RectF();
        this.n = new Paint();
        this.s = new fn(this, 0L, 420L, r63.h);
        ho hoVar = new ho(false, false, false);
        this.w = hoVar;
        this.K = new ArrayList();
        this.L = new int[]{2131624217, 2131624218, 2131624219, 2131624220, 2131624221};
        this.a = hw1Var;
        hoVar.setCallback(this);
        hoVar.r(false, true);
        hoVar.w(am.M(40.0f));
        hoVar.x(am.q1("fonts/num.otf"));
        hoVar.s(am.M(12.0f), am.M(3.5f), 0);
        hoVar.N = am.q.x;
        hoVar.u(-1);
        hoVar.b = 17;
        this.I = new q3b(this, (byte) 0);
        this.y = new zpa(this, hw1Var, (byte) 19);
    }

    private ca7 getMessageObject() {
        rg0 rg0Var = this.b;
        if (rg0Var instanceof td2) {
            return ((td2) rg0Var).getPrimaryMessageObject();
        }
        if (rg0Var instanceof mm1) {
            return ((mm1) rg0Var).getMessageObject();
        }
        return null;
    }

    public final void a() {
        String str;
        if (getMessageObject() != null) {
            ca7 messageObject = getMessageObject();
            hw1 hw1Var = this.a;
            o5b v = o5b.v(hw1Var.getCurrentAccount(), false);
            long B = v.B(messageObject);
            if (v.e && v.n(null, false, false).amount < B) {
                m5b m5bVar = o5b.v(hw1Var.getCurrentAccount(), false).B;
                if (m5bVar != null) {
                    m5bVar.a();
                }
                long a = hw1Var.a();
                if (a >= 0) {
                    str = rjc.l(hw1Var.getMessagesController().X1(Long.valueOf(a)));
                } else {
                    TLRPC.Chat M0 = hw1Var.getMessagesController().M0(Long.valueOf(-a));
                    if (M0 == null) {
                        str = "";
                    } else {
                        str = M0.title;
                    }
                }
                new i7b(hw1Var.getParentActivity(), hw1Var.getResourceProvider(), B, 5, str, new x89(this, v, messageObject, B, (byte) 6), 0L).show();
            }
        }
    }

    public final void b(float f, q3b q3bVar) {
        ValueAnimator valueAnimator = this.F;
        if (valueAnimator != null) {
            this.F = null;
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.E, f);
        this.F = ofFloat;
        ofFloat.addUpdateListener(new oaa(this, (byte) 16));
        this.F.addListener(new vn4(this, f, q3bVar, (byte) 4));
        this.F.setInterpolator(r63.h);
        this.F.setDuration(320L);
        this.F.start();
    }

    public final void c() {
        this.J = true;
        am.r(this.I);
        this.w.t("", true, true);
        this.r = false;
        invalidate();
        b(0.0f, new q3b(this, (byte) 2));
    }

    public final void d(float f, float f2, boolean z) {
        ArrayList arrayList;
        if (this.b != null && !this.J) {
            ca7 messageObject = getMessageObject();
            tc9 reactionsLayoutInBubble = getReactionsLayoutInBubble();
            if (messageObject != null && reactionsLayoutInBubble != null) {
                hw1 hw1Var = this.a;
                o5b v = o5b.v(hw1Var.getCurrentAccount(), false);
                while (true) {
                    arrayList = this.K;
                    if (arrayList.size() <= 4) {
                        break;
                    }
                    ((z99) arrayList.remove(0)).y(true);
                }
                mcd mcdVar = Utilities.c;
                int[] iArr = this.L;
                z99 z99Var = new z99(iArr[mcdVar.nextInt(iArr.length)], am.M(70.0f), am.M(70.0f));
                z99Var.N(this);
                z99Var.F(true);
                z99Var.G(0);
                z99Var.start();
                arrayList.add(z99Var);
                invalidate();
                qc9 l = reactionsLayoutInBubble.l("stars");
                if (l != null) {
                    l.p();
                }
                if (z) {
                    try {
                        performHapticFeedback(3, 1);
                    } catch (Exception unused) {
                    }
                    o5b.v(hw1Var.getCurrentAccount(), false).c0(messageObject, this.a, 1L, true, false, null);
                }
                ho hoVar = this.w;
                hoVar.a();
                hoVar.t("+" + v.B(messageObject), true, true);
                this.r = true;
                q3b q3bVar = this.I;
                am.r(q3bVar);
                am.g3(q3bVar, 1500L);
                long currentTimeMillis = System.currentTimeMillis();
                long j = currentTimeMillis - this.G;
                int i = (j > 100L ? 1 : (j == 100L ? 0 : -1));
                float f3 = this.H;
                if (i < 0) {
                    this.H = f3 + 0.5f;
                    return;
                }
                this.H = Utilities.i(1.0f - (((float) (j - 100)) / 200.0f), 1.0f, 0.0f) * f3;
                int measuredWidth = getMeasuredWidth();
                int[] iArr2 = this.e;
                if (measuredWidth == 0 && hw1Var.getLayoutContainer() != null) {
                    hw1Var.getLayoutContainer().getLocationInWindow(iArr2);
                } else {
                    getLocationInWindow(iArr2);
                }
                LaunchActivity.a0(iArr2[0] + f, iArr2[1] + f2, Utilities.i(this.H, 0.9f, 0.3f));
                this.H = 0.0f;
                this.G = currentTimeMillis;
            }
        }
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.r3b.dispatchDraw(android.graphics.Canvas):void");
    }

    public tc9 getReactionsLayoutInBubble() {
        rg0 rg0Var = this.b;
        if (rg0Var instanceof td2) {
            return ((td2) rg0Var).N;
        }
        if (rg0Var instanceof mm1) {
            return ((mm1) rg0Var).E0;
        }
        return null;
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        tc9 reactionsLayoutInBubble;
        if (this.b == null || this.J || (reactionsLayoutInBubble = getReactionsLayoutInBubble()) == null) {
            return false;
        }
        int action = motionEvent.getAction();
        zpa zpaVar = this.y;
        if (action == 0) {
            if (this.h.contains(motionEvent.getX(), motionEvent.getY())) {
                this.x = true;
                qc9 l = reactionsLayoutInBubble.l("stars");
                if (l != null) {
                    l.X.c(true);
                }
                am.r(zpaVar);
                am.g3(zpaVar, ViewConfiguration.getLongPressTimeout());
            }
        } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            qc9 l2 = reactionsLayoutInBubble.l("stars");
            if (motionEvent.getAction() == 1) {
                d(motionEvent.getX(), motionEvent.getY(), true);
            }
            if (l2 != null) {
                l2.X.c(false);
            }
            this.x = false;
            am.r(zpaVar);
        }
        return this.x;
    }

    public void setMessageCell(rg0 rg0Var) {
        int f1;
        rg0 rg0Var2 = this.b;
        if (rg0Var2 == rg0Var) {
            return;
        }
        if (rg0Var2 instanceof td2) {
            ((td2) rg0Var2).setScrimReaction(null);
            ((td2) this.b).setInvalidateListener(null);
            this.b.invalidate();
        } else if (rg0Var2 instanceof mm1) {
            ((mm1) rg0Var2).setScrimReaction(null);
            ((mm1) this.b).setInvalidateListener(null);
            this.b.invalidate();
        }
        this.b = rg0Var;
        if (getMessageObject() == null) {
            f1 = 0;
        } else {
            f1 = getMessageObject().f1();
        }
        this.c = f1;
        rg0 rg0Var3 = this.b;
        if (rg0Var3 instanceof td2) {
            rg0Var3.invalidate();
            ((td2) this.b).setInvalidateListener(new q3b(this, (byte) 1));
        } else if (rg0Var3 instanceof mm1) {
            rg0Var3.invalidate();
            ((mm1) this.b).setInvalidateListener(new q3b(this, (byte) 1));
        }
        invalidate();
    }
}

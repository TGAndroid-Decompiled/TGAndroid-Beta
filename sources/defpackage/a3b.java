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
public final class a3b extends View {
    public float E;
    public ValueAnimator F;
    public long G;
    public float H;
    public final z2b I;
    public boolean J;
    public final ArrayList K;
    public final int[] L;
    public final gw1 a;
    public mg0 b;
    public int c;
    public final int[] d;
    public final int[] e;
    public final RectF f;
    public final RectF h;
    public final Paint n;
    public boolean r;
    public final zm s;
    public final zn w;
    public boolean x;
    public final yza y;

    public a3b(gw1 gw1Var) {
        super(gw1Var.getParentActivity());
        this.d = new int[2];
        this.e = new int[2];
        this.f = new RectF();
        this.h = new RectF();
        this.n = new Paint();
        this.s = new zm(this, 0L, 420L, n63.h);
        zn znVar = new zn(false, false, false);
        this.w = znVar;
        this.K = new ArrayList();
        this.L = new int[]{2131624217, 2131624218, 2131624219, 2131624220, 2131624221};
        this.a = gw1Var;
        znVar.setCallback(this);
        znVar.r(false, true);
        znVar.w(ul.M(40.0f));
        znVar.x(ul.p1("fonts/num.otf"));
        znVar.s(ul.M(12.0f), ul.M(3.5f), 0);
        znVar.N = ul.q.x;
        znVar.u(-1);
        znVar.b = 17;
        this.I = new z2b(this, (byte) 0);
        this.y = new yza(this, gw1Var, (byte) 9);
    }

    private k97 getMessageObject() {
        mg0 mg0Var = this.b;
        if (mg0Var instanceof qd2) {
            return ((qd2) mg0Var).getPrimaryMessageObject();
        }
        if (mg0Var instanceof km1) {
            return ((km1) mg0Var).getMessageObject();
        }
        return null;
    }

    public final void a() {
        String str;
        if (getMessageObject() != null) {
            k97 messageObject = getMessageObject();
            gw1 gw1Var = this.a;
            x4b v = x4b.v(gw1Var.getCurrentAccount(), false);
            long B = v.B(messageObject);
            if (v.e && v.n(null, false, false).amount < B) {
                v4b v4bVar = x4b.v(gw1Var.getCurrentAccount(), false).B;
                if (v4bVar != null) {
                    v4bVar.a();
                }
                long a = gw1Var.a();
                if (a >= 0) {
                    str = ijc.l(gw1Var.getMessagesController().X1(Long.valueOf(a)));
                } else {
                    TLRPC.Chat M0 = gw1Var.getMessagesController().M0(Long.valueOf(-a));
                    if (M0 == null) {
                        str = "";
                    } else {
                        str = M0.title;
                    }
                }
                new q6b(gw1Var.getParentActivity(), gw1Var.getResourceProvider(), B, 5, str, new b89(this, v, messageObject, B, (byte) 6), 0L).show();
            }
        }
    }

    public final void b(float f, z2b z2bVar) {
        ValueAnimator valueAnimator = this.F;
        if (valueAnimator != null) {
            this.F = null;
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.E, f);
        this.F = ofFloat;
        ofFloat.addUpdateListener(new dba(this, (byte) 14));
        this.F.addListener(new rn4(this, f, z2bVar, (byte) 4));
        this.F.setInterpolator(n63.h);
        this.F.setDuration(320L);
        this.F.start();
    }

    public final void c() {
        this.J = true;
        ul.r(this.I);
        this.w.t("", true, true);
        this.r = false;
        invalidate();
        b(0.0f, new z2b(this, (byte) 2));
    }

    public final void d(float f, float f2, boolean z) {
        ArrayList arrayList;
        if (this.b != null && !this.J) {
            k97 messageObject = getMessageObject();
            xb9 reactionsLayoutInBubble = getReactionsLayoutInBubble();
            if (messageObject != null && reactionsLayoutInBubble != null) {
                gw1 gw1Var = this.a;
                x4b v = x4b.v(gw1Var.getCurrentAccount(), false);
                while (true) {
                    arrayList = this.K;
                    if (arrayList.size() <= 4) {
                        break;
                    }
                    ((d99) arrayList.remove(0)).y(true);
                }
                bcd bcdVar = Utilities.c;
                int[] iArr = this.L;
                d99 d99Var = new d99(iArr[bcdVar.nextInt(iArr.length)], ul.M(70.0f), ul.M(70.0f));
                d99Var.N(this);
                d99Var.F(true);
                d99Var.G(0);
                d99Var.start();
                arrayList.add(d99Var);
                invalidate();
                ub9 l = reactionsLayoutInBubble.l("stars");
                if (l != null) {
                    l.p();
                }
                if (z) {
                    try {
                        performHapticFeedback(3, 1);
                    } catch (Exception unused) {
                    }
                    x4b.v(gw1Var.getCurrentAccount(), false).c0(messageObject, this.a, 1L, true, false, null);
                }
                zn znVar = this.w;
                znVar.a();
                znVar.t("+" + v.B(messageObject), true, true);
                this.r = true;
                z2b z2bVar = this.I;
                ul.r(z2bVar);
                ul.f3(z2bVar, 1500L);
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
                if (measuredWidth == 0 && gw1Var.getLayoutContainer() != null) {
                    gw1Var.getLayoutContainer().getLocationInWindow(iArr2);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a3b.dispatchDraw(android.graphics.Canvas):void");
    }

    public xb9 getReactionsLayoutInBubble() {
        mg0 mg0Var = this.b;
        if (mg0Var instanceof qd2) {
            return ((qd2) mg0Var).N;
        }
        if (mg0Var instanceof km1) {
            return ((km1) mg0Var).E0;
        }
        return null;
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        xb9 reactionsLayoutInBubble;
        if (this.b == null || this.J || (reactionsLayoutInBubble = getReactionsLayoutInBubble()) == null) {
            return false;
        }
        int action = motionEvent.getAction();
        yza yzaVar = this.y;
        if (action == 0) {
            if (this.h.contains(motionEvent.getX(), motionEvent.getY())) {
                this.x = true;
                ub9 l = reactionsLayoutInBubble.l("stars");
                if (l != null) {
                    l.X.c(true);
                }
                ul.r(yzaVar);
                ul.f3(yzaVar, ViewConfiguration.getLongPressTimeout());
            }
        } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            ub9 l2 = reactionsLayoutInBubble.l("stars");
            if (motionEvent.getAction() == 1) {
                d(motionEvent.getX(), motionEvent.getY(), true);
            }
            if (l2 != null) {
                l2.X.c(false);
            }
            this.x = false;
            ul.r(yzaVar);
        }
        return this.x;
    }

    public void setMessageCell(mg0 mg0Var) {
        int f1;
        mg0 mg0Var2 = this.b;
        if (mg0Var2 == mg0Var) {
            return;
        }
        if (mg0Var2 instanceof qd2) {
            ((qd2) mg0Var2).setScrimReaction(null);
            ((qd2) this.b).setInvalidateListener(null);
            this.b.invalidate();
        } else if (mg0Var2 instanceof km1) {
            ((km1) mg0Var2).setScrimReaction(null);
            ((km1) this.b).setInvalidateListener(null);
            this.b.invalidate();
        }
        this.b = mg0Var;
        if (getMessageObject() == null) {
            f1 = 0;
        } else {
            f1 = getMessageObject().f1();
        }
        this.c = f1;
        mg0 mg0Var3 = this.b;
        if (mg0Var3 instanceof qd2) {
            mg0Var3.invalidate();
            ((qd2) this.b).setInvalidateListener(new z2b(this, (byte) 1));
        } else if (mg0Var3 instanceof km1) {
            mg0Var3.invalidate();
            ((km1) this.b).setInvalidateListener(new z2b(this, (byte) 1));
        }
        invalidate();
    }
}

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
public final class v3b extends View {
    public float E;
    public ValueAnimator F;
    public long G;
    public float H;
    public final u3b I;
    public boolean J;
    public final ArrayList K;
    public final int[] L;
    public final kw1 a;
    public rg0 b;
    public int c;
    public final int[] d;
    public final int[] e;
    public final RectF f;
    public final RectF h;
    public final Paint n;
    public boolean r;
    public final gn s;
    public final ho w;
    public boolean x;
    public final fqa y;

    public v3b(kw1 kw1Var) {
        super(kw1Var.getParentActivity());
        this.d = new int[2];
        this.e = new int[2];
        this.f = new RectF();
        this.h = new RectF();
        this.n = new Paint();
        this.s = new gn(this, 0L, 420L, t63.h);
        ho hoVar = new ho(false, false, false);
        this.w = hoVar;
        this.K = new ArrayList();
        this.L = new int[]{2131624217, 2131624218, 2131624219, 2131624220, 2131624221};
        this.a = kw1Var;
        hoVar.setCallback(this);
        hoVar.r(false, true);
        hoVar.w(bm.M(40.0f));
        hoVar.x(bm.q1("fonts/num.otf"));
        hoVar.s(bm.M(12.0f), bm.M(3.5f), 0);
        hoVar.N = bm.q.x;
        hoVar.u(-1);
        hoVar.b = 17;
        this.I = new u3b(this, (byte) 0);
        this.y = new fqa(this, kw1Var, (byte) 19);
    }

    private pa7 getMessageObject() {
        rg0 rg0Var = this.b;
        if (rg0Var instanceof vd2) {
            return ((vd2) rg0Var).getPrimaryMessageObject();
        }
        if (rg0Var instanceof pm1) {
            return ((pm1) rg0Var).getMessageObject();
        }
        return null;
    }

    public final void a() {
        String str;
        if (getMessageObject() != null) {
            pa7 messageObject = getMessageObject();
            kw1 kw1Var = this.a;
            s5b v = s5b.v(kw1Var.getCurrentAccount(), false);
            long B = v.B(messageObject);
            if (v.e && v.n(null, false, false).amount < B) {
                q5b q5bVar = s5b.v(kw1Var.getCurrentAccount(), false).B;
                if (q5bVar != null) {
                    q5bVar.a();
                }
                long a = kw1Var.a();
                if (a >= 0) {
                    str = bkc.l(kw1Var.getMessagesController().X1(Long.valueOf(a)));
                } else {
                    TLRPC.Chat M0 = kw1Var.getMessagesController().M0(Long.valueOf(-a));
                    if (M0 == null) {
                        str = "";
                    } else {
                        str = M0.title;
                    }
                }
                new m7b(kw1Var.getParentActivity(), kw1Var.getResourceProvider(), B, 5, str, new g99(this, v, messageObject, B, (byte) 6), 0L).show();
            }
        }
    }

    public final void b(float f, u3b u3bVar) {
        ValueAnimator valueAnimator = this.F;
        if (valueAnimator != null) {
            this.F = null;
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.E, f);
        this.F = ofFloat;
        ofFloat.addUpdateListener(new y8a(this, (byte) 18));
        this.F.addListener(new wn4(this, f, u3bVar, (byte) 4));
        this.F.setInterpolator(t63.h);
        this.F.setDuration(320L);
        this.F.start();
    }

    public final void c() {
        this.J = true;
        bm.r(this.I);
        this.w.t("", true, true);
        this.r = false;
        invalidate();
        b(0.0f, new u3b(this, (byte) 2));
    }

    public final void d(float f, float f2, boolean z) {
        ArrayList arrayList;
        if (this.b != null && !this.J) {
            pa7 messageObject = getMessageObject();
            cd9 reactionsLayoutInBubble = getReactionsLayoutInBubble();
            if (messageObject != null && reactionsLayoutInBubble != null) {
                kw1 kw1Var = this.a;
                s5b v = s5b.v(kw1Var.getCurrentAccount(), false);
                while (true) {
                    arrayList = this.K;
                    if (arrayList.size() <= 4) {
                        break;
                    }
                    ((ia9) arrayList.remove(0)).y(true);
                }
                ucd ucdVar = Utilities.c;
                int[] iArr = this.L;
                ia9 ia9Var = new ia9(iArr[ucdVar.nextInt(iArr.length)], bm.M(70.0f), bm.M(70.0f));
                ia9Var.N(this);
                ia9Var.F(true);
                ia9Var.G(0);
                ia9Var.start();
                arrayList.add(ia9Var);
                invalidate();
                zc9 l = reactionsLayoutInBubble.l("stars");
                if (l != null) {
                    l.p();
                }
                if (z) {
                    try {
                        performHapticFeedback(3, 1);
                    } catch (Exception unused) {
                    }
                    s5b.v(kw1Var.getCurrentAccount(), false).c0(messageObject, this.a, 1L, true, false, null);
                }
                ho hoVar = this.w;
                hoVar.a();
                hoVar.t("+" + v.B(messageObject), true, true);
                this.r = true;
                u3b u3bVar = this.I;
                bm.r(u3bVar);
                bm.g3(u3bVar, 1500L);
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
                if (measuredWidth == 0 && kw1Var.getLayoutContainer() != null) {
                    kw1Var.getLayoutContainer().getLocationInWindow(iArr2);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.v3b.dispatchDraw(android.graphics.Canvas):void");
    }

    public cd9 getReactionsLayoutInBubble() {
        rg0 rg0Var = this.b;
        if (rg0Var instanceof vd2) {
            return ((vd2) rg0Var).N;
        }
        if (rg0Var instanceof pm1) {
            return ((pm1) rg0Var).E0;
        }
        return null;
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        cd9 reactionsLayoutInBubble;
        if (this.b == null || this.J || (reactionsLayoutInBubble = getReactionsLayoutInBubble()) == null) {
            return false;
        }
        int action = motionEvent.getAction();
        fqa fqaVar = this.y;
        if (action == 0) {
            if (this.h.contains(motionEvent.getX(), motionEvent.getY())) {
                this.x = true;
                zc9 l = reactionsLayoutInBubble.l("stars");
                if (l != null) {
                    l.X.c(true);
                }
                bm.r(fqaVar);
                bm.g3(fqaVar, ViewConfiguration.getLongPressTimeout());
            }
        } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            zc9 l2 = reactionsLayoutInBubble.l("stars");
            if (motionEvent.getAction() == 1) {
                d(motionEvent.getX(), motionEvent.getY(), true);
            }
            if (l2 != null) {
                l2.X.c(false);
            }
            this.x = false;
            bm.r(fqaVar);
        }
        return this.x;
    }

    public void setMessageCell(rg0 rg0Var) {
        int f1;
        rg0 rg0Var2 = this.b;
        if (rg0Var2 == rg0Var) {
            return;
        }
        if (rg0Var2 instanceof vd2) {
            ((vd2) rg0Var2).setScrimReaction(null);
            ((vd2) this.b).setInvalidateListener(null);
            this.b.invalidate();
        } else if (rg0Var2 instanceof pm1) {
            ((pm1) rg0Var2).setScrimReaction(null);
            ((pm1) this.b).setInvalidateListener(null);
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
        if (rg0Var3 instanceof vd2) {
            rg0Var3.invalidate();
            ((vd2) this.b).setInvalidateListener(new u3b(this, (byte) 1));
        } else if (rg0Var3 instanceof pm1) {
            rg0Var3.invalidate();
            ((pm1) this.b).setInvalidateListener(new u3b(this, (byte) 1));
        }
        invalidate();
    }
}

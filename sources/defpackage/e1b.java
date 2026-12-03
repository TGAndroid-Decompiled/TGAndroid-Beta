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
public final class e1b extends View {
    public float E;
    public ValueAnimator F;
    public long G;
    public float H;
    public final d1b I;
    public boolean J;
    public final ArrayList K;
    public final int[] L;
    public final cw1 a;
    public hg0 b;
    public int c;
    public final int[] d;
    public final int[] e;
    public final RectF f;
    public final RectF h;
    public final Paint n;
    public boolean r;
    public final um s;
    public final un w;
    public boolean x;
    public final kca y;

    public e1b(cw1 cw1Var) {
        super(cw1Var.getParentActivity());
        this.d = new int[2];
        this.e = new int[2];
        this.f = new RectF();
        this.h = new RectF();
        this.n = new Paint();
        this.s = new um(this, 0L, 420L, k63.h);
        un unVar = new un(false, false, false);
        this.w = unVar;
        this.K = new ArrayList();
        this.L = new int[]{2131624216, 2131624217, 2131624218, 2131624219, 2131624220};
        this.a = cw1Var;
        unVar.setCallback(this);
        unVar.r(false, true);
        unVar.w(pl.M(40.0f));
        unVar.x(pl.p1("fonts/num.otf"));
        unVar.s(pl.M(12.0f), pl.M(3.5f), 0);
        unVar.N = pl.q.x;
        unVar.u(-1);
        unVar.b = 17;
        this.I = new d1b(this, (byte) 0);
        this.y = new kca(this, cw1Var, (byte) 28);
    }

    private u87 getMessageObject() {
        hg0 hg0Var = this.b;
        if (hg0Var instanceof md2) {
            return ((md2) hg0Var).getPrimaryMessageObject();
        }
        if (hg0Var instanceof fm1) {
            return ((fm1) hg0Var).getMessageObject();
        }
        return null;
    }

    public final void a() {
        String str;
        if (getMessageObject() != null) {
            u87 messageObject = getMessageObject();
            cw1 cw1Var = this.a;
            c3b v = c3b.v(cw1Var.getCurrentAccount(), false);
            long B = v.B(messageObject);
            if (v.e && v.n(null, false, false).amount < B) {
                a3b a3bVar = c3b.v(cw1Var.getCurrentAccount(), false).B;
                if (a3bVar != null) {
                    a3bVar.a();
                }
                long a = cw1Var.a();
                if (a >= 0) {
                    str = mhc.l(cw1Var.getMessagesController().X1(Long.valueOf(a)));
                } else {
                    TLRPC.Chat M0 = cw1Var.getMessagesController().M0(Long.valueOf(-a));
                    if (M0 == null) {
                        str = "";
                    } else {
                        str = M0.title;
                    }
                }
                new v4b(cw1Var.getParentActivity(), cw1Var.getResourceProvider(), B, 5, str, new j69(this, v, messageObject, B, (byte) 6), 0L).show();
            }
        }
    }

    public final void b(float f, d1b d1bVar) {
        ValueAnimator valueAnimator = this.F;
        if (valueAnimator != null) {
            this.F = null;
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.E, f);
        this.F = ofFloat;
        ofFloat.addUpdateListener(new dja(this, (byte) 10));
        this.F.addListener(new hn4(this, f, d1bVar, (byte) 4));
        this.F.setInterpolator(k63.h);
        this.F.setDuration(320L);
        this.F.start();
    }

    public final void c() {
        this.J = true;
        pl.r(this.I);
        this.w.t("", true, true);
        this.r = false;
        invalidate();
        b(0.0f, new d1b(this, (byte) 2));
    }

    public final void d(float f, float f2, boolean z) {
        ArrayList arrayList;
        if (this.b != null && !this.J) {
            u87 messageObject = getMessageObject();
            ha9 reactionsLayoutInBubble = getReactionsLayoutInBubble();
            if (messageObject != null && reactionsLayoutInBubble != null) {
                cw1 cw1Var = this.a;
                c3b v = c3b.v(cw1Var.getCurrentAccount(), false);
                while (true) {
                    arrayList = this.K;
                    if (arrayList.size() <= 4) {
                        break;
                    }
                    ((l79) arrayList.remove(0)).y(true);
                }
                gad gadVar = Utilities.c;
                int[] iArr = this.L;
                l79 l79Var = new l79(iArr[gadVar.nextInt(iArr.length)], pl.M(70.0f), pl.M(70.0f));
                l79Var.N(this);
                l79Var.F(true);
                l79Var.G(0);
                l79Var.start();
                arrayList.add(l79Var);
                invalidate();
                ea9 l = reactionsLayoutInBubble.l("stars");
                if (l != null) {
                    l.p();
                }
                if (z) {
                    try {
                        performHapticFeedback(3, 1);
                    } catch (Exception unused) {
                    }
                    c3b.v(cw1Var.getCurrentAccount(), false).c0(messageObject, this.a, 1L, true, false, null);
                }
                un unVar = this.w;
                unVar.a();
                unVar.t("+" + v.B(messageObject), true, true);
                this.r = true;
                d1b d1bVar = this.I;
                pl.r(d1bVar);
                pl.f3(d1bVar, 1500L);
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
                if (measuredWidth == 0 && cw1Var.getLayoutContainer() != null) {
                    cw1Var.getLayoutContainer().getLocationInWindow(iArr2);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.e1b.dispatchDraw(android.graphics.Canvas):void");
    }

    public ha9 getReactionsLayoutInBubble() {
        hg0 hg0Var = this.b;
        if (hg0Var instanceof md2) {
            return ((md2) hg0Var).O;
        }
        if (hg0Var instanceof fm1) {
            return ((fm1) hg0Var).F0;
        }
        return null;
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        ha9 reactionsLayoutInBubble;
        if (this.b == null || this.J || (reactionsLayoutInBubble = getReactionsLayoutInBubble()) == null) {
            return false;
        }
        int action = motionEvent.getAction();
        kca kcaVar = this.y;
        if (action == 0) {
            if (this.h.contains(motionEvent.getX(), motionEvent.getY())) {
                this.x = true;
                ea9 l = reactionsLayoutInBubble.l("stars");
                if (l != null) {
                    l.X.c(true);
                }
                pl.r(kcaVar);
                pl.f3(kcaVar, ViewConfiguration.getLongPressTimeout());
            }
        } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            ea9 l2 = reactionsLayoutInBubble.l("stars");
            if (motionEvent.getAction() == 1) {
                d(motionEvent.getX(), motionEvent.getY(), true);
            }
            if (l2 != null) {
                l2.X.c(false);
            }
            this.x = false;
            pl.r(kcaVar);
        }
        return this.x;
    }

    public void setMessageCell(hg0 hg0Var) {
        int f1;
        hg0 hg0Var2 = this.b;
        if (hg0Var2 == hg0Var) {
            return;
        }
        if (hg0Var2 instanceof md2) {
            ((md2) hg0Var2).setScrimReaction(null);
            ((md2) this.b).setInvalidateListener(null);
            this.b.invalidate();
        } else if (hg0Var2 instanceof fm1) {
            ((fm1) hg0Var2).setScrimReaction(null);
            ((fm1) this.b).setInvalidateListener(null);
            this.b.invalidate();
        }
        this.b = hg0Var;
        if (getMessageObject() == null) {
            f1 = 0;
        } else {
            f1 = getMessageObject().f1();
        }
        this.c = f1;
        hg0 hg0Var3 = this.b;
        if (hg0Var3 instanceof md2) {
            hg0Var3.invalidate();
            ((md2) this.b).setInvalidateListener(new d1b(this, (byte) 1));
        } else if (hg0Var3 instanceof fm1) {
            hg0Var3.invalidate();
            ((fm1) this.b).setInvalidateListener(new d1b(this, (byte) 1));
        }
        invalidate();
    }
}

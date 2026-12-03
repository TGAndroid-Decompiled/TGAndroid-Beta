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
public final class d1b extends View {
    public float E;
    public ValueAnimator F;
    public long G;
    public float H;
    public final c1b I;
    public boolean J;
    public final ArrayList K;
    public final int[] L;
    public final bw1 a;
    public gg0 b;
    public int c;
    public final int[] d;
    public final int[] e;
    public final RectF f;
    public final RectF h;
    public final Paint n;
    public boolean r;
    public final tm s;
    public final tn w;
    public boolean x;
    public final jca y;

    public d1b(bw1 bw1Var) {
        super(bw1Var.getParentActivity());
        this.d = new int[2];
        this.e = new int[2];
        this.f = new RectF();
        this.h = new RectF();
        this.n = new Paint();
        this.s = new tm(this, 0L, 420L, j63.h);
        tn tnVar = new tn(false, false, false);
        this.w = tnVar;
        this.K = new ArrayList();
        this.L = new int[]{2131624216, 2131624217, 2131624218, 2131624219, 2131624220};
        this.a = bw1Var;
        tnVar.setCallback(this);
        tnVar.r(false, true);
        tnVar.w(ol.M(40.0f));
        tnVar.x(ol.o1("fonts/num.otf"));
        tnVar.s(ol.M(12.0f), ol.M(3.5f), 0);
        tnVar.N = ol.q.x;
        tnVar.u(-1);
        tnVar.b = 17;
        this.I = new c1b(this, (byte) 0);
        this.y = new jca(this, bw1Var, (byte) 28);
    }

    private s87 getMessageObject() {
        gg0 gg0Var = this.b;
        if (gg0Var instanceof ld2) {
            return ((ld2) gg0Var).getPrimaryMessageObject();
        }
        if (gg0Var instanceof em1) {
            return ((em1) gg0Var).getMessageObject();
        }
        return null;
    }

    public final void a() {
        String str;
        if (getMessageObject() != null) {
            s87 messageObject = getMessageObject();
            bw1 bw1Var = this.a;
            b3b v = b3b.v(bw1Var.getCurrentAccount(), false);
            long B = v.B(messageObject);
            if (v.e && v.n(null, false, false).amount < B) {
                z2b z2bVar = b3b.v(bw1Var.getCurrentAccount(), false).B;
                if (z2bVar != null) {
                    z2bVar.a();
                }
                long a = bw1Var.a();
                if (a >= 0) {
                    str = lhc.l(bw1Var.getMessagesController().X1(Long.valueOf(a)));
                } else {
                    TLRPC.Chat M0 = bw1Var.getMessagesController().M0(Long.valueOf(-a));
                    if (M0 == null) {
                        str = "";
                    } else {
                        str = M0.title;
                    }
                }
                new u4b(bw1Var.getParentActivity(), bw1Var.getResourceProvider(), B, 5, str, new i69(this, v, messageObject, B, (byte) 6), 0L).show();
            }
        }
    }

    public final void b(float f, c1b c1bVar) {
        ValueAnimator valueAnimator = this.F;
        if (valueAnimator != null) {
            this.F = null;
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.E, f);
        this.F = ofFloat;
        ofFloat.addUpdateListener(new cja(this, (byte) 10));
        this.F.addListener(new fn4(this, f, c1bVar, (byte) 4));
        this.F.setInterpolator(j63.h);
        this.F.setDuration(320L);
        this.F.start();
    }

    public final void c() {
        this.J = true;
        ol.r(this.I);
        this.w.t("", true, true);
        this.r = false;
        invalidate();
        b(0.0f, new c1b(this, (byte) 2));
    }

    public final void d(float f, float f2, boolean z) {
        ArrayList arrayList;
        if (this.b != null && !this.J) {
            s87 messageObject = getMessageObject();
            fa9 reactionsLayoutInBubble = getReactionsLayoutInBubble();
            if (messageObject != null && reactionsLayoutInBubble != null) {
                bw1 bw1Var = this.a;
                b3b v = b3b.v(bw1Var.getCurrentAccount(), false);
                while (true) {
                    arrayList = this.K;
                    if (arrayList.size() <= 4) {
                        break;
                    }
                    ((k79) arrayList.remove(0)).y(true);
                }
                gad gadVar = Utilities.c;
                int[] iArr = this.L;
                k79 k79Var = new k79(iArr[gadVar.nextInt(iArr.length)], ol.M(70.0f), ol.M(70.0f));
                k79Var.N(this);
                k79Var.F(true);
                k79Var.G(0);
                k79Var.start();
                arrayList.add(k79Var);
                invalidate();
                ca9 l = reactionsLayoutInBubble.l("stars");
                if (l != null) {
                    l.p();
                }
                if (z) {
                    try {
                        performHapticFeedback(3, 1);
                    } catch (Exception unused) {
                    }
                    b3b.v(bw1Var.getCurrentAccount(), false).c0(messageObject, this.a, 1L, true, false, null);
                }
                tn tnVar = this.w;
                tnVar.a();
                tnVar.t("+" + v.B(messageObject), true, true);
                this.r = true;
                c1b c1bVar = this.I;
                ol.r(c1bVar);
                ol.e3(c1bVar, 1500L);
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
                if (measuredWidth == 0 && bw1Var.getLayoutContainer() != null) {
                    bw1Var.getLayoutContainer().getLocationInWindow(iArr2);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d1b.dispatchDraw(android.graphics.Canvas):void");
    }

    public fa9 getReactionsLayoutInBubble() {
        gg0 gg0Var = this.b;
        if (gg0Var instanceof ld2) {
            return ((ld2) gg0Var).O;
        }
        if (gg0Var instanceof em1) {
            return ((em1) gg0Var).F0;
        }
        return null;
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        fa9 reactionsLayoutInBubble;
        if (this.b == null || this.J || (reactionsLayoutInBubble = getReactionsLayoutInBubble()) == null) {
            return false;
        }
        int action = motionEvent.getAction();
        jca jcaVar = this.y;
        if (action == 0) {
            if (this.h.contains(motionEvent.getX(), motionEvent.getY())) {
                this.x = true;
                ca9 l = reactionsLayoutInBubble.l("stars");
                if (l != null) {
                    l.X.c(true);
                }
                ol.r(jcaVar);
                ol.e3(jcaVar, ViewConfiguration.getLongPressTimeout());
            }
        } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            ca9 l2 = reactionsLayoutInBubble.l("stars");
            if (motionEvent.getAction() == 1) {
                d(motionEvent.getX(), motionEvent.getY(), true);
            }
            if (l2 != null) {
                l2.X.c(false);
            }
            this.x = false;
            ol.r(jcaVar);
        }
        return this.x;
    }

    public void setMessageCell(gg0 gg0Var) {
        int e1;
        gg0 gg0Var2 = this.b;
        if (gg0Var2 == gg0Var) {
            return;
        }
        if (gg0Var2 instanceof ld2) {
            ((ld2) gg0Var2).setScrimReaction(null);
            ((ld2) this.b).setInvalidateListener(null);
            this.b.invalidate();
        } else if (gg0Var2 instanceof em1) {
            ((em1) gg0Var2).setScrimReaction(null);
            ((em1) this.b).setInvalidateListener(null);
            this.b.invalidate();
        }
        this.b = gg0Var;
        if (getMessageObject() == null) {
            e1 = 0;
        } else {
            e1 = getMessageObject().e1();
        }
        this.c = e1;
        gg0 gg0Var3 = this.b;
        if (gg0Var3 instanceof ld2) {
            gg0Var3.invalidate();
            ((ld2) this.b).setInvalidateListener(new c1b(this, (byte) 1));
        } else if (gg0Var3 instanceof em1) {
            gg0Var3.invalidate();
            ((em1) this.b).setInvalidateListener(new c1b(this, (byte) 1));
        }
        invalidate();
    }
}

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
public final class gya extends View {
    public float E;
    public ValueAnimator F;
    public long G;
    public float H;
    public final fya I;
    public boolean J;
    public final ArrayList K;
    public final int[] L;
    public final zv1 a;
    public jg0 b;
    public int c;
    public final int[] d;
    public final int[] e;
    public final RectF f;
    public final RectF h;
    public final Paint n;
    public boolean r;
    public final mn s;
    public final io w;
    public boolean x;
    public final naa y;

    public gya(zv1 zv1Var) {
        super(zv1Var.getParentActivity());
        this.d = new int[2];
        this.e = new int[2];
        this.f = new RectF();
        this.h = new RectF();
        this.n = new Paint();
        this.s = new mn(this, 0L, 420L, r53.h);
        io ioVar = new io(false, false, false);
        this.w = ioVar;
        this.K = new ArrayList();
        this.L = new int[]{2131624214, 2131624215, 2131624216, 2131624217, 2131624218};
        this.a = zv1Var;
        ioVar.setCallback(this);
        ioVar.r(false, true);
        ioVar.w(hm.L(40.0f));
        ioVar.x(hm.n1("fonts/num.otf"));
        ioVar.s(hm.L(12.0f), hm.L(3.5f), 0);
        ioVar.N = hm.q.x;
        ioVar.u(-1);
        ioVar.b = 17;
        this.I = new fya(this, (byte) 0);
        this.y = new naa(this, zv1Var, (byte) 24);
    }

    private s67 getMessageObject() {
        jg0 jg0Var = this.b;
        if (jg0Var instanceof bd2) {
            return ((bd2) jg0Var).getPrimaryMessageObject();
        }
        if (jg0Var instanceof dm1) {
            return ((dm1) jg0Var).getMessageObject();
        }
        return null;
    }

    public final void a() {
        String str;
        if (getMessageObject() != null) {
            s67 messageObject = getMessageObject();
            zv1 zv1Var = this.a;
            e0b v = e0b.v(zv1Var.getCurrentAccount(), false);
            long B = v.B(messageObject);
            if (v.e && v.n(null, false, false).amount < B) {
                c0b c0bVar = e0b.v(zv1Var.getCurrentAccount(), false).B;
                if (c0bVar != null) {
                    c0bVar.a();
                }
                long a = zv1Var.a();
                if (a >= 0) {
                    str = nec.l(zv1Var.getMessagesController().Y1(Long.valueOf(a)));
                } else {
                    TLRPC.Chat N0 = zv1Var.getMessagesController().N0(Long.valueOf(-a));
                    if (N0 == null) {
                        str = "";
                    } else {
                        str = N0.title;
                    }
                }
                new x1b(zv1Var.getParentActivity(), zv1Var.getResourceProvider(), B, 5, str, new o39(this, v, messageObject, B, (byte) 6), 0L).show();
            }
        }
    }

    public final void b(float f, fya fyaVar) {
        ValueAnimator valueAnimator = this.F;
        if (valueAnimator != null) {
            this.F = null;
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.E, f);
        this.F = ofFloat;
        ofFloat.addUpdateListener(new pia(this, (byte) 8));
        this.F.addListener(new sl4(this, f, fyaVar, (byte) 4));
        this.F.setInterpolator(r53.h);
        this.F.setDuration(320L);
        this.F.start();
    }

    public final void c() {
        this.J = true;
        hm.r(this.I);
        this.w.t("", true, true);
        this.r = false;
        invalidate();
        b(0.0f, new fya(this, (byte) 2));
    }

    public final void d(float f, float f2, boolean z) {
        ArrayList arrayList;
        if (this.b != null && !this.J) {
            s67 messageObject = getMessageObject();
            m79 reactionsLayoutInBubble = getReactionsLayoutInBubble();
            if (messageObject != null && reactionsLayoutInBubble != null) {
                zv1 zv1Var = this.a;
                e0b v = e0b.v(zv1Var.getCurrentAccount(), false);
                while (true) {
                    arrayList = this.K;
                    if (arrayList.size() <= 4) {
                        break;
                    }
                    ((q49) arrayList.remove(0)).x(true);
                }
                y6d y6dVar = Utilities.c;
                int[] iArr = this.L;
                q49 q49Var = new q49(iArr[y6dVar.nextInt(iArr.length)], hm.L(70.0f), hm.L(70.0f));
                q49Var.M(this);
                q49Var.E(true);
                q49Var.F(0);
                q49Var.start();
                arrayList.add(q49Var);
                invalidate();
                j79 l = reactionsLayoutInBubble.l("stars");
                if (l != null) {
                    l.p();
                }
                if (z) {
                    try {
                        performHapticFeedback(3, 1);
                    } catch (Exception unused) {
                    }
                    e0b.v(zv1Var.getCurrentAccount(), false).c0(messageObject, this.a, 1L, true, false, null);
                }
                io ioVar = this.w;
                ioVar.a();
                ioVar.t("+" + v.B(messageObject), true, true);
                this.r = true;
                fya fyaVar = this.I;
                hm.r(fyaVar);
                hm.d3(fyaVar, 1500L);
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
                if (measuredWidth == 0 && zv1Var.getLayoutContainer() != null) {
                    zv1Var.getLayoutContainer().getLocationInWindow(iArr2);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gya.dispatchDraw(android.graphics.Canvas):void");
    }

    public m79 getReactionsLayoutInBubble() {
        jg0 jg0Var = this.b;
        if (jg0Var instanceof bd2) {
            return ((bd2) jg0Var).O;
        }
        if (jg0Var instanceof dm1) {
            return ((dm1) jg0Var).F0;
        }
        return null;
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        m79 reactionsLayoutInBubble;
        if (this.b == null || this.J || (reactionsLayoutInBubble = getReactionsLayoutInBubble()) == null) {
            return false;
        }
        int action = motionEvent.getAction();
        naa naaVar = this.y;
        if (action == 0) {
            if (this.h.contains(motionEvent.getX(), motionEvent.getY())) {
                this.x = true;
                j79 l = reactionsLayoutInBubble.l("stars");
                if (l != null) {
                    l.X.c(true);
                }
                hm.r(naaVar);
                hm.d3(naaVar, ViewConfiguration.getLongPressTimeout());
            }
        } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            j79 l2 = reactionsLayoutInBubble.l("stars");
            if (motionEvent.getAction() == 1) {
                d(motionEvent.getX(), motionEvent.getY(), true);
            }
            if (l2 != null) {
                l2.X.c(false);
            }
            this.x = false;
            hm.r(naaVar);
        }
        return this.x;
    }

    public void setMessageCell(jg0 jg0Var) {
        int e1;
        jg0 jg0Var2 = this.b;
        if (jg0Var2 == jg0Var) {
            return;
        }
        if (jg0Var2 instanceof bd2) {
            ((bd2) jg0Var2).setScrimReaction(null);
            ((bd2) this.b).setInvalidateListener(null);
            this.b.invalidate();
        } else if (jg0Var2 instanceof dm1) {
            ((dm1) jg0Var2).setScrimReaction(null);
            ((dm1) this.b).setInvalidateListener(null);
            this.b.invalidate();
        }
        this.b = jg0Var;
        if (getMessageObject() == null) {
            e1 = 0;
        } else {
            e1 = getMessageObject().e1();
        }
        this.c = e1;
        jg0 jg0Var3 = this.b;
        if (jg0Var3 instanceof bd2) {
            jg0Var3.invalidate();
            ((bd2) this.b).setInvalidateListener(new fya(this, (byte) 1));
        } else if (jg0Var3 instanceof dm1) {
            jg0Var3.invalidate();
            ((dm1) this.b).setInvalidateListener(new fya(this, (byte) 1));
        }
        invalidate();
    }
}

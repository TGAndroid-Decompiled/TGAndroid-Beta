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
public final class h0b extends View {
    public float E;
    public ValueAnimator F;
    public long G;
    public float H;
    public final g0b I;
    public boolean J;
    public final ArrayList K;
    public final int[] L;
    public final ov1 a;
    public tf0 b;
    public int c;
    public final int[] d;
    public final int[] e;
    public final RectF f;
    public final RectF h;
    public final Paint n;
    public boolean r;
    public final lm s;
    public final gn w;
    public boolean x;
    public final yba y;

    public h0b(ov1 ov1Var) {
        super(ov1Var.getParentActivity());
        this.d = new int[2];
        this.e = new int[2];
        this.f = new RectF();
        this.h = new RectF();
        this.n = new Paint();
        this.s = new lm(this, 0L, 420L, q53.h);
        gn gnVar = new gn(false, false, false);
        this.w = gnVar;
        this.K = new ArrayList();
        this.L = new int[]{2131624216, 2131624217, 2131624218, 2131624219, 2131624220};
        this.a = ov1Var;
        gnVar.setCallback(this);
        gnVar.r(false, true);
        gnVar.w(gl.M(40.0f));
        gnVar.x(gl.o1("fonts/num.otf"));
        gnVar.s(gl.M(12.0f), gl.M(3.5f), 0);
        gnVar.N = gl.q.x;
        gnVar.u(-1);
        gnVar.b = 17;
        this.I = new g0b(this, (byte) 0);
        this.y = new yba(this, ov1Var, (byte) 27);
    }

    private z77 getMessageObject() {
        tf0 tf0Var = this.b;
        if (tf0Var instanceof yc2) {
            return ((yc2) tf0Var).getPrimaryMessageObject();
        }
        if (tf0Var instanceof rl1) {
            return ((rl1) tf0Var).getMessageObject();
        }
        return null;
    }

    public final void a() {
        String str;
        if (getMessageObject() != null) {
            z77 messageObject = getMessageObject();
            ov1 ov1Var = this.a;
            f2b v = f2b.v(ov1Var.getCurrentAccount(), false);
            long B = v.B(messageObject);
            if (v.e && v.n(null, false, false).amount < B) {
                d2b d2bVar = f2b.v(ov1Var.getCurrentAccount(), false).B;
                if (d2bVar != null) {
                    d2bVar.a();
                }
                long a = ov1Var.a();
                if (a >= 0) {
                    str = lgc.l(ov1Var.getMessagesController().X1(Long.valueOf(a)));
                } else {
                    TLRPC.Chat M0 = ov1Var.getMessagesController().M0(Long.valueOf(-a));
                    if (M0 == null) {
                        str = "";
                    } else {
                        str = M0.title;
                    }
                }
                new y3b(ov1Var.getParentActivity(), ov1Var.getResourceProvider(), B, 5, str, new m59(this, v, messageObject, B, (byte) 6), 0L).show();
            }
        }
    }

    public final void b(float f, g0b g0bVar) {
        ValueAnimator valueAnimator = this.F;
        if (valueAnimator != null) {
            this.F = null;
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.E, f);
        this.F = ofFloat;
        ofFloat.addUpdateListener(new jia(this, (byte) 10));
        this.F.addListener(new mm4(this, f, g0bVar, (byte) 4));
        this.F.setInterpolator(q53.h);
        this.F.setDuration(320L);
        this.F.start();
    }

    public final void c() {
        this.J = true;
        gl.r(this.I);
        this.w.t("", true, true);
        this.r = false;
        invalidate();
        b(0.0f, new g0b(this, (byte) 2));
    }

    public final void d(float f, float f2, boolean z) {
        ArrayList arrayList;
        if (this.b != null && !this.J) {
            z77 messageObject = getMessageObject();
            l99 reactionsLayoutInBubble = getReactionsLayoutInBubble();
            if (messageObject != null && reactionsLayoutInBubble != null) {
                ov1 ov1Var = this.a;
                f2b v = f2b.v(ov1Var.getCurrentAccount(), false);
                while (true) {
                    arrayList = this.K;
                    if (arrayList.size() <= 4) {
                        break;
                    }
                    ((o69) arrayList.remove(0)).x(true);
                }
                e9d e9dVar = Utilities.c;
                int[] iArr = this.L;
                o69 o69Var = new o69(iArr[e9dVar.nextInt(iArr.length)], gl.M(70.0f), gl.M(70.0f));
                o69Var.M(this);
                o69Var.E(true);
                o69Var.F(0);
                o69Var.start();
                arrayList.add(o69Var);
                invalidate();
                i99 l = reactionsLayoutInBubble.l("stars");
                if (l != null) {
                    l.p();
                }
                if (z) {
                    try {
                        performHapticFeedback(3, 1);
                    } catch (Exception unused) {
                    }
                    f2b.v(ov1Var.getCurrentAccount(), false).c0(messageObject, this.a, 1L, true, false, null);
                }
                gn gnVar = this.w;
                gnVar.a();
                gnVar.t("+" + v.B(messageObject), true, true);
                this.r = true;
                g0b g0bVar = this.I;
                gl.r(g0bVar);
                gl.e3(g0bVar, 1500L);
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
                if (measuredWidth == 0 && ov1Var.getLayoutContainer() != null) {
                    ov1Var.getLayoutContainer().getLocationInWindow(iArr2);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h0b.dispatchDraw(android.graphics.Canvas):void");
    }

    public l99 getReactionsLayoutInBubble() {
        tf0 tf0Var = this.b;
        if (tf0Var instanceof yc2) {
            return ((yc2) tf0Var).O;
        }
        if (tf0Var instanceof rl1) {
            return ((rl1) tf0Var).F0;
        }
        return null;
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        l99 reactionsLayoutInBubble;
        if (this.b == null || this.J || (reactionsLayoutInBubble = getReactionsLayoutInBubble()) == null) {
            return false;
        }
        int action = motionEvent.getAction();
        yba ybaVar = this.y;
        if (action == 0) {
            if (this.h.contains(motionEvent.getX(), motionEvent.getY())) {
                this.x = true;
                i99 l = reactionsLayoutInBubble.l("stars");
                if (l != null) {
                    l.X.c(true);
                }
                gl.r(ybaVar);
                gl.e3(ybaVar, ViewConfiguration.getLongPressTimeout());
            }
        } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            i99 l2 = reactionsLayoutInBubble.l("stars");
            if (motionEvent.getAction() == 1) {
                d(motionEvent.getX(), motionEvent.getY(), true);
            }
            if (l2 != null) {
                l2.X.c(false);
            }
            this.x = false;
            gl.r(ybaVar);
        }
        return this.x;
    }

    public void setMessageCell(tf0 tf0Var) {
        int e1;
        tf0 tf0Var2 = this.b;
        if (tf0Var2 == tf0Var) {
            return;
        }
        if (tf0Var2 instanceof yc2) {
            ((yc2) tf0Var2).setScrimReaction(null);
            ((yc2) this.b).setInvalidateListener(null);
            this.b.invalidate();
        } else if (tf0Var2 instanceof rl1) {
            ((rl1) tf0Var2).setScrimReaction(null);
            ((rl1) this.b).setInvalidateListener(null);
            this.b.invalidate();
        }
        this.b = tf0Var;
        if (getMessageObject() == null) {
            e1 = 0;
        } else {
            e1 = getMessageObject().e1();
        }
        this.c = e1;
        tf0 tf0Var3 = this.b;
        if (tf0Var3 instanceof yc2) {
            tf0Var3.invalidate();
            ((yc2) this.b).setInvalidateListener(new g0b(this, (byte) 1));
        } else if (tf0Var3 instanceof rl1) {
            tf0Var3.invalidate();
            ((rl1) this.b).setInvalidateListener(new g0b(this, (byte) 1));
        }
        invalidate();
    }
}

package defpackage;

import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.ui.LaunchActivity;
public final class j5b extends View {
    public float H;
    public ValueAnimator I;
    public long J;
    public float K;
    public final i5b L;
    public boolean M;
    public final ArrayList N;
    public final int[] O;
    public final yv1 a;
    public hh0 b;
    public int c;
    public final int[] d;
    public final int[] e;
    public final RectF f;
    public final RectF h;
    public final Paint n;
    public boolean r;
    public final sn s;
    public final uo w;
    public boolean x;
    public final o1b y;

    public j5b(yv1 yv1Var) {
        super(yv1Var.getParentActivity());
        this.d = new int[2];
        this.e = new int[2];
        this.f = new RectF();
        this.h = new RectF();
        this.n = new Paint();
        this.s = new sn(this, 0L, 420L, i63.h);
        uo uoVar = new uo(false, false, false);
        this.w = uoVar;
        this.N = new ArrayList();
        this.O = new int[]{2131624231, 2131624232, 2131624233, 2131624234, 2131624235};
        this.a = yv1Var;
        uoVar.setCallback(this);
        uoVar.r(false, true);
        uoVar.w(nm.M(40.0f));
        uoVar.x(nm.r1("fonts/num.otf"));
        uoVar.s(nm.M(12.0f), nm.M(3.5f), 0);
        uoVar.N = nm.q.x;
        uoVar.u(-1);
        uoVar.b = 17;
        this.L = new i5b(this, (byte) 0);
        this.y = new o1b(this, yv1Var, (byte) 14);
    }

    private dc7 getMessageObject() {
        hh0 hh0Var = this.b;
        if (hh0Var instanceof pd2) {
            return ((pd2) hh0Var).getPrimaryMessageObject();
        }
        if (hh0Var instanceof pm1) {
            return ((pm1) hh0Var).getMessageObject();
        }
        return null;
    }

    public final void a() {
        String str;
        if (getMessageObject() != null) {
            dc7 messageObject = getMessageObject();
            yv1 yv1Var = this.a;
            h7b v = h7b.v(yv1Var.getCurrentAccount(), false);
            long B = v.B(messageObject);
            if (v.e && v.n(null, false, false).amount < B) {
                f7b f7bVar = h7b.v(yv1Var.getCurrentAccount(), false).B;
                if (f7bVar != null) {
                    f7bVar.a();
                }
                long a = yv1Var.a();
                if (a >= 0) {
                    str = faf.l(yv1Var.getMessagesController().b2(Long.valueOf(a)));
                } else {
                    bxb O0 = yv1Var.getMessagesController().O0(Long.valueOf(-a));
                    if (O0 == null) {
                        str = "";
                    } else {
                        str = O0.title;
                    }
                }
                new a9b(yv1Var.getParentActivity(), yv1Var.getResourceProvider(), B, 5, str, new hb9(this, v, messageObject, B, (byte) 6), 0L).show();
            }
        }
    }

    public final void b(float f, i5b i5bVar) {
        ValueAnimator valueAnimator = this.I;
        if (valueAnimator != null) {
            this.I = null;
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.H, f);
        this.I = ofFloat;
        ofFloat.addUpdateListener(new f8a(this, (byte) 20));
        this.I.addListener(new gp4(this, f, i5bVar, (byte) 4));
        this.I.setInterpolator(i63.h);
        this.I.setDuration(320L);
        this.I.start();
    }

    public final void c() {
        this.M = true;
        nm.r(this.L);
        this.w.t("", true, true);
        this.r = false;
        invalidate();
        b(0.0f, new i5b(this, (byte) 2));
    }

    public final void d(float f, float f2, boolean z) {
        ArrayList arrayList;
        if (this.b != null && !this.M) {
            dc7 messageObject = getMessageObject();
            bf9 reactionsLayoutInBubble = getReactionsLayoutInBubble();
            if (messageObject != null && reactionsLayoutInBubble != null) {
                yv1 yv1Var = this.a;
                h7b v = h7b.v(yv1Var.getCurrentAccount(), false);
                while (true) {
                    arrayList = this.N;
                    if (arrayList.size() <= 4) {
                        break;
                    }
                    ((ic9) arrayList.remove(0)).y(true);
                }
                c5g c5gVar = Utilities.c;
                int[] iArr = this.O;
                ic9 ic9Var = new ic9(iArr[c5gVar.nextInt(iArr.length)], nm.M(70.0f), nm.M(70.0f));
                ic9Var.N(this);
                ic9Var.F(true);
                ic9Var.G(0);
                ic9Var.start();
                arrayList.add(ic9Var);
                invalidate();
                ye9 l = reactionsLayoutInBubble.l("stars");
                if (l != null) {
                    l.q();
                }
                if (z) {
                    try {
                        performHapticFeedback(3, 1);
                    } catch (Exception unused) {
                    }
                    h7b.v(yv1Var.getCurrentAccount(), false).c0(messageObject, this.a, 1L, true, false, null);
                }
                uo uoVar = this.w;
                uoVar.a();
                uoVar.t("+" + v.B(messageObject), true, true);
                this.r = true;
                i5b i5bVar = this.L;
                nm.r(i5bVar);
                nm.i3(i5bVar, 1500L);
                long currentTimeMillis = System.currentTimeMillis();
                long j = currentTimeMillis - this.J;
                int i = (j > 100L ? 1 : (j == 100L ? 0 : -1));
                float f3 = this.K;
                if (i < 0) {
                    this.K = f3 + 0.5f;
                    return;
                }
                this.K = Utilities.i(1.0f - (((float) (j - 100)) / 200.0f), 1.0f, 0.0f) * f3;
                int measuredWidth = getMeasuredWidth();
                int[] iArr2 = this.e;
                if (measuredWidth == 0 && yv1Var.getLayoutContainer() != null) {
                    yv1Var.getLayoutContainer().getLocationInWindow(iArr2);
                } else {
                    getLocationInWindow(iArr2);
                }
                LaunchActivity.b0(iArr2[0] + f, iArr2[1] + f2, Utilities.i(this.K, 0.9f, 0.3f));
                this.K = 0.0f;
                this.J = currentTimeMillis;
            }
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int i;
        float M;
        int i2;
        ?? r20;
        ?? r19;
        float f;
        float f2;
        Integer num;
        float f3;
        float f4;
        float f5;
        int i3;
        hh0 hh0Var = this.b;
        if (hh0Var instanceof pd2) {
            if (!((pd2) hh0Var).R0) {
                return;
            }
        } else if ((hh0Var instanceof pm1) && !((pm1) hh0Var).s0) {
            return;
        }
        dc7 messageObject = getMessageObject();
        if (messageObject != null) {
            i = messageObject.j1();
        } else {
            i = 0;
        }
        if (i != this.c) {
            setMessageCell(null);
            return;
        }
        bf9 reactionsLayoutInBubble = getReactionsLayoutInBubble();
        if (reactionsLayoutInBubble == null) {
            setMessageCell(null);
            return;
        }
        float V1 = nm.V1(1.0f, 1.8f, this.H);
        yv1 yv1Var = this.a;
        float y = yv1Var.E0.getY();
        if ((yv1Var.Ea == null || (yv1Var.Aa && !yv1Var.Ba)) && !yv1Var.yb) {
            M = (yv1Var.Y9 - yv1Var.aa) - nm.M(4.0f);
        } else {
            M = 0.0f;
        }
        float f6 = y + M;
        int bottom = yv1Var.fragmentView.getBottom() - yv1Var.E0.getBottom();
        if ((yv1Var.Ea == null || (yv1Var.Aa && !yv1Var.Ba)) && !yv1Var.yb) {
            i2 = yv1Var.kb;
        } else {
            i2 = 0;
        }
        canvas.save();
        canvas.clipRect(0.0f, (1.0f - this.H) * f6, getWidth(), y69.d(1.0f, this.H, bottom + i2, getHeight()));
        int[] iArr = this.e;
        getLocationInWindow(iArr);
        hh0 hh0Var2 = this.b;
        int[] iArr2 = this.d;
        hh0Var2.getLocationInWindow(iArr2);
        iArr2[1] = iArr2[1] + ((int) yv1Var.ib);
        canvas.save();
        ye9 l = reactionsLayoutInBubble.l("stars");
        RectF rectF = this.f;
        if (l != null) {
            int i4 = (iArr2[0] - iArr[0]) + reactionsLayoutInBubble.b + l.w;
            f = 12.0f;
            float f7 = i4;
            f2 = 2.0f;
            float f8 = (iArr2[1] - iArr[1]) + reactionsLayoutInBubble.c + l.x;
            r19 = 1;
            rectF.set(f7, f8, i4 + l.z, i3 + l.A);
            nm.j3(rectF, V1, (l.z * 0.1f) + f7, (l.A / 2.0f) + f8);
            Paint paint = this.n;
            paint.setColor(0);
            r20 = 0;
            paint.setShadowLayer(nm.M(12.0f), 0.0f, nm.M(3.0f), yle.q1(this.H, 1426063360));
            canvas.drawRoundRect(rectF, rectF.height() / 2.0f, rectF.height() / 2.0f, paint);
            canvas.scale(V1, V1, (l.z * 0.1f) + f7, (l.A / 2.0f) + f8);
            num = Integer.valueOf(l.q.hashCode());
        } else {
            r20 = 0;
            r19 = 1;
            f = 12.0f;
            f2 = 2.0f;
            num = null;
        }
        canvas.translate(iArr2[r20] - iArr[r20], this.b.getPaddingTop() + (iArr2[r19] - iArr[r19]));
        hh0 hh0Var3 = this.b;
        if (hh0Var3 instanceof pd2) {
            pd2 pd2Var = (pd2) hh0Var3;
            pd2Var.setScrimReaction(null);
            pd2Var.s1(canvas, 1.0f, num);
            pd2Var.t1(canvas);
            pd2Var.setScrimReaction(num);
        } else if (hh0Var3 instanceof pm1) {
            pm1 pm1Var = (pm1) hh0Var3;
            pm1Var.setScrimReaction(null);
            boolean z = r19;
            pm1Var.M(canvas, z, r20, num);
            pm1Var.M(canvas, z, z, null);
            pm1Var.setScrimReaction(num);
        }
        canvas.restore();
        canvas.restore();
        if (l != null) {
            RectF rectF2 = this.h;
            rectF2.set(rectF);
            rectF2.inset(-nm.M(42.0f), -nm.M(42.0f));
            int M2 = (int) (nm.M(90.0f) * V1);
            int i5 = 0;
            while (true) {
                ArrayList arrayList = this.N;
                if (i5 >= arrayList.size()) {
                    break;
                }
                ic9 ic9Var = (ic9) arrayList.get(i5);
                if (ic9Var.e0 >= ic9Var.e[0]) {
                    arrayList.remove(i5);
                    i5--;
                } else {
                    float f9 = M2 / f2;
                    ic9Var.setBounds((int) (((nm.M(15.0f) * V1) + rectF.left) - f9), (int) (rectF.centerY() - f9), (int) eu2.i(nm.M(15.0f), V1, rectF.left, f9), (int) (rectF.centerY() + f9));
                    ic9Var.setAlpha((int) (this.H * 255.0f));
                    ic9Var.draw(canvas);
                }
                i5++;
            }
            float centerX = rectF.centerX();
            float M3 = rectF.top - nm.M(36.0f);
            canvas.save();
            float e = this.s.e(this.r);
            if (this.r) {
                f4 = nm.M(60.0f);
                f3 = 1.0f;
            } else {
                f3 = 1.0f;
                f4 = -nm.M(30.0f);
            }
            canvas.translate(0.0f, (f3 - e) * f4);
            if (this.r) {
                f5 = 1.8f;
            } else {
                f5 = 1.3f;
            }
            float V12 = nm.V1(f5, f3, e);
            canvas.scale(V12, V12, centerX, M3);
            uo uoVar = this.w;
            uoVar.C = (int) (255.0f * e);
            uoVar.s(nm.M(f), nm.M(3.5f), yle.q1(e, -1442840576));
            uoVar.o(centerX - nm.M(100.0f), rectF.top - nm.M(48.0f), centerX + nm.M(100.0f), rectF.top - nm.M(24.0f));
            uoVar.draw(canvas);
            canvas.restore();
        }
        if (!this.r) {
            a();
        }
        invalidate();
    }

    public bf9 getReactionsLayoutInBubble() {
        hh0 hh0Var = this.b;
        if (hh0Var instanceof pd2) {
            return ((pd2) hh0Var).R;
        }
        if (hh0Var instanceof pm1) {
            return ((pm1) hh0Var).d0;
        }
        return null;
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        bf9 reactionsLayoutInBubble;
        if (this.b == null || this.M || (reactionsLayoutInBubble = getReactionsLayoutInBubble()) == null) {
            return false;
        }
        int action = motionEvent.getAction();
        o1b o1bVar = this.y;
        if (action == 0) {
            if (this.h.contains(motionEvent.getX(), motionEvent.getY())) {
                this.x = true;
                ye9 l = reactionsLayoutInBubble.l("stars");
                if (l != null) {
                    l.X.c(true);
                }
                nm.r(o1bVar);
                nm.i3(o1bVar, ViewConfiguration.getLongPressTimeout());
            }
        } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            ye9 l2 = reactionsLayoutInBubble.l("stars");
            if (motionEvent.getAction() == 1) {
                d(motionEvent.getX(), motionEvent.getY(), true);
            }
            if (l2 != null) {
                l2.X.c(false);
            }
            this.x = false;
            nm.r(o1bVar);
        }
        return this.x;
    }

    public void setMessageCell(hh0 hh0Var) {
        int j1;
        hh0 hh0Var2 = this.b;
        if (hh0Var2 == hh0Var) {
            return;
        }
        if (hh0Var2 instanceof pd2) {
            ((pd2) hh0Var2).setScrimReaction(null);
            ((pd2) this.b).setInvalidateListener(null);
            this.b.invalidate();
        } else if (hh0Var2 instanceof pm1) {
            ((pm1) hh0Var2).setScrimReaction(null);
            ((pm1) this.b).setInvalidateListener(null);
            this.b.invalidate();
        }
        this.b = hh0Var;
        if (getMessageObject() == null) {
            j1 = 0;
        } else {
            j1 = getMessageObject().j1();
        }
        this.c = j1;
        hh0 hh0Var3 = this.b;
        if (hh0Var3 instanceof pd2) {
            hh0Var3.invalidate();
            ((pd2) this.b).setInvalidateListener(new i5b(this, (byte) 1));
        } else if (hh0Var3 instanceof pm1) {
            hh0Var3.invalidate();
            ((pm1) this.b).setInvalidateListener(new i5b(this, (byte) 1));
        }
        invalidate();
    }
}

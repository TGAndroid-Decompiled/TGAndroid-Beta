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
public final class nya extends View {
    public float H;
    public ValueAnimator I;
    public long J;
    public float K;
    public final mya L;
    public boolean M;
    public final ArrayList N;
    public final int[] O;
    public final wu1 a;
    public bh0 b;
    public int c;
    public final int[] d;
    public final int[] e;
    public final RectF f;
    public final RectF h;
    public final Paint n;
    public boolean r;
    public final un s;
    public final wo w;
    public boolean x;
    public final jua y;

    public nya(wu1 wu1Var) {
        super(wu1Var.getParentActivity());
        this.d = new int[2];
        this.e = new int[2];
        this.f = new RectF();
        this.h = new RectF();
        this.n = new Paint();
        this.s = new un(this, 0L, 420L, t43.h);
        wo woVar = new wo(false, false, false);
        this.w = woVar;
        this.N = new ArrayList();
        this.O = new int[]{2131624231, 2131624232, 2131624233, 2131624234, 2131624235};
        this.a = wu1Var;
        woVar.setCallback(this);
        woVar.r(false, true);
        woVar.w(pm.M(40.0f));
        woVar.x(pm.r1("fonts/num.otf"));
        woVar.s(pm.M(12.0f), pm.M(3.5f), 0);
        woVar.N = pm.q.x;
        woVar.u(-1);
        woVar.b = 17;
        this.L = new mya(this, (byte) 0);
        this.y = new jua(this, wu1Var, (byte) 14);
    }

    private z77 getMessageObject() {
        bh0 bh0Var = this.b;
        if (bh0Var instanceof hc2) {
            return ((hc2) bh0Var).getPrimaryMessageObject();
        }
        if (bh0Var instanceof wl1) {
            return ((wl1) bh0Var).getMessageObject();
        }
        return null;
    }

    public final void a() {
        String str;
        if (getMessageObject() != null) {
            z77 messageObject = getMessageObject();
            wu1 wu1Var = this.a;
            l0b v = l0b.v(wu1Var.getCurrentAccount(), false);
            long B = v.B(messageObject);
            if (v.e && v.n(null, false, false).amount < B) {
                j0b j0bVar = l0b.v(wu1Var.getCurrentAccount(), false).B;
                if (j0bVar != null) {
                    j0bVar.a();
                }
                long a = wu1Var.a();
                if (a >= 0) {
                    str = iif.l(wu1Var.getMessagesController().b2(Long.valueOf(a)));
                } else {
                    iqb O0 = wu1Var.getMessagesController().O0(Long.valueOf(-a));
                    if (O0 == null) {
                        str = "";
                    } else {
                        str = O0.title;
                    }
                }
                new c2b(wu1Var.getParentActivity(), wu1Var.getResourceProvider(), B, 5, str, new a69(this, v, messageObject, B, (byte) 6), 0L).show();
            }
        }
    }

    public final void b(float f, mya myaVar) {
        ValueAnimator valueAnimator = this.I;
        if (valueAnimator != null) {
            this.I = null;
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.H, f);
        this.I = ofFloat;
        ofFloat.addUpdateListener(new f2a(this, (byte) 20));
        this.I.addListener(new um4(this, f, myaVar, (byte) 4));
        this.I.setInterpolator(t43.h);
        this.I.setDuration(320L);
        this.I.start();
    }

    public final void c() {
        this.M = true;
        pm.r(this.L);
        this.w.t("", true, true);
        this.r = false;
        invalidate();
        b(0.0f, new mya(this, (byte) 2));
    }

    public final void d(float f, float f2, boolean z) {
        ArrayList arrayList;
        if (this.b != null && !this.M) {
            z77 messageObject = getMessageObject();
            q99 reactionsLayoutInBubble = getReactionsLayoutInBubble();
            if (messageObject != null && reactionsLayoutInBubble != null) {
                wu1 wu1Var = this.a;
                l0b v = l0b.v(wu1Var.getCurrentAccount(), false);
                while (true) {
                    arrayList = this.N;
                    if (arrayList.size() <= 4) {
                        break;
                    }
                    ((a79) arrayList.remove(0)).y(true);
                }
                rcg rcgVar = Utilities.c;
                int[] iArr = this.O;
                a79 a79Var = new a79(iArr[rcgVar.nextInt(iArr.length)], pm.M(70.0f), pm.M(70.0f));
                a79Var.N(this);
                a79Var.F(true);
                a79Var.G(0);
                a79Var.start();
                arrayList.add(a79Var);
                invalidate();
                n99 l = reactionsLayoutInBubble.l("stars");
                if (l != null) {
                    l.q();
                }
                if (z) {
                    try {
                        performHapticFeedback(3, 1);
                    } catch (Exception unused) {
                    }
                    l0b.v(wu1Var.getCurrentAccount(), false).c0(messageObject, this.a, 1L, true, false, null);
                }
                wo woVar = this.w;
                woVar.a();
                woVar.t("+" + v.B(messageObject), true, true);
                this.r = true;
                mya myaVar = this.L;
                pm.r(myaVar);
                pm.i3(myaVar, 1500L);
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
                if (measuredWidth == 0 && wu1Var.getLayoutContainer() != null) {
                    wu1Var.getLayoutContainer().getLocationInWindow(iArr2);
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
        bh0 bh0Var = this.b;
        if (bh0Var instanceof hc2) {
            if (!((hc2) bh0Var).R0) {
                return;
            }
        } else if ((bh0Var instanceof wl1) && !((wl1) bh0Var).s0) {
            return;
        }
        z77 messageObject = getMessageObject();
        if (messageObject != null) {
            i = messageObject.j1();
        } else {
            i = 0;
        }
        if (i != this.c) {
            setMessageCell(null);
            return;
        }
        q99 reactionsLayoutInBubble = getReactionsLayoutInBubble();
        if (reactionsLayoutInBubble == null) {
            setMessageCell(null);
            return;
        }
        float V1 = pm.V1(1.0f, 1.8f, this.H);
        wu1 wu1Var = this.a;
        float y = wu1Var.E0.getY();
        if ((wu1Var.Ea == null || (wu1Var.Aa && !wu1Var.Ba)) && !wu1Var.yb) {
            M = (wu1Var.Y9 - wu1Var.aa) - pm.M(4.0f);
        } else {
            M = 0.0f;
        }
        float f6 = y + M;
        int bottom = wu1Var.fragmentView.getBottom() - wu1Var.E0.getBottom();
        if ((wu1Var.Ea == null || (wu1Var.Aa && !wu1Var.Ba)) && !wu1Var.yb) {
            i2 = wu1Var.kb;
        } else {
            i2 = 0;
        }
        canvas.save();
        canvas.clipRect(0.0f, (1.0f - this.H) * f6, getWidth(), dd8.u(1.0f, this.H, bottom + i2, getHeight()));
        int[] iArr = this.e;
        getLocationInWindow(iArr);
        bh0 bh0Var2 = this.b;
        int[] iArr2 = this.d;
        bh0Var2.getLocationInWindow(iArr2);
        iArr2[1] = iArr2[1] + ((int) wu1Var.ib);
        canvas.save();
        n99 l = reactionsLayoutInBubble.l("stars");
        RectF rectF = this.f;
        if (l != null) {
            int i4 = (iArr2[0] - iArr[0]) + reactionsLayoutInBubble.b + l.w;
            f = 12.0f;
            float f7 = i4;
            f2 = 2.0f;
            float f8 = (iArr2[1] - iArr[1]) + reactionsLayoutInBubble.c + l.x;
            r19 = 1;
            rectF.set(f7, f8, i4 + l.z, i3 + l.A);
            pm.j3(rectF, V1, (l.z * 0.1f) + f7, (l.A / 2.0f) + f8);
            Paint paint = this.n;
            paint.setColor(0);
            r20 = 0;
            paint.setShadowLayer(pm.M(12.0f), 0.0f, pm.M(3.0f), ave.q1(this.H, 1426063360));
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
        bh0 bh0Var3 = this.b;
        if (bh0Var3 instanceof hc2) {
            hc2 hc2Var = (hc2) bh0Var3;
            hc2Var.setScrimReaction(null);
            hc2Var.s1(canvas, 1.0f, num);
            hc2Var.t1(canvas);
            hc2Var.setScrimReaction(num);
        } else if (bh0Var3 instanceof wl1) {
            wl1 wl1Var = (wl1) bh0Var3;
            wl1Var.setScrimReaction(null);
            boolean z = r19;
            wl1Var.J(canvas, z, r20, num);
            wl1Var.J(canvas, z, z, null);
            wl1Var.setScrimReaction(num);
        }
        canvas.restore();
        canvas.restore();
        if (l != null) {
            RectF rectF2 = this.h;
            rectF2.set(rectF);
            rectF2.inset(-pm.M(42.0f), -pm.M(42.0f));
            int M2 = (int) (pm.M(90.0f) * V1);
            int i5 = 0;
            while (true) {
                ArrayList arrayList = this.N;
                if (i5 >= arrayList.size()) {
                    break;
                }
                a79 a79Var = (a79) arrayList.get(i5);
                if (a79Var.e0 >= a79Var.e[0]) {
                    arrayList.remove(i5);
                    i5--;
                } else {
                    float f9 = M2 / f2;
                    a79Var.setBounds((int) (((pm.M(15.0f) * V1) + rectF.left) - f9), (int) (rectF.centerY() - f9), (int) os2.i(pm.M(15.0f), V1, rectF.left, f9), (int) (rectF.centerY() + f9));
                    a79Var.setAlpha((int) (this.H * 255.0f));
                    a79Var.draw(canvas);
                }
                i5++;
            }
            float centerX = rectF.centerX();
            float M3 = rectF.top - pm.M(36.0f);
            canvas.save();
            float e = this.s.e(this.r);
            if (this.r) {
                f4 = pm.M(60.0f);
                f3 = 1.0f;
            } else {
                f3 = 1.0f;
                f4 = -pm.M(30.0f);
            }
            canvas.translate(0.0f, (f3 - e) * f4);
            if (this.r) {
                f5 = 1.8f;
            } else {
                f5 = 1.3f;
            }
            float V12 = pm.V1(f5, f3, e);
            canvas.scale(V12, V12, centerX, M3);
            wo woVar = this.w;
            woVar.C = (int) (255.0f * e);
            woVar.s(pm.M(f), pm.M(3.5f), ave.q1(e, -1442840576));
            woVar.o(centerX - pm.M(100.0f), rectF.top - pm.M(48.0f), centerX + pm.M(100.0f), rectF.top - pm.M(24.0f));
            woVar.draw(canvas);
            canvas.restore();
        }
        if (!this.r) {
            a();
        }
        invalidate();
    }

    public q99 getReactionsLayoutInBubble() {
        bh0 bh0Var = this.b;
        if (bh0Var instanceof hc2) {
            return ((hc2) bh0Var).R;
        }
        if (bh0Var instanceof wl1) {
            return ((wl1) bh0Var).d0;
        }
        return null;
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        q99 reactionsLayoutInBubble;
        if (this.b == null || this.M || (reactionsLayoutInBubble = getReactionsLayoutInBubble()) == null) {
            return false;
        }
        int action = motionEvent.getAction();
        jua juaVar = this.y;
        if (action == 0) {
            if (this.h.contains(motionEvent.getX(), motionEvent.getY())) {
                this.x = true;
                n99 l = reactionsLayoutInBubble.l("stars");
                if (l != null) {
                    l.X.c(true);
                }
                pm.r(juaVar);
                pm.i3(juaVar, ViewConfiguration.getLongPressTimeout());
            }
        } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            n99 l2 = reactionsLayoutInBubble.l("stars");
            if (motionEvent.getAction() == 1) {
                d(motionEvent.getX(), motionEvent.getY(), true);
            }
            if (l2 != null) {
                l2.X.c(false);
            }
            this.x = false;
            pm.r(juaVar);
        }
        return this.x;
    }

    public void setMessageCell(bh0 bh0Var) {
        int j1;
        bh0 bh0Var2 = this.b;
        if (bh0Var2 == bh0Var) {
            return;
        }
        if (bh0Var2 instanceof hc2) {
            ((hc2) bh0Var2).setScrimReaction(null);
            ((hc2) this.b).setInvalidateListener(null);
            this.b.invalidate();
        } else if (bh0Var2 instanceof wl1) {
            ((wl1) bh0Var2).setScrimReaction(null);
            ((wl1) this.b).setInvalidateListener(null);
            this.b.invalidate();
        }
        this.b = bh0Var;
        if (getMessageObject() == null) {
            j1 = 0;
        } else {
            j1 = getMessageObject().j1();
        }
        this.c = j1;
        bh0 bh0Var3 = this.b;
        if (bh0Var3 instanceof hc2) {
            bh0Var3.invalidate();
            ((hc2) this.b).setInvalidateListener(new mya(this, (byte) 1));
        } else if (bh0Var3 instanceof wl1) {
            bh0Var3.invalidate();
            ((wl1) this.b).setInvalidateListener(new mya(this, (byte) 1));
        }
        invalidate();
    }
}

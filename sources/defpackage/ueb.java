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
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
public final class ueb extends View {
    public float H;
    public ValueAnimator I;
    public long J;
    public float K;
    public final teb L;
    public boolean M;
    public final ArrayList N;
    public final int[] O;
    public final rx1 a;
    public ai0 b;
    public int c;
    public final int[] d;
    public final int[] e;
    public final RectF f;
    public final RectF h;
    public final Paint n;
    public boolean r;
    public final go s;
    public final hp w;
    public boolean x;
    public final jbb y;

    public ueb(rx1 rx1Var) {
        super(rx1Var.getParentActivity());
        this.d = new int[2];
        this.e = new int[2];
        this.f = new RectF();
        this.h = new RectF();
        this.n = new Paint();
        this.s = new go(this, 0L, 420L, d93.h);
        hp hpVar = new hp(false, false, false);
        this.w = hpVar;
        this.N = new ArrayList();
        this.O = new int[]{2131624231, 2131624232, 2131624233, 2131624234, 2131624235};
        this.a = rx1Var;
        hpVar.setCallback(this);
        hpVar.r(false, true);
        hpVar.w(an.M(40.0f));
        hpVar.x(an.r1("fonts/num.otf"));
        hpVar.s(an.M(12.0f), an.M(3.5f), 0);
        hpVar.N = an.q.x;
        hpVar.u(-1);
        hpVar.b = 17;
        this.L = new teb(this, (byte) 0);
        this.y = new jbb(this, rx1Var, (byte) 12);
    }

    private vh7 getMessageObject() {
        ai0 ai0Var = this.b;
        if (ai0Var instanceof wf2) {
            return ((wf2) ai0Var).getPrimaryMessageObject();
        }
        if (ai0Var instanceof zn1) {
            return ((zn1) ai0Var).getMessageObject();
        }
        return null;
    }

    public final void a() {
        String str;
        if (getMessageObject() != null) {
            vh7 messageObject = getMessageObject();
            rx1 rx1Var = this.a;
            sgb v = sgb.v(rx1Var.getCurrentAccount(), false);
            long B = v.B(messageObject);
            if (v.e && v.n(null, false, false).amount < B) {
                qgb qgbVar = sgb.v(rx1Var.getCurrentAccount(), false).B;
                if (qgbVar != null) {
                    qgbVar.a();
                }
                long a = rx1Var.a();
                if (a >= 0) {
                    str = zfe.l(rx1Var.getMessagesController().b2(Long.valueOf(a)));
                } else {
                    TLRPC.Chat O0 = rx1Var.getMessagesController().O0(Long.valueOf(-a));
                    if (O0 == null) {
                        str = "";
                    } else {
                        str = O0.title;
                    }
                }
                new lib(rx1Var.getParentActivity(), rx1Var.getResourceProvider(), B, 5, str, new ni9(this, v, messageObject, B, (byte) 6), 0L).show();
            }
        }
    }

    public final void b(float f, teb tebVar) {
        ValueAnimator valueAnimator = this.I;
        if (valueAnimator != null) {
            this.I = null;
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.H, f);
        this.I = ofFloat;
        ofFloat.addUpdateListener(new fga(this, (byte) 20));
        this.I.addListener(new dt4(this, f, tebVar, (byte) 4));
        this.I.setInterpolator(d93.h);
        this.I.setDuration(320L);
        this.I.start();
    }

    public final void c() {
        this.M = true;
        an.r(this.L);
        this.w.t("", true, true);
        this.r = false;
        invalidate();
        b(0.0f, new teb(this, (byte) 2));
    }

    public final void d(float f, float f2, boolean z) {
        ArrayList arrayList;
        if (this.b != null && !this.M) {
            vh7 messageObject = getMessageObject();
            km9 reactionsLayoutInBubble = getReactionsLayoutInBubble();
            if (messageObject != null && reactionsLayoutInBubble != null) {
                rx1 rx1Var = this.a;
                sgb v = sgb.v(rx1Var.getCurrentAccount(), false);
                while (true) {
                    arrayList = this.N;
                    if (arrayList.size() <= 4) {
                        break;
                    }
                    ((qj9) arrayList.remove(0)).y(true);
                }
                xaf xafVar = Utilities.c;
                int[] iArr = this.O;
                qj9 qj9Var = new qj9(iArr[xafVar.nextInt(iArr.length)], an.M(70.0f), an.M(70.0f));
                qj9Var.N(this);
                qj9Var.F(true);
                qj9Var.G(0);
                qj9Var.start();
                arrayList.add(qj9Var);
                invalidate();
                hm9 l = reactionsLayoutInBubble.l("stars");
                if (l != null) {
                    l.q();
                }
                if (z) {
                    try {
                        performHapticFeedback(3, 1);
                    } catch (Exception unused) {
                    }
                    sgb.v(rx1Var.getCurrentAccount(), false).c0(messageObject, this.a, 1L, true, false, null);
                }
                hp hpVar = this.w;
                hpVar.a();
                hpVar.t("+" + v.B(messageObject), true, true);
                this.r = true;
                teb tebVar = this.L;
                an.r(tebVar);
                an.i3(tebVar, 1500L);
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
                if (measuredWidth == 0 && rx1Var.getLayoutContainer() != null) {
                    rx1Var.getLayoutContainer().getLocationInWindow(iArr2);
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
        ai0 ai0Var = this.b;
        if (ai0Var instanceof wf2) {
            if (!((wf2) ai0Var).R0) {
                return;
            }
        } else if ((ai0Var instanceof zn1) && !((zn1) ai0Var).s0) {
            return;
        }
        vh7 messageObject = getMessageObject();
        if (messageObject != null) {
            i = messageObject.i1();
        } else {
            i = 0;
        }
        if (i != this.c) {
            setMessageCell(null);
            return;
        }
        km9 reactionsLayoutInBubble = getReactionsLayoutInBubble();
        if (reactionsLayoutInBubble == null) {
            setMessageCell(null);
            return;
        }
        float V1 = an.V1(1.0f, 1.8f, this.H);
        rx1 rx1Var = this.a;
        float y = rx1Var.E0.getY();
        if ((rx1Var.Ea == null || (rx1Var.Aa && !rx1Var.Ba)) && !rx1Var.yb) {
            M = (rx1Var.Y9 - rx1Var.aa) - an.M(4.0f);
        } else {
            M = 0.0f;
        }
        float f6 = y + M;
        int bottom = rx1Var.fragmentView.getBottom() - rx1Var.E0.getBottom();
        if ((rx1Var.Ea == null || (rx1Var.Aa && !rx1Var.Ba)) && !rx1Var.yb) {
            i2 = rx1Var.kb;
        } else {
            i2 = 0;
        }
        canvas.save();
        canvas.clipRect(0.0f, (1.0f - this.H) * f6, getWidth(), de9.d(1.0f, this.H, bottom + i2, getHeight()));
        int[] iArr = this.e;
        getLocationInWindow(iArr);
        ai0 ai0Var2 = this.b;
        int[] iArr2 = this.d;
        ai0Var2.getLocationInWindow(iArr2);
        iArr2[1] = iArr2[1] + ((int) rx1Var.ib);
        canvas.save();
        hm9 l = reactionsLayoutInBubble.l("stars");
        RectF rectF = this.f;
        if (l != null) {
            int i4 = (iArr2[0] - iArr[0]) + reactionsLayoutInBubble.b + l.w;
            f = 12.0f;
            float f7 = i4;
            f2 = 2.0f;
            float f8 = (iArr2[1] - iArr[1]) + reactionsLayoutInBubble.c + l.x;
            r19 = 1;
            rectF.set(f7, f8, i4 + l.z, i3 + l.A);
            an.j3(rectF, V1, (l.z * 0.1f) + f7, (l.A / 2.0f) + f8);
            Paint paint = this.n;
            paint.setColor(0);
            r20 = 0;
            paint.setShadowLayer(an.M(12.0f), 0.0f, an.M(3.0f), ord.q1(this.H, 1426063360));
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
        ai0 ai0Var3 = this.b;
        if (ai0Var3 instanceof wf2) {
            wf2 wf2Var = (wf2) ai0Var3;
            wf2Var.setScrimReaction(null);
            wf2Var.s1(canvas, 1.0f, num);
            wf2Var.t1(canvas);
            wf2Var.setScrimReaction(num);
        } else if (ai0Var3 instanceof zn1) {
            zn1 zn1Var = (zn1) ai0Var3;
            zn1Var.setScrimReaction(null);
            boolean z = r19;
            zn1Var.I(canvas, z, r20, num);
            zn1Var.I(canvas, z, z, null);
            zn1Var.setScrimReaction(num);
        }
        canvas.restore();
        canvas.restore();
        if (l != null) {
            RectF rectF2 = this.h;
            rectF2.set(rectF);
            rectF2.inset(-an.M(42.0f), -an.M(42.0f));
            int M2 = (int) (an.M(90.0f) * V1);
            int i5 = 0;
            while (true) {
                ArrayList arrayList = this.N;
                if (i5 >= arrayList.size()) {
                    break;
                }
                qj9 qj9Var = (qj9) arrayList.get(i5);
                if (qj9Var.e0 >= qj9Var.e[0]) {
                    arrayList.remove(i5);
                    i5--;
                } else {
                    float f9 = M2 / f2;
                    qj9Var.setBounds((int) (((an.M(15.0f) * V1) + rectF.left) - f9), (int) (rectF.centerY() - f9), (int) sw2.i(an.M(15.0f), V1, rectF.left, f9), (int) (rectF.centerY() + f9));
                    qj9Var.setAlpha((int) (this.H * 255.0f));
                    qj9Var.draw(canvas);
                }
                i5++;
            }
            float centerX = rectF.centerX();
            float M3 = rectF.top - an.M(36.0f);
            canvas.save();
            float e = this.s.e(this.r);
            if (this.r) {
                f4 = an.M(60.0f);
                f3 = 1.0f;
            } else {
                f3 = 1.0f;
                f4 = -an.M(30.0f);
            }
            canvas.translate(0.0f, (f3 - e) * f4);
            if (this.r) {
                f5 = 1.8f;
            } else {
                f5 = 1.3f;
            }
            float V12 = an.V1(f5, f3, e);
            canvas.scale(V12, V12, centerX, M3);
            hp hpVar = this.w;
            hpVar.C = (int) (255.0f * e);
            hpVar.s(an.M(f), an.M(3.5f), ord.q1(e, -1442840576));
            hpVar.o(centerX - an.M(100.0f), rectF.top - an.M(48.0f), centerX + an.M(100.0f), rectF.top - an.M(24.0f));
            hpVar.draw(canvas);
            canvas.restore();
        }
        if (!this.r) {
            a();
        }
        invalidate();
    }

    public km9 getReactionsLayoutInBubble() {
        ai0 ai0Var = this.b;
        if (ai0Var instanceof wf2) {
            return ((wf2) ai0Var).R;
        }
        if (ai0Var instanceof zn1) {
            return ((zn1) ai0Var).d0;
        }
        return null;
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        km9 reactionsLayoutInBubble;
        if (this.b == null || this.M || (reactionsLayoutInBubble = getReactionsLayoutInBubble()) == null) {
            return false;
        }
        int action = motionEvent.getAction();
        jbb jbbVar = this.y;
        if (action == 0) {
            if (this.h.contains(motionEvent.getX(), motionEvent.getY())) {
                this.x = true;
                hm9 l = reactionsLayoutInBubble.l("stars");
                if (l != null) {
                    l.X.c(true);
                }
                an.r(jbbVar);
                an.i3(jbbVar, ViewConfiguration.getLongPressTimeout());
            }
        } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            hm9 l2 = reactionsLayoutInBubble.l("stars");
            if (motionEvent.getAction() == 1) {
                d(motionEvent.getX(), motionEvent.getY(), true);
            }
            if (l2 != null) {
                l2.X.c(false);
            }
            this.x = false;
            an.r(jbbVar);
        }
        return this.x;
    }

    public void setMessageCell(ai0 ai0Var) {
        int i1;
        ai0 ai0Var2 = this.b;
        if (ai0Var2 == ai0Var) {
            return;
        }
        if (ai0Var2 instanceof wf2) {
            ((wf2) ai0Var2).setScrimReaction(null);
            ((wf2) this.b).setInvalidateListener(null);
            this.b.invalidate();
        } else if (ai0Var2 instanceof zn1) {
            ((zn1) ai0Var2).setScrimReaction(null);
            ((zn1) this.b).setInvalidateListener(null);
            this.b.invalidate();
        }
        this.b = ai0Var;
        if (getMessageObject() == null) {
            i1 = 0;
        } else {
            i1 = getMessageObject().i1();
        }
        this.c = i1;
        ai0 ai0Var3 = this.b;
        if (ai0Var3 instanceof wf2) {
            ai0Var3.invalidate();
            ((wf2) this.b).setInvalidateListener(new teb(this, (byte) 1));
        } else if (ai0Var3 instanceof zn1) {
            ai0Var3.invalidate();
            ((zn1) this.b).setInvalidateListener(new teb(this, (byte) 1));
        }
        invalidate();
    }
}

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
public final class afb extends View {
    public float H;
    public ValueAnimator I;
    public long J;
    public float K;
    public final zeb L;
    public boolean M;
    public final ArrayList N;
    public final int[] O;
    public final yx1 a;
    public di0 b;
    public int c;
    public final int[] d;
    public final int[] e;
    public final RectF f;
    public final RectF h;
    public final Paint n;
    public boolean r;
    public final io s;
    public final jp w;
    public boolean x;
    public final abb y;

    public afb(yx1 yx1Var) {
        super(yx1Var.getParentActivity());
        this.d = new int[2];
        this.e = new int[2];
        this.f = new RectF();
        this.h = new RectF();
        this.n = new Paint();
        this.s = new io(this, 0L, 420L, m93.h);
        jp jpVar = new jp(false, false, false);
        this.w = jpVar;
        this.N = new ArrayList();
        this.O = new int[]{2131624231, 2131624232, 2131624233, 2131624234, 2131624235};
        this.a = yx1Var;
        jpVar.setCallback(this);
        jpVar.r(false, true);
        jpVar.w(cn.M(40.0f));
        jpVar.x(cn.r1("fonts/num.otf"));
        jpVar.s(cn.M(12.0f), cn.M(3.5f), 0);
        jpVar.N = cn.q.x;
        jpVar.u(-1);
        jpVar.b = 17;
        this.L = new zeb(this, (byte) 0);
        this.y = new abb(this, yx1Var, (byte) 14);
    }

    private fi7 getMessageObject() {
        di0 di0Var = this.b;
        if (di0Var instanceof eg2) {
            return ((eg2) di0Var).getPrimaryMessageObject();
        }
        if (di0Var instanceof fo1) {
            return ((fo1) di0Var).getMessageObject();
        }
        return null;
    }

    public final void a() {
        String str;
        if (getMessageObject() != null) {
            fi7 messageObject = getMessageObject();
            yx1 yx1Var = this.a;
            ygb v = ygb.v(yx1Var.getCurrentAccount(), false);
            long B = v.B(messageObject);
            if (v.e && v.n(null, false, false).amount < B) {
                wgb wgbVar = ygb.v(yx1Var.getCurrentAccount(), false).B;
                if (wgbVar != null) {
                    wgbVar.a();
                }
                long a = yx1Var.a();
                if (a >= 0) {
                    str = uwc.l(yx1Var.getMessagesController().a2(Long.valueOf(a)));
                } else {
                    TLRPC.Chat N0 = yx1Var.getMessagesController().N0(Long.valueOf(-a));
                    if (N0 == null) {
                        str = "";
                    } else {
                        str = N0.title;
                    }
                }
                new sib(yx1Var.getParentActivity(), yx1Var.getResourceProvider(), B, 5, str, new ti9(this, v, messageObject, B, (byte) 6), 0L).show();
            }
        }
    }

    public final void b(float f, zeb zebVar) {
        ValueAnimator valueAnimator = this.I;
        if (valueAnimator != null) {
            this.I = null;
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.H, f);
        this.I = ofFloat;
        ofFloat.addUpdateListener(new mia(this, (byte) 19));
        this.I.addListener(new kt4(this, f, zebVar, (byte) 4));
        this.I.setInterpolator(m93.h);
        this.I.setDuration(320L);
        this.I.start();
    }

    public final void c() {
        this.M = true;
        cn.r(this.L);
        this.w.t("", true, true);
        this.r = false;
        invalidate();
        b(0.0f, new zeb(this, (byte) 2));
    }

    public final void d(float f, float f2, boolean z) {
        ArrayList arrayList;
        if (this.b != null && !this.M) {
            fi7 messageObject = getMessageObject();
            qm9 reactionsLayoutInBubble = getReactionsLayoutInBubble();
            if (messageObject != null && reactionsLayoutInBubble != null) {
                yx1 yx1Var = this.a;
                ygb v = ygb.v(yx1Var.getCurrentAccount(), false);
                while (true) {
                    arrayList = this.N;
                    if (arrayList.size() <= 4) {
                        break;
                    }
                    ((vj9) arrayList.remove(0)).y(true);
                }
                srd srdVar = Utilities.c;
                int[] iArr = this.O;
                vj9 vj9Var = new vj9(iArr[srdVar.nextInt(iArr.length)], cn.M(70.0f), cn.M(70.0f));
                vj9Var.N(this);
                vj9Var.F(true);
                vj9Var.G(0);
                vj9Var.start();
                arrayList.add(vj9Var);
                invalidate();
                nm9 l = reactionsLayoutInBubble.l("stars");
                if (l != null) {
                    l.q();
                }
                if (z) {
                    try {
                        performHapticFeedback(3, 1);
                    } catch (Exception unused) {
                    }
                    ygb.v(yx1Var.getCurrentAccount(), false).c0(messageObject, this.a, 1L, true, false, null);
                }
                jp jpVar = this.w;
                jpVar.a();
                jpVar.t("+" + v.B(messageObject), true, true);
                this.r = true;
                zeb zebVar = this.L;
                cn.r(zebVar);
                cn.h3(zebVar, 1500L);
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
                if (measuredWidth == 0 && yx1Var.getLayoutContainer() != null) {
                    yx1Var.getLayoutContainer().getLocationInWindow(iArr2);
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
        di0 di0Var = this.b;
        if (di0Var instanceof eg2) {
            if (!((eg2) di0Var).R0) {
                return;
            }
        } else if ((di0Var instanceof fo1) && !((fo1) di0Var).s0) {
            return;
        }
        fi7 messageObject = getMessageObject();
        if (messageObject != null) {
            i = messageObject.i1();
        } else {
            i = 0;
        }
        if (i != this.c) {
            setMessageCell(null);
            return;
        }
        qm9 reactionsLayoutInBubble = getReactionsLayoutInBubble();
        if (reactionsLayoutInBubble == null) {
            setMessageCell(null);
            return;
        }
        float V1 = cn.V1(1.0f, 1.8f, this.H);
        yx1 yx1Var = this.a;
        float y = yx1Var.E0.getY();
        if ((yx1Var.Da == null || (yx1Var.za && !yx1Var.Aa)) && !yx1Var.xb) {
            M = (yx1Var.X9 - yx1Var.Z9) - cn.M(4.0f);
        } else {
            M = 0.0f;
        }
        float f6 = y + M;
        int bottom = yx1Var.fragmentView.getBottom() - yx1Var.E0.getBottom();
        if ((yx1Var.Da == null || (yx1Var.za && !yx1Var.Aa)) && !yx1Var.xb) {
            i2 = yx1Var.jb;
        } else {
            i2 = 0;
        }
        canvas.save();
        canvas.clipRect(0.0f, (1.0f - this.H) * f6, getWidth(), dg9.d(1.0f, this.H, bottom + i2, getHeight()));
        int[] iArr = this.e;
        getLocationInWindow(iArr);
        di0 di0Var2 = this.b;
        int[] iArr2 = this.d;
        di0Var2.getLocationInWindow(iArr2);
        iArr2[1] = iArr2[1] + ((int) yx1Var.hb);
        canvas.save();
        nm9 l = reactionsLayoutInBubble.l("stars");
        RectF rectF = this.f;
        if (l != null) {
            int i4 = (iArr2[0] - iArr[0]) + reactionsLayoutInBubble.b + l.w;
            f = 12.0f;
            float f7 = i4;
            f2 = 2.0f;
            float f8 = (iArr2[1] - iArr[1]) + reactionsLayoutInBubble.c + l.x;
            r19 = 1;
            rectF.set(f7, f8, i4 + l.z, i3 + l.A);
            cn.i3(rectF, V1, (l.z * 0.1f) + f7, (l.A / 2.0f) + f8);
            Paint paint = this.n;
            paint.setColor(0);
            r20 = 0;
            paint.setShadowLayer(cn.M(12.0f), 0.0f, cn.M(3.0f), l8c.q1(this.H, 1426063360));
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
        di0 di0Var3 = this.b;
        if (di0Var3 instanceof eg2) {
            eg2 eg2Var = (eg2) di0Var3;
            eg2Var.setScrimReaction(null);
            eg2Var.r1(canvas, 1.0f, num);
            eg2Var.s1(canvas);
            eg2Var.setScrimReaction(num);
        } else if (di0Var3 instanceof fo1) {
            fo1 fo1Var = (fo1) di0Var3;
            fo1Var.setScrimReaction(null);
            boolean z = r19;
            fo1Var.K(canvas, z, r20, num);
            fo1Var.K(canvas, z, z, null);
            fo1Var.setScrimReaction(num);
        }
        canvas.restore();
        canvas.restore();
        if (l != null) {
            RectF rectF2 = this.h;
            rectF2.set(rectF);
            rectF2.inset(-cn.M(42.0f), -cn.M(42.0f));
            int M2 = (int) (cn.M(90.0f) * V1);
            int i5 = 0;
            while (true) {
                ArrayList arrayList = this.N;
                if (i5 >= arrayList.size()) {
                    break;
                }
                vj9 vj9Var = (vj9) arrayList.get(i5);
                if (vj9Var.e0 >= vj9Var.e[0]) {
                    arrayList.remove(i5);
                    i5--;
                } else {
                    float f9 = M2 / f2;
                    vj9Var.setBounds((int) (((cn.M(15.0f) * V1) + rectF.left) - f9), (int) (rectF.centerY() - f9), (int) ax2.i(cn.M(15.0f), V1, rectF.left, f9), (int) (rectF.centerY() + f9));
                    vj9Var.setAlpha((int) (this.H * 255.0f));
                    vj9Var.draw(canvas);
                }
                i5++;
            }
            float centerX = rectF.centerX();
            float M3 = rectF.top - cn.M(36.0f);
            canvas.save();
            float e = this.s.e(this.r);
            if (this.r) {
                f4 = cn.M(60.0f);
                f3 = 1.0f;
            } else {
                f3 = 1.0f;
                f4 = -cn.M(30.0f);
            }
            canvas.translate(0.0f, (f3 - e) * f4);
            if (this.r) {
                f5 = 1.8f;
            } else {
                f5 = 1.3f;
            }
            float V12 = cn.V1(f5, f3, e);
            canvas.scale(V12, V12, centerX, M3);
            jp jpVar = this.w;
            jpVar.C = (int) (255.0f * e);
            jpVar.s(cn.M(f), cn.M(3.5f), l8c.q1(e, -1442840576));
            jpVar.o(centerX - cn.M(100.0f), rectF.top - cn.M(48.0f), centerX + cn.M(100.0f), rectF.top - cn.M(24.0f));
            jpVar.draw(canvas);
            canvas.restore();
        }
        if (!this.r) {
            a();
        }
        invalidate();
    }

    public qm9 getReactionsLayoutInBubble() {
        di0 di0Var = this.b;
        if (di0Var instanceof eg2) {
            return ((eg2) di0Var).R;
        }
        if (di0Var instanceof fo1) {
            return ((fo1) di0Var).d0;
        }
        return null;
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        qm9 reactionsLayoutInBubble;
        if (this.b == null || this.M || (reactionsLayoutInBubble = getReactionsLayoutInBubble()) == null) {
            return false;
        }
        int action = motionEvent.getAction();
        abb abbVar = this.y;
        if (action == 0) {
            if (this.h.contains(motionEvent.getX(), motionEvent.getY())) {
                this.x = true;
                nm9 l = reactionsLayoutInBubble.l("stars");
                if (l != null) {
                    l.X.c(true);
                }
                cn.r(abbVar);
                cn.h3(abbVar, ViewConfiguration.getLongPressTimeout());
            }
        } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            nm9 l2 = reactionsLayoutInBubble.l("stars");
            if (motionEvent.getAction() == 1) {
                d(motionEvent.getX(), motionEvent.getY(), true);
            }
            if (l2 != null) {
                l2.X.c(false);
            }
            this.x = false;
            cn.r(abbVar);
        }
        return this.x;
    }

    public void setMessageCell(di0 di0Var) {
        int i1;
        di0 di0Var2 = this.b;
        if (di0Var2 == di0Var) {
            return;
        }
        if (di0Var2 instanceof eg2) {
            ((eg2) di0Var2).setScrimReaction(null);
            ((eg2) this.b).setInvalidateListener(null);
            this.b.invalidate();
        } else if (di0Var2 instanceof fo1) {
            ((fo1) di0Var2).setScrimReaction(null);
            ((fo1) this.b).setInvalidateListener(null);
            this.b.invalidate();
        }
        this.b = di0Var;
        if (getMessageObject() == null) {
            i1 = 0;
        } else {
            i1 = getMessageObject().i1();
        }
        this.c = i1;
        di0 di0Var3 = this.b;
        if (di0Var3 instanceof eg2) {
            di0Var3.invalidate();
            ((eg2) this.b).setInvalidateListener(new zeb(this, (byte) 1));
        } else if (di0Var3 instanceof fo1) {
            di0Var3.invalidate();
            ((fo1) this.b).setInvalidateListener(new zeb(this, (byte) 1));
        }
        invalidate();
    }
}

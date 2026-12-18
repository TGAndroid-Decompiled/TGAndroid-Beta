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
public final class ddb extends View {
    public float H;
    public ValueAnimator I;
    public long J;
    public float K;
    public final cdb L;
    public boolean M;
    public final ArrayList N;
    public final int[] O;
    public final zw1 a;
    public ch0 b;
    public int c;
    public final int[] d;
    public final int[] e;
    public final RectF f;
    public final RectF h;
    public final Paint n;
    public boolean r;
    public final hn s;
    public final jo w;
    public boolean x;
    public final gab y;

    public ddb(zw1 zw1Var) {
        super(zw1Var.getParentActivity());
        this.d = new int[2];
        this.e = new int[2];
        this.f = new RectF();
        this.h = new RectF();
        this.n = new Paint();
        this.s = new hn(this, 0L, 420L, i83.h);
        jo joVar = new jo(false, false, false);
        this.w = joVar;
        this.N = new ArrayList();
        this.O = new int[]{2131624230, 2131624231, 2131624232, 2131624233, 2131624234};
        this.a = zw1Var;
        joVar.setCallback(this);
        joVar.r(false, true);
        joVar.w(cm.M(40.0f));
        joVar.x(cm.q1("fonts/num.otf"));
        joVar.s(cm.M(12.0f), cm.M(3.5f), 0);
        joVar.N = cm.q.x;
        joVar.u(-1);
        joVar.b = 17;
        this.L = new cdb(this, (byte) 0);
        this.y = new gab(this, zw1Var, (byte) 5);
    }

    private ug7 getMessageObject() {
        ch0 ch0Var = this.b;
        if (ch0Var instanceof bf2) {
            return ((bf2) ch0Var).getPrimaryMessageObject();
        }
        if (ch0Var instanceof hn1) {
            return ((hn1) ch0Var).getMessageObject();
        }
        return null;
    }

    public final void a() {
        String str;
        if (getMessageObject() != null) {
            ug7 messageObject = getMessageObject();
            zw1 zw1Var = this.a;
            afb v = afb.v(zw1Var.getCurrentAccount(), false);
            long B = v.B(messageObject);
            if (v.e && v.n(null, false, false).amount < B) {
                yeb yebVar = afb.v(zw1Var.getCurrentAccount(), false).B;
                if (yebVar != null) {
                    yebVar.a();
                }
                long a = zw1Var.a();
                if (a >= 0) {
                    str = muc.l(zw1Var.getMessagesController().X1(Long.valueOf(a)));
                } else {
                    TLRPC.Chat M0 = zw1Var.getMessagesController().M0(Long.valueOf(-a));
                    if (M0 == null) {
                        str = "";
                    } else {
                        str = M0.title;
                    }
                }
                new ugb(zw1Var.getParentActivity(), zw1Var.getResourceProvider(), B, 5, str, new zg9(this, v, messageObject, B, (byte) 6), 0L).show();
            }
        }
    }

    public final void b(float f, cdb cdbVar) {
        ValueAnimator valueAnimator = this.I;
        if (valueAnimator != null) {
            this.I = null;
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.H, f);
        this.I = ofFloat;
        ofFloat.addUpdateListener(new vha(this, (byte) 18));
        this.I.addListener(new es4(this, f, cdbVar, (byte) 4));
        this.I.setInterpolator(i83.h);
        this.I.setDuration(320L);
        this.I.start();
    }

    public final void c() {
        this.M = true;
        cm.r(this.L);
        this.w.t("", true, true);
        this.r = false;
        invalidate();
        b(0.0f, new cdb(this, (byte) 2));
    }

    public final void d(float f, float f2, boolean z) {
        ArrayList arrayList;
        if (this.b != null && !this.M) {
            ug7 messageObject = getMessageObject();
            wk9 reactionsLayoutInBubble = getReactionsLayoutInBubble();
            if (messageObject != null && reactionsLayoutInBubble != null) {
                zw1 zw1Var = this.a;
                afb v = afb.v(zw1Var.getCurrentAccount(), false);
                while (true) {
                    arrayList = this.N;
                    if (arrayList.size() <= 4) {
                        break;
                    }
                    ((bi9) arrayList.remove(0)).y(true);
                }
                dpd dpdVar = Utilities.c;
                int[] iArr = this.O;
                bi9 bi9Var = new bi9(iArr[dpdVar.nextInt(iArr.length)], cm.M(70.0f), cm.M(70.0f));
                bi9Var.N(this);
                bi9Var.F(true);
                bi9Var.G(0);
                bi9Var.start();
                arrayList.add(bi9Var);
                invalidate();
                tk9 l = reactionsLayoutInBubble.l("stars");
                if (l != null) {
                    l.q();
                }
                if (z) {
                    try {
                        performHapticFeedback(3, 1);
                    } catch (Exception unused) {
                    }
                    afb.v(zw1Var.getCurrentAccount(), false).c0(messageObject, this.a, 1L, true, false, null);
                }
                jo joVar = this.w;
                joVar.a();
                joVar.t("+" + v.B(messageObject), true, true);
                this.r = true;
                cdb cdbVar = this.L;
                cm.r(cdbVar);
                cm.g3(cdbVar, 1500L);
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
                if (measuredWidth == 0 && zw1Var.getLayoutContainer() != null) {
                    zw1Var.getLayoutContainer().getLocationInWindow(iArr2);
                } else {
                    getLocationInWindow(iArr2);
                }
                LaunchActivity.a0(iArr2[0] + f, iArr2[1] + f2, Utilities.i(this.K, 0.9f, 0.3f));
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
        ch0 ch0Var = this.b;
        if (ch0Var instanceof bf2) {
            if (!((bf2) ch0Var).R0) {
                return;
            }
        } else if ((ch0Var instanceof hn1) && !((hn1) ch0Var).s0) {
            return;
        }
        ug7 messageObject = getMessageObject();
        if (messageObject != null) {
            i = messageObject.f1();
        } else {
            i = 0;
        }
        if (i != this.c) {
            setMessageCell(null);
            return;
        }
        wk9 reactionsLayoutInBubble = getReactionsLayoutInBubble();
        if (reactionsLayoutInBubble == null) {
            setMessageCell(null);
            return;
        }
        float U1 = cm.U1(1.0f, 1.8f, this.H);
        zw1 zw1Var = this.a;
        float y = zw1Var.D0.getY();
        if ((zw1Var.Ba == null || (zw1Var.xa && !zw1Var.ya)) && !zw1Var.vb) {
            M = (zw1Var.V9 - zw1Var.X9) - cm.M(4.0f);
        } else {
            M = 0.0f;
        }
        float f6 = y + M;
        int bottom = zw1Var.fragmentView.getBottom() - zw1Var.D0.getBottom();
        if ((zw1Var.Ba == null || (zw1Var.xa && !zw1Var.ya)) && !zw1Var.vb) {
            i2 = zw1Var.hb;
        } else {
            i2 = 0;
        }
        canvas.save();
        canvas.clipRect(0.0f, (1.0f - this.H) * f6, getWidth(), le9.e(1.0f, this.H, bottom + i2, getHeight()));
        int[] iArr = this.e;
        getLocationInWindow(iArr);
        ch0 ch0Var2 = this.b;
        int[] iArr2 = this.d;
        ch0Var2.getLocationInWindow(iArr2);
        iArr2[1] = iArr2[1] + ((int) zw1Var.fb);
        canvas.save();
        tk9 l = reactionsLayoutInBubble.l("stars");
        RectF rectF = this.f;
        if (l != null) {
            int i4 = (iArr2[0] - iArr[0]) + reactionsLayoutInBubble.b + l.w;
            f = 12.0f;
            float f7 = i4;
            f2 = 2.0f;
            float f8 = (iArr2[1] - iArr[1]) + reactionsLayoutInBubble.c + l.x;
            r19 = 1;
            rectF.set(f7, f8, i4 + l.z, i3 + l.A);
            cm.h3(rectF, U1, (l.z * 0.1f) + f7, (l.A / 2.0f) + f8);
            Paint paint = this.n;
            paint.setColor(0);
            r20 = 0;
            paint.setShadowLayer(cm.M(12.0f), 0.0f, cm.M(3.0f), j6c.p1(this.H, 1426063360));
            canvas.drawRoundRect(rectF, rectF.height() / 2.0f, rectF.height() / 2.0f, paint);
            canvas.scale(U1, U1, (l.z * 0.1f) + f7, (l.A / 2.0f) + f8);
            num = Integer.valueOf(l.q.hashCode());
        } else {
            r20 = 0;
            r19 = 1;
            f = 12.0f;
            f2 = 2.0f;
            num = null;
        }
        canvas.translate(iArr2[r20] - iArr[r20], this.b.getPaddingTop() + (iArr2[r19] - iArr[r19]));
        ch0 ch0Var3 = this.b;
        if (ch0Var3 instanceof bf2) {
            bf2 bf2Var = (bf2) ch0Var3;
            bf2Var.setScrimReaction(null);
            bf2Var.p1(canvas, 1.0f, num);
            bf2Var.q1(canvas);
            bf2Var.setScrimReaction(num);
        } else if (ch0Var3 instanceof hn1) {
            hn1 hn1Var = (hn1) ch0Var3;
            hn1Var.setScrimReaction(null);
            boolean z = r19;
            hn1Var.M(canvas, z, r20, num);
            hn1Var.M(canvas, z, z, null);
            hn1Var.setScrimReaction(num);
        }
        canvas.restore();
        canvas.restore();
        if (l != null) {
            RectF rectF2 = this.h;
            rectF2.set(rectF);
            rectF2.inset(-cm.M(42.0f), -cm.M(42.0f));
            int M2 = (int) (cm.M(90.0f) * U1);
            int i5 = 0;
            while (true) {
                ArrayList arrayList = this.N;
                if (i5 >= arrayList.size()) {
                    break;
                }
                bi9 bi9Var = (bi9) arrayList.get(i5);
                if (bi9Var.e0 >= bi9Var.e[0]) {
                    arrayList.remove(i5);
                    i5--;
                } else {
                    float f9 = M2 / f2;
                    bi9Var.setBounds((int) (((cm.M(15.0f) * U1) + rectF.left) - f9), (int) (rectF.centerY() - f9), (int) xv2.i(cm.M(15.0f), U1, rectF.left, f9), (int) (rectF.centerY() + f9));
                    bi9Var.setAlpha((int) (this.H * 255.0f));
                    bi9Var.draw(canvas);
                }
                i5++;
            }
            float centerX = rectF.centerX();
            float M3 = rectF.top - cm.M(36.0f);
            canvas.save();
            float d = this.s.d(this.r);
            if (this.r) {
                f4 = cm.M(60.0f);
                f3 = 1.0f;
            } else {
                f3 = 1.0f;
                f4 = -cm.M(30.0f);
            }
            canvas.translate(0.0f, (f3 - d) * f4);
            if (this.r) {
                f5 = 1.8f;
            } else {
                f5 = 1.3f;
            }
            float U12 = cm.U1(f5, f3, d);
            canvas.scale(U12, U12, centerX, M3);
            jo joVar = this.w;
            joVar.C = (int) (255.0f * d);
            joVar.s(cm.M(f), cm.M(3.5f), j6c.p1(d, -1442840576));
            joVar.o(centerX - cm.M(100.0f), rectF.top - cm.M(48.0f), centerX + cm.M(100.0f), rectF.top - cm.M(24.0f));
            joVar.draw(canvas);
            canvas.restore();
        }
        if (!this.r) {
            a();
        }
        invalidate();
    }

    public wk9 getReactionsLayoutInBubble() {
        ch0 ch0Var = this.b;
        if (ch0Var instanceof bf2) {
            return ((bf2) ch0Var).R;
        }
        if (ch0Var instanceof hn1) {
            return ((hn1) ch0Var).d0;
        }
        return null;
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        wk9 reactionsLayoutInBubble;
        if (this.b == null || this.M || (reactionsLayoutInBubble = getReactionsLayoutInBubble()) == null) {
            return false;
        }
        int action = motionEvent.getAction();
        gab gabVar = this.y;
        if (action == 0) {
            if (this.h.contains(motionEvent.getX(), motionEvent.getY())) {
                this.x = true;
                tk9 l = reactionsLayoutInBubble.l("stars");
                if (l != null) {
                    l.X.c(true);
                }
                cm.r(gabVar);
                cm.g3(gabVar, ViewConfiguration.getLongPressTimeout());
            }
        } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            tk9 l2 = reactionsLayoutInBubble.l("stars");
            if (motionEvent.getAction() == 1) {
                d(motionEvent.getX(), motionEvent.getY(), true);
            }
            if (l2 != null) {
                l2.X.c(false);
            }
            this.x = false;
            cm.r(gabVar);
        }
        return this.x;
    }

    public void setMessageCell(ch0 ch0Var) {
        int f1;
        ch0 ch0Var2 = this.b;
        if (ch0Var2 == ch0Var) {
            return;
        }
        if (ch0Var2 instanceof bf2) {
            ((bf2) ch0Var2).setScrimReaction(null);
            ((bf2) this.b).setInvalidateListener(null);
            this.b.invalidate();
        } else if (ch0Var2 instanceof hn1) {
            ((hn1) ch0Var2).setScrimReaction(null);
            ((hn1) this.b).setInvalidateListener(null);
            this.b.invalidate();
        }
        this.b = ch0Var;
        if (getMessageObject() == null) {
            f1 = 0;
        } else {
            f1 = getMessageObject().f1();
        }
        this.c = f1;
        ch0 ch0Var3 = this.b;
        if (ch0Var3 instanceof bf2) {
            ch0Var3.invalidate();
            ((bf2) this.b).setInvalidateListener(new cdb(this, (byte) 1));
        } else if (ch0Var3 instanceof hn1) {
            ch0Var3.invalidate();
            ((hn1) this.b).setInvalidateListener(new cdb(this, (byte) 1));
        }
        invalidate();
    }
}

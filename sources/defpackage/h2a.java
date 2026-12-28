package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.RenderNode;
import android.os.Build;
import android.text.SpannableStringBuilder;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
public final class h2a extends View {
    public boolean H;
    public g2a I;
    public ljb J;
    public Object K;
    public ame L;
    public String M;
    public final int[] N;
    public final int[] O;
    public boolean P;
    public final int a;
    public final gib b;
    public iib c;
    public final sn d;
    public final RectF e;
    public final RectF f;
    public final ImageReceiver h;
    public boolean n;
    public qfe r;
    public qfe s;
    private final Path w;
    public final Paint x;
    public final l61 y;

    public h2a(Activity activity, int i, gib gibVar) {
        super(activity);
        this.d = new sn(this, 0L, 320L, h63.h);
        this.e = new RectF();
        this.f = new RectF();
        this.h = new ImageReceiver(this);
        this.w = new Path();
        this.x = new Paint(1);
        this.y = new l61(this);
        this.N = new int[2];
        this.O = new int[2];
        this.a = i;
        this.b = gibVar;
    }

    public final void a() {
        String r;
        g2a g2aVar = this.I;
        if (g2aVar == null) {
            return;
        }
        switch (g2aVar.b) {
            case 0:
                r = n6f.r((qzc) g2aVar.c);
                break;
            default:
                r = ((tub) g2aVar.c).title;
                break;
        }
        this.r = new qfe(r, 16.0f, nm.o());
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.I.a());
        if (spannableStringBuilder.toString().contains(">")) {
            spannableStringBuilder.clear();
            spannableStringBuilder.append((CharSequence) nm.I2(this.I.a(), false));
        } else {
            spannableStringBuilder.append((CharSequence) " ");
            spannableStringBuilder.append((CharSequence) ">");
            so2 so2Var = new so2(2131232728, 0);
            so2Var.L = 1.25f;
            so2Var.M = 1.25f;
            spannableStringBuilder.setSpan(so2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        }
        this.s = new qfe(spannableStringBuilder, 14.0f, null);
        g2a g2aVar2 = this.I;
        byte b = g2aVar2.b;
        ImageReceiver imageReceiver = this.h;
        switch (b) {
            case 0:
                sd0 sd0Var = new sd0((wie) null);
                qzc qzcVar = (qzc) g2aVar2.c;
                sd0Var.p(qzcVar);
                imageReceiver.S(qzcVar, sd0Var, null);
                break;
            default:
                sd0 sd0Var2 = new sd0((wie) null);
                tub tubVar = (tub) g2aVar2.c;
                sd0Var2.o(tubVar);
                imageReceiver.S(tubVar, sd0Var2, null);
                break;
        }
        this.n = true;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        Object obj;
        int[] iArr;
        int[] iArr2;
        float e = this.d.e(this.H);
        qfe qfeVar = this.r;
        if (qfeVar != null && this.s != null && e > 0.0f) {
            qfeVar.p = getWidth() * 0.7f;
            this.s.p = getWidth() * 0.7f;
            float M = nm.M(5.0f);
            float M2 = nm.M(10.0f);
            float M3 = nm.M(32.0f);
            float M4 = nm.M(2.0f);
            float M5 = nm.M(11.0f);
            float min = Math.min(nm.M(200.0f), getWidth() * 0.8f);
            if (this.n) {
                f = M5 + M3 + M5;
            } else {
                f = 0.0f;
            }
            float max = Math.max(min, Math.max(this.r.c, this.s.c) + f + M + nm.M(15.0f) + M);
            if (this.n) {
                f2 = M3;
            } else {
                f2 = 0.0f;
            }
            float max2 = Math.max(f2, this.s.h() + this.r.h() + M4) + M2 + M2;
            float V1 = nm.V1(0.6f, 1.0f, e) * this.y.a(0.05f);
            float M6 = (1.0f - e) * nm.M(15.0f);
            RectF rectF = this.e;
            rectF.set((getWidth() - max) / 2.0f, (getHeight() - max2) / 2.0f, (getWidth() + max) / 2.0f, (getHeight() + max2) / 2.0f);
            RectF rectF2 = this.f;
            rectF2.set(rectF);
            nm.j3(rectF2, V1, rectF2.centerX(), rectF2.centerY());
            rectF2.offset(0.0f, M6);
            int i = Build.VERSION.SDK_INT;
            Paint paint = this.x;
            if (i >= 29 && (obj = this.K) != null && this.J != null) {
                RenderNode h = pn0.h(obj);
                this.w.rewind();
                f4 = 2.0f;
                f3 = M;
                this.w.addRoundRect(rectF2, nm.M(12.0f), nm.M(12.0f), Path.Direction.CW);
                getLocationOnScreen(this.N);
                this.J.getLocationOnScreen(this.O);
                canvas.saveLayerAlpha(rectF2, (int) (255.0f * e), 31);
                canvas.clipPath(this.w);
                canvas.translate(iArr2[0] - iArr[0], iArr2[1] - iArr[1]);
                float max3 = Math.max(this.J.getWidth() / h.getWidth(), this.J.getHeight() / h.getHeight());
                canvas.scale(max3, max3);
                canvas.drawRenderNode(h);
                canvas.restore();
                paint.setColor(aje.q1(e, 1879048192));
                canvas.drawRoundRect(rectF2, nm.M(12.0f), nm.M(12.0f), paint);
            } else {
                f3 = M;
                f4 = 2.0f;
                paint.setColor(aje.q1(e, -587202560));
                canvas.drawRoundRect(rectF2, nm.M(12.0f), nm.M(12.0f), paint);
            }
            canvas.save();
            float f6 = 0.0f;
            canvas.translate(0.0f, M6);
            canvas.scale(V1, V1, rectF.centerX(), rectF.centerY());
            if (this.n) {
                float f7 = M3 / f4;
                ImageReceiver imageReceiver = this.h;
                imageReceiver.o0((int) f7);
                imageReceiver.g0(rectF.left + f3 + M5, rectF.centerY() - f7, M3, M3);
                imageReceiver.setAlpha(e);
                imageReceiver.g(canvas);
            }
            float centerY = rectF.centerY() - ((this.s.h() + (this.r.h() + M4)) / f4);
            qfe qfeVar2 = this.r;
            float f8 = rectF.left;
            if (this.n) {
                f5 = M5 + M3 + M5;
            } else {
                f5 = 0.0f;
            }
            qfeVar2.c(f8 + f5 + f3, (qfeVar2.h() / f4) + centerY, e, -1, canvas);
            qfe qfeVar3 = this.s;
            float f9 = rectF.left;
            if (this.n) {
                f6 = M3 + M5 + M5;
            }
            qfeVar3.c(f9 + f6 + f3, (this.s.h() / f4) + this.r.h() + centerY + M4, e, aje.s(-16777216, -1610612737), canvas);
            canvas.restore();
        }
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        iib iibVar;
        boolean z = this.H;
        l61 l61Var = this.y;
        if (z && this.I != null) {
            int action = motionEvent.getAction();
            RectF rectF = this.e;
            if (action == 0) {
                if (rectF.contains(motionEvent.getX(), motionEvent.getY())) {
                    this.P = true;
                    l61Var.c(true);
                }
            } else if (motionEvent.getAction() == 2) {
                if (l61Var.i && !rectF.contains(motionEvent.getX(), motionEvent.getY())) {
                    l61Var.c(false);
                }
            } else if (motionEvent.getAction() == 1) {
                if (l61Var.i && (iibVar = this.c) != null && this.I != null) {
                    iibVar.a(new f2a(this, (byte) 1));
                }
                l61Var.c(false);
                this.P = false;
            } else if (motionEvent.getAction() == 3) {
                l61Var.c(false);
                this.P = false;
            }
            if (!this.P && !l61Var.i) {
                return false;
            }
            return true;
        }
        this.P = false;
        l61Var.c(false);
        return false;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.h.H();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.h.J();
    }

    public void setLink(java.lang.String r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h2a.setLink(java.lang.String):void");
    }
}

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
public final class hba extends View {
    public boolean H;
    public gba I;
    public iub J;
    public Object K;
    public vcc L;
    public String M;
    public final int[] N;
    public final int[] O;
    public boolean P;
    public final int a;
    public final dtb b;
    public ftb c;
    public final io d;
    public final RectF e;
    public final RectF f;
    public final ImageReceiver h;
    public boolean n;
    public t3c r;
    public t3c s;
    private final Path w;
    public final Paint x;
    public final t71 y;

    public hba(Activity activity, int i, dtb dtbVar) {
        super(activity);
        this.d = new io(this, 0L, 320L, k93.h);
        this.e = new RectF();
        this.f = new RectF();
        this.h = new ImageReceiver(this);
        this.w = new Path();
        this.x = new Paint(1);
        this.y = new t71(this);
        this.N = new int[2];
        this.O = new int[2];
        this.a = i;
        this.b = dtbVar;
    }

    public final void a() {
        gba gbaVar = this.I;
        if (gbaVar == null) {
            return;
        }
        this.r = new t3c(gbaVar.b(), 16.0f, cn.o());
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.I.a());
        if (spannableStringBuilder.toString().contains(">")) {
            spannableStringBuilder.clear();
            spannableStringBuilder.append((CharSequence) cn.H2(this.I.a(), false));
        } else {
            spannableStringBuilder.append((CharSequence) " ");
            spannableStringBuilder.append((CharSequence) ">");
            nr2 nr2Var = new nr2(2131232728, 0);
            nr2Var.L = 1.25f;
            nr2Var.M = 1.25f;
            spannableStringBuilder.setSpan(nr2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        }
        this.s = new t3c(spannableStringBuilder, 14.0f, null);
        this.I.d(this.h);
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
        t3c t3cVar = this.r;
        if (t3cVar != null && this.s != null && e > 0.0f) {
            t3cVar.p = getWidth() * 0.7f;
            this.s.p = getWidth() * 0.7f;
            float M = cn.M(5.0f);
            float M2 = cn.M(10.0f);
            float M3 = cn.M(32.0f);
            float M4 = cn.M(2.0f);
            float M5 = cn.M(11.0f);
            float min = Math.min(cn.M(200.0f), getWidth() * 0.8f);
            if (this.n) {
                f = M5 + M3 + M5;
            } else {
                f = 0.0f;
            }
            float max = Math.max(min, Math.max(this.r.c, this.s.c) + f + M + cn.M(15.0f) + M);
            if (this.n) {
                f2 = M3;
            } else {
                f2 = 0.0f;
            }
            float max2 = Math.max(f2, this.s.h() + this.r.h() + M4) + M2 + M2;
            float V1 = cn.V1(0.6f, 1.0f, e) * this.y.a(0.05f);
            float M6 = (1.0f - e) * cn.M(15.0f);
            RectF rectF = this.e;
            rectF.set((getWidth() - max) / 2.0f, (getHeight() - max2) / 2.0f, (getWidth() + max) / 2.0f, (getHeight() + max2) / 2.0f);
            RectF rectF2 = this.f;
            rectF2.set(rectF);
            cn.i3(rectF2, V1, rectF2.centerX(), rectF2.centerY());
            rectF2.offset(0.0f, M6);
            int i = Build.VERSION.SDK_INT;
            Paint paint = this.x;
            if (i >= 29 && (obj = this.K) != null && this.J != null) {
                RenderNode f6 = oo0.f(obj);
                this.w.rewind();
                f4 = 2.0f;
                f3 = M;
                this.w.addRoundRect(rectF2, cn.M(12.0f), cn.M(12.0f), Path.Direction.CW);
                getLocationOnScreen(this.N);
                this.J.getLocationOnScreen(this.O);
                canvas.saveLayerAlpha(rectF2, (int) (255.0f * e), 31);
                canvas.clipPath(this.w);
                canvas.translate(iArr2[0] - iArr[0], iArr2[1] - iArr[1]);
                float max3 = Math.max(this.J.getWidth() / f6.getWidth(), this.J.getHeight() / f6.getHeight());
                canvas.scale(max3, max3);
                canvas.drawRenderNode(f6);
                canvas.restore();
                paint.setColor(d7c.q1(e, 1879048192));
                canvas.drawRoundRect(rectF2, cn.M(12.0f), cn.M(12.0f), paint);
            } else {
                f3 = M;
                f4 = 2.0f;
                paint.setColor(d7c.q1(e, -587202560));
                canvas.drawRoundRect(rectF2, cn.M(12.0f), cn.M(12.0f), paint);
            }
            canvas.save();
            float f7 = 0.0f;
            canvas.translate(0.0f, M6);
            canvas.scale(V1, V1, rectF.centerX(), rectF.centerY());
            if (this.n) {
                float f8 = M3 / f4;
                ImageReceiver imageReceiver = this.h;
                imageReceiver.p0((int) f8);
                imageReceiver.h0(rectF.left + f3 + M5, rectF.centerY() - f8, M3, M3);
                imageReceiver.setAlpha(e);
                imageReceiver.g(canvas);
            }
            float centerY = rectF.centerY() - ((this.s.h() + (this.r.h() + M4)) / f4);
            t3c t3cVar2 = this.r;
            float f9 = rectF.left;
            if (this.n) {
                f5 = M5 + M3 + M5;
            } else {
                f5 = 0.0f;
            }
            t3cVar2.c(f9 + f5 + f3, (t3cVar2.h() / f4) + centerY, e, -1, canvas);
            t3c t3cVar3 = this.s;
            float f10 = rectF.left;
            if (this.n) {
                f7 = M3 + M5 + M5;
            }
            t3cVar3.c(f10 + f7 + f3, (this.s.h() / f4) + this.r.h() + centerY + M4, e, d7c.s(-16777216, -1610612737), canvas);
            canvas.restore();
        }
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        ftb ftbVar;
        boolean z = this.H;
        t71 t71Var = this.y;
        if (z && this.I != null) {
            int action = motionEvent.getAction();
            RectF rectF = this.e;
            if (action == 0) {
                if (rectF.contains(motionEvent.getX(), motionEvent.getY())) {
                    this.P = true;
                    t71Var.c(true);
                }
            } else if (motionEvent.getAction() == 2) {
                if (t71Var.i && !rectF.contains(motionEvent.getX(), motionEvent.getY())) {
                    t71Var.c(false);
                }
            } else if (motionEvent.getAction() == 1) {
                if (t71Var.i && (ftbVar = this.c) != null && this.I != null) {
                    ftbVar.a(new dba(this, (byte) 1));
                }
                t71Var.c(false);
                this.P = false;
            } else if (motionEvent.getAction() == 3) {
                t71Var.c(false);
                this.P = false;
            }
            if (!this.P && !t71Var.i) {
                return false;
            }
            return true;
        }
        this.P = false;
        t71Var.c(false);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hba.setLink(java.lang.String):void");
    }
}

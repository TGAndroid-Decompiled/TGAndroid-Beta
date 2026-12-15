package defpackage;

import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.view.animation.LinearInterpolator;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.RadialProgress2;
public final class pyc implements ea7 {
    public final yd2 a;
    public final gg9 b;
    public final float c;
    public float d;
    public final Paint e = new Paint(1);
    public final ValueAnimator f;
    public final ChatActivityEnterView.RecordCircle g;
    public final int h;
    public final fa7 i;
    public final cyb j;
    public float k;
    public float l;

    public pyc(yd2 yd2Var, ws1 ws1Var, gg9 gg9Var, fa7 fa7Var, cyb cybVar) {
        this.j = cybVar;
        this.a = yd2Var;
        this.i = fa7Var;
        this.b = gg9Var;
        yd2Var.setEnterTransitionInProgress(true);
        ChatActivityEnterView.RecordCircle recordCircle = ws1Var.getRecordCircle();
        this.g = recordCircle;
        if (recordCircle != null) {
            this.c = recordCircle.M;
            recordCircle.N = true;
            recordCircle.O = true;
        }
        Paint paint = new Paint(1);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
        paint.setShader(new LinearGradient(0.0f, bm.M(12.0f), 0.0f, 0.0f, 0, -16777216, Shader.TileMode.CLAMP));
        this.h = yd2Var.getMessageObject().m1;
        fa7Var.a.add(this);
        fa7Var.a();
        fa7Var.c.invalidate();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.f = ofFloat;
        ofFloat.addUpdateListener(new cfb(this, fa7Var, (byte) 5));
        ofFloat.setInterpolator(new LinearInterpolator());
        ofFloat.setDuration(220L);
        ofFloat.addListener(new oyc(this, yd2Var, fa7Var));
        if (yd2Var.getSeekBarWaveform() != null) {
            y7a seekBarWaveform = yd2Var.getSeekBarWaveform();
            seekBarWaveform.v.e(true, 0.0f);
            yd2 yd2Var2 = seekBarWaveform.n;
            if (yd2Var2 != null) {
                yd2Var2.invalidate();
            }
        }
    }

    @Override
    public final void a(final Canvas canvas) {
        float f;
        float x;
        final float y;
        float y2;
        float x2;
        float f2;
        float f3;
        final float f4 = this.d;
        if (f4 > 0.6f) {
            f = 1.0f;
        } else {
            f = f4 / 0.6f;
        }
        ChatActivityEnterView.RecordCircle recordCircle = this.g;
        fa7 fa7Var = this.i;
        if (recordCircle == null) {
            x = 0.0f;
            y = 0.0f;
        } else {
            x = (recordCircle.getX() + recordCircle.K) - fa7Var.getX();
            y = (recordCircle.getY() + recordCircle.L) - fa7Var.getY();
        }
        yd2 yd2Var = this.a;
        int i = yd2Var.getMessageObject().m1;
        int i2 = this.h;
        gg9 gg9Var = this.b;
        if (i != i2) {
            x2 = this.k;
            y2 = this.l;
        } else {
            y2 = (gg9Var.getY() + (yd2Var.getY() + yd2Var.getRadialProgress().a.centerY())) - fa7Var.getY();
            x2 = (gg9Var.getX() + (yd2Var.getX() + yd2Var.getRadialProgress().a.centerX())) - fa7Var.getX();
        }
        this.k = x2;
        this.l = y2;
        float interpolation = f73.f.getInterpolation(f4);
        float interpolation2 = f73.h.getInterpolation(f4);
        final float f5 = (x2 * interpolation2) + ((1.0f - interpolation2) * x);
        float f6 = 1.0f - interpolation;
        final float f7 = (y2 * interpolation) + (y * f6);
        float height = yd2Var.getRadialProgress().a.height() / 2.0f;
        float f8 = (height * interpolation) + (this.c * f6);
        gg9Var.getY();
        fa7Var.getY();
        gg9Var.getMeasuredHeight();
        if (fa7Var.getMeasuredHeight() > 0) {
            fa7Var.getMeasuredHeight();
        }
        int i3 = yd2Var.getRadialProgress().p;
        int i4 = gyb.Je;
        cyb cybVar = this.j;
        float f9 = f;
        int u0 = gyb.u0(i4, cybVar);
        if (i3 < 0) {
            i3 = i4;
        }
        int f10 = hp2.f(interpolation, u0, gyb.u0(i3, cybVar));
        Paint paint = this.e;
        paint.setColor(f10);
        if (recordCircle != null) {
            float f11 = 1.0f - f9;
            ql0 ql0Var = recordCircle.h;
            ql0 ql0Var2 = recordCircle.n;
            f2 = x;
            float interpolation3 = f73.g.getInterpolation(recordCircle.I);
            ChatActivityEnterView chatActivityEnterView = ChatActivityEnterView.this;
            float f12 = chatActivityEnterView.X4;
            if (f12 > 0.7f) {
                f3 = 1.0f;
            } else {
                f3 = f12 / 0.7f;
            }
            int save = canvas.save();
            float f13 = f3;
            float f14 = ((ql0Var2.t * 1.4f) + 0.878f) * chatActivityEnterView.V4 * f13 * interpolation3 * f11;
            canvas.scale(f14, f14, f5, f7);
            ql0Var2.a(f5, f7, canvas, ql0Var2.d);
            canvas.restoreToCount(save);
            float f15 = ((ql0Var.t * 1.4f) + 0.926f) * chatActivityEnterView.V4 * f13 * interpolation3 * f11;
            int save2 = canvas.save();
            canvas.scale(f15, f15, f5, f7);
            ql0Var.a(f5, f7, canvas, ql0Var.d);
            canvas.restoreToCount(save2);
        } else {
            f2 = x;
        }
        canvas.drawCircle(f5, f7, f8, paint);
        canvas.save();
        final float f16 = f8 / height;
        canvas.scale(f16, f16, f5, f7);
        final float centerX = f5 - yd2Var.getRadialProgress().a.centerX();
        final float centerY = f7 - yd2Var.getRadialProgress().a.centerY();
        canvas.translate(centerX, centerY);
        yd2Var.getRadialProgress().E = interpolation;
        yd2Var.getRadialProgress().B = false;
        final float f17 = f2;
        yd2Var.C1(canvas, interpolation, new Runnable() {
            @Override
            public final void run() {
                float f18;
                Canvas canvas2;
                Drawable drawable;
                Drawable drawable2;
                Drawable drawable3;
                pyc pycVar = pyc.this;
                RadialProgress2 radialProgress = pycVar.a.getRadialProgress();
                Canvas canvas3 = canvas;
                radialProgress.draw(canvas3);
                float f19 = centerX;
                float f20 = centerY;
                canvas3.translate(-f19, -f20);
                float f21 = f16;
                float f22 = 1.0f / f21;
                float f23 = f5;
                float f24 = f7;
                canvas3.scale(f22, f22, f23, f24);
                ChatActivityEnterView.RecordCircle recordCircle2 = pycVar.g;
                if (recordCircle2 != null) {
                    int i5 = (int) f17;
                    int i6 = (int) y;
                    float f25 = 1.0f - f4;
                    recordCircle2.b();
                    ChatActivityEnterView chatActivityEnterView2 = ChatActivityEnterView.this;
                    boolean z = chatActivityEnterView2.j5;
                    Rect rect = chatActivityEnterView2.H4;
                    Drawable drawable4 = null;
                    if (z) {
                        if (recordCircle2.f != 1.0f) {
                            if (chatActivityEnterView2.d1) {
                                drawable3 = chatActivityEnterView2.E4;
                            } else {
                                drawable3 = chatActivityEnterView2.D4;
                            }
                            drawable4 = drawable3;
                        }
                        drawable2 = chatActivityEnterView2.F4;
                        f18 = f25;
                        canvas2 = canvas3;
                        rect.set(ds1.A(2, i5, drawable2), ds1.z(2, i6, drawable2), ds1.x(2, i5, drawable2), ds1.m(2, i6, drawable2));
                        if (drawable4 != null) {
                            drawable4.setBounds(ds1.A(2, i5, drawable4), ds1.z(2, i6, drawable4), ds1.x(2, i5, drawable4), ds1.m(2, i6, drawable4));
                        }
                    } else {
                        f18 = f25;
                        canvas2 = canvas3;
                        if (chatActivityEnterView2.d1) {
                            drawable = chatActivityEnterView2.E4;
                        } else {
                            drawable = chatActivityEnterView2.D4;
                        }
                        drawable2 = drawable;
                        rect.set(i5 - bm.M(12.0f), i6 - bm.M(12.0f), bm.M(12.0f) + i5, bm.M(12.0f) + i6);
                    }
                    Drawable drawable5 = drawable2;
                    Drawable drawable6 = drawable4;
                    drawable5.setBounds(rect);
                    recordCircle2.d0 = ChatActivityEnterView.RecordCircle.c((recordCircle2.M - bm.M(19.0f)) / Math.max(1.0f, recordCircle2.r - bm.M(19.0f)));
                    canvas3 = canvas2;
                    recordCircle2.d(canvas3, drawable5, drawable6, recordCircle2.f, (int) (255.0f * f18));
                }
                canvas3.scale(f21, f21, f23, f24);
                canvas3.translate(f19, f20);
            }
        });
        yd2Var.getRadialProgress().B = true;
        yd2Var.getRadialProgress().E = 1.0f;
        canvas.restore();
    }
}

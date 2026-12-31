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
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import java.util.ArrayList;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.RadialProgress2;
public final class bxf implements d77 {
    public final hc2 a;
    public final rb9 b;
    public final float c;
    public float d;
    public final Paint e = new Paint(1);
    public final ValueAnimator f;
    public final ChatActivityEnterView.RecordCircle g;
    public final int h;
    public final e77 i;
    public final wue j;
    public float k;
    public float l;

    public bxf(hc2 hc2Var, xr1 xr1Var, rb9 rb9Var, e77 e77Var, wue wueVar) {
        this.j = wueVar;
        this.a = hc2Var;
        this.i = e77Var;
        this.b = rb9Var;
        hc2Var.setEnterTransitionInProgress(true);
        ChatActivityEnterView.RecordCircle recordCircle = xr1Var.getRecordCircle();
        this.g = recordCircle;
        if (recordCircle != null) {
            this.c = recordCircle.P;
            recordCircle.Q = true;
            recordCircle.R = true;
        }
        Paint paint = new Paint(1);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
        paint.setShader(new LinearGradient(0.0f, pm.M(12.0f), 0.0f, 0.0f, 0, -16777216, Shader.TileMode.CLAMP));
        this.h = hc2Var.getMessageObject().m1;
        ((ArrayList) e77Var.b).add(this);
        e77Var.a();
        ((ViewGroup) e77Var.d).invalidate();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.f = ofFloat;
        ofFloat.addUpdateListener(new r7b(this, e77Var, (byte) 5));
        ofFloat.setInterpolator(new LinearInterpolator());
        ofFloat.setDuration(220L);
        ofFloat.addListener(new axf(this, hc2Var, e77Var));
        if (hc2Var.getSeekBarWaveform() != null) {
            y2a seekBarWaveform = hc2Var.getSeekBarWaveform();
            seekBarWaveform.v.f(true, 0.0f);
            hc2 hc2Var2 = seekBarWaveform.n;
            if (hc2Var2 != null) {
                hc2Var2.invalidate();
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
        e77 e77Var = this.i;
        if (recordCircle == null) {
            x = 0.0f;
            y = 0.0f;
        } else {
            x = (recordCircle.getX() + recordCircle.N) - e77Var.getX();
            y = (recordCircle.getY() + recordCircle.O) - e77Var.getY();
        }
        hc2 hc2Var = this.a;
        int i = hc2Var.getMessageObject().m1;
        int i2 = this.h;
        rb9 rb9Var = this.b;
        if (i != i2) {
            x2 = this.k;
            y2 = this.l;
        } else {
            y2 = (rb9Var.getY() + (hc2Var.getY() + hc2Var.getRadialProgress().a.centerY())) - e77Var.getY();
            x2 = (rb9Var.getX() + (hc2Var.getX() + hc2Var.getRadialProgress().a.centerX())) - e77Var.getX();
        }
        this.k = x2;
        this.l = y2;
        float interpolation = t43.f.getInterpolation(f4);
        float interpolation2 = t43.h.getInterpolation(f4);
        final float f5 = (x2 * interpolation2) + ((1.0f - interpolation2) * x);
        float f6 = 1.0f - interpolation;
        final float f7 = (y2 * interpolation) + (y * f6);
        float height = hc2Var.getRadialProgress().a.height() / 2.0f;
        float f8 = (height * interpolation) + (this.c * f6);
        rb9Var.getY();
        e77Var.getY();
        rb9Var.getMeasuredHeight();
        if (e77Var.getMeasuredHeight() > 0) {
            e77Var.getMeasuredHeight();
        }
        int i3 = hc2Var.getRadialProgress().p;
        int i4 = ave.Je;
        wue wueVar = this.j;
        float f9 = f;
        int u0 = ave.u0(i4, wueVar);
        if (i3 < 0) {
            i3 = i4;
        }
        int f10 = en2.f(interpolation, u0, ave.u0(i3, wueVar));
        Paint paint = this.e;
        paint.setColor(f10);
        if (recordCircle != null) {
            float f11 = 1.0f - f9;
            bm0 bm0Var = recordCircle.h;
            bm0 bm0Var2 = recordCircle.n;
            f2 = x;
            float interpolation3 = t43.g.getInterpolation(recordCircle.L);
            ChatActivityEnterView chatActivityEnterView = ChatActivityEnterView.this;
            float f12 = chatActivityEnterView.a5;
            if (f12 > 0.7f) {
                f3 = 1.0f;
            } else {
                f3 = f12 / 0.7f;
            }
            int save = canvas.save();
            float f13 = f3;
            float f14 = ((bm0Var2.t * 1.4f) + 0.878f) * chatActivityEnterView.Y4 * f13 * interpolation3 * f11;
            canvas.scale(f14, f14, f5, f7);
            bm0Var2.a(f5, f7, canvas, bm0Var2.d);
            canvas.restoreToCount(save);
            float f15 = ((bm0Var.t * 1.4f) + 0.926f) * chatActivityEnterView.Y4 * f13 * interpolation3 * f11;
            int save2 = canvas.save();
            canvas.scale(f15, f15, f5, f7);
            bm0Var.a(f5, f7, canvas, bm0Var.d);
            canvas.restoreToCount(save2);
        } else {
            f2 = x;
        }
        canvas.drawCircle(f5, f7, f8, paint);
        canvas.save();
        final float f16 = f8 / height;
        canvas.scale(f16, f16, f5, f7);
        final float centerX = f5 - hc2Var.getRadialProgress().a.centerX();
        final float centerY = f7 - hc2Var.getRadialProgress().a.centerY();
        canvas.translate(centerX, centerY);
        hc2Var.getRadialProgress().E = interpolation;
        hc2Var.getRadialProgress().B = false;
        final float f17 = f2;
        hc2Var.I1(canvas, interpolation, new Runnable() {
            @Override
            public final void run() {
                float f18;
                Canvas canvas2;
                Drawable drawable;
                Drawable drawable2;
                Drawable drawable3;
                bxf bxfVar = bxf.this;
                RadialProgress2 radialProgress = bxfVar.a.getRadialProgress();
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
                ChatActivityEnterView.RecordCircle recordCircle2 = bxfVar.g;
                if (recordCircle2 != null) {
                    int i5 = (int) f17;
                    int i6 = (int) y;
                    float f25 = 1.0f - f4;
                    recordCircle2.b();
                    ChatActivityEnterView chatActivityEnterView2 = ChatActivityEnterView.this;
                    boolean z = chatActivityEnterView2.m5;
                    Rect rect = chatActivityEnterView2.K4;
                    Drawable drawable4 = null;
                    if (z) {
                        if (recordCircle2.f != 1.0f) {
                            if (chatActivityEnterView2.g1) {
                                drawable3 = chatActivityEnterView2.H4;
                            } else {
                                drawable3 = chatActivityEnterView2.G4;
                            }
                            drawable4 = drawable3;
                        }
                        drawable2 = chatActivityEnterView2.I4;
                        f18 = f25;
                        canvas2 = canvas3;
                        rect.set(vp1.z(2, i5, drawable2), vp1.y(2, i6, drawable2), vp1.w(2, i5, drawable2), vp1.j(2, i6, drawable2));
                        if (drawable4 != null) {
                            drawable4.setBounds(vp1.z(2, i5, drawable4), vp1.y(2, i6, drawable4), vp1.w(2, i5, drawable4), vp1.j(2, i6, drawable4));
                        }
                    } else {
                        f18 = f25;
                        canvas2 = canvas3;
                        if (chatActivityEnterView2.g1) {
                            drawable = chatActivityEnterView2.H4;
                        } else {
                            drawable = chatActivityEnterView2.G4;
                        }
                        drawable2 = drawable;
                        rect.set(i5 - pm.M(12.0f), i6 - pm.M(12.0f), pm.M(12.0f) + i5, pm.M(12.0f) + i6);
                    }
                    Drawable drawable5 = drawable2;
                    Drawable drawable6 = drawable4;
                    drawable5.setBounds(rect);
                    recordCircle2.k0 = ChatActivityEnterView.RecordCircle.c((recordCircle2.P - pm.M(19.0f)) / Math.max(1.0f, recordCircle2.r - pm.M(19.0f)));
                    canvas3 = canvas2;
                    recordCircle2.d(canvas3, drawable5, drawable6, recordCircle2.f, (int) (255.0f * f18));
                }
                canvas3.scale(f21, f21, f23, f24);
                canvas3.translate(f19, f20);
            }
        });
        hc2Var.getRadialProgress().B = true;
        hc2Var.getRadialProgress().E = 1.0f;
        canvas.restore();
    }
}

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
public final class csc implements b67 {
    public final fc2 a;
    public final ra9 b;
    public final float c;
    public float d;
    public final Paint e = new Paint(1);
    public final ValueAnimator f;
    public final ChatActivityEnterView.RecordCircle g;
    public final int h;
    public final r12 i;
    public final trb j;
    public float k;
    public float l;

    public csc(fc2 fc2Var, pr1 pr1Var, ra9 ra9Var, r12 r12Var, trb trbVar) {
        this.j = trbVar;
        this.a = fc2Var;
        this.i = r12Var;
        this.b = ra9Var;
        fc2Var.setEnterTransitionInProgress(true);
        ChatActivityEnterView.RecordCircle recordCircle = pr1Var.getRecordCircle();
        this.g = recordCircle;
        if (recordCircle != null) {
            this.c = recordCircle.M;
            recordCircle.N = true;
            recordCircle.O = true;
        }
        Paint paint = new Paint(1);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
        paint.setShader(new LinearGradient(0.0f, hl.M(12.0f), 0.0f, 0.0f, 0, -16777216, Shader.TileMode.CLAMP));
        this.h = fc2Var.getMessageObject().m1;
        ((ArrayList) r12Var.c).add(this);
        r12Var.a();
        ((ViewGroup) r12Var.d).invalidate();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.f = ofFloat;
        ofFloat.addUpdateListener(new fqc(this, r12Var, (byte) 2));
        ofFloat.setInterpolator(new LinearInterpolator());
        ofFloat.setDuration(220L);
        ofFloat.addListener(new bsc(this, fc2Var, r12Var));
        if (fc2Var.getSeekBarWaveform() != null) {
            p2a seekBarWaveform = fc2Var.getSeekBarWaveform();
            seekBarWaveform.v.e(true, 0.0f);
            fc2 fc2Var2 = seekBarWaveform.n;
            if (fc2Var2 != null) {
                fc2Var2.invalidate();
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
        r12 r12Var = this.i;
        if (recordCircle == null) {
            x = 0.0f;
            y = 0.0f;
        } else {
            x = (recordCircle.getX() + recordCircle.K) - r12Var.getX();
            y = (recordCircle.getY() + recordCircle.L) - r12Var.getY();
        }
        fc2 fc2Var = this.a;
        int i = fc2Var.getMessageObject().m1;
        int i2 = this.h;
        ra9 ra9Var = this.b;
        if (i != i2) {
            x2 = this.k;
            y2 = this.l;
        } else {
            y2 = (ra9Var.getY() + (fc2Var.getY() + fc2Var.getRadialProgress().a.centerY())) - r12Var.getY();
            x2 = (ra9Var.getX() + (fc2Var.getX() + fc2Var.getRadialProgress().a.centerX())) - r12Var.getX();
        }
        this.k = x2;
        this.l = y2;
        float interpolation = v43.f.getInterpolation(f4);
        float interpolation2 = v43.h.getInterpolation(f4);
        final float f5 = (x2 * interpolation2) + ((1.0f - interpolation2) * x);
        float f6 = 1.0f - interpolation;
        final float f7 = (y2 * interpolation) + (y * f6);
        float height = fc2Var.getRadialProgress().a.height() / 2.0f;
        float f8 = (height * interpolation) + (this.c * f6);
        ra9Var.getY();
        r12Var.getY();
        ra9Var.getMeasuredHeight();
        if (r12Var.getMeasuredHeight() > 0) {
            r12Var.getMeasuredHeight();
        }
        int i3 = fc2Var.getRadialProgress().p;
        int i4 = xrb.Pe;
        trb trbVar = this.j;
        float f9 = f;
        int v0 = xrb.v0(i4, trbVar);
        if (i3 < 0) {
            i3 = i4;
        }
        int f10 = fn2.f(interpolation, v0, xrb.v0(i3, trbVar));
        Paint paint = this.e;
        paint.setColor(f10);
        if (recordCircle != null) {
            float f11 = 1.0f - f9;
            gk0 gk0Var = recordCircle.h;
            gk0 gk0Var2 = recordCircle.n;
            f2 = x;
            float interpolation3 = v43.g.getInterpolation(recordCircle.I);
            ChatActivityEnterView chatActivityEnterView = ChatActivityEnterView.this;
            float f12 = chatActivityEnterView.X4;
            if (f12 > 0.7f) {
                f3 = 1.0f;
            } else {
                f3 = f12 / 0.7f;
            }
            canvas.save();
            float f13 = ((gk0Var2.t * 1.4f) + 0.878f) * chatActivityEnterView.V4 * f3 * interpolation3 * f11;
            canvas.scale(f13, f13, f5, f7);
            gk0Var2.a(f5, f7, canvas, gk0Var2.d);
            canvas.restore();
            float f14 = ((gk0Var.t * 1.4f) + 0.926f) * chatActivityEnterView.V4 * f3 * interpolation3 * f11;
            canvas.save();
            canvas.scale(f14, f14, f5, f7);
            gk0Var.a(f5, f7, canvas, gk0Var.d);
            canvas.restore();
        } else {
            f2 = x;
        }
        canvas.drawCircle(f5, f7, f8, paint);
        canvas.save();
        final float f15 = f8 / height;
        canvas.scale(f15, f15, f5, f7);
        final float centerX = f5 - fc2Var.getRadialProgress().a.centerX();
        final float centerY = f7 - fc2Var.getRadialProgress().a.centerY();
        canvas.translate(centerX, centerY);
        fc2Var.getRadialProgress().E = interpolation;
        fc2Var.getRadialProgress().B = false;
        final float f16 = f2;
        fc2Var.E1(canvas, interpolation, new Runnable() {
            @Override
            public final void run() {
                float f17;
                Canvas canvas2;
                Drawable drawable;
                Drawable drawable2;
                Drawable drawable3;
                csc cscVar = csc.this;
                RadialProgress2 radialProgress = cscVar.a.getRadialProgress();
                Canvas canvas3 = canvas;
                radialProgress.draw(canvas3);
                float f18 = centerX;
                float f19 = centerY;
                canvas3.translate(-f18, -f19);
                float f20 = f15;
                float f21 = 1.0f / f20;
                float f22 = f5;
                float f23 = f7;
                canvas3.scale(f21, f21, f22, f23);
                ChatActivityEnterView.RecordCircle recordCircle2 = cscVar.g;
                if (recordCircle2 != null) {
                    int i5 = (int) f16;
                    int i6 = (int) y;
                    float f24 = 1.0f - f4;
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
                        f17 = f24;
                        canvas2 = canvas3;
                        rect.set(dp1.A(2, i5, drawable2), dp1.y(2, i6, drawable2), dp1.w(2, i5, drawable2), dp1.i(2, i6, drawable2));
                        if (drawable4 != null) {
                            drawable4.setBounds(dp1.A(2, i5, drawable4), dp1.y(2, i6, drawable4), dp1.w(2, i5, drawable4), dp1.i(2, i6, drawable4));
                        }
                    } else {
                        f17 = f24;
                        canvas2 = canvas3;
                        if (chatActivityEnterView2.d1) {
                            drawable = chatActivityEnterView2.E4;
                        } else {
                            drawable = chatActivityEnterView2.D4;
                        }
                        drawable2 = drawable;
                        rect.set(i5 - hl.M(12.0f), i6 - hl.M(12.0f), hl.M(12.0f) + i5, hl.M(12.0f) + i6);
                    }
                    Drawable drawable5 = drawable2;
                    Drawable drawable6 = drawable4;
                    drawable5.setBounds(rect);
                    recordCircle2.d0 = ChatActivityEnterView.RecordCircle.c((recordCircle2.M - hl.M(19.0f)) / Math.max(1.0f, recordCircle2.r - hl.M(19.0f)));
                    canvas3 = canvas2;
                    recordCircle2.d(canvas3, drawable5, drawable6, recordCircle2.f, (int) (255.0f * f17));
                }
                canvas3.scale(f20, f20, f22, f23);
                canvas3.translate(f18, f19);
            }
        });
        fc2Var.getRadialProgress().B = true;
        fc2Var.getRadialProgress().E = 1.0f;
        canvas.restore();
    }
}

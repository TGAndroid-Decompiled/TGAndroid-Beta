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
public final class rue implements wg7 {
    public final wf2 a;
    public final oo9 b;
    public final float c;
    public float d;
    public final Paint e = new Paint(1);
    public final ValueAnimator f;
    public final ChatActivityEnterView.RecordCircle g;
    public final int h;
    public final xg7 i;
    public final krd j;
    public float k;
    public float l;

    public rue(wf2 wf2Var, eu1 eu1Var, oo9 oo9Var, xg7 xg7Var, krd krdVar) {
        this.j = krdVar;
        this.a = wf2Var;
        this.i = xg7Var;
        this.b = oo9Var;
        wf2Var.setEnterTransitionInProgress(true);
        ChatActivityEnterView.RecordCircle recordCircle = eu1Var.getRecordCircle();
        this.g = recordCircle;
        if (recordCircle != null) {
            this.c = recordCircle.P;
            recordCircle.Q = true;
            recordCircle.R = true;
        }
        Paint paint = new Paint(1);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
        paint.setShader(new LinearGradient(0.0f, an.M(12.0f), 0.0f, 0.0f, 0, -16777216, Shader.TileMode.CLAMP));
        this.h = wf2Var.getMessageObject().m1;
        xg7Var.a.add(this);
        xg7Var.a();
        xg7Var.c.invalidate();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.f = ofFloat;
        ofFloat.addUpdateListener(new kob(this, xg7Var, (byte) 5));
        ofFloat.setInterpolator(new LinearInterpolator());
        ofFloat.setDuration(220L);
        ofFloat.addListener(new que(this, wf2Var, xg7Var));
        if (wf2Var.getSeekBarWaveform() != null) {
            yga seekBarWaveform = wf2Var.getSeekBarWaveform();
            seekBarWaveform.v.f(true, 0.0f);
            wf2 wf2Var2 = seekBarWaveform.n;
            if (wf2Var2 != null) {
                wf2Var2.invalidate();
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
        xg7 xg7Var = this.i;
        if (recordCircle == null) {
            x = 0.0f;
            y = 0.0f;
        } else {
            x = (recordCircle.getX() + recordCircle.N) - xg7Var.getX();
            y = (recordCircle.getY() + recordCircle.O) - xg7Var.getY();
        }
        wf2 wf2Var = this.a;
        int i = wf2Var.getMessageObject().m1;
        int i2 = this.h;
        oo9 oo9Var = this.b;
        if (i != i2) {
            x2 = this.k;
            y2 = this.l;
        } else {
            y2 = (oo9Var.getY() + (wf2Var.getY() + wf2Var.getRadialProgress().a.centerY())) - xg7Var.getY();
            x2 = (oo9Var.getX() + (wf2Var.getX() + wf2Var.getRadialProgress().a.centerX())) - xg7Var.getX();
        }
        this.k = x2;
        this.l = y2;
        float interpolation = d93.f.getInterpolation(f4);
        float interpolation2 = d93.h.getInterpolation(f4);
        final float f5 = (x2 * interpolation2) + ((1.0f - interpolation2) * x);
        float f6 = 1.0f - interpolation;
        final float f7 = (y2 * interpolation) + (y * f6);
        float height = wf2Var.getRadialProgress().a.height() / 2.0f;
        float f8 = (height * interpolation) + (this.c * f6);
        oo9Var.getY();
        xg7Var.getY();
        oo9Var.getMeasuredHeight();
        if (xg7Var.getMeasuredHeight() > 0) {
            xg7Var.getMeasuredHeight();
        }
        int i3 = wf2Var.getRadialProgress().p;
        int i4 = ord.Je;
        krd krdVar = this.j;
        float f9 = f;
        int u0 = ord.u0(i4, krdVar);
        if (i3 < 0) {
            i3 = i4;
        }
        int f10 = gr2.f(interpolation, u0, ord.u0(i3, krdVar));
        Paint paint = this.e;
        paint.setColor(f10);
        if (recordCircle != null) {
            float f11 = 1.0f - f9;
            dn0 dn0Var = recordCircle.h;
            dn0 dn0Var2 = recordCircle.n;
            f2 = x;
            float interpolation3 = d93.g.getInterpolation(recordCircle.L);
            ChatActivityEnterView chatActivityEnterView = ChatActivityEnterView.this;
            float f12 = chatActivityEnterView.a5;
            if (f12 > 0.7f) {
                f3 = 1.0f;
            } else {
                f3 = f12 / 0.7f;
            }
            int save = canvas.save();
            float f13 = f3;
            float f14 = ((dn0Var2.t * 1.4f) + 0.878f) * chatActivityEnterView.Y4 * f13 * interpolation3 * f11;
            canvas.scale(f14, f14, f5, f7);
            dn0Var2.a(f5, f7, canvas, dn0Var2.d);
            canvas.restoreToCount(save);
            float f15 = ((dn0Var.t * 1.4f) + 0.926f) * chatActivityEnterView.Y4 * f13 * interpolation3 * f11;
            int save2 = canvas.save();
            canvas.scale(f15, f15, f5, f7);
            dn0Var.a(f5, f7, canvas, dn0Var.d);
            canvas.restoreToCount(save2);
        } else {
            f2 = x;
        }
        canvas.drawCircle(f5, f7, f8, paint);
        canvas.save();
        final float f16 = f8 / height;
        canvas.scale(f16, f16, f5, f7);
        final float centerX = f5 - wf2Var.getRadialProgress().a.centerX();
        final float centerY = f7 - wf2Var.getRadialProgress().a.centerY();
        canvas.translate(centerX, centerY);
        wf2Var.getRadialProgress().E = interpolation;
        wf2Var.getRadialProgress().B = false;
        final float f17 = f2;
        wf2Var.H1(canvas, interpolation, new Runnable() {
            @Override
            public final void run() {
                float f18;
                Canvas canvas2;
                Drawable drawable;
                Drawable drawable2;
                Drawable drawable3;
                rue rueVar = rue.this;
                RadialProgress2 radialProgress = rueVar.a.getRadialProgress();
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
                ChatActivityEnterView.RecordCircle recordCircle2 = rueVar.g;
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
                        rect.set(xr1.z(2, i5, drawable2), xr1.y(2, i6, drawable2), xr1.w(2, i5, drawable2), xr1.j(2, i6, drawable2));
                        if (drawable4 != null) {
                            drawable4.setBounds(xr1.z(2, i5, drawable4), xr1.y(2, i6, drawable4), xr1.w(2, i5, drawable4), xr1.j(2, i6, drawable4));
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
                        rect.set(i5 - an.M(12.0f), i6 - an.M(12.0f), an.M(12.0f) + i5, an.M(12.0f) + i6);
                    }
                    Drawable drawable5 = drawable2;
                    Drawable drawable6 = drawable4;
                    drawable5.setBounds(rect);
                    recordCircle2.k0 = ChatActivityEnterView.RecordCircle.c((recordCircle2.P - an.M(19.0f)) / Math.max(1.0f, recordCircle2.r - an.M(19.0f)));
                    canvas3 = canvas2;
                    recordCircle2.d(canvas3, drawable5, drawable6, recordCircle2.f, (int) (255.0f * f18));
                }
                canvas3.scale(f21, f21, f23, f24);
                canvas3.translate(f19, f20);
            }
        });
        wf2Var.getRadialProgress().B = true;
        wf2Var.getRadialProgress().E = 1.0f;
        canvas.restore();
    }
}

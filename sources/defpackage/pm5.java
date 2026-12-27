package defpackage;

import android.animation.ValueAnimator;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.view.TextureView;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.voip.VideoCapturerDevice;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.TLRPC;
import org.webrtc.RendererCommon;
public final class pm5 extends FrameLayout implements un5 {
    public ImageView A0;
    public boolean B0;
    public final Rect C0;
    public pn7 D0;
    public int E0;
    public int F0;
    public int G0;
    public final Paint H;
    public ValueAnimator H0;
    public boolean I;
    public int I0;
    public final wg2 J;
    public int J0;
    public final pl5 K;
    public ValueAnimator K0;
    public boolean L;
    public boolean L0;
    public float M;
    public final FrameLayout N;
    public final int O;
    public final i5b P;
    public int Q;
    public final vz0 R;
    public boolean S;
    public boolean T;
    public boolean U;
    public float V;
    public final Paint W;
    public final lm5 a;
    public final tj9 a0;
    public boolean b;
    public final ImageView b0;
    public wl5 c;
    public boolean c0;
    public ul5 d;
    public float d0;
    public wl5 e;
    public final om5 e0;
    public boolean f;
    public ValueAnimator f0;
    public boolean g0;
    public boolean h;
    public float h0;
    public float i0;
    public float j0;
    public float k0;
    public float l0;
    public boolean m0;
    public boolean n;
    public float n0;
    public final ImageReceiver o0;
    public final ArrayList p0;
    public vn5 q0;
    public boolean r;
    public boolean r0;
    public boolean s;
    public float s0;
    public Bitmap t0;
    public Paint u0;
    public boolean v0;
    public boolean w;
    public float w0;
    public xg2 x;
    public final v83 x0;
    public final qn5 y;
    public final Drawable y0;
    public float z0;

    public pm5(qn5 qn5Var, wg2 wg2Var, pl5 pl5Var) {
        super(qn5Var.getContext());
        this.H = new Paint(1);
        Paint paint = new Paint(1);
        this.W = paint;
        this.d0 = 1.0f;
        this.o0 = new ImageReceiver(null);
        this.p0 = new ArrayList();
        this.C0 = new Rect();
        this.J = wg2Var;
        int i = pl5Var.a;
        this.O = i;
        v83 v83Var = new v83(qn5Var.getContext(), 2131230930);
        this.x0 = v83Var;
        v83Var.a(true, false);
        v83Var.i = -an.M(4.0f);
        v83Var.j = an.M(6.0f);
        v83Var.k = an.M(6.0f);
        v83Var.invalidateSelf();
        float O = an.O(3.4f);
        v83Var.c.setStrokeWidth(O);
        v83Var.d.setStrokeWidth(O * 1.47f);
        this.y0 = qn5Var.getContext().getResources().getDrawable(2131232710).mutate();
        TextPaint textPaint = new TextPaint(1);
        textPaint.setTypeface(an.o());
        textPaint.setTextSize(an.M(13.0f));
        textPaint.setColor(-1);
        TextPaint textPaint2 = new TextPaint(1);
        textPaint2.setTypeface(an.o());
        textPaint2.setTextSize(an.M(15.0f));
        textPaint2.setColor(-1);
        String M0 = qo6.M0(2131742669, null);
        String M02 = qo6.M0(2131742666, null);
        int M = an.M(400.0f);
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        StaticLayout staticLayout = new StaticLayout(M02, textPaint, M, alignment, 1.0f, 0.0f, false);
        StaticLayout staticLayout2 = new StaticLayout(qo6.a0("VoipVideoNotAvailable", null, 2131742671, qo6.G(kq7.w1(i).r4.d1.f(), "Participants", new Object[0])), textPaint, an.M(400.0f), alignment, 1.0f, 0.0f, false);
        String M03 = qo6.M0(2131742667, null);
        lm5 lm5Var = new lm5(this, qn5Var.getContext(), wg2Var, qn5Var, textPaint, staticLayout2, textPaint2, M03, textPaint2.measureText(M03), staticLayout, pl5Var, M0, textPaint.measureText(M0));
        this.a = lm5Var;
        RendererCommon.ScalingType scalingType = RendererCommon.ScalingType.SCALE_ASPECT_FIT;
        wse wseVar = lm5Var.d;
        wseVar.setScalingType(scalingType);
        this.y = qn5Var;
        this.K = pl5Var;
        wseVar.b(VideoCapturerDevice.getEglBase().getEglBaseContext(), new mm5(this));
        TextureView textureView = lm5Var.e;
        if (textureView != null) {
            wseVar.setBackgroundRenderer(textureView);
            if (!wseVar.c.S) {
                textureView.setAlpha(0.0f);
            }
        }
        setClipChildren(false);
        wseVar.setAlpha(0.0f);
        addView(lm5Var);
        om5 om5Var = new om5(this, getContext());
        this.e0 = om5Var;
        addView(om5Var);
        i5b i5bVar = new i5b(qn5Var.getContext());
        this.P = i5bVar;
        i5bVar.setTextSize(13);
        i5bVar.setTextColor(gr2.p(-1, 229));
        i5bVar.setTypeface(an.o());
        i5bVar.setFullTextMaxLines(1);
        i5bVar.setBuildFullLayout(true);
        FrameLayout frameLayout = new FrameLayout(qn5Var.getContext());
        this.N = frameLayout;
        frameLayout.addView(i5bVar, tzg.d(-1, -2.0f, 19, 32.0f, 0.0f, 8.0f, 0.0f));
        addView(frameLayout, tzg.c(32.0f, -1));
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(an.M(2.0f));
        paint.setColor(ord.v0(null, ord.Zg, false));
        frameLayout.setClipChildren(false);
        ?? imageView = new ImageView(qn5Var.getContext());
        this.a0 = imageView;
        addView((View) imageView, tzg.d(24, 24.0f, 0, 4.0f, 6.0f, 4.0f, 0.0f));
        ImageView imageView2 = new ImageView(qn5Var.getContext());
        this.b0 = imageView2;
        addView(imageView2, tzg.d(24, 24.0f, 0, 4.0f, 6.0f, 4.0f, 0.0f));
        imageView2.setPadding(an.M(4.0f), an.M(4.0f), an.M(4.0f), an.M(4.0f));
        imageView2.setImageDrawable(qn5Var.getContext().getDrawable(2131232845));
        imageView2.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.MULTIPLY));
        int M2 = an.M(19.0f);
        int p = gr2.p(-1, 100);
        e4a h0 = ord.h0(M2, M2, M2, M2, 0, p, p);
        vz0 vz0Var = new vz0((byte) 4, qn5Var.getContext(), this);
        this.R = vz0Var;
        vz0Var.setText(qo6.M0(2131742665, null));
        vz0Var.setTextSize(1, 15.0f);
        vz0Var.setTypeface(an.o());
        vz0Var.setPadding(an.M(21.0f), 0, an.M(21.0f), 0);
        vz0Var.setTextColor(-1);
        vz0Var.setBackground(h0);
        vz0Var.setGravity(17);
        vz0Var.setOnClickListener(new t75(this, (byte) 3));
        addView(vz0Var, tzg.e(-2, 38, 51));
    }

    public static pm5 c(ArrayList arrayList, kj5 kj5Var, wl5 wl5Var, ul5 ul5Var, wl5 wl5Var2, xg2 xg2Var, wg2 wg2Var, pl5 pl5Var) {
        pm5 pm5Var;
        int i = 0;
        while (true) {
            if (i < arrayList.size()) {
                if (xg2Var.equals(((pm5) arrayList.get(i)).x)) {
                    pm5Var = (pm5) arrayList.get(i);
                    break;
                }
                i++;
            } else {
                pm5Var = null;
                break;
            }
        }
        if (pm5Var == null) {
            pm5Var = new pm5(kj5Var, wg2Var, pl5Var);
        }
        if (wl5Var != null) {
            pm5Var.setPrimaryView(wl5Var);
        }
        if (ul5Var != null) {
            pm5Var.setSecondaryView(ul5Var);
        }
        if (wl5Var2 != null) {
            pm5Var.setTabletGridView(wl5Var2);
        }
        return pm5Var;
    }

    @Override
    public final void a() {
        invalidate();
        k(true);
        om5 om5Var = this.e0;
        if (om5Var.getVisibility() == 0) {
            om5Var.a(true);
        }
    }

    public final void b(boolean z) {
        this.S = true;
        this.w = false;
        this.y.e(this);
        if (z) {
            if (this.x.a.self) {
                if (VoIPService.getSharedInstance() != null) {
                    VoIPService.getSharedInstance().setLocalSink(null, this.x.b);
                }
            } else if (VoIPService.getSharedInstance() != null) {
                VoIPService sharedInstance = VoIPService.getSharedInstance();
                xg2 xg2Var = this.x;
                sharedInstance.removeRemoteSink(xg2Var.a, xg2Var.b);
            }
        }
        f();
        ValueAnimator valueAnimator = this.f0;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.f0.cancel();
        }
        this.a.d.e();
    }

    public final void d() {
        String str;
        int f;
        int f2;
        if (this.t0 == null) {
            HashMap hashMap = this.J.h;
            xg2 xg2Var = this.x;
            boolean z = xg2Var.b;
            TLRPC.GroupCallParticipant groupCallParticipant = xg2Var.a;
            if (z) {
                str = groupCallParticipant.presentationEndpoint;
            } else {
                str = groupCallParticipant.videoEndpoint;
            }
            Bitmap bitmap = (Bitmap) hashMap.get(str);
            this.t0 = bitmap;
            this.a.setThumb(bitmap);
            if (this.t0 == null) {
                long F1 = vh7.F1(this.x.a.peer);
                xg2 xg2Var2 = this.x;
                boolean z2 = xg2Var2.a.self;
                ImageReceiver imageReceiver = this.o0;
                if (z2 && xg2Var2.b) {
                    imageReceiver.f0(new zu7(false, -14602694, -13935795, -14395293, -14203560));
                    return;
                }
                int i = (F1 > 0L ? 1 : (F1 == 0L ? 0 : -1));
                int i2 = this.O;
                if (i > 0) {
                    TLRPC.User b2 = kq7.w1(i2).b2(Long.valueOf(F1));
                    oz5 l = oz5.l(i2, 1, b2);
                    if (b2 != null) {
                        f2 = je0.c(b2.id);
                    } else {
                        f2 = gr2.f(0.2f, -16777216, -1);
                    }
                    imageReceiver.c0(l, "50_50_b", new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{gr2.f(0.2f, f2, -16777216), gr2.f(0.4f, f2, -16777216)}), null, b2, 0);
                    return;
                }
                TLRPC.Chat O0 = kq7.w1(i2).O0(Long.valueOf(-F1));
                oz5 a = oz5.a(1, O0);
                if (O0 != null) {
                    f = je0.c(O0.id);
                } else {
                    f = gr2.f(0.2f, -16777216, -1);
                }
                imageReceiver.c0(a, "50_50_b", new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{gr2.f(0.2f, f, -16777216), gr2.f(0.4f, f, -16777216)}), null, O0, 0);
            }
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float M;
        boolean z = this.w;
        qn5 qn5Var = this.y;
        lm5 lm5Var = this.a;
        if (z) {
            float y = (lm5Var.getY() + lm5Var.getMeasuredHeight()) - lm5Var.R;
            FrameLayout frameLayout = this.N;
            float measuredHeight = (y - frameLayout.getMeasuredHeight()) + this.s0;
            boolean z2 = this.h;
            tj9 tj9Var = this.a0;
            if (!z2 && !this.f) {
                if (!this.b && !this.r) {
                    if (this.d != null) {
                        frameLayout.setAlpha(1.0f - qn5Var.c);
                        tj9Var.setAlpha(1.0f - qn5Var.c);
                    } else {
                        frameLayout.setAlpha(1.0f);
                        tj9Var.setAlpha(1.0f);
                    }
                } else {
                    if (!pl5.t5 && !pl5.u5) {
                        measuredHeight = de9.d(1.0f, qn5Var.d0, an.M(90.0f) * qn5Var.c, measuredHeight);
                    }
                    frameLayout.setAlpha(1.0f);
                    tj9Var.setAlpha(1.0f);
                }
            } else {
                frameLayout.setAlpha(1.0f - qn5Var.n);
                tj9Var.setAlpha(1.0f - qn5Var.n);
            }
            boolean z3 = this.b;
            i5b i5bVar = this.P;
            if (!z3 && !this.r) {
                i5bVar.setFullAlpha(0.0f);
            } else {
                i5bVar.setFullAlpha(qn5Var.c);
            }
            tj9Var.setTranslationX(frameLayout.getX());
            tj9Var.setTranslationY(measuredHeight - an.M(2.0f));
            ImageView imageView = this.b0;
            if (imageView.getVisibility() == 0) {
                imageView.setTranslationX((lm5Var.getMeasuredWidth() - (lm5Var.S * 2.0f)) - an.M(32.0f));
                imageView.setTranslationY(measuredHeight - an.M(2.0f));
                imageView.setAlpha(Math.min(1.0f - qn5Var.c, 1.0f - qn5Var.n));
            }
            frameLayout.setTranslationY(measuredHeight);
            if (this.B0) {
                M = 0.0f;
            } else {
                M = an.M(6.0f) * qn5Var.c;
            }
            frameLayout.setTranslationX(M);
        }
        super.dispatchDraw(canvas);
        if (this.w) {
            vn5 vn5Var = this.q0;
            if (vn5Var != null) {
                boolean z4 = vn5Var.e;
                float f = this.V;
                if (z4) {
                    if (f != 1.0f) {
                        float f2 = f + 0.053333335f;
                        this.V = f2;
                        if (f2 > 1.0f) {
                            this.V = 1.0f;
                        } else {
                            invalidate();
                        }
                    }
                } else if (f != 0.0f) {
                    float f3 = f - 0.053333335f;
                    this.V = f3;
                    if (f3 < 0.0f) {
                        this.V = 0.0f;
                    } else {
                        invalidate();
                    }
                }
            }
            float f4 = this.V;
            float f5 = (1.0f - qn5Var.n) * (1.0f - qn5Var.c) * f4;
            if (f4 > 0.0f) {
                int i = (int) (f5 * 255.0f);
                Paint paint = this.W;
                paint.setAlpha(i);
                float max = (Math.max(0.0f, 1.0f - (Math.abs(this.s0) / an.M(300.0f))) * 0.1f) + 0.9f;
                canvas.save();
                RectF rectF = an.P;
                rectF.set(lm5Var.getX() + lm5Var.S, lm5Var.getY() + lm5Var.R, (lm5Var.getX() + lm5Var.getMeasuredWidth()) - lm5Var.S, (lm5Var.getY() + lm5Var.getMeasuredHeight()) - lm5Var.R);
                canvas.scale(max, max, rectF.centerX(), rectF.centerY());
                canvas.translate(0.0f, this.s0);
                float f6 = lm5Var.b;
                canvas.drawRoundRect(rectF, f6, f6, paint);
                canvas.restore();
            }
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (this.r0 && (view == this.a || view == this.e0)) {
            float max = (Math.max(0.0f, 1.0f - (Math.abs(this.s0) / an.M(300.0f))) * 0.1f) + 0.9f;
            canvas.save();
            canvas.scale(max, max, (view.getMeasuredWidth() / 2.0f) + view.getX(), (view.getMeasuredHeight() / 2.0f) + view.getY());
            canvas.translate(0.0f, this.s0);
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        return super.drawChild(canvas, view, j);
    }

    public final void e() {
        this.a.d.e();
        vn5 vn5Var = this.q0;
        if (vn5Var != null) {
            this.K.k4.add(vn5Var);
            this.q0.b();
            vn5 vn5Var2 = this.q0;
            vn5Var2.c = null;
            vn5Var2.c(false);
        }
        this.q0 = null;
    }

    public final void f() {
        if (this.x != null && this.a.d.getMeasuredHeight() != 0 && this.a.d.getMeasuredWidth() != 0) {
            t55 t55Var = new t55(this, (byte) 11);
            qqd qqdVar = this.a.d.c;
            synchronized (qqdVar.c) {
                try {
                    c1 c1Var = qqdVar.d;
                    if (c1Var != null) {
                        c1Var.post(new mge(qqdVar, t55Var, (byte) 26));
                    }
                } catch (Exception e) {
                    mk4.g(e, true);
                }
            }
        }
    }

    public final void g(boolean z, boolean z2) {
        boolean z3;
        if (this.n != z) {
            this.n = z;
            if ((this.c != null || this.e != null) && z2) {
                z3 = true;
            } else {
                z3 = false;
            }
            j(z3);
        }
    }

    public String getName() {
        long F1 = vh7.F1(this.x.a.peer);
        boolean D = dm3.D(F1);
        int i = mfe.w0;
        if (D) {
            return zfe.r(kq7.w1(k5.a(i).a).b2(Long.valueOf(F1)));
        }
        return kq7.w1(k5.a(i).a).O0(Long.valueOf(-F1)).title;
    }

    public wl5 getPrimaryView() {
        return this.c;
    }

    public final void h(boolean z, boolean z2) {
        if (this.b != z) {
            this.b = z;
            this.U = true;
            j(z2);
        }
    }

    public final void i(float f, float f2, float f3, float f4, float f5, boolean z) {
        if (this.h0 == f && this.i0 == f2 && this.j0 == f3 && this.k0 == f4 && this.l0 == f5) {
            return;
        }
        this.m0 = z;
        this.h0 = f;
        this.i0 = f2;
        this.j0 = f3;
        this.k0 = f4;
        this.l0 = f5;
        this.a.invalidate();
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        if (!this.T) {
            this.a.invalidate();
        }
        wl5 wl5Var = this.c;
        if (wl5Var != null) {
            wl5Var.invalidate();
            pl5 pl5Var = this.K;
            if (pl5Var.L4 == this.c) {
                pl5Var.b.invalidate();
            }
        }
        ul5 ul5Var = this.d;
        if (ul5Var != null) {
            ul5Var.invalidate();
            if (this.d.getParent() != null) {
                ((View) this.d.getParent()).invalidate();
            }
        }
        if (getParent() != null) {
            ((View) getParent()).invalidate();
        }
    }

    public final void j(boolean r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pm5.j(boolean):void");
    }

    public final void k(boolean r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pm5.k(boolean):void");
    }

    public final void l(int i) {
        int measuredWidth = this.y.getMeasuredWidth() - an.M(6.0f);
        if ((this.I0 != i && i > 0) || (this.J0 != measuredWidth && measuredWidth > 0)) {
            if (i != 0) {
                this.I0 = i;
            }
            if (measuredWidth != 0) {
                this.J0 = measuredWidth;
            }
            this.P.h(measuredWidth - i, 0);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.o0.H();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.o0.J();
    }

    @Override
    public final void onMeasure(int r18, int r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pm5.onMeasure(int, int):void");
    }

    public void setAmplitude(double r2) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pm5.setAmplitude(double):void");
    }

    public void setPrimaryView(wl5 wl5Var) {
        if (this.c != wl5Var) {
            this.c = wl5Var;
            this.U = true;
            j(true);
        }
    }

    public void setSecondaryView(ul5 ul5Var) {
        if (this.d != ul5Var) {
            this.d = ul5Var;
            this.U = true;
            j(true);
        }
    }

    public void setTabletGridView(wl5 wl5Var) {
        if (this.e != wl5Var) {
            this.e = wl5Var;
            j(true);
        }
    }

    @Override
    public void setVisibility(int i) {
        super.setVisibility(i);
    }
}

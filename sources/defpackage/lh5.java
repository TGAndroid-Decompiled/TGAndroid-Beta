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
import org.webrtc.RendererCommon;
public final class lh5 extends FrameLayout implements ji5 {
    public ImageView A0;
    public boolean B0;
    public final Rect C0;
    public eg7 D0;
    public int E0;
    public int F0;
    public int G0;
    public final Paint H;
    public ValueAnimator H0;
    public boolean I;
    public int I0;
    public final ne2 J;
    public int J0;
    public final mg5 K;
    public ValueAnimator K0;
    public boolean L;
    public boolean L0;
    public float M;
    public final FrameLayout N;
    public final int O;
    public final hua P;
    public int Q;
    public final vy0 R;
    public boolean S;
    public boolean T;
    public boolean U;
    public float V;
    public final Paint W;
    public final hh5 a;
    public final sa9 a0;
    public boolean b;
    public final ImageView b0;
    public sg5 c;
    public boolean c0;
    public qg5 d;
    public float d0;
    public sg5 e;
    public final kh5 e0;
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
    public ki5 q0;
    public boolean r;
    public boolean r0;
    public boolean s;
    public float s0;
    public Bitmap t0;
    public Paint u0;
    public boolean v0;
    public boolean w;
    public float w0;
    public oe2 x;
    public final z53 x0;
    public final fi5 y;
    public final Drawable y0;
    public float z0;

    public lh5(fi5 fi5Var, ne2 ne2Var, mg5 mg5Var) {
        super(fi5Var.getContext());
        this.H = new Paint(1);
        Paint paint = new Paint(1);
        this.W = paint;
        this.d0 = 1.0f;
        this.o0 = new ImageReceiver(null);
        this.p0 = new ArrayList();
        this.C0 = new Rect();
        this.J = ne2Var;
        int i = mg5Var.a;
        this.O = i;
        z53 z53Var = new z53(fi5Var.getContext(), 2131230930);
        this.x0 = z53Var;
        z53Var.a(true, false);
        z53Var.i = -nm.M(4.0f);
        z53Var.j = nm.M(6.0f);
        z53Var.k = nm.M(6.0f);
        z53Var.invalidateSelf();
        float O = nm.O(3.4f);
        z53Var.c.setStrokeWidth(O);
        z53Var.d.setStrokeWidth(O * 1.47f);
        this.y0 = fi5Var.getContext().getResources().getDrawable(2131232710).mutate();
        TextPaint textPaint = new TextPaint(1);
        textPaint.setTypeface(nm.o());
        textPaint.setTextSize(nm.M(13.0f));
        textPaint.setColor(-1);
        TextPaint textPaint2 = new TextPaint(1);
        textPaint2.setTypeface(nm.o());
        textPaint2.setTextSize(nm.M(15.0f));
        textPaint2.setColor(-1);
        String M0 = ki6.M0(2131742669, null);
        String M02 = ki6.M0(2131742666, null);
        int M = nm.M(400.0f);
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        StaticLayout staticLayout = new StaticLayout(M02, textPaint, M, alignment, 1.0f, 0.0f, false);
        StaticLayout staticLayout2 = new StaticLayout(ki6.a0("VoipVideoNotAvailable", null, 2131742671, ki6.G(gj7.w1(i).r4.c1.f(), "Participants", new Object[0])), textPaint, nm.M(400.0f), alignment, 1.0f, 0.0f, false);
        String M03 = ki6.M0(2131742667, null);
        hh5 hh5Var = new hh5(this, fi5Var.getContext(), ne2Var, fi5Var, textPaint, staticLayout2, textPaint2, M03, textPaint2.measureText(M03), staticLayout, mg5Var, M0, textPaint.measureText(M0));
        this.a = hh5Var;
        RendererCommon.ScalingType scalingType = RendererCommon.ScalingType.SCALE_ASPECT_FIT;
        ijf ijfVar = hh5Var.d;
        ijfVar.setScalingType(scalingType);
        this.y = fi5Var;
        this.K = mg5Var;
        ijfVar.b(VideoCapturerDevice.getEglBase().getEglBaseContext(), new ih5(this));
        TextureView textureView = hh5Var.e;
        if (textureView != null) {
            ijfVar.setBackgroundRenderer(textureView);
            if (!ijfVar.c.S) {
                textureView.setAlpha(0.0f);
            }
        }
        setClipChildren(false);
        ijfVar.setAlpha(0.0f);
        addView(hh5Var);
        kh5 kh5Var = new kh5(this, getContext());
        this.e0 = kh5Var;
        addView(kh5Var);
        hua huaVar = new hua(fi5Var.getContext());
        this.P = huaVar;
        huaVar.setTextSize(13);
        huaVar.setTextColor(ro2.p(-1, 229));
        huaVar.setTypeface(nm.o());
        huaVar.setFullTextMaxLines(1);
        huaVar.setBuildFullLayout(true);
        FrameLayout frameLayout = new FrameLayout(fi5Var.getContext());
        this.N = frameLayout;
        frameLayout.addView(huaVar, nqh.d(-1, -2.0f, 19, 32.0f, 0.0f, 8.0f, 0.0f));
        addView(frameLayout, nqh.c(32.0f, -1));
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(nm.M(2.0f));
        paint.setColor(aje.v0(null, aje.Zg, false));
        frameLayout.setClipChildren(false);
        ?? imageView = new ImageView(fi5Var.getContext());
        this.a0 = imageView;
        addView((View) imageView, nqh.d(24, 24.0f, 0, 4.0f, 6.0f, 4.0f, 0.0f));
        ImageView imageView2 = new ImageView(fi5Var.getContext());
        this.b0 = imageView2;
        addView(imageView2, nqh.d(24, 24.0f, 0, 4.0f, 6.0f, 4.0f, 0.0f));
        imageView2.setPadding(nm.M(4.0f), nm.M(4.0f), nm.M(4.0f), nm.M(4.0f));
        imageView2.setImageDrawable(fi5Var.getContext().getDrawable(2131232845));
        imageView2.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.MULTIPLY));
        int M2 = nm.M(19.0f);
        int p = ro2.p(-1, 100);
        wu9 h0 = aje.h0(M2, M2, M2, M2, 0, p, p);
        vy0 vy0Var = new vy0((byte) 4, fi5Var.getContext(), this);
        this.R = vy0Var;
        vy0Var.setText(ki6.M0(2131742665, null));
        vy0Var.setTextSize(1, 15.0f);
        vy0Var.setTypeface(nm.o());
        vy0Var.setPadding(nm.M(21.0f), 0, nm.M(21.0f), 0);
        vy0Var.setTextColor(-1);
        vy0Var.setBackground(h0);
        vy0Var.setGravity(17);
        vy0Var.setOnClickListener(new s35(this, (byte) 3));
        addView(vy0Var, nqh.e(-2, 38, 51));
    }

    public static lh5 c(ArrayList arrayList, we5 we5Var, sg5 sg5Var, qg5 qg5Var, sg5 sg5Var2, oe2 oe2Var, ne2 ne2Var, mg5 mg5Var) {
        lh5 lh5Var;
        int i = 0;
        while (true) {
            if (i < arrayList.size()) {
                if (oe2Var.equals(((lh5) arrayList.get(i)).x)) {
                    lh5Var = (lh5) arrayList.get(i);
                    break;
                }
                i++;
            } else {
                lh5Var = null;
                break;
            }
        }
        if (lh5Var == null) {
            lh5Var = new lh5(we5Var, ne2Var, mg5Var);
        }
        if (sg5Var != null) {
            lh5Var.setPrimaryView(sg5Var);
        }
        if (qg5Var != null) {
            lh5Var.setSecondaryView(qg5Var);
        }
        if (sg5Var2 != null) {
            lh5Var.setTabletGridView(sg5Var2);
        }
        return lh5Var;
    }

    @Override
    public final void a() {
        invalidate();
        k(true);
        kh5 kh5Var = this.e0;
        if (kh5Var.getVisibility() == 0) {
            kh5Var.a(true);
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
                oe2 oe2Var = this.x;
                sharedInstance.removeRemoteSink(oe2Var.a, oe2Var.b);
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
            oe2 oe2Var = this.x;
            boolean z = oe2Var.b;
            d1c d1cVar = oe2Var.a;
            if (z) {
                str = d1cVar.presentationEndpoint;
            } else {
                str = d1cVar.videoEndpoint;
            }
            Bitmap bitmap = (Bitmap) hashMap.get(str);
            this.t0 = bitmap;
            this.a.setThumb(bitmap);
            if (this.t0 == null) {
                long G1 = xa7.G1(this.x.a.peer);
                oe2 oe2Var2 = this.x;
                boolean z2 = oe2Var2.a.self;
                ImageReceiver imageReceiver = this.o0;
                if (z2 && oe2Var2.b) {
                    imageReceiver.e0(new wn7(false, -14602694, -13935795, -14395293, -14203560));
                    return;
                }
                int i = (G1 > 0L ? 1 : (G1 == 0L ? 0 : -1));
                int i2 = this.O;
                if (i > 0) {
                    qzc b2 = gj7.w1(i2).b2(Long.valueOf(G1));
                    yt5 l = yt5.l(i2, 1, b2);
                    if (b2 != null) {
                        f2 = sd0.c(b2.id);
                    } else {
                        f2 = ro2.f(0.2f, -16777216, -1);
                    }
                    imageReceiver.b0(l, "50_50_b", new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{ro2.f(0.2f, f2, -16777216), ro2.f(0.4f, f2, -16777216)}), null, b2, 0);
                    return;
                }
                tub O0 = gj7.w1(i2).O0(Long.valueOf(-G1));
                yt5 a = yt5.a(1, O0);
                if (O0 != null) {
                    f = sd0.c(O0.id);
                } else {
                    f = ro2.f(0.2f, -16777216, -1);
                }
                imageReceiver.b0(a, "50_50_b", new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{ro2.f(0.2f, f, -16777216), ro2.f(0.4f, f, -16777216)}), null, O0, 0);
            }
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float M;
        boolean z = this.w;
        fi5 fi5Var = this.y;
        hh5 hh5Var = this.a;
        if (z) {
            float y = (hh5Var.getY() + hh5Var.getMeasuredHeight()) - hh5Var.R;
            FrameLayout frameLayout = this.N;
            float measuredHeight = (y - frameLayout.getMeasuredHeight()) + this.s0;
            boolean z2 = this.h;
            sa9 sa9Var = this.a0;
            if (!z2 && !this.f) {
                if (!this.b && !this.r) {
                    if (this.d != null) {
                        frameLayout.setAlpha(1.0f - fi5Var.c);
                        sa9Var.setAlpha(1.0f - fi5Var.c);
                    } else {
                        frameLayout.setAlpha(1.0f);
                        sa9Var.setAlpha(1.0f);
                    }
                } else {
                    if (!mg5.t5 && !mg5.u5) {
                        measuredHeight = g59.d(1.0f, fi5Var.d0, nm.M(90.0f) * fi5Var.c, measuredHeight);
                    }
                    frameLayout.setAlpha(1.0f);
                    sa9Var.setAlpha(1.0f);
                }
            } else {
                frameLayout.setAlpha(1.0f - fi5Var.n);
                sa9Var.setAlpha(1.0f - fi5Var.n);
            }
            boolean z3 = this.b;
            hua huaVar = this.P;
            if (!z3 && !this.r) {
                huaVar.setFullAlpha(0.0f);
            } else {
                huaVar.setFullAlpha(fi5Var.c);
            }
            sa9Var.setTranslationX(frameLayout.getX());
            sa9Var.setTranslationY(measuredHeight - nm.M(2.0f));
            ImageView imageView = this.b0;
            if (imageView.getVisibility() == 0) {
                imageView.setTranslationX((hh5Var.getMeasuredWidth() - (hh5Var.S * 2.0f)) - nm.M(32.0f));
                imageView.setTranslationY(measuredHeight - nm.M(2.0f));
                imageView.setAlpha(Math.min(1.0f - fi5Var.c, 1.0f - fi5Var.n));
            }
            frameLayout.setTranslationY(measuredHeight);
            if (this.B0) {
                M = 0.0f;
            } else {
                M = nm.M(6.0f) * fi5Var.c;
            }
            frameLayout.setTranslationX(M);
        }
        super.dispatchDraw(canvas);
        if (this.w) {
            ki5 ki5Var = this.q0;
            if (ki5Var != null) {
                boolean z4 = ki5Var.e;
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
            float f5 = (1.0f - fi5Var.n) * (1.0f - fi5Var.c) * f4;
            if (f4 > 0.0f) {
                int i = (int) (f5 * 255.0f);
                Paint paint = this.W;
                paint.setAlpha(i);
                float max = (Math.max(0.0f, 1.0f - (Math.abs(this.s0) / nm.M(300.0f))) * 0.1f) + 0.9f;
                canvas.save();
                RectF rectF = nm.P;
                rectF.set(hh5Var.getX() + hh5Var.S, hh5Var.getY() + hh5Var.R, (hh5Var.getX() + hh5Var.getMeasuredWidth()) - hh5Var.S, (hh5Var.getY() + hh5Var.getMeasuredHeight()) - hh5Var.R);
                canvas.scale(max, max, rectF.centerX(), rectF.centerY());
                canvas.translate(0.0f, this.s0);
                float f6 = hh5Var.b;
                canvas.drawRoundRect(rectF, f6, f6, paint);
                canvas.restore();
            }
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (this.r0 && (view == this.a || view == this.e0)) {
            float max = (Math.max(0.0f, 1.0f - (Math.abs(this.s0) / nm.M(300.0f))) * 0.1f) + 0.9f;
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
        ki5 ki5Var = this.q0;
        if (ki5Var != null) {
            this.K.k4.add(ki5Var);
            this.q0.b();
            ki5 ki5Var2 = this.q0;
            ki5Var2.c = null;
            ki5Var2.c(false);
        }
        this.q0 = null;
    }

    public final void f() {
        if (this.x != null && this.a.d.getMeasuredHeight() != 0 && this.a.d.getMeasuredWidth() != 0) {
            s15 s15Var = new s15(this, (byte) 11);
            cie cieVar = this.a.d.c;
            synchronized (cieVar.c) {
                try {
                    c1 c1Var = cieVar.d;
                    if (c1Var != null) {
                        c1Var.post(new g7f(cieVar, s15Var, (byte) 23));
                    }
                } catch (Exception e) {
                    tg4.g(e, true);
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
        long G1 = xa7.G1(this.x.a.peer);
        boolean D = fj3.D(G1);
        int i = b6f.w0;
        if (D) {
            return n6f.r(gj7.w1(j5.a(i).a).b2(Long.valueOf(G1)));
        }
        return gj7.w1(j5.a(i).a).O0(Long.valueOf(-G1)).title;
    }

    public sg5 getPrimaryView() {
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
        sg5 sg5Var = this.c;
        if (sg5Var != null) {
            sg5Var.invalidate();
            mg5 mg5Var = this.K;
            if (mg5Var.L4 == this.c) {
                mg5Var.b.invalidate();
            }
        }
        qg5 qg5Var = this.d;
        if (qg5Var != null) {
            qg5Var.invalidate();
            if (this.d.getParent() != null) {
                ((View) this.d.getParent()).invalidate();
            }
        }
        if (getParent() != null) {
            ((View) getParent()).invalidate();
        }
    }

    public final void j(boolean r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lh5.j(boolean):void");
    }

    public final void k(boolean r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lh5.k(boolean):void");
    }

    public final void l(int i) {
        int measuredWidth = this.y.getMeasuredWidth() - nm.M(6.0f);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lh5.onMeasure(int, int):void");
    }

    public void setAmplitude(double r2) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lh5.setAmplitude(double):void");
    }

    public void setPrimaryView(sg5 sg5Var) {
        if (this.c != sg5Var) {
            this.c = sg5Var;
            this.U = true;
            j(true);
        }
    }

    public void setSecondaryView(qg5 qg5Var) {
        if (this.d != qg5Var) {
            this.d = qg5Var;
            this.U = true;
            j(true);
        }
    }

    public void setTabletGridView(sg5 sg5Var) {
        if (this.e != sg5Var) {
            this.e = sg5Var;
            j(true);
        }
    }

    @Override
    public void setVisibility(int i) {
        super.setVisibility(i);
    }
}

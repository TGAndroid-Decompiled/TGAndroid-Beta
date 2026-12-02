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
public final class fe5 extends FrameLayout implements lf5 {
    public de7 A0;
    public int B0;
    public int C0;
    public int D0;
    public final Paint E;
    public ValueAnimator E0;
    public boolean F;
    public int F0;
    public final le2 G;
    public int G0;
    public final ed5 H;
    public ValueAnimator H0;
    public boolean I;
    public boolean I0;
    public float J;
    public final FrameLayout K;
    public final int L;
    public final ura M;
    public int N;
    public final cy0 O;
    public boolean P;
    public boolean Q;
    public boolean R;
    public float S;
    public final Paint T;
    public final o79 U;
    public final ImageView V;
    public boolean W;
    public final be5 a;
    public float a0;
    public boolean b;
    public final ee5 b0;
    public ld5 c;
    public ValueAnimator c0;
    public jd5 d;
    public boolean d0;
    public ld5 e;
    public float e0;
    public boolean f;
    public float f0;
    public float g0;
    public boolean h;
    public float h0;
    public float i0;
    public boolean j0;
    public float k0;
    public final ImageReceiver l0;
    public final ArrayList m0;
    public boolean n;
    public mf5 n0;
    public boolean o0;
    public float p0;
    public Bitmap q0;
    public boolean r;
    public Paint r0;
    public boolean s;
    public boolean s0;
    public float t0;
    public final b63 u0;
    public final Drawable v0;
    public boolean w;
    public float w0;
    public me2 x;
    public ImageView x0;
    public final hf5 y;
    public boolean y0;
    public final Rect z0;

    public fe5(hf5 hf5Var, le2 le2Var, ed5 ed5Var) {
        super(hf5Var.getContext());
        this.E = new Paint(1);
        Paint paint = new Paint(1);
        this.T = paint;
        this.a0 = 1.0f;
        this.l0 = new ImageReceiver(null);
        this.m0 = new ArrayList();
        this.z0 = new Rect();
        this.G = le2Var;
        int i = ed5Var.a;
        this.L = i;
        b63 b63Var = new b63(hf5Var.getContext(), 2131230929, -1);
        this.u0 = b63Var;
        b63Var.a(true, false);
        b63Var.i = -ol.M(4.0f);
        b63Var.j = ol.M(6.0f);
        b63Var.k = ol.M(6.0f);
        b63Var.invalidateSelf();
        float O = ol.O(3.4f);
        b63Var.c.setStrokeWidth(O);
        b63Var.d.setStrokeWidth(O * 1.47f);
        this.v0 = hf5Var.getContext().getResources().getDrawable(2131232699).mutate();
        TextPaint textPaint = new TextPaint(1);
        textPaint.setTypeface(ol.o());
        textPaint.setTextSize(ol.M(13.0f));
        textPaint.setColor(-1);
        TextPaint textPaint2 = new TextPaint(1);
        textPaint2.setTypeface(ol.o());
        textPaint2.setTextSize(ol.M(15.0f));
        textPaint2.setColor(-1);
        String M0 = pf6.M0(2131742862, null);
        String M02 = pf6.M0(2131742859, null);
        int M = ol.M(400.0f);
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        StaticLayout staticLayout = new StaticLayout(M02, textPaint, M, alignment, 1.0f, 0.0f, false);
        StaticLayout staticLayout2 = new StaticLayout(pf6.a0("VoipVideoNotAvailable", null, 2131742864, pf6.G(zg7.s1(i).l4.V0.f(), "Participants", new Object[0])), textPaint, ol.M(400.0f), alignment, 1.0f, 0.0f, false);
        String M03 = pf6.M0(2131742860, null);
        be5 be5Var = new be5(this, hf5Var.getContext(), le2Var, hf5Var, textPaint, staticLayout2, textPaint2, M03, textPaint2.measureText(M03), staticLayout, ed5Var, M0, textPaint.measureText(M0));
        this.a = be5Var;
        RendererCommon.ScalingType scalingType = RendererCommon.ScalingType.SCALE_ASPECT_FIT;
        jsc jscVar = be5Var.d;
        jscVar.setScalingType(scalingType);
        this.y = hf5Var;
        this.H = ed5Var;
        jscVar.b(VideoCapturerDevice.getEglBase().getEglBaseContext(), new ce5(this));
        TextureView textureView = be5Var.e;
        if (textureView != null) {
            jscVar.setBackgroundRenderer(textureView);
            if (!jscVar.c.P) {
                textureView.setAlpha(0.0f);
            }
        }
        setClipChildren(false);
        jscVar.setAlpha(0.0f);
        addView(be5Var);
        ee5 ee5Var = new ee5(this, getContext());
        this.b0 = ee5Var;
        addView(ee5Var);
        ura uraVar = new ura(hf5Var.getContext());
        this.M = uraVar;
        uraVar.setTextSize(13);
        uraVar.setTextColor(lo2.o(-1, 229));
        uraVar.setTypeface(ol.o());
        uraVar.setFullTextMaxLines(1);
        uraVar.setBuildFullLayout(true);
        FrameLayout frameLayout = new FrameLayout(hf5Var.getContext());
        this.K = frameLayout;
        frameLayout.addView(uraVar, tye.d(-1, -2.0f, 19, 32.0f, 0.0f, 8.0f, 0.0f));
        addView(frameLayout, tye.c(32.0f, -1));
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(ol.M(2.0f));
        paint.setColor(xtb.w0(null, xtb.hh, false));
        frameLayout.setClipChildren(false);
        ?? imageView = new ImageView(hf5Var.getContext());
        this.U = imageView;
        addView((View) imageView, tye.d(24, 24.0f, 0, 4.0f, 6.0f, 4.0f, 0.0f));
        ImageView imageView2 = new ImageView(hf5Var.getContext());
        this.V = imageView2;
        addView(imageView2, tye.d(24, 24.0f, 0, 4.0f, 6.0f, 4.0f, 0.0f));
        imageView2.setPadding(ol.M(4.0f), ol.M(4.0f), ol.M(4.0f), ol.M(4.0f));
        imageView2.setImageDrawable(hf5Var.getContext().getDrawable(2131232833));
        imageView2.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.MULTIPLY));
        int M2 = ol.M(19.0f);
        int o = lo2.o(-1, 100);
        eg0 i0 = xtb.i0(M2, M2, M2, M2, 0, o, o);
        cy0 cy0Var = new cy0((byte) 4, hf5Var.getContext(), this);
        this.O = cy0Var;
        cy0Var.setText(pf6.M0(2131742858, null));
        cy0Var.setTextSize(1, 15.0f);
        cy0Var.setTypeface(ol.o());
        cy0Var.setPadding(ol.M(21.0f), 0, ol.M(21.0f), 0);
        cy0Var.setTextColor(-1);
        cy0Var.setBackground(i0);
        cy0Var.setGravity(17);
        cy0Var.setOnClickListener(new kj3(this, (byte) 28));
        addView(cy0Var, tye.e(-2, 38, 51));
    }

    public static fe5 c(ArrayList arrayList, za5 za5Var, ld5 ld5Var, jd5 jd5Var, ld5 ld5Var2, me2 me2Var, le2 le2Var, ed5 ed5Var) {
        fe5 fe5Var;
        int i = 0;
        while (true) {
            if (i < arrayList.size()) {
                if (me2Var.equals(((fe5) arrayList.get(i)).x)) {
                    fe5Var = (fe5) arrayList.get(i);
                    break;
                }
                i++;
            } else {
                fe5Var = null;
                break;
            }
        }
        if (fe5Var == null) {
            fe5Var = new fe5(za5Var, le2Var, ed5Var);
        }
        if (ld5Var != null) {
            fe5Var.setPrimaryView(ld5Var);
        }
        if (jd5Var != null) {
            fe5Var.setSecondaryView(jd5Var);
        }
        if (ld5Var2 != null) {
            fe5Var.setTabletGridView(ld5Var2);
        }
        return fe5Var;
    }

    @Override
    public final void a() {
        invalidate();
        k(true);
        ee5 ee5Var = this.b0;
        if (ee5Var.getVisibility() == 0) {
            ee5Var.a(true);
        }
    }

    public final void b(boolean z) {
        this.P = true;
        this.w = false;
        this.y.e(this);
        if (z) {
            if (this.x.a.self) {
                if (VoIPService.getSharedInstance() != null) {
                    VoIPService.getSharedInstance().setLocalSink(null, this.x.b);
                }
            } else if (VoIPService.getSharedInstance() != null) {
                VoIPService sharedInstance = VoIPService.getSharedInstance();
                me2 me2Var = this.x;
                sharedInstance.removeRemoteSink(me2Var.a, me2Var.b);
            }
        }
        f();
        ValueAnimator valueAnimator = this.c0;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.c0.cancel();
        }
        this.a.d.e();
    }

    public final void d() {
        String str;
        int f;
        int f2;
        if (this.q0 == null) {
            HashMap hashMap = this.G.h;
            me2 me2Var = this.x;
            boolean z = me2Var.b;
            TLRPC.GroupCallParticipant groupCallParticipant = me2Var.a;
            if (z) {
                str = groupCallParticipant.presentationEndpoint;
            } else {
                str = groupCallParticipant.videoEndpoint;
            }
            Bitmap bitmap = (Bitmap) hashMap.get(str);
            this.q0 = bitmap;
            this.a.setThumb(bitmap);
            if (this.q0 == null) {
                long B1 = t87.B1(this.x.a.peer);
                me2 me2Var2 = this.x;
                boolean z2 = me2Var2.a.self;
                ImageReceiver imageReceiver = this.l0;
                if (z2 && me2Var2.b) {
                    imageReceiver.g0(new nl7(false, -14602694, -13935795, -14395293, -14203560));
                    return;
                }
                int i = (B1 > 0L ? 1 : (B1 == 0L ? 0 : -1));
                int i2 = this.L;
                if (i > 0) {
                    TLRPC.User X1 = zg7.s1(i2).X1(Long.valueOf(B1));
                    dr5 l = dr5.l(i2, 1, X1);
                    if (X1 != null) {
                        f2 = oc0.c(X1.id);
                    } else {
                        f2 = lo2.f(0.2f, -16777216, -1);
                    }
                    imageReceiver.d0(l, "50_50_b", new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{lo2.f(0.2f, f2, -16777216), lo2.f(0.4f, f2, -16777216)}), null, X1, 0);
                    return;
                }
                TLRPC.Chat M0 = zg7.s1(i2).M0(Long.valueOf(-B1));
                dr5 a = dr5.a(1, M0);
                if (M0 != null) {
                    f = oc0.c(M0.id);
                } else {
                    f = lo2.f(0.2f, -16777216, -1);
                }
                imageReceiver.d0(a, "50_50_b", new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{lo2.f(0.2f, f, -16777216), lo2.f(0.4f, f, -16777216)}), null, M0, 0);
            }
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float M;
        boolean z = this.w;
        hf5 hf5Var = this.y;
        be5 be5Var = this.a;
        if (z) {
            float y = (be5Var.getY() + be5Var.getMeasuredHeight()) - be5Var.O;
            FrameLayout frameLayout = this.K;
            float measuredHeight = (y - frameLayout.getMeasuredHeight()) + this.p0;
            boolean z2 = this.h;
            o79 o79Var = this.U;
            if (!z2 && !this.f) {
                if (!this.b && !this.r) {
                    if (this.d != null) {
                        frameLayout.setAlpha(1.0f - hf5Var.c);
                        o79Var.setAlpha(1.0f - hf5Var.c);
                    } else {
                        frameLayout.setAlpha(1.0f);
                        o79Var.setAlpha(1.0f);
                    }
                } else {
                    if (!ed5.q5 && !ed5.r5) {
                        measuredHeight = ny6.B(1.0f, hf5Var.a0, ol.M(90.0f) * hf5Var.c, measuredHeight);
                    }
                    frameLayout.setAlpha(1.0f);
                    o79Var.setAlpha(1.0f);
                }
            } else {
                frameLayout.setAlpha(1.0f - hf5Var.n);
                o79Var.setAlpha(1.0f - hf5Var.n);
            }
            boolean z3 = this.b;
            ura uraVar = this.M;
            if (!z3 && !this.r) {
                uraVar.setFullAlpha(0.0f);
            } else {
                uraVar.setFullAlpha(hf5Var.c);
            }
            o79Var.setTranslationX(frameLayout.getX());
            o79Var.setTranslationY(measuredHeight - ol.M(2.0f));
            ImageView imageView = this.V;
            if (imageView.getVisibility() == 0) {
                imageView.setTranslationX((be5Var.getMeasuredWidth() - (be5Var.P * 2.0f)) - ol.M(32.0f));
                imageView.setTranslationY(measuredHeight - ol.M(2.0f));
                imageView.setAlpha(Math.min(1.0f - hf5Var.c, 1.0f - hf5Var.n));
            }
            frameLayout.setTranslationY(measuredHeight);
            if (this.y0) {
                M = 0.0f;
            } else {
                M = ol.M(6.0f) * hf5Var.c;
            }
            frameLayout.setTranslationX(M);
        }
        super.dispatchDraw(canvas);
        if (this.w) {
            mf5 mf5Var = this.n0;
            if (mf5Var != null) {
                boolean z4 = mf5Var.e;
                float f = this.S;
                if (z4) {
                    if (f != 1.0f) {
                        float f2 = f + 0.053333335f;
                        this.S = f2;
                        if (f2 > 1.0f) {
                            this.S = 1.0f;
                        } else {
                            invalidate();
                        }
                    }
                } else if (f != 0.0f) {
                    float f3 = f - 0.053333335f;
                    this.S = f3;
                    if (f3 < 0.0f) {
                        this.S = 0.0f;
                    } else {
                        invalidate();
                    }
                }
            }
            float f4 = this.S;
            float f5 = (1.0f - hf5Var.n) * (1.0f - hf5Var.c) * f4;
            if (f4 > 0.0f) {
                int i = (int) (f5 * 255.0f);
                Paint paint = this.T;
                paint.setAlpha(i);
                float max = (Math.max(0.0f, 1.0f - (Math.abs(this.p0) / ol.M(300.0f))) * 0.1f) + 0.9f;
                canvas.save();
                RectF rectF = ol.P;
                rectF.set(be5Var.getX() + be5Var.P, be5Var.getY() + be5Var.O, (be5Var.getX() + be5Var.getMeasuredWidth()) - be5Var.P, (be5Var.getY() + be5Var.getMeasuredHeight()) - be5Var.O);
                canvas.scale(max, max, rectF.centerX(), rectF.centerY());
                canvas.translate(0.0f, this.p0);
                float f6 = be5Var.b;
                canvas.drawRoundRect(rectF, f6, f6, paint);
                canvas.restore();
            }
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (this.o0 && (view == this.a || view == this.b0)) {
            float max = (Math.max(0.0f, 1.0f - (Math.abs(this.p0) / ol.M(300.0f))) * 0.1f) + 0.9f;
            canvas.save();
            canvas.scale(max, max, (view.getMeasuredWidth() / 2.0f) + view.getX(), (view.getMeasuredHeight() / 2.0f) + view.getY());
            canvas.translate(0.0f, this.p0);
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        return super.drawChild(canvas, view, j);
    }

    public final void e() {
        this.a.d.e();
        mf5 mf5Var = this.n0;
        if (mf5Var != null) {
            this.H.h4.add(mf5Var);
            this.n0.b();
            mf5 mf5Var2 = this.n0;
            mf5Var2.c = null;
            mf5Var2.c(false);
        }
        this.n0 = null;
    }

    public final void f() {
        if (this.x != null && this.a.d.getMeasuredHeight() != 0 && this.a.d.getMeasuredWidth() != 0) {
            o35 o35Var = new o35(this, (byte) 7);
            ysb ysbVar = this.a.d.c;
            synchronized (ysbVar.c) {
                try {
                    d1 d1Var = ysbVar.d;
                    if (d1Var != null) {
                        d1Var.post(new jmc(ysbVar, o35Var, (byte) 3));
                    }
                } catch (Exception e) {
                    ve4.g(e, true);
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
        long B1 = t87.B1(this.x.a.peer);
        boolean D = uh3.D(B1);
        int i = ygc.t0;
        if (D) {
            return mhc.r(zg7.s1(k5.a(i).a).X1(Long.valueOf(B1)));
        }
        return zg7.s1(k5.a(i).a).M0(Long.valueOf(-B1)).title;
    }

    public ld5 getPrimaryView() {
        return this.c;
    }

    public final void h(boolean z, boolean z2) {
        if (this.b != z) {
            this.b = z;
            this.R = true;
            j(z2);
        }
    }

    public final void i(float f, float f2, float f3, float f4, float f5, boolean z) {
        if (this.e0 == f && this.f0 == f2 && this.g0 == f3 && this.h0 == f4 && this.i0 == f5) {
            return;
        }
        this.j0 = z;
        this.e0 = f;
        this.f0 = f2;
        this.g0 = f3;
        this.h0 = f4;
        this.i0 = f5;
        this.a.invalidate();
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        if (!this.Q) {
            this.a.invalidate();
        }
        ld5 ld5Var = this.c;
        if (ld5Var != null) {
            ld5Var.invalidate();
            ed5 ed5Var = this.H;
            if (ed5Var.I4 == this.c) {
                ed5Var.b.invalidate();
            }
        }
        jd5 jd5Var = this.d;
        if (jd5Var != null) {
            jd5Var.invalidate();
            if (this.d.getParent() != null) {
                ((View) this.d.getParent()).invalidate();
            }
        }
        if (getParent() != null) {
            ((View) getParent()).invalidate();
        }
    }

    public final void j(boolean r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fe5.j(boolean):void");
    }

    public final void k(boolean r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fe5.k(boolean):void");
    }

    public final void l(int i) {
        int measuredWidth = this.y.getMeasuredWidth() - ol.M(6.0f);
        if ((this.F0 != i && i > 0) || (this.G0 != measuredWidth && measuredWidth > 0)) {
            if (i != 0) {
                this.F0 = i;
            }
            if (measuredWidth != 0) {
                this.G0 = measuredWidth;
            }
            this.M.h(measuredWidth - i, 0);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.l0.I();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.l0.K();
    }

    @Override
    public final void onMeasure(int r18, int r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fe5.onMeasure(int, int):void");
    }

    public void setAmplitude(double r2) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fe5.setAmplitude(double):void");
    }

    public void setPrimaryView(ld5 ld5Var) {
        if (this.c != ld5Var) {
            this.c = ld5Var;
            this.R = true;
            j(true);
        }
    }

    public void setSecondaryView(jd5 jd5Var) {
        if (this.d != jd5Var) {
            this.d = jd5Var;
            this.R = true;
            j(true);
        }
    }

    public void setTabletGridView(ld5 ld5Var) {
        if (this.e != ld5Var) {
            this.e = ld5Var;
            j(true);
        }
    }

    @Override
    public void setVisibility(int i) {
        super.setVisibility(i);
    }
}

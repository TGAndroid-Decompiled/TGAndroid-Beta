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
public final class hb5 extends FrameLayout implements oc5 {
    public hb7 A0;
    public int B0;
    public int C0;
    public int D0;
    public final Paint E;
    public ValueAnimator E0;
    public boolean F;
    public int F0;
    public final dd2 G;
    public int G0;
    public final ha5 H;
    public ValueAnimator H0;
    public boolean I;
    public boolean I0;
    public float J;
    public final FrameLayout K;
    public final int L;
    public final qoa M;
    public int N;
    public final fx0 O;
    public boolean P;
    public boolean Q;
    public boolean R;
    public float S;
    public final Paint T;
    public final m49 U;
    public final ImageView V;
    public boolean W;
    public final db5 a;
    public float a0;
    public boolean b;
    public final gb5 b0;
    public oa5 c;
    public ValueAnimator c0;
    public ma5 d;
    public boolean d0;
    public oa5 e;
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
    public pc5 n0;
    public boolean o0;
    public float p0;
    public Bitmap q0;
    public boolean r;
    public Paint r0;
    public boolean s;
    public boolean s0;
    public float t0;
    public final l43 u0;
    public final Drawable v0;
    public boolean w;
    public float w0;
    public ed2 x;
    public ImageView x0;
    public final kc5 y;
    public boolean y0;
    public final Rect z0;

    public hb5(kc5 kc5Var, dd2 dd2Var, ha5 ha5Var) {
        super(kc5Var.getContext());
        this.E = new Paint(1);
        Paint paint = new Paint(1);
        this.T = paint;
        this.a0 = 1.0f;
        this.l0 = new ImageReceiver(null);
        this.m0 = new ArrayList();
        this.z0 = new Rect();
        this.G = dd2Var;
        int i = ha5Var.a;
        this.L = i;
        l43 l43Var = new l43(kc5Var.getContext(), 2131230929, -1);
        this.u0 = l43Var;
        l43Var.a(true, false);
        l43Var.i = -gl.M(4.0f);
        l43Var.j = gl.M(6.0f);
        l43Var.k = gl.M(6.0f);
        l43Var.invalidateSelf();
        float O = gl.O(3.4f);
        l43Var.c.setStrokeWidth(O);
        l43Var.d.setStrokeWidth(O * 1.47f);
        this.v0 = kc5Var.getContext().getResources().getDrawable(2131232698).mutate();
        TextPaint textPaint = new TextPaint(1);
        textPaint.setTypeface(gl.o());
        textPaint.setTextSize(gl.M(13.0f));
        textPaint.setColor(-1);
        TextPaint textPaint2 = new TextPaint(1);
        textPaint2.setTypeface(gl.o());
        textPaint2.setTextSize(gl.M(15.0f));
        textPaint2.setColor(-1);
        String M0 = sc6.M0(2131742868, null);
        String M02 = sc6.M0(2131742865, null);
        int M = gl.M(400.0f);
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        StaticLayout staticLayout = new StaticLayout(M02, textPaint, M, alignment, 1.0f, 0.0f, false);
        StaticLayout staticLayout2 = new StaticLayout(sc6.a0("VoipVideoNotAvailable", null, 2131742870, sc6.G(ce7.s1(i).l4.U0.f(), "Participants", new Object[0])), textPaint, gl.M(400.0f), alignment, 1.0f, 0.0f, false);
        String M03 = sc6.M0(2131742866, null);
        db5 db5Var = new db5(this, kc5Var.getContext(), dd2Var, kc5Var, textPaint, staticLayout2, textPaint2, M03, textPaint2.measureText(M03), staticLayout, ha5Var, M0, textPaint.measureText(M0));
        this.a = db5Var;
        RendererCommon.ScalingType scalingType = RendererCommon.ScalingType.SCALE_ASPECT_FIT;
        zoc zocVar = db5Var.d;
        zocVar.setScalingType(scalingType);
        this.y = kc5Var;
        this.H = ha5Var;
        zocVar.b(VideoCapturerDevice.getEglBase().getEglBaseContext(), new eb5(this));
        TextureView textureView = db5Var.e;
        if (textureView != null) {
            zocVar.setBackgroundRenderer(textureView);
            if (!zocVar.c.P) {
                textureView.setAlpha(0.0f);
            }
        }
        setClipChildren(false);
        zocVar.setAlpha(0.0f);
        addView(db5Var);
        gb5 gb5Var = new gb5(this, getContext());
        this.b0 = gb5Var;
        addView(gb5Var);
        qoa qoaVar = new qoa(kc5Var.getContext());
        this.M = qoaVar;
        qoaVar.setTextSize(13);
        qoaVar.setTextColor(en2.o(-1, 229));
        qoaVar.setTypeface(gl.o());
        qoaVar.setFullTextMaxLines(1);
        qoaVar.setBuildFullLayout(true);
        FrameLayout frameLayout = new FrameLayout(kc5Var.getContext());
        this.K = frameLayout;
        frameLayout.addView(qoaVar, que.d(-1, -2.0f, 19, 32.0f, 0.0f, 8.0f, 0.0f));
        addView(frameLayout, que.c(32.0f, -1));
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(gl.M(2.0f));
        paint.setColor(pqb.w0(null, pqb.hh, false));
        frameLayout.setClipChildren(false);
        ?? imageView = new ImageView(kc5Var.getContext());
        this.U = imageView;
        addView((View) imageView, que.d(24, 24.0f, 0, 4.0f, 6.0f, 4.0f, 0.0f));
        ImageView imageView2 = new ImageView(kc5Var.getContext());
        this.V = imageView2;
        addView(imageView2, que.d(24, 24.0f, 0, 4.0f, 6.0f, 4.0f, 0.0f));
        imageView2.setPadding(gl.M(4.0f), gl.M(4.0f), gl.M(4.0f), gl.M(4.0f));
        imageView2.setImageDrawable(kc5Var.getContext().getDrawable(2131232832));
        imageView2.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.MULTIPLY));
        int M2 = gl.M(19.0f);
        int o = en2.o(-1, 100);
        hf0 i0 = pqb.i0(M2, M2, M2, M2, 0, o, o);
        fx0 fx0Var = new fx0((byte) 3, kc5Var.getContext(), this);
        this.O = fx0Var;
        fx0Var.setText(sc6.M0(2131742864, null));
        fx0Var.setTextSize(1, 15.0f);
        fx0Var.setTypeface(gl.o());
        fx0Var.setPadding(gl.M(21.0f), 0, gl.M(21.0f), 0);
        fx0Var.setTextColor(-1);
        fx0Var.setBackground(i0);
        fx0Var.setGravity(17);
        fx0Var.setOnClickListener(new vh3(this, (byte) 28));
        addView(fx0Var, que.e(-2, 38, 51));
    }

    public static hb5 c(ArrayList arrayList, d85 d85Var, oa5 oa5Var, ma5 ma5Var, oa5 oa5Var2, ed2 ed2Var, dd2 dd2Var, ha5 ha5Var) {
        hb5 hb5Var;
        int i = 0;
        while (true) {
            if (i < arrayList.size()) {
                if (ed2Var.equals(((hb5) arrayList.get(i)).x)) {
                    hb5Var = (hb5) arrayList.get(i);
                    break;
                }
                i++;
            } else {
                hb5Var = null;
                break;
            }
        }
        if (hb5Var == null) {
            hb5Var = new hb5(d85Var, dd2Var, ha5Var);
        }
        if (oa5Var != null) {
            hb5Var.setPrimaryView(oa5Var);
        }
        if (ma5Var != null) {
            hb5Var.setSecondaryView(ma5Var);
        }
        if (oa5Var2 != null) {
            hb5Var.setTabletGridView(oa5Var2);
        }
        return hb5Var;
    }

    @Override
    public final void a() {
        invalidate();
        k(true);
        gb5 gb5Var = this.b0;
        if (gb5Var.getVisibility() == 0) {
            gb5Var.a(true);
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
                ed2 ed2Var = this.x;
                sharedInstance.removeRemoteSink(ed2Var.a, ed2Var.b);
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
            ed2 ed2Var = this.x;
            boolean z = ed2Var.b;
            TLRPC.GroupCallParticipant groupCallParticipant = ed2Var.a;
            if (z) {
                str = groupCallParticipant.presentationEndpoint;
            } else {
                str = groupCallParticipant.videoEndpoint;
            }
            Bitmap bitmap = (Bitmap) hashMap.get(str);
            this.q0 = bitmap;
            this.a.setThumb(bitmap);
            if (this.q0 == null) {
                long B1 = y57.B1(this.x.a.peer);
                ed2 ed2Var2 = this.x;
                boolean z2 = ed2Var2.a.self;
                ImageReceiver imageReceiver = this.l0;
                if (z2 && ed2Var2.b) {
                    imageReceiver.g0(new pi7(-14602694, -13935795, -14395293, -14203560, true, false));
                    return;
                }
                int i = (B1 > 0L ? 1 : (B1 == 0L ? 0 : -1));
                int i2 = this.L;
                if (i > 0) {
                    TLRPC.User X1 = ce7.s1(i2).X1(Long.valueOf(B1));
                    io5 l = io5.l(i2, 1, X1);
                    if (X1 != null) {
                        f2 = rb0.c(X1.id);
                    } else {
                        f2 = en2.f(0.2f, -16777216, -1);
                    }
                    imageReceiver.d0(l, "50_50_b", new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{en2.f(0.2f, f2, -16777216), en2.f(0.4f, f2, -16777216)}), null, X1, 0);
                    return;
                }
                TLRPC.Chat M0 = ce7.s1(i2).M0(Long.valueOf(-B1));
                io5 a = io5.a(1, M0);
                if (M0 != null) {
                    f = rb0.c(M0.id);
                } else {
                    f = en2.f(0.2f, -16777216, -1);
                }
                imageReceiver.d0(a, "50_50_b", new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{en2.f(0.2f, f, -16777216), en2.f(0.4f, f, -16777216)}), null, M0, 0);
            }
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float M;
        boolean z = this.w;
        kc5 kc5Var = this.y;
        db5 db5Var = this.a;
        if (z) {
            float y = (db5Var.getY() + db5Var.getMeasuredHeight()) - db5Var.O;
            FrameLayout frameLayout = this.K;
            float measuredHeight = (y - frameLayout.getMeasuredHeight()) + this.p0;
            boolean z2 = this.h;
            m49 m49Var = this.U;
            if (!z2 && !this.f) {
                if (!this.b && !this.r) {
                    if (this.d != null) {
                        frameLayout.setAlpha(1.0f - kc5Var.c);
                        m49Var.setAlpha(1.0f - kc5Var.c);
                    } else {
                        frameLayout.setAlpha(1.0f);
                        m49Var.setAlpha(1.0f);
                    }
                } else {
                    if (!ha5.u5 && !ha5.v5) {
                        measuredHeight = uv6.B(1.0f, kc5Var.a0, gl.M(90.0f) * kc5Var.c, measuredHeight);
                    }
                    frameLayout.setAlpha(1.0f);
                    m49Var.setAlpha(1.0f);
                }
            } else {
                frameLayout.setAlpha(1.0f - kc5Var.n);
                m49Var.setAlpha(1.0f - kc5Var.n);
            }
            boolean z3 = this.b;
            qoa qoaVar = this.M;
            if (!z3 && !this.r) {
                qoaVar.setFullAlpha(0.0f);
            } else {
                qoaVar.setFullAlpha(kc5Var.c);
            }
            m49Var.setTranslationX(frameLayout.getX());
            m49Var.setTranslationY(measuredHeight - gl.M(2.0f));
            ImageView imageView = this.V;
            if (imageView.getVisibility() == 0) {
                imageView.setTranslationX((db5Var.getMeasuredWidth() - (db5Var.P * 2.0f)) - gl.M(32.0f));
                imageView.setTranslationY(measuredHeight - gl.M(2.0f));
                imageView.setAlpha(Math.min(1.0f - kc5Var.c, 1.0f - kc5Var.n));
            }
            frameLayout.setTranslationY(measuredHeight);
            if (this.y0) {
                M = 0.0f;
            } else {
                M = gl.M(6.0f) * kc5Var.c;
            }
            frameLayout.setTranslationX(M);
        }
        super.dispatchDraw(canvas);
        if (this.w) {
            pc5 pc5Var = this.n0;
            if (pc5Var != null) {
                boolean z4 = pc5Var.e;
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
            float f5 = (1.0f - kc5Var.n) * (1.0f - kc5Var.c) * f4;
            if (f4 > 0.0f) {
                int i = (int) (f5 * 255.0f);
                Paint paint = this.T;
                paint.setAlpha(i);
                float max = (Math.max(0.0f, 1.0f - (Math.abs(this.p0) / gl.M(300.0f))) * 0.1f) + 0.9f;
                canvas.save();
                RectF rectF = gl.P;
                rectF.set(db5Var.getX() + db5Var.P, db5Var.getY() + db5Var.O, (db5Var.getX() + db5Var.getMeasuredWidth()) - db5Var.P, (db5Var.getY() + db5Var.getMeasuredHeight()) - db5Var.O);
                canvas.scale(max, max, rectF.centerX(), rectF.centerY());
                canvas.translate(0.0f, this.p0);
                float f6 = db5Var.b;
                canvas.drawRoundRect(rectF, f6, f6, paint);
                canvas.restore();
            }
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (this.o0 && (view == this.a || view == this.b0)) {
            float max = (Math.max(0.0f, 1.0f - (Math.abs(this.p0) / gl.M(300.0f))) * 0.1f) + 0.9f;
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
        pc5 pc5Var = this.n0;
        if (pc5Var != null) {
            this.H.l4.add(pc5Var);
            this.n0.b();
            pc5 pc5Var2 = this.n0;
            pc5Var2.c = null;
            pc5Var2.c(false);
        }
        this.n0 = null;
    }

    public final void f() {
        if (this.x != null && this.a.d.getMeasuredHeight() != 0 && this.a.d.getMeasuredWidth() != 0) {
            b15 b15Var = new b15(this, (byte) 7);
            qpb qpbVar = this.a.d.c;
            synchronized (qpbVar.c) {
                try {
                    d1 d1Var = qpbVar.d;
                    if (d1Var != null) {
                        d1Var.post(new fmc(qpbVar, b15Var, (byte) 1));
                    }
                } catch (Exception e) {
                    yc4.g(e, true);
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
        long B1 = y57.B1(this.x.a.peer);
        boolean D = fg3.D(B1);
        int i = pdc.t0;
        if (D) {
            return cec.r(ce7.s1(k5.a(i).a).X1(Long.valueOf(B1)));
        }
        return ce7.s1(k5.a(i).a).M0(Long.valueOf(-B1)).title;
    }

    public oa5 getPrimaryView() {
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
        oa5 oa5Var = this.c;
        if (oa5Var != null) {
            oa5Var.invalidate();
            ha5 ha5Var = this.H;
            if (ha5Var.M4 == this.c) {
                ha5Var.b.invalidate();
            }
        }
        ma5 ma5Var = this.d;
        if (ma5Var != null) {
            ma5Var.invalidate();
            if (this.d.getParent() != null) {
                ((View) this.d.getParent()).invalidate();
            }
        }
        if (getParent() != null) {
            ((View) getParent()).invalidate();
        }
    }

    public final void j(boolean r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hb5.j(boolean):void");
    }

    public final void k(boolean r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hb5.k(boolean):void");
    }

    public final void l(int i) {
        int measuredWidth = this.y.getMeasuredWidth() - gl.M(6.0f);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hb5.onMeasure(int, int):void");
    }

    public void setAmplitude(double r2) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hb5.setAmplitude(double):void");
    }

    public void setPrimaryView(oa5 oa5Var) {
        if (this.c != oa5Var) {
            this.c = oa5Var;
            this.R = true;
            j(true);
        }
    }

    public void setSecondaryView(ma5 ma5Var) {
        if (this.d != ma5Var) {
            this.d = ma5Var;
            this.R = true;
            j(true);
        }
    }

    public void setTabletGridView(oa5 oa5Var) {
        if (this.e != oa5Var) {
            this.e = oa5Var;
            j(true);
        }
    }

    @Override
    public void setVisibility(int i) {
        super.setVisibility(i);
    }
}

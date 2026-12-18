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
public final class rl5 extends FrameLayout implements wm5 {
    public ImageView A0;
    public boolean B0;
    public final Rect C0;
    public hm7 D0;
    public int E0;
    public int F0;
    public int G0;
    public final Paint H;
    public ValueAnimator H0;
    public boolean I;
    public int I0;
    public final bg2 J;
    public int J0;
    public final rk5 K;
    public ValueAnimator K0;
    public boolean L;
    public boolean L0;
    public float M;
    public final FrameLayout N;
    public final int O;
    public final t3b P;
    public int Q;
    public final bz0 R;
    public boolean S;
    public boolean T;
    public boolean U;
    public float V;
    public final Paint W;
    public final nl5 a;
    public final ei9 a0;
    public boolean b;
    public final ImageView b0;
    public yk5 c;
    public boolean c0;
    public wk5 d;
    public float d0;
    public yk5 e;
    public final ql5 e0;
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
    public xm5 q0;
    public boolean r;
    public boolean r0;
    public boolean s;
    public float s0;
    public Bitmap t0;
    public Paint u0;
    public boolean v0;
    public boolean w;
    public float w0;
    public cg2 x;
    public final a83 x0;
    public final sm5 y;
    public final Drawable y0;
    public float z0;

    public rl5(sm5 sm5Var, bg2 bg2Var, rk5 rk5Var) {
        super(sm5Var.getContext());
        this.H = new Paint(1);
        Paint paint = new Paint(1);
        this.W = paint;
        this.d0 = 1.0f;
        this.o0 = new ImageReceiver(null);
        this.p0 = new ArrayList();
        this.C0 = new Rect();
        this.J = bg2Var;
        int i = rk5Var.a;
        this.O = i;
        a83 a83Var = new a83(sm5Var.getContext(), 2131230929, -1);
        this.x0 = a83Var;
        a83Var.a(true, false);
        a83Var.i = -cm.M(4.0f);
        a83Var.j = cm.M(6.0f);
        a83Var.k = cm.M(6.0f);
        a83Var.invalidateSelf();
        float O = cm.O(3.4f);
        a83Var.c.setStrokeWidth(O);
        a83Var.d.setStrokeWidth(O * 1.47f);
        this.y0 = sm5Var.getContext().getResources().getDrawable(2131232709).mutate();
        TextPaint textPaint = new TextPaint(1);
        textPaint.setTypeface(cm.o());
        textPaint.setTextSize(cm.M(13.0f));
        textPaint.setColor(-1);
        TextPaint textPaint2 = new TextPaint(1);
        textPaint2.setTypeface(cm.o());
        textPaint2.setTextSize(cm.M(15.0f));
        textPaint2.setColor(-1);
        String M0 = on6.M0(2131742742, null);
        String M02 = on6.M0(2131742739, null);
        int M = cm.M(400.0f);
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        StaticLayout staticLayout = new StaticLayout(M02, textPaint, M, alignment, 1.0f, 0.0f, false);
        StaticLayout staticLayout2 = new StaticLayout(on6.a0("VoipVideoNotAvailable", null, 2131742744, on6.G(ep7.s1(i).q4.W0.f(), "Participants", new Object[0])), textPaint, cm.M(400.0f), alignment, 1.0f, 0.0f, false);
        String M03 = on6.M0(2131742740, null);
        nl5 nl5Var = new nl5(this, sm5Var.getContext(), bg2Var, sm5Var, textPaint, staticLayout2, textPaint2, M03, textPaint2.measureText(M03), staticLayout, rk5Var, M0, textPaint.measureText(M0));
        this.a = nl5Var;
        RendererCommon.ScalingType scalingType = RendererCommon.ScalingType.SCALE_ASPECT_FIT;
        d7d d7dVar = nl5Var.d;
        d7dVar.setScalingType(scalingType);
        this.y = sm5Var;
        this.K = rk5Var;
        d7dVar.b(VideoCapturerDevice.getEglBase().getEglBaseContext(), new ol5(this));
        TextureView textureView = nl5Var.e;
        if (textureView != null) {
            d7dVar.setBackgroundRenderer(textureView);
            if (!d7dVar.c.S) {
                textureView.setAlpha(0.0f);
            }
        }
        setClipChildren(false);
        d7dVar.setAlpha(0.0f);
        addView(nl5Var);
        ql5 ql5Var = new ql5(this, getContext());
        this.e0 = ql5Var;
        addView(ql5Var);
        t3b t3bVar = new t3b(sm5Var.getContext());
        this.P = t3bVar;
        t3bVar.setTextSize(13);
        t3bVar.setTextColor(lq2.o(-1, 229));
        t3bVar.setTypeface(cm.o());
        t3bVar.setFullTextMaxLines(1);
        t3bVar.setBuildFullLayout(true);
        FrameLayout frameLayout = new FrameLayout(sm5Var.getContext());
        this.N = frameLayout;
        frameLayout.addView(t3bVar, zdf.d(-1, -2.0f, 19, 32.0f, 0.0f, 8.0f, 0.0f));
        addView(frameLayout, zdf.c(32.0f, -1));
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(cm.M(2.0f));
        paint.setColor(j6c.v0(null, j6c.Zg, false));
        frameLayout.setClipChildren(false);
        ?? imageView = new ImageView(sm5Var.getContext());
        this.a0 = imageView;
        addView((View) imageView, zdf.d(24, 24.0f, 0, 4.0f, 6.0f, 4.0f, 0.0f));
        ImageView imageView2 = new ImageView(sm5Var.getContext());
        this.b0 = imageView2;
        addView(imageView2, zdf.d(24, 24.0f, 0, 4.0f, 6.0f, 4.0f, 0.0f));
        imageView2.setPadding(cm.M(4.0f), cm.M(4.0f), cm.M(4.0f), cm.M(4.0f));
        imageView2.setImageDrawable(sm5Var.getContext().getDrawable(2131232844));
        imageView2.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.MULTIPLY));
        int M2 = cm.M(19.0f);
        int o = lq2.o(-1, 100);
        w2a g0 = j6c.g0(M2, M2, M2, M2, 0, o, o);
        bz0 bz0Var = new bz0((byte) 4, sm5Var.getContext(), this);
        this.R = bz0Var;
        bz0Var.setText(on6.M0(2131742738, null));
        bz0Var.setTextSize(1, 15.0f);
        bz0Var.setTypeface(cm.o());
        bz0Var.setPadding(cm.M(21.0f), 0, cm.M(21.0f), 0);
        bz0Var.setTextColor(-1);
        bz0Var.setBackground(g0);
        bz0Var.setGravity(17);
        bz0Var.setOnClickListener(new ck5(this, (byte) 1));
        addView(bz0Var, zdf.e(-2, 38, 51));
    }

    public static rl5 c(ArrayList arrayList, mi5 mi5Var, yk5 yk5Var, wk5 wk5Var, yk5 yk5Var2, cg2 cg2Var, bg2 bg2Var, rk5 rk5Var) {
        rl5 rl5Var;
        int i = 0;
        while (true) {
            if (i < arrayList.size()) {
                if (cg2Var.equals(((rl5) arrayList.get(i)).x)) {
                    rl5Var = (rl5) arrayList.get(i);
                    break;
                }
                i++;
            } else {
                rl5Var = null;
                break;
            }
        }
        if (rl5Var == null) {
            rl5Var = new rl5(mi5Var, bg2Var, rk5Var);
        }
        if (yk5Var != null) {
            rl5Var.setPrimaryView(yk5Var);
        }
        if (wk5Var != null) {
            rl5Var.setSecondaryView(wk5Var);
        }
        if (yk5Var2 != null) {
            rl5Var.setTabletGridView(yk5Var2);
        }
        return rl5Var;
    }

    @Override
    public final void a() {
        invalidate();
        k(true);
        ql5 ql5Var = this.e0;
        if (ql5Var.getVisibility() == 0) {
            ql5Var.a(true);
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
                cg2 cg2Var = this.x;
                sharedInstance.removeRemoteSink(cg2Var.a, cg2Var.b);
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
            cg2 cg2Var = this.x;
            boolean z = cg2Var.b;
            TLRPC.GroupCallParticipant groupCallParticipant = cg2Var.a;
            if (z) {
                str = groupCallParticipant.presentationEndpoint;
            } else {
                str = groupCallParticipant.videoEndpoint;
            }
            Bitmap bitmap = (Bitmap) hashMap.get(str);
            this.t0 = bitmap;
            this.a.setThumb(bitmap);
            if (this.t0 == null) {
                long C1 = ug7.C1(this.x.a.peer);
                cg2 cg2Var2 = this.x;
                boolean z2 = cg2Var2.a.self;
                ImageReceiver imageReceiver = this.o0;
                if (z2 && cg2Var2.b) {
                    imageReceiver.f0(new rt7(false, -14602694, -13935795, -14395293, -14203560));
                    return;
                }
                int i = (C1 > 0L ? 1 : (C1 == 0L ? 0 : -1));
                int i2 = this.O;
                if (i > 0) {
                    TLRPC.User X1 = ep7.s1(i2).X1(Long.valueOf(C1));
                    qy5 l = qy5.l(i2, 1, X1);
                    if (X1 != null) {
                        f2 = ld0.c(X1.id);
                    } else {
                        f2 = lq2.f(0.2f, -16777216, -1);
                    }
                    imageReceiver.c0(l, "50_50_b", new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{lq2.f(0.2f, f2, -16777216), lq2.f(0.4f, f2, -16777216)}), null, X1, 0);
                    return;
                }
                TLRPC.Chat M0 = ep7.s1(i2).M0(Long.valueOf(-C1));
                qy5 a = qy5.a(1, M0);
                if (M0 != null) {
                    f = ld0.c(M0.id);
                } else {
                    f = lq2.f(0.2f, -16777216, -1);
                }
                imageReceiver.c0(a, "50_50_b", new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{lq2.f(0.2f, f, -16777216), lq2.f(0.4f, f, -16777216)}), null, M0, 0);
            }
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float M;
        boolean z = this.w;
        sm5 sm5Var = this.y;
        nl5 nl5Var = this.a;
        if (z) {
            float y = (nl5Var.getY() + nl5Var.getMeasuredHeight()) - nl5Var.R;
            FrameLayout frameLayout = this.N;
            float measuredHeight = (y - frameLayout.getMeasuredHeight()) + this.s0;
            boolean z2 = this.h;
            ei9 ei9Var = this.a0;
            if (!z2 && !this.f) {
                if (!this.b && !this.r) {
                    if (this.d != null) {
                        frameLayout.setAlpha(1.0f - sm5Var.c);
                        ei9Var.setAlpha(1.0f - sm5Var.c);
                    } else {
                        frameLayout.setAlpha(1.0f);
                        ei9Var.setAlpha(1.0f);
                    }
                } else {
                    if (!rk5.t5 && !rk5.u5) {
                        measuredHeight = le9.e(1.0f, sm5Var.d0, cm.M(90.0f) * sm5Var.c, measuredHeight);
                    }
                    frameLayout.setAlpha(1.0f);
                    ei9Var.setAlpha(1.0f);
                }
            } else {
                frameLayout.setAlpha(1.0f - sm5Var.n);
                ei9Var.setAlpha(1.0f - sm5Var.n);
            }
            boolean z3 = this.b;
            t3b t3bVar = this.P;
            if (!z3 && !this.r) {
                t3bVar.setFullAlpha(0.0f);
            } else {
                t3bVar.setFullAlpha(sm5Var.c);
            }
            ei9Var.setTranslationX(frameLayout.getX());
            ei9Var.setTranslationY(measuredHeight - cm.M(2.0f));
            ImageView imageView = this.b0;
            if (imageView.getVisibility() == 0) {
                imageView.setTranslationX((nl5Var.getMeasuredWidth() - (nl5Var.S * 2.0f)) - cm.M(32.0f));
                imageView.setTranslationY(measuredHeight - cm.M(2.0f));
                imageView.setAlpha(Math.min(1.0f - sm5Var.c, 1.0f - sm5Var.n));
            }
            frameLayout.setTranslationY(measuredHeight);
            if (this.B0) {
                M = 0.0f;
            } else {
                M = cm.M(6.0f) * sm5Var.c;
            }
            frameLayout.setTranslationX(M);
        }
        super.dispatchDraw(canvas);
        if (this.w) {
            xm5 xm5Var = this.q0;
            if (xm5Var != null) {
                boolean z4 = xm5Var.e;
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
            float f5 = (1.0f - sm5Var.n) * (1.0f - sm5Var.c) * f4;
            if (f4 > 0.0f) {
                int i = (int) (f5 * 255.0f);
                Paint paint = this.W;
                paint.setAlpha(i);
                float max = (Math.max(0.0f, 1.0f - (Math.abs(this.s0) / cm.M(300.0f))) * 0.1f) + 0.9f;
                canvas.save();
                RectF rectF = cm.P;
                rectF.set(nl5Var.getX() + nl5Var.S, nl5Var.getY() + nl5Var.R, (nl5Var.getX() + nl5Var.getMeasuredWidth()) - nl5Var.S, (nl5Var.getY() + nl5Var.getMeasuredHeight()) - nl5Var.R);
                canvas.scale(max, max, rectF.centerX(), rectF.centerY());
                canvas.translate(0.0f, this.s0);
                float f6 = nl5Var.b;
                canvas.drawRoundRect(rectF, f6, f6, paint);
                canvas.restore();
            }
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (this.r0 && (view == this.a || view == this.e0)) {
            float max = (Math.max(0.0f, 1.0f - (Math.abs(this.s0) / cm.M(300.0f))) * 0.1f) + 0.9f;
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
        xm5 xm5Var = this.q0;
        if (xm5Var != null) {
            this.K.k4.add(xm5Var);
            this.q0.b();
            xm5 xm5Var2 = this.q0;
            xm5Var2.c = null;
            xm5Var2.c(false);
        }
        this.q0 = null;
    }

    public final void f() {
        if (this.x != null && this.a.d.getMeasuredHeight() != 0 && this.a.d.getMeasuredWidth() != 0) {
            qa5 qa5Var = new qa5(this, (byte) 7);
            k5c k5cVar = this.a.d.c;
            synchronized (k5cVar.c) {
                try {
                    c1 c1Var = k5cVar.d;
                    if (c1Var != null) {
                        c1Var.post(new gyc(k5cVar, qa5Var, (byte) 16));
                    }
                } catch (Exception e) {
                    pj4.g(e, true);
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
        long C1 = ug7.C1(this.x.a.peer);
        boolean D = gl3.D(C1);
        int i = ztc.w0;
        if (D) {
            return muc.r(ep7.s1(k5.a(i).a).X1(Long.valueOf(C1)));
        }
        return ep7.s1(k5.a(i).a).M0(Long.valueOf(-C1)).title;
    }

    public yk5 getPrimaryView() {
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
        yk5 yk5Var = this.c;
        if (yk5Var != null) {
            yk5Var.invalidate();
            rk5 rk5Var = this.K;
            if (rk5Var.L4 == this.c) {
                rk5Var.b.invalidate();
            }
        }
        wk5 wk5Var = this.d;
        if (wk5Var != null) {
            wk5Var.invalidate();
            if (this.d.getParent() != null) {
                ((View) this.d.getParent()).invalidate();
            }
        }
        if (getParent() != null) {
            ((View) getParent()).invalidate();
        }
    }

    public final void j(boolean r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rl5.j(boolean):void");
    }

    public final void k(boolean r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rl5.k(boolean):void");
    }

    public final void l(int i) {
        int measuredWidth = this.y.getMeasuredWidth() - cm.M(6.0f);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rl5.onMeasure(int, int):void");
    }

    public void setAmplitude(double r2) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rl5.setAmplitude(double):void");
    }

    public void setPrimaryView(yk5 yk5Var) {
        if (this.c != yk5Var) {
            this.c = yk5Var;
            this.U = true;
            j(true);
        }
    }

    public void setSecondaryView(wk5 wk5Var) {
        if (this.d != wk5Var) {
            this.d = wk5Var;
            this.U = true;
            j(true);
        }
    }

    public void setTabletGridView(yk5 yk5Var) {
        if (this.e != yk5Var) {
            this.e = yk5Var;
            j(true);
        }
    }

    @Override
    public void setVisibility(int i) {
        super.setVisibility(i);
    }
}

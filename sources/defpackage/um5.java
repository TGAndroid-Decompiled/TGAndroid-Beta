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
public final class um5 extends FrameLayout implements zn5 {
    public ImageView A0;
    public boolean B0;
    public final Rect C0;
    public jn7 D0;
    public int E0;
    public int F0;
    public int G0;
    public final Paint H;
    public ValueAnimator H0;
    public boolean I;
    public int I0;
    public final dh2 J;
    public int J0;
    public final ul5 K;
    public ValueAnimator K0;
    public boolean L;
    public boolean L0;
    public float M;
    public final FrameLayout N;
    public final int O;
    public final q4b P;
    public int Q;
    public final zz0 R;
    public boolean S;
    public boolean T;
    public boolean U;
    public float V;
    public final Paint W;
    public final qm5 a;
    public final yi9 a0;
    public boolean b;
    public final ImageView b0;
    public bm5 c;
    public boolean c0;
    public zl5 d;
    public float d0;
    public bm5 e;
    public final tm5 e0;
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
    public ao5 q0;
    public boolean r;
    public boolean r0;
    public boolean s;
    public float s0;
    public Bitmap t0;
    public Paint u0;
    public boolean v0;
    public boolean w;
    public float w0;
    public eh2 x;
    public final c93 x0;
    public final vn5 y;
    public final Drawable y0;
    public float z0;

    public um5(vn5 vn5Var, dh2 dh2Var, ul5 ul5Var) {
        super(vn5Var.getContext());
        this.H = new Paint(1);
        Paint paint = new Paint(1);
        this.W = paint;
        this.d0 = 1.0f;
        this.o0 = new ImageReceiver(null);
        this.p0 = new ArrayList();
        this.C0 = new Rect();
        this.J = dh2Var;
        int i = ul5Var.a;
        this.O = i;
        c93 c93Var = new c93(vn5Var.getContext(), 2131230930);
        this.x0 = c93Var;
        c93Var.a(true, false);
        c93Var.i = -cn.M(4.0f);
        c93Var.j = cn.M(6.0f);
        c93Var.k = cn.M(6.0f);
        c93Var.invalidateSelf();
        float O = cn.O(3.4f);
        c93Var.c.setStrokeWidth(O);
        c93Var.d.setStrokeWidth(O * 1.47f);
        this.y0 = vn5Var.getContext().getResources().getDrawable(2131232710).mutate();
        TextPaint textPaint = new TextPaint(1);
        textPaint.setTypeface(cn.o());
        textPaint.setTextSize(cn.M(13.0f));
        textPaint.setColor(-1);
        TextPaint textPaint2 = new TextPaint(1);
        textPaint2.setTypeface(cn.o());
        textPaint2.setTextSize(cn.M(15.0f));
        textPaint2.setColor(-1);
        String M0 = uo6.M0(2131742669, null);
        String M02 = uo6.M0(2131742666, null);
        int M = cn.M(400.0f);
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        StaticLayout staticLayout = new StaticLayout(M02, textPaint, M, alignment, 1.0f, 0.0f, false);
        StaticLayout staticLayout2 = new StaticLayout(uo6.a0("VoipVideoNotAvailable", null, 2131742671, uo6.G(cq7.w1(i).r4.b1.f(), "Participants", new Object[0])), textPaint, cn.M(400.0f), alignment, 1.0f, 0.0f, false);
        String M03 = uo6.M0(2131742667, null);
        qm5 qm5Var = new qm5(this, vn5Var.getContext(), dh2Var, vn5Var, textPaint, staticLayout2, textPaint2, M03, textPaint2.measureText(M03), staticLayout, ul5Var, M0, textPaint.measureText(M0));
        this.a = qm5Var;
        RendererCommon.ScalingType scalingType = RendererCommon.ScalingType.SCALE_ASPECT_FIT;
        d8d d8dVar = qm5Var.d;
        d8dVar.setScalingType(scalingType);
        this.y = vn5Var;
        this.K = ul5Var;
        d8dVar.b(VideoCapturerDevice.getEglBase().getEglBaseContext(), new rm5(this));
        TextureView textureView = qm5Var.e;
        if (textureView != null) {
            d8dVar.setBackgroundRenderer(textureView);
            if (!d8dVar.c.S) {
                textureView.setAlpha(0.0f);
            }
        }
        setClipChildren(false);
        d8dVar.setAlpha(0.0f);
        addView(qm5Var);
        tm5 tm5Var = new tm5(this, getContext());
        this.e0 = tm5Var;
        addView(tm5Var);
        q4b q4bVar = new q4b(vn5Var.getContext());
        this.P = q4bVar;
        q4bVar.setTextSize(13);
        q4bVar.setTextColor(mr2.p(-1, 229));
        q4bVar.setTypeface(cn.o());
        q4bVar.setFullTextMaxLines(1);
        q4bVar.setBuildFullLayout(true);
        FrameLayout frameLayout = new FrameLayout(vn5Var.getContext());
        this.N = frameLayout;
        frameLayout.addView(q4bVar, eff.d(-1, -2.0f, 19, 32.0f, 0.0f, 8.0f, 0.0f));
        addView(frameLayout, eff.c(32.0f, -1));
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(cn.M(2.0f));
        paint.setColor(d7c.v0(null, d7c.Zg, false));
        frameLayout.setClipChildren(false);
        ?? imageView = new ImageView(vn5Var.getContext());
        this.a0 = imageView;
        addView((View) imageView, eff.d(24, 24.0f, 0, 4.0f, 6.0f, 4.0f, 0.0f));
        ImageView imageView2 = new ImageView(vn5Var.getContext());
        this.b0 = imageView2;
        addView(imageView2, eff.d(24, 24.0f, 0, 4.0f, 6.0f, 4.0f, 0.0f));
        imageView2.setPadding(cn.M(4.0f), cn.M(4.0f), cn.M(4.0f), cn.M(4.0f));
        imageView2.setImageDrawable(vn5Var.getContext().getDrawable(2131232845));
        imageView2.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.MULTIPLY));
        int M2 = cn.M(19.0f);
        int p = mr2.p(-1, 100);
        k3a h0 = d7c.h0(M2, M2, M2, M2, 0, p, p);
        zz0 zz0Var = new zz0((byte) 4, vn5Var.getContext(), this);
        this.R = zz0Var;
        zz0Var.setText(uo6.M0(2131742665, null));
        zz0Var.setTextSize(1, 15.0f);
        zz0Var.setTypeface(cn.o());
        zz0Var.setPadding(cn.M(21.0f), 0, cn.M(21.0f), 0);
        zz0Var.setTextColor(-1);
        zz0Var.setBackground(h0);
        zz0Var.setGravity(17);
        zz0Var.setOnClickListener(new w75(this, (byte) 3));
        addView(zz0Var, eff.e(-2, 38, 51));
    }

    public static um5 c(ArrayList arrayList, pj5 pj5Var, bm5 bm5Var, zl5 zl5Var, bm5 bm5Var2, eh2 eh2Var, dh2 dh2Var, ul5 ul5Var) {
        um5 um5Var;
        int i = 0;
        while (true) {
            if (i < arrayList.size()) {
                if (eh2Var.equals(((um5) arrayList.get(i)).x)) {
                    um5Var = (um5) arrayList.get(i);
                    break;
                }
                i++;
            } else {
                um5Var = null;
                break;
            }
        }
        if (um5Var == null) {
            um5Var = new um5(pj5Var, dh2Var, ul5Var);
        }
        if (bm5Var != null) {
            um5Var.setPrimaryView(bm5Var);
        }
        if (zl5Var != null) {
            um5Var.setSecondaryView(zl5Var);
        }
        if (bm5Var2 != null) {
            um5Var.setTabletGridView(bm5Var2);
        }
        return um5Var;
    }

    @Override
    public final void a() {
        invalidate();
        k(true);
        tm5 tm5Var = this.e0;
        if (tm5Var.getVisibility() == 0) {
            tm5Var.a(true);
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
                eh2 eh2Var = this.x;
                sharedInstance.removeRemoteSink(eh2Var.a, eh2Var.b);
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
            eh2 eh2Var = this.x;
            boolean z = eh2Var.b;
            TLRPC.GroupCallParticipant groupCallParticipant = eh2Var.a;
            if (z) {
                str = groupCallParticipant.presentationEndpoint;
            } else {
                str = groupCallParticipant.videoEndpoint;
            }
            Bitmap bitmap = (Bitmap) hashMap.get(str);
            this.t0 = bitmap;
            this.a.setThumb(bitmap);
            if (this.t0 == null) {
                long F1 = qh7.F1(this.x.a.peer);
                eh2 eh2Var2 = this.x;
                boolean z2 = eh2Var2.a.self;
                ImageReceiver imageReceiver = this.o0;
                if (z2 && eh2Var2.b) {
                    imageReceiver.f0(new pu7(false, -14602694, -13935795, -14395293, -14203560));
                    return;
                }
                int i = (F1 > 0L ? 1 : (F1 == 0L ? 0 : -1));
                int i2 = this.O;
                if (i > 0) {
                    TLRPC.User b2 = cq7.w1(i2).b2(Long.valueOf(F1));
                    tz5 l = tz5.l(i2, 1, b2);
                    if (b2 != null) {
                        f2 = le0.c(b2.id);
                    } else {
                        f2 = mr2.f(0.2f, -16777216, -1);
                    }
                    imageReceiver.c0(l, "50_50_b", new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{mr2.f(0.2f, f2, -16777216), mr2.f(0.4f, f2, -16777216)}), null, b2, 0);
                    return;
                }
                TLRPC.Chat O0 = cq7.w1(i2).O0(Long.valueOf(-F1));
                tz5 a = tz5.a(1, O0);
                if (O0 != null) {
                    f = le0.c(O0.id);
                } else {
                    f = mr2.f(0.2f, -16777216, -1);
                }
                imageReceiver.c0(a, "50_50_b", new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{mr2.f(0.2f, f, -16777216), mr2.f(0.4f, f, -16777216)}), null, O0, 0);
            }
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float M;
        boolean z = this.w;
        vn5 vn5Var = this.y;
        qm5 qm5Var = this.a;
        if (z) {
            float y = (qm5Var.getY() + qm5Var.getMeasuredHeight()) - qm5Var.R;
            FrameLayout frameLayout = this.N;
            float measuredHeight = (y - frameLayout.getMeasuredHeight()) + this.s0;
            boolean z2 = this.h;
            yi9 yi9Var = this.a0;
            if (!z2 && !this.f) {
                if (!this.b && !this.r) {
                    if (this.d != null) {
                        frameLayout.setAlpha(1.0f - vn5Var.c);
                        yi9Var.setAlpha(1.0f - vn5Var.c);
                    } else {
                        frameLayout.setAlpha(1.0f);
                        yi9Var.setAlpha(1.0f);
                    }
                } else {
                    if (!ul5.t5 && !ul5.u5) {
                        measuredHeight = hd9.d(1.0f, vn5Var.d0, cn.M(90.0f) * vn5Var.c, measuredHeight);
                    }
                    frameLayout.setAlpha(1.0f);
                    yi9Var.setAlpha(1.0f);
                }
            } else {
                frameLayout.setAlpha(1.0f - vn5Var.n);
                yi9Var.setAlpha(1.0f - vn5Var.n);
            }
            boolean z3 = this.b;
            q4b q4bVar = this.P;
            if (!z3 && !this.r) {
                q4bVar.setFullAlpha(0.0f);
            } else {
                q4bVar.setFullAlpha(vn5Var.c);
            }
            yi9Var.setTranslationX(frameLayout.getX());
            yi9Var.setTranslationY(measuredHeight - cn.M(2.0f));
            ImageView imageView = this.b0;
            if (imageView.getVisibility() == 0) {
                imageView.setTranslationX((qm5Var.getMeasuredWidth() - (qm5Var.S * 2.0f)) - cn.M(32.0f));
                imageView.setTranslationY(measuredHeight - cn.M(2.0f));
                imageView.setAlpha(Math.min(1.0f - vn5Var.c, 1.0f - vn5Var.n));
            }
            frameLayout.setTranslationY(measuredHeight);
            if (this.B0) {
                M = 0.0f;
            } else {
                M = cn.M(6.0f) * vn5Var.c;
            }
            frameLayout.setTranslationX(M);
        }
        super.dispatchDraw(canvas);
        if (this.w) {
            ao5 ao5Var = this.q0;
            if (ao5Var != null) {
                boolean z4 = ao5Var.e;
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
            float f5 = (1.0f - vn5Var.n) * (1.0f - vn5Var.c) * f4;
            if (f4 > 0.0f) {
                int i = (int) (f5 * 255.0f);
                Paint paint = this.W;
                paint.setAlpha(i);
                float max = (Math.max(0.0f, 1.0f - (Math.abs(this.s0) / cn.M(300.0f))) * 0.1f) + 0.9f;
                canvas.save();
                RectF rectF = cn.P;
                rectF.set(qm5Var.getX() + qm5Var.S, qm5Var.getY() + qm5Var.R, (qm5Var.getX() + qm5Var.getMeasuredWidth()) - qm5Var.S, (qm5Var.getY() + qm5Var.getMeasuredHeight()) - qm5Var.R);
                canvas.scale(max, max, rectF.centerX(), rectF.centerY());
                canvas.translate(0.0f, this.s0);
                float f6 = qm5Var.b;
                canvas.drawRoundRect(rectF, f6, f6, paint);
                canvas.restore();
            }
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (this.r0 && (view == this.a || view == this.e0)) {
            float max = (Math.max(0.0f, 1.0f - (Math.abs(this.s0) / cn.M(300.0f))) * 0.1f) + 0.9f;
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
        ao5 ao5Var = this.q0;
        if (ao5Var != null) {
            this.K.k4.add(ao5Var);
            this.q0.b();
            ao5 ao5Var2 = this.q0;
            ao5Var2.c = null;
            ao5Var2.c(false);
        }
        this.q0 = null;
    }

    public final void f() {
        if (this.x != null && this.a.d.getMeasuredHeight() != 0 && this.a.d.getMeasuredWidth() != 0) {
            w55 w55Var = new w55(this, (byte) 11);
            f6c f6cVar = this.a.d.c;
            synchronized (f6cVar.c) {
                try {
                    c1 c1Var = f6cVar.d;
                    if (c1Var != null) {
                        c1Var.post(new yvc(f6cVar, w55Var, (byte) 24));
                    }
                } catch (Exception e) {
                    rk4.g(e, true);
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
        long F1 = qh7.F1(this.x.a.peer);
        boolean D = im3.D(F1);
        int i = yuc.w0;
        if (D) {
            return lvc.r(cq7.w1(k5.a(i).a).b2(Long.valueOf(F1)));
        }
        return cq7.w1(k5.a(i).a).O0(Long.valueOf(-F1)).title;
    }

    public bm5 getPrimaryView() {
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
        bm5 bm5Var = this.c;
        if (bm5Var != null) {
            bm5Var.invalidate();
            ul5 ul5Var = this.K;
            if (ul5Var.L4 == this.c) {
                ul5Var.b.invalidate();
            }
        }
        zl5 zl5Var = this.d;
        if (zl5Var != null) {
            zl5Var.invalidate();
            if (this.d.getParent() != null) {
                ((View) this.d.getParent()).invalidate();
            }
        }
        if (getParent() != null) {
            ((View) getParent()).invalidate();
        }
    }

    public final void j(boolean r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.um5.j(boolean):void");
    }

    public final void k(boolean r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.um5.k(boolean):void");
    }

    public final void l(int i) {
        int measuredWidth = this.y.getMeasuredWidth() - cn.M(6.0f);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.um5.onMeasure(int, int):void");
    }

    public void setAmplitude(double r2) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.um5.setAmplitude(double):void");
    }

    public void setPrimaryView(bm5 bm5Var) {
        if (this.c != bm5Var) {
            this.c = bm5Var;
            this.U = true;
            j(true);
        }
    }

    public void setSecondaryView(zl5 zl5Var) {
        if (this.d != zl5Var) {
            this.d = zl5Var;
            this.U = true;
            j(true);
        }
    }

    public void setTabletGridView(bm5 bm5Var) {
        if (this.e != bm5Var) {
            this.e = bm5Var;
            j(true);
        }
    }

    @Override
    public void setVisibility(int i) {
        super.setVisibility(i);
    }
}

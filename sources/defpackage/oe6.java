package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.Display;
import android.view.TextureView;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.view.WindowManager;
import android.widget.FrameLayout;
import j$.util.Objects;
import org.telegram.messenger.voip.VideoCapturerDevice;
import org.webrtc.RendererCommon;
import org.webrtc.VideoSink;
public final class oe6 extends FrameLayout implements RendererCommon.RendererEvents, ut7 {
    public long E;
    public f40 F;
    public boolean G;
    public float H;
    public boolean I;
    public int a;
    public final jl3 b;
    public tub c;
    public TextureView d;
    public ue6 e;
    public e91 f;
    public Bitmap h;
    public long n;
    public boolean r;
    public final gf0 s;
    public View w;
    public Runnable x;
    public boolean y;

    public oe6(Context context, int i) {
        super(context);
        this.a = i;
        gf0 gf0Var = new gf0(context);
        this.s = gf0Var;
        gf0Var.setAlpha(0.75f);
        addView(gf0Var, n0f.e(-1, -1, 119));
        jl3 jl3Var = new jl3(context);
        this.b = jl3Var;
        jl3Var.setAlpha(0.0f);
        jl3Var.setVisibility(8);
        addView(jl3Var, n0f.e(-1, -1, 119));
    }

    private void setStreamMode(boolean z) {
        int i;
        int i2;
        int i3;
        View view = this.b;
        if (z) {
            if (this.e == null) {
                int indexOfChild = indexOfChild(view);
                e91 e91Var = new e91(getContext());
                this.f = e91Var;
                addView(e91Var, indexOfChild, n0f.e(-1, -1, 119));
                ue6 ue6Var = new ue6(getContext(), new kt4(this, (byte) 10));
                this.e = ue6Var;
                addView(ue6Var, indexOfChild + 1, n0f.e(-1, -1, 119));
                this.e.setAlpha(0.0f);
            }
        } else if (this.d == null) {
            int indexOfChild2 = indexOfChild(view);
            TextureView textureView = new TextureView(getContext());
            this.d = textureView;
            addView(textureView, indexOfChild2, n0f.e(-1, -1, 119));
            tub tubVar = new tub(getContext());
            this.c = tubVar;
            tubVar.setOpaque(false);
            this.c.setEnableHardwareScaler(true);
            this.c.setIsCamera(true);
            this.c.setRotateTextureWithScreen(true);
            this.c.setScalingType(RendererCommon.ScalingType.SCALE_ASPECT_FIT);
            addView(this.c, indexOfChild2 + 1, n0f.e(-1, -1, 119));
            this.c.setAlpha(1.0f);
            if (isAttachedToWindow()) {
                c();
            }
        }
        ue6 ue6Var2 = this.e;
        int i4 = 8;
        if (ue6Var2 != null) {
            if (z) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            ue6Var2.setVisibility(i2);
            e91 e91Var2 = this.f;
            if (z) {
                i3 = 0;
            } else {
                i3 = 8;
            }
            e91Var2.setVisibility(i3);
        }
        tub tubVar2 = this.c;
        if (tubVar2 == null) {
            tubVar2 = null;
        }
        if (tubVar2 != null) {
            if (z) {
                i = 8;
            } else {
                i = 0;
            }
            tubVar2.setVisibility(i);
            TextureView textureView2 = this.d;
            if (!z) {
                i4 = 0;
            }
            textureView2.setVisibility(i4);
        }
        if (this.r != z) {
            this.r = z;
            this.y = false;
            f(false, false);
            requestLayout();
        }
    }

    public final void a(ne6 ne6Var) {
        if (ne6Var instanceof nx9) {
            setStreamMode(true);
            ((nx9) ne6Var).L(this.e);
        } else if (ne6Var instanceof fx9) {
            setStreamMode(false);
            ((fx9) ne6Var).L(getSink());
        }
    }

    public final void b(View view, int i, int i2) {
        float measuredWidth = view.getMeasuredWidth();
        float f = i;
        float measuredHeight = view.getMeasuredHeight();
        float f2 = i2;
        float max = Math.max(measuredWidth / f, measuredHeight / f2);
        view.setScaleX(max);
        view.setScaleY(max);
        view.setTranslationX((f - (measuredWidth * max)) / 2.0f);
        view.setTranslationY(((f2 - (measuredHeight * max)) / 2.0f) - (this.H / 2.0f));
    }

    public final void c() {
        tub tubVar = this.c;
        if (tubVar != null) {
            tubVar.b(VideoCapturerDevice.getEglBase().getEglBaseContext(), this);
            this.c.setBackgroundRenderer(this.d);
        }
    }

    public final void d(Runnable runnable, boolean z) {
        float f;
        hn3 hn3Var;
        if (this.I == z) {
            return;
        }
        this.I = z;
        jl3 jl3Var = this.b;
        int i = 0;
        jl3Var.setVisibility(0);
        g61 g61Var = (g61) jl3Var.d;
        ViewPropertyAnimator animate = jl3Var.animate();
        if (this.I) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        animate.alpha(f).setInterpolator(n63.h).setDuration(320L).withEndAction(new tic((byte) 23, this, z)).start();
        g61Var.setVisibility((!z || runnable == null) ? 8 : 8);
        if (runnable == null) {
            hn3Var = null;
        } else {
            hn3Var = new hn3(runnable, (byte) 6);
        }
        g61Var.setOnClickListener(hn3Var);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ne6 ne6Var;
        le6 le6Var;
        if (i == yt7.H2) {
            long longValue = ((Long) objArr[0]).longValue();
            f40 f40Var = this.F;
            if (f40Var != null && (ne6Var = (ne6) f40Var.b) != null && ne6Var.j() == longValue) {
                boolean p = ((ne6) this.F.b).p();
                if (((ne6) this.F.b).b()) {
                    ne6 ne6Var2 = (ne6) this.F.b;
                    Objects.requireNonNull(ne6Var2);
                    le6Var = new le6(ne6Var2, (byte) 9);
                } else {
                    le6Var = null;
                }
                d(le6Var, p);
            }
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
    }

    @Override
    public final void draw(Canvas canvas) {
        Bitmap bitmap;
        if (ul.n0) {
            if (this.r) {
                if (this.f != null) {
                    canvas.save();
                    canvas.translate(this.f.getX(), this.f.getY());
                    this.f.draw(canvas);
                    canvas.restore();
                    return;
                }
                return;
            }
            TextureView textureView = this.d;
            if (textureView != null && (bitmap = textureView.getBitmap()) != null) {
                canvas.save();
                canvas.translate(this.d.getX(), this.d.getY());
                canvas.scale((this.d.getScaleX() * this.d.getWidth()) / bitmap.getWidth(), (this.d.getScaleY() * this.d.getHeight()) / bitmap.getHeight());
                canvas.drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
                canvas.restore();
                return;
            }
            return;
        }
        super.draw(canvas);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (ul.n0 && (view instanceof TextureView) && view.getVisibility() == 0) {
            TextureView textureView = (TextureView) view;
            Bitmap bitmap = textureView.getBitmap();
            if (bitmap != null) {
                canvas.save();
                canvas.translate(textureView.getX(), textureView.getY());
                canvas.scale((textureView.getScaleX() * textureView.getWidth()) / bitmap.getWidth(), (textureView.getScaleY() * textureView.getHeight()) / bitmap.getHeight());
                canvas.drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
                canvas.restore();
                return true;
            }
            return true;
        }
        return super.drawChild(canvas, view, j);
    }

    public final void e(long r27, defpackage.f40 r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.oe6.e(long, f40):void");
    }

    public final void f(boolean z, boolean z2) {
        View textureView;
        if ((!z && z2) || (textureView = getTextureView()) == null) {
            return;
        }
        float f = 0.0f;
        if (z2) {
            ViewPropertyAnimator animate = textureView.animate();
            if (z) {
                f = 1.0f;
            }
            er8.t(animate.alpha(f), n63.h, 320L);
            return;
        }
        textureView.animate().cancel();
        if (z) {
            f = 1.0f;
        }
        textureView.setAlpha(f);
    }

    public final void g() {
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        if (isAttachedToWindow() && measuredWidth > 0 && measuredHeight > 0) {
            if (this.r) {
                if (this.e != null) {
                    this.f.setTranslationY((-this.H) / 2.0f);
                    b(this.e, measuredWidth, measuredHeight);
                    return;
                }
                return;
            }
            TextureView textureView = this.d;
            if (textureView != null) {
                tub tubVar = this.c;
                if (tubVar == null) {
                    tubVar = null;
                }
                int measuredWidth2 = textureView.getMeasuredWidth();
                int measuredHeight2 = this.d.getMeasuredHeight();
                this.d.setPivotX(0.0f);
                this.d.setPivotY(0.0f);
                float f = measuredWidth;
                float f2 = measuredWidth2;
                float f3 = measuredHeight;
                float f4 = measuredHeight2;
                float max = Math.max(f / f2, f3 / f4);
                this.d.setScaleX(max);
                this.d.setScaleY(max);
                this.d.setTranslationX((f - (f2 * max)) / 2.0f);
                this.d.setTranslationY(f10.c(f4, max, f3, 2.0f) - (this.H / 2.0f));
                b(tubVar, measuredWidth, measuredHeight);
            }
        }
    }

    public Bitmap getBitmap() {
        TextureView videoTextureView = getVideoTextureView();
        if (videoTextureView != null) {
            return videoTextureView.getBitmap();
        }
        return null;
    }

    public View getPlaceholderView() {
        if (this.w == null) {
            View view = new View(getContext());
            this.w = view;
            addView(view, n0f.g());
        }
        return this.w;
    }

    public VideoSink getSink() {
        setStreamMode(false);
        tub tubVar = this.c;
        if (tubVar != null) {
            return tubVar;
        }
        return null;
    }

    public View getTextureView() {
        if (this.r) {
            return this.e;
        }
        tub tubVar = this.c;
        if (tubVar != null) {
            return tubVar;
        }
        return null;
    }

    public TextureView getVideoTextureView() {
        if (this.r) {
            return this.e;
        }
        return this.c;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        c();
        yt7.f(this.a).b(this, yt7.H2);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.y = false;
        f(false, false);
        tub tubVar = this.c;
        if (tubVar != null) {
            tubVar.e();
        }
        yt7.f(this.a).n(this, yt7.H2);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
    }

    @Override
    public final void onFirstFrameRendered() {
        if (!this.y) {
            f40 f40Var = this.F;
            if (f40Var != null && !f40Var.a) {
                f40Var.a = true;
                f40Var.m();
            }
            this.y = true;
        }
        f(true, true);
        Runnable runnable = this.x;
        if (runnable != null) {
            runnable.run();
            this.x = null;
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5 = i3 - i;
        int i6 = i4 - i2;
        this.s.layout(0, 0, i5, i6);
        this.b.layout(0, 0, i5, i6);
        View view = this.w;
        if (view != null) {
            view.layout(0, 0, i5, i6);
        }
        TextureView textureView = this.d;
        if (textureView != null) {
            textureView.layout(0, 0, textureView.getMeasuredWidth(), this.d.getMeasuredHeight());
            tub tubVar = this.c;
            if (tubVar == null) {
                tubVar = null;
            }
            tubVar.layout(0, 0, tubVar.getMeasuredWidth(), tubVar.getMeasuredHeight());
        }
        if (this.e != null) {
            this.f.layout(0, 0, i5, i6);
            ue6 ue6Var = this.e;
            ue6Var.layout(0, 0, ue6Var.getMeasuredWidth(), this.e.getMeasuredHeight());
        }
        g();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        if (!this.r && this.d != null) {
            this.G = true;
            Display defaultDisplay = ((WindowManager) getContext().getSystemService("window")).getDefaultDisplay();
            tub tubVar = this.c;
            if (tubVar != null) {
                tubVar.setScreenRotation(defaultDisplay.getRotation());
            }
            this.G = false;
            super.onMeasure(i, i2);
            tub tubVar2 = this.c;
            if (tubVar2 == null) {
                tubVar2 = null;
            }
            this.d.getLayoutParams().width = tubVar2.getMeasuredWidth();
            this.d.getLayoutParams().height = tubVar2.getMeasuredHeight();
            super.onMeasure(i, i2);
            tub tubVar3 = this.c;
            if (tubVar3 != null) {
                tubVar3.f();
                return;
            }
            return;
        }
        super.onMeasure(i, i2);
    }

    @Override
    public final void requestLayout() {
        if (this.G) {
            return;
        }
        super.requestLayout();
    }

    public void setAccount(int i) {
        if (this.a == i) {
            return;
        }
        if (isAttachedToWindow()) {
            yt7 f = yt7.f(this.a);
            int i2 = yt7.H2;
            f.n(this, i2);
            this.a = i;
            yt7.f(i).b(this, i2);
            return;
        }
        this.a = i;
    }

    public void setKeyboardOffset(float f) {
        this.H = f;
        g();
    }

    public void setOnFirstFrameCallback(Runnable runnable) {
        this.x = runnable;
    }

    public void setSecure(boolean z) {
    }

    @Override
    public final void onFrameResolutionChanged(int i, int i2, int i3) {
    }
}

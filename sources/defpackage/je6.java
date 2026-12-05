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
public final class je6 extends FrameLayout implements RendererCommon.RendererEvents, nt7 {
    public long E;
    public a40 F;
    public boolean G;
    public float H;
    public boolean I;
    public int a;
    public final dl3 b;
    public mub c;
    public TextureView d;
    public pe6 e;
    public z81 f;
    public Bitmap h;
    public long n;
    public boolean r;
    public final bf0 s;
    public View w;
    public Runnable x;
    public boolean y;

    public je6(Context context, int i) {
        super(context);
        this.a = i;
        bf0 bf0Var = new bf0(context);
        this.s = bf0Var;
        bf0Var.setAlpha(0.75f);
        addView(bf0Var, j0f.e(-1, -1, 119));
        dl3 dl3Var = new dl3(context);
        this.b = dl3Var;
        dl3Var.setAlpha(0.0f);
        dl3Var.setVisibility(8);
        addView(dl3Var, j0f.e(-1, -1, 119));
    }

    private void setStreamMode(boolean z) {
        int i;
        int i2;
        int i3;
        View view = this.b;
        if (z) {
            if (this.e == null) {
                int indexOfChild = indexOfChild(view);
                z81 z81Var = new z81(getContext());
                this.f = z81Var;
                addView(z81Var, indexOfChild, j0f.e(-1, -1, 119));
                pe6 pe6Var = new pe6(getContext(), new yi4(this, (byte) 14));
                this.e = pe6Var;
                addView(pe6Var, indexOfChild + 1, j0f.e(-1, -1, 119));
                this.e.setAlpha(0.0f);
            }
        } else if (this.d == null) {
            int indexOfChild2 = indexOfChild(view);
            TextureView textureView = new TextureView(getContext());
            this.d = textureView;
            addView(textureView, indexOfChild2, j0f.e(-1, -1, 119));
            mub mubVar = new mub(getContext());
            this.c = mubVar;
            mubVar.setOpaque(false);
            this.c.setEnableHardwareScaler(true);
            this.c.setIsCamera(true);
            this.c.setRotateTextureWithScreen(true);
            this.c.setScalingType(RendererCommon.ScalingType.SCALE_ASPECT_FIT);
            addView(this.c, indexOfChild2 + 1, j0f.e(-1, -1, 119));
            this.c.setAlpha(1.0f);
            if (isAttachedToWindow()) {
                c();
            }
        }
        pe6 pe6Var2 = this.e;
        int i4 = 8;
        if (pe6Var2 != null) {
            if (z) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            pe6Var2.setVisibility(i2);
            z81 z81Var2 = this.f;
            if (z) {
                i3 = 0;
            } else {
                i3 = 8;
            }
            z81Var2.setVisibility(i3);
        }
        mub mubVar2 = this.c;
        if (mubVar2 == null) {
            mubVar2 = null;
        }
        if (mubVar2 != null) {
            if (z) {
                i = 8;
            } else {
                i = 0;
            }
            mubVar2.setVisibility(i);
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

    public final void a(ie6 ie6Var) {
        if (ie6Var instanceof cx9) {
            setStreamMode(true);
            ((cx9) ie6Var).L(this.e);
        } else if (ie6Var instanceof uw9) {
            setStreamMode(false);
            ((uw9) ie6Var).L(getSink());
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
        mub mubVar = this.c;
        if (mubVar != null) {
            mubVar.b(VideoCapturerDevice.getEglBase().getEglBaseContext(), this);
            this.c.setBackgroundRenderer(this.d);
        }
    }

    public final void d(Runnable runnable, boolean z) {
        float f;
        bn3 bn3Var;
        if (this.I == z) {
            return;
        }
        this.I = z;
        dl3 dl3Var = this.b;
        int i = 0;
        dl3Var.setVisibility(0);
        b61 b61Var = (b61) dl3Var.d;
        ViewPropertyAnimator animate = dl3Var.animate();
        if (this.I) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        animate.alpha(f).setInterpolator(j63.h).setDuration(320L).withEndAction(new mic((byte) 23, this, z)).start();
        b61Var.setVisibility((!z || runnable == null) ? 8 : 8);
        if (runnable == null) {
            bn3Var = null;
        } else {
            bn3Var = new bn3(runnable, (byte) 6);
        }
        b61Var.setOnClickListener(bn3Var);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ie6 ie6Var;
        ge6 ge6Var;
        if (i == rt7.H2) {
            long longValue = ((Long) objArr[0]).longValue();
            a40 a40Var = this.F;
            if (a40Var != null && (ie6Var = (ie6) a40Var.b) != null && ie6Var.j() == longValue) {
                boolean p = ((ie6) this.F.b).p();
                if (((ie6) this.F.b).b()) {
                    ie6 ie6Var2 = (ie6) this.F.b;
                    Objects.requireNonNull(ie6Var2);
                    ge6Var = new ge6(ie6Var2, (byte) 9);
                } else {
                    ge6Var = null;
                }
                d(ge6Var, p);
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
        if (pl.n0) {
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
        if (pl.n0 && (view instanceof TextureView) && view.getVisibility() == 0) {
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

    public final void e(long r27, defpackage.a40 r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.je6.e(long, a40):void");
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
            xq8.t(animate.alpha(f), j63.h, 320L);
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
                mub mubVar = this.c;
                if (mubVar == null) {
                    mubVar = null;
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
                this.d.setTranslationY(a10.c(f4, max, f3, 2.0f) - (this.H / 2.0f));
                b(mubVar, measuredWidth, measuredHeight);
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
            addView(view, j0f.g());
        }
        return this.w;
    }

    public VideoSink getSink() {
        setStreamMode(false);
        mub mubVar = this.c;
        if (mubVar != null) {
            return mubVar;
        }
        return null;
    }

    public View getTextureView() {
        if (this.r) {
            return this.e;
        }
        mub mubVar = this.c;
        if (mubVar != null) {
            return mubVar;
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
        rt7.f(this.a).b(this, rt7.H2);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.y = false;
        f(false, false);
        mub mubVar = this.c;
        if (mubVar != null) {
            mubVar.e();
        }
        rt7.f(this.a).n(this, rt7.H2);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
    }

    @Override
    public final void onFirstFrameRendered() {
        if (!this.y) {
            a40 a40Var = this.F;
            if (a40Var != null && !a40Var.a) {
                a40Var.a = true;
                a40Var.m();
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
            mub mubVar = this.c;
            if (mubVar == null) {
                mubVar = null;
            }
            mubVar.layout(0, 0, mubVar.getMeasuredWidth(), mubVar.getMeasuredHeight());
        }
        if (this.e != null) {
            this.f.layout(0, 0, i5, i6);
            pe6 pe6Var = this.e;
            pe6Var.layout(0, 0, pe6Var.getMeasuredWidth(), this.e.getMeasuredHeight());
        }
        g();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        if (!this.r && this.d != null) {
            this.G = true;
            Display defaultDisplay = ((WindowManager) getContext().getSystemService("window")).getDefaultDisplay();
            mub mubVar = this.c;
            if (mubVar != null) {
                mubVar.setScreenRotation(defaultDisplay.getRotation());
            }
            this.G = false;
            super.onMeasure(i, i2);
            mub mubVar2 = this.c;
            if (mubVar2 == null) {
                mubVar2 = null;
            }
            this.d.getLayoutParams().width = mubVar2.getMeasuredWidth();
            this.d.getLayoutParams().height = mubVar2.getMeasuredHeight();
            super.onMeasure(i, i2);
            mub mubVar3 = this.c;
            if (mubVar3 != null) {
                mubVar3.f();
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
            rt7 f = rt7.f(this.a);
            int i2 = rt7.H2;
            f.n(this, i2);
            this.a = i;
            rt7.f(i).b(this, i2);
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

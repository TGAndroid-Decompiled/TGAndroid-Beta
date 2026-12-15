package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
public class mf0 extends View {
    public tub E;
    private Path F;
    public ColorMatrixColorFilter G;
    public ImageReceiver a;
    public ImageReceiver b;
    public int c;
    public int d;
    public qm e;
    public ColorFilter f;
    public ad0 h;
    public boolean n;
    public boolean r;
    public boolean s;
    public boolean w;
    public boolean x;
    public ValueAnimator y;

    public mf0(Context context) {
        super(context);
        this.c = -1;
        this.d = -1;
        this.x = true;
        ImageReceiver d = d();
        this.a = d;
        d.o1 = 0.0f;
        d.A1 = true;
        d.h1 = new m0(this, (byte) 28);
    }

    public final void b() {
        Bitmap n;
        if (this.r && this.b.n() == null && this.a.n() != null && (n = this.a.n()) != null && !n.isRecycled()) {
            this.b.f0(Utilities.D(n, false));
            invalidate();
        }
    }

    public final void c() {
        this.a.f();
    }

    public ImageReceiver d() {
        return new ImageReceiver(this);
    }

    public final void e(Canvas canvas) {
        float measuredWidth;
        float measuredHeight;
        int i;
        if (this.E == null) {
            return;
        }
        Path path = this.F;
        if (path == null) {
            this.F = new Path();
        } else {
            path.rewind();
        }
        int i2 = this.c;
        if (i2 != -1 && (i = this.d) != -1) {
            measuredWidth = i2;
            measuredHeight = i;
        } else {
            measuredWidth = getMeasuredWidth();
            measuredHeight = getMeasuredHeight();
        }
        float M = this.E.c + bm.M(18.0f);
        float f = (measuredWidth - M) / 2.0f;
        float f2 = measuredHeight / 2.0f;
        RectF rectF = bm.P;
        float M2 = bm.M(28.0f) / 2.0f;
        rectF.set(f, f2 - M2, M + f, f2 + M2);
        this.F.addRoundRect(rectF, M2, M2, Path.Direction.CW);
        canvas.save();
        canvas.clipPath(this.F);
        ImageReceiver imageReceiver = this.b;
        if (imageReceiver != null && this.s) {
            imageReceiver.p1 = this.G;
            float alpha = imageReceiver.getAlpha();
            this.b.setAlpha(1.0f);
            this.b.h(canvas, null);
            this.b.setAlpha(alpha);
            this.b.p1 = null;
        }
        this.E.c(f + bm.M(9.0f), f2, 1.0f, -1, canvas);
        canvas.restore();
    }

    public final void f() {
        if (this.r) {
            if (this.b.n() != null && !this.b.n().isRecycled()) {
                this.b.n().recycle();
            }
            this.b.g0(null);
            b();
        }
    }

    public final void g(TLObject tLObject, ad0 ad0Var) {
        this.a.U(tLObject, ad0Var, null);
        f();
    }

    public qm getAnimatedEmojiDrawable() {
        return this.e;
    }

    public ad0 getAvatarDrawable() {
        ad0 ad0Var = this.h;
        if (ad0Var == null) {
            ad0 ad0Var2 = new ad0((yxb) null);
            this.h = ad0Var2;
            return ad0Var2;
        }
        return ad0Var;
    }

    public ImageReceiver getImageReceiver() {
        return this.a;
    }

    public int[] getRoundRadius() {
        return this.a.X0;
    }

    public final void h(int i, long j, st5 st5Var, st5 st5Var2, Object obj, String str, String str2, String str3) {
        this.a.Z(st5Var, str, st5Var2, str2, null, j, str3, obj, i);
        f();
    }

    public final void j(st5 st5Var, String str, st5 st5Var2, String str2, int i, Object obj) {
        l(st5Var, str, st5Var2, str2, null, null, i, obj);
    }

    public final void k(st5 st5Var, String str, st5 st5Var2, String str2, Drawable drawable, Object obj) {
        this.a.Y(st5Var, str, st5Var2, str2, null, null, drawable, 0L, null, obj, 1);
        f();
    }

    public final void l(st5 st5Var, String str, st5 st5Var2, String str2, Drawable drawable, String str3, int i, Object obj) {
        this.a.Z(st5Var, str, st5Var2, str2, drawable, i, str3, obj, 0);
        f();
    }

    public final void n(st5 st5Var, String str, Drawable drawable, Object obj) {
        l(st5Var, str, null, null, drawable, null, 0, obj);
    }

    public final void o(st5 st5Var, String str, String str2, Drawable drawable, Object obj) {
        l(st5Var, str, null, null, drawable, str2, 0, obj);
    }

    @Override
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.n = true;
        if (this.x) {
            this.a.I();
        }
        if (this.s) {
            this.b.I();
        }
        qm qmVar = this.e;
        if (qmVar != null) {
            qmVar.b(this);
        }
    }

    @Override
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.n = false;
        if (this.x) {
            this.a.K();
        }
        if (this.s) {
            this.b.K();
        }
        qm qmVar = this.e;
        if (qmVar != null) {
            qmVar.o(this);
        }
    }

    @Override
    public void onDraw(Canvas canvas) {
        ImageReceiver imageReceiver;
        int i;
        ColorFilter colorFilter;
        qm qmVar = this.e;
        if (qmVar != null) {
            imageReceiver = qmVar.k;
        } else {
            imageReceiver = this.a;
        }
        if (imageReceiver != null) {
            if (qmVar != null && (colorFilter = this.f) != null) {
                qmVar.setColorFilter(colorFilter);
            }
            int i2 = this.c;
            if (i2 != -1 && (i = this.d) != -1) {
                if (this.w) {
                    imageReceiver.i0(0.0f, 0.0f, i2, i);
                    if (this.s) {
                        this.b.i0(0.0f, 0.0f, this.c, this.d);
                    }
                } else {
                    int height = getHeight();
                    int i3 = this.d;
                    imageReceiver.i0((getWidth() - this.c) / 2, (height - i3) / 2, this.c, i3);
                    if (this.s) {
                        int height2 = getHeight();
                        int i4 = this.d;
                        this.b.i0((getWidth() - this.c) / 2, (height2 - i4) / 2, this.c, i4);
                    }
                }
            } else {
                imageReceiver.i0(0.0f, 0.0f, getWidth(), getHeight());
                if (this.s) {
                    this.b.i0(0.0f, 0.0f, getWidth(), getHeight());
                }
            }
            imageReceiver.h(canvas, null);
            if (this.s) {
                this.b.h(canvas, null);
            }
        }
    }

    public final void p(String str, String str2, Drawable drawable) {
        l(st5.g(str), str2, null, null, drawable, null, 0, null);
    }

    public final void q(st5 st5Var, String str, Drawable drawable, Object obj) {
        l(st5Var, str, null, null, drawable, null, 0, obj);
    }

    public final void r() {
        this.a.o0(0, 0, true);
    }

    public final void s(int i, int i2, boolean z) {
        this.a.o0(i, i2, true);
    }

    public void setAnimatedEmojiDrawable(qm qmVar) {
        qm qmVar2 = this.e;
        if (qmVar2 == qmVar) {
            return;
        }
        if (this.n && qmVar2 != null) {
            qmVar2.o(this);
        }
        this.e = qmVar;
        if (this.n && qmVar != null) {
            qmVar.b(this);
        }
        invalidate();
    }

    public void setAspectFit(boolean z) {
        this.a.S0 = z;
    }

    public void setBlurAllowed(boolean z) {
        if (!this.n) {
            this.s = z;
            if (z) {
                this.b = new ImageReceiver(null);
                return;
            }
            return;
        }
        prb.b("You should call setBlurAllowed(...) only when detached!");
    }

    public void setBlurredText(CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            this.E = null;
            return;
        }
        this.E = new tub(charSequence, 16.5f, bm.o());
        if (this.G == null) {
            ColorMatrix colorMatrix = new ColorMatrix();
            colorMatrix.setSaturation(1.2f);
            bm.h(colorMatrix, -0.2f);
            this.G = new ColorMatrixColorFilter(colorMatrix);
        }
    }

    public void setColorFilter(ColorFilter colorFilter) {
        this.a.p1 = colorFilter;
    }

    public void setEmojiColorFilter(ColorFilter colorFilter) {
        this.f = colorFilter;
        invalidate();
    }

    public void setHasBlur(boolean z) {
        if (z && !this.s) {
            prb.b("You should call setBlurAllowed(...) before calling setHasBlur(true)!");
            return;
        }
        this.r = z;
        if (!z) {
            if (this.b.n() != null && !this.b.n().isRecycled()) {
                this.b.n().recycle();
            }
            this.b.g0(null);
        }
        b();
    }

    public void setImageBitmap(Bitmap bitmap) {
        this.a.f0(bitmap);
        f();
    }

    public void setImageDrawable(Drawable drawable) {
        this.a.g0(drawable);
        f();
    }

    public void setImageResource(int i) {
        this.a.g0(getResources().getDrawable(i));
        invalidate();
        f();
    }

    public void setLayerNum(int i) {
        this.a.m0(i);
    }

    public void setRoundRadius(int i) {
        this.a.q0(i);
        if (this.s) {
            this.b.q0(i);
        }
        invalidate();
    }

    public final void t(int i, int i2, int i3, int i4) {
        this.a.r0(i, i2, i3, i4);
        if (this.s) {
            this.b.r0(i, i2, i3, i4);
        }
        invalidate();
    }

    public final void u(int i, int i2) {
        this.c = i;
        this.d = i2;
        invalidate();
    }

    @Override
    public boolean verifyDrawable(Drawable drawable) {
        if (drawable != this.a.t() && drawable != this.a.T && !super.verifyDrawable(drawable)) {
            return false;
        }
        return true;
    }
}

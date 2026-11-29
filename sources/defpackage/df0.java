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
public class df0 extends View {
    public qnb E;
    private Path F;
    public ColorMatrixColorFilter G;
    public ImageReceiver a;
    public ImageReceiver b;
    public int c;
    public int d;
    public wm e;
    public ColorFilter f;
    public rc0 h;
    public boolean n;
    public boolean r;
    public boolean s;
    public boolean w;
    public boolean x;
    public ValueAnimator y;

    public df0(Context context) {
        super(context);
        this.c = -1;
        this.d = -1;
        this.x = true;
        ImageReceiver c = c();
        this.a = c;
        c.o1 = 0.0f;
        c.A1 = true;
        c.h1 = new m0(this, (byte) 29);
    }

    public final void a() {
        Bitmap n;
        if (this.r && this.b.n() == null && this.a.n() != null && (n = this.a.n()) != null && !n.isRecycled()) {
            this.b.f0(Utilities.D(n, false));
            invalidate();
        }
    }

    public final void b() {
        this.a.f();
    }

    public ImageReceiver c() {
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
        float L = this.E.c + hm.L(18.0f);
        float f = (measuredWidth - L) / 2.0f;
        float f2 = measuredHeight / 2.0f;
        RectF rectF = hm.P;
        float L2 = hm.L(28.0f) / 2.0f;
        rectF.set(f, f2 - L2, L + f, f2 + L2);
        this.F.addRoundRect(rectF, L2, L2, Path.Direction.CW);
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
        this.E.c(f + hm.L(9.0f), f2, 1.0f, -1, canvas);
        canvas.restore();
    }

    public final void f() {
        if (this.r) {
            if (this.b.n() != null && !this.b.n().isRecycled()) {
                this.b.n().recycle();
            }
            this.b.g0(null);
            a();
        }
    }

    public final void g(TLObject tLObject, rc0 rc0Var) {
        this.a.U(tLObject, rc0Var, null);
        f();
    }

    public wm getAnimatedEmojiDrawable() {
        return this.e;
    }

    public rc0 getAvatarDrawable() {
        rc0 rc0Var = this.h;
        if (rc0Var == null) {
            rc0 rc0Var2 = new rc0((wqb) null);
            this.h = rc0Var2;
            return rc0Var2;
        }
        return rc0Var;
    }

    public ImageReceiver getImageReceiver() {
        return this.a;
    }

    public int[] getRoundRadius() {
        return this.a.X0;
    }

    public final void i(int i, long j, ep5 ep5Var, ep5 ep5Var2, Object obj, String str, String str2, String str3) {
        this.a.Z(ep5Var, str, ep5Var2, str2, null, j, str3, obj, i);
        f();
    }

    public final void j(ep5 ep5Var, String str, ep5 ep5Var2, String str2, int i, Object obj) {
        m(ep5Var, str, ep5Var2, str2, null, null, i, obj);
    }

    public final void k(ep5 ep5Var, String str, ep5 ep5Var2, String str2, Drawable drawable, Object obj) {
        this.a.Y(ep5Var, str, ep5Var2, str2, null, null, drawable, 0L, null, obj, 1);
        f();
    }

    public final void m(ep5 ep5Var, String str, ep5 ep5Var2, String str2, Drawable drawable, String str3, int i, Object obj) {
        this.a.Z(ep5Var, str, ep5Var2, str2, drawable, i, str3, obj, 0);
        f();
    }

    public final void n(ep5 ep5Var, String str, Drawable drawable, Object obj) {
        m(ep5Var, str, null, null, drawable, null, 0, obj);
    }

    public final void o(ep5 ep5Var, String str, String str2, Drawable drawable, Object obj) {
        m(ep5Var, str, null, null, drawable, str2, 0, obj);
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
        wm wmVar = this.e;
        if (wmVar != null) {
            wmVar.b(this);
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
        wm wmVar = this.e;
        if (wmVar != null) {
            wmVar.o(this);
        }
    }

    @Override
    public void onDraw(Canvas canvas) {
        ImageReceiver imageReceiver;
        int i;
        ColorFilter colorFilter;
        wm wmVar = this.e;
        if (wmVar != null) {
            imageReceiver = wmVar.k;
        } else {
            imageReceiver = this.a;
        }
        if (imageReceiver != null) {
            if (wmVar != null && (colorFilter = this.f) != null) {
                wmVar.setColorFilter(colorFilter);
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
        m(ep5.g(str), str2, null, null, drawable, null, 0, null);
    }

    public final void q(ep5 ep5Var, String str, Drawable drawable, Object obj) {
        m(ep5Var, str, null, null, drawable, null, 0, obj);
    }

    public final void r() {
        this.a.o0(0, 0, true);
    }

    public final void s(int i, int i2, boolean z) {
        this.a.o0(i, i2, true);
    }

    public void setAnimatedEmojiDrawable(wm wmVar) {
        wm wmVar2 = this.e;
        if (wmVar2 == wmVar) {
            return;
        }
        if (this.n && wmVar2 != null) {
            wmVar2.o(this);
        }
        this.e = wmVar;
        if (this.n && wmVar != null) {
            wmVar.b(this);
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
        okb.g("You should call setBlurAllowed(...) only when detached!");
    }

    public void setBlurredText(CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            this.E = null;
            return;
        }
        this.E = new qnb(charSequence, 16.5f, hm.o());
        if (this.G == null) {
            ColorMatrix colorMatrix = new ColorMatrix();
            colorMatrix.setSaturation(1.2f);
            hm.h(colorMatrix, -0.2f);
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
            okb.g("You should call setBlurAllowed(...) before calling setHasBlur(true)!");
            return;
        }
        this.r = z;
        if (!z) {
            if (this.b.n() != null && !this.b.n().isRecycled()) {
                this.b.n().recycle();
            }
            this.b.g0(null);
        }
        a();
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

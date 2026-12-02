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
public class af0 extends View {
    public nqb E;
    private Path F;
    public ColorMatrixColorFilter G;
    public ImageReceiver a;
    public ImageReceiver b;
    public int c;
    public int d;
    public dm e;
    public ColorFilter f;
    public oc0 h;
    public boolean n;
    public boolean r;
    public boolean s;
    public boolean w;
    public boolean x;
    public ValueAnimator y;

    public af0(Context context) {
        super(context);
        this.c = -1;
        this.d = -1;
        this.x = true;
        ImageReceiver c = c();
        this.a = c;
        c.o1 = 0.0f;
        c.A1 = true;
        c.h1 = new m0(this, (byte) 28);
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
        float M = this.E.c + ol.M(18.0f);
        float f = (measuredWidth - M) / 2.0f;
        float f2 = measuredHeight / 2.0f;
        RectF rectF = ol.P;
        float M2 = ol.M(28.0f) / 2.0f;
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
        this.E.c(f + ol.M(9.0f), f2, 1.0f, -1, canvas);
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

    public final void g(TLObject tLObject, oc0 oc0Var) {
        this.a.U(tLObject, oc0Var, null);
        f();
    }

    public dm getAnimatedEmojiDrawable() {
        return this.e;
    }

    public oc0 getAvatarDrawable() {
        oc0 oc0Var = this.h;
        if (oc0Var == null) {
            oc0 oc0Var2 = new oc0((stb) null);
            this.h = oc0Var2;
            return oc0Var2;
        }
        return oc0Var;
    }

    public ImageReceiver getImageReceiver() {
        return this.a;
    }

    public int[] getRoundRadius() {
        return this.a.X0;
    }

    public final void i(int i, long j, dr5 dr5Var, dr5 dr5Var2, Object obj, String str, String str2, String str3) {
        this.a.Z(dr5Var, str, dr5Var2, str2, null, j, str3, obj, i);
        f();
    }

    public final void j(dr5 dr5Var, String str, dr5 dr5Var2, String str2, int i, Object obj) {
        l(dr5Var, str, dr5Var2, str2, null, null, i, obj);
    }

    public final void k(dr5 dr5Var, String str, dr5 dr5Var2, String str2, Drawable drawable, Object obj) {
        this.a.Y(dr5Var, str, dr5Var2, str2, null, null, drawable, 0L, null, obj, 1);
        f();
    }

    public final void l(dr5 dr5Var, String str, dr5 dr5Var2, String str2, Drawable drawable, String str3, int i, Object obj) {
        this.a.Z(dr5Var, str, dr5Var2, str2, drawable, i, str3, obj, 0);
        f();
    }

    public final void n(dr5 dr5Var, String str, Drawable drawable, Object obj) {
        l(dr5Var, str, null, null, drawable, null, 0, obj);
    }

    public final void o(dr5 dr5Var, String str, String str2, Drawable drawable, Object obj) {
        l(dr5Var, str, null, null, drawable, str2, 0, obj);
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
        dm dmVar = this.e;
        if (dmVar != null) {
            dmVar.b(this);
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
        dm dmVar = this.e;
        if (dmVar != null) {
            dmVar.o(this);
        }
    }

    @Override
    public void onDraw(Canvas canvas) {
        ImageReceiver imageReceiver;
        int i;
        ColorFilter colorFilter;
        dm dmVar = this.e;
        if (dmVar != null) {
            imageReceiver = dmVar.k;
        } else {
            imageReceiver = this.a;
        }
        if (imageReceiver != null) {
            if (dmVar != null && (colorFilter = this.f) != null) {
                dmVar.setColorFilter(colorFilter);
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
        l(dr5.g(str), str2, null, null, drawable, null, 0, null);
    }

    public final void q(dr5 dr5Var, String str, Drawable drawable, Object obj) {
        l(dr5Var, str, null, null, drawable, null, 0, obj);
    }

    public final void r() {
        this.a.o0(0, 0, true);
    }

    public final void s(int i, int i2, boolean z) {
        this.a.o0(i, i2, true);
    }

    public void setAnimatedEmojiDrawable(dm dmVar) {
        dm dmVar2 = this.e;
        if (dmVar2 == dmVar) {
            return;
        }
        if (this.n && dmVar2 != null) {
            dmVar2.o(this);
        }
        this.e = dmVar;
        if (this.n && dmVar != null) {
            dmVar.b(this);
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
        knb.g("You should call setBlurAllowed(...) only when detached!");
    }

    public void setBlurredText(CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            this.E = null;
            return;
        }
        this.E = new nqb(charSequence, 16.5f, ol.o());
        if (this.G == null) {
            ColorMatrix colorMatrix = new ColorMatrix();
            colorMatrix.setSaturation(1.2f);
            ol.h(colorMatrix, -0.2f);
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
            knb.g("You should call setBlurAllowed(...) before calling setHasBlur(true)!");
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

package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.SurfaceTexture;
import android.view.TextureView;
public final class jic extends TextureView implements TextureView.SurfaceTextureListener {
    public jjc a;
    public ug4 b;
    public final o99 c;
    public int d;
    public int e;
    public ybb f;
    public iic h;
    public int n;
    public int r;
    public tl0 s;

    public jic(jjc jjcVar, Context context) {
        super(context);
        this.c = new Object();
        this.a = jjcVar;
        setSurfaceTextureListener(this);
    }

    public final void a(float f, float f2, float f3, float f4) {
        o99 o99Var = this.c;
        o99Var.a = f;
        o99Var.b = f2;
        o99Var.c = f3;
        o99Var.d = f4;
    }

    public Bitmap getUiBlurBitmap() {
        yl0 yl0Var;
        ug4 ug4Var = this.b;
        if (ug4Var == null || (yl0Var = ug4Var.J) == null) {
            return null;
        }
        synchronized (yl0Var.n) {
            if (!yl0Var.q) {
                return null;
            }
            return yl0Var.p;
        }
    }

    public int getVideoHeight() {
        return this.e;
    }

    public int getVideoWidth() {
        return this.d;
    }

    @Override
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        int i3;
        if (this.b == null && surfaceTexture != null && this.a != null) {
            ug4 ug4Var = new ug4(surfaceTexture, new dxb(this, (byte) 9), this.f, this.s, i, i2);
            this.b = ug4Var;
            ug4Var.f(this.n, this.r);
            ug4 ug4Var2 = this.b;
            tl0 tl0Var = this.s;
            yl0 yl0Var = ug4Var2.J;
            if (yl0Var != null) {
                tl0 tl0Var2 = yl0Var.t;
                if (tl0Var2 != null && tl0Var2.m != null) {
                    tl0Var2.m = null;
                }
                yl0Var.t = tl0Var;
                if (tl0Var != null && tl0Var.m != yl0Var) {
                    tl0Var.m = yl0Var;
                    tl0Var.d();
                }
            }
            int i4 = this.d;
            if (i4 != 0 && (i3 = this.e) != 0) {
                ug4 ug4Var3 = this.b;
                ug4Var3.getClass();
                ug4Var3.postRunnable(new rg4(ug4Var3, i4, i3, (byte) 0));
            }
            this.b.b(true, true, false);
            iic iicVar = this.h;
            if (iicVar != null) {
                iicVar.a(this.b);
            }
        }
    }

    @Override
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        ug4 ug4Var = this.b;
        if (ug4Var != null) {
            ug4Var.postRunnable(new sg4(ug4Var, (byte) 0));
            this.b = null;
            return true;
        }
        return true;
    }

    @Override
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        ug4 ug4Var = this.b;
        if (ug4Var != null) {
            ug4Var.postRunnable(new rg4(ug4Var, i, i2, (byte) 1));
            this.b.b(false, true, false);
            this.b.postRunnable(new y1c(this, (byte) 15));
        }
    }

    public void setDelegate(iic iicVar) {
        this.h = iicVar;
        ug4 ug4Var = this.b;
        if (ug4Var != null) {
            if (iicVar == null) {
                ug4Var.c(null);
            } else {
                iicVar.a(ug4Var);
            }
        }
    }

    public void setHDRInfo(ybb ybbVar) {
        this.f = ybbVar;
        ug4 ug4Var = this.b;
        if (ug4Var != null) {
            ug4Var.postRunnable(new vf4(ug4Var, ybbVar, (byte) 1));
        }
    }

    @Override
    public void setTransform(Matrix matrix) {
        super.setTransform(matrix);
        ug4 ug4Var = this.b;
        if (ug4Var != null) {
            int width = getWidth();
            int height = getHeight();
            yl0 yl0Var = ug4Var.J;
            if (yl0Var != null) {
                Matrix matrix2 = yl0Var.v;
                matrix.invert(matrix2);
                float f = width;
                float f2 = height;
                matrix2.preScale(f, f2);
                matrix2.postScale(1.0f / f, 1.0f / f2);
                yl0Var.c(matrix2);
                ug4Var.b(false, false, false);
            }
        }
    }

    @Override
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }
}

package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.SurfaceTexture;
import android.view.TextureView;
public final class oje extends TextureView implements TextureView.SurfaceTextureListener {
    public rle a;
    public do4 b;
    public final mn9 c;
    public int d;
    public int e;
    public trb f;
    public nje h;
    public int n;
    public int r;
    public po0 s;

    public oje(rle rleVar, Context context) {
        super(context);
        this.c = new Object();
        this.a = rleVar;
        setSurfaceTextureListener(this);
    }

    public final void a(float f, float f2, float f3, float f4) {
        mn9 mn9Var = this.c;
        mn9Var.a = f;
        mn9Var.b = f2;
        mn9Var.c = f3;
        mn9Var.d = f4;
    }

    public Bitmap getUiBlurBitmap() {
        uo0 uo0Var;
        do4 do4Var = this.b;
        if (do4Var == null || (uo0Var = do4Var.M) == null) {
            return null;
        }
        synchronized (uo0Var.n) {
            if (!uo0Var.q) {
                return null;
            }
            return uo0Var.p;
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
            do4 do4Var = new do4(surfaceTexture, new ryb(this, (byte) 23), this.f, this.s, i, i2);
            this.b = do4Var;
            do4Var.f(this.n, this.r);
            do4 do4Var2 = this.b;
            po0 po0Var = this.s;
            uo0 uo0Var = do4Var2.M;
            if (uo0Var != null) {
                po0 po0Var2 = uo0Var.t;
                if (po0Var2 != null && po0Var2.m != null) {
                    po0Var2.m = null;
                }
                uo0Var.t = po0Var;
                if (po0Var != null && po0Var.m != uo0Var) {
                    po0Var.m = uo0Var;
                    po0Var.d();
                }
            }
            int i4 = this.d;
            if (i4 != 0 && (i3 = this.e) != 0) {
                do4 do4Var3 = this.b;
                do4Var3.getClass();
                do4Var3.postRunnable(new ao4(do4Var3, i4, i3, (byte) 0));
            }
            this.b.b(true, true, false);
            nje njeVar = this.h;
            if (njeVar != null) {
                njeVar.a(this.b);
            }
        }
    }

    @Override
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        do4 do4Var = this.b;
        if (do4Var != null) {
            do4Var.postRunnable(new bo4(do4Var, (byte) 0));
            this.b = null;
            return true;
        }
        return true;
    }

    @Override
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        do4 do4Var = this.b;
        if (do4Var != null) {
            do4Var.postRunnable(new ao4(do4Var, i, i2, (byte) 1));
            this.b.b(false, true, false);
            this.b.postRunnable(new g8e(this, (byte) 11));
        }
    }

    public void setDelegate(nje njeVar) {
        this.h = njeVar;
        do4 do4Var = this.b;
        if (do4Var != null) {
            if (njeVar == null) {
                do4Var.c(null);
            } else {
                njeVar.a(do4Var);
            }
        }
    }

    public void setHDRInfo(trb trbVar) {
        this.f = trbVar;
        do4 do4Var = this.b;
        if (do4Var != null) {
            do4Var.postRunnable(new en4(do4Var, trbVar, (byte) 5));
        }
    }

    @Override
    public void setTransform(Matrix matrix) {
        super.setTransform(matrix);
        do4 do4Var = this.b;
        if (do4Var != null) {
            int width = getWidth();
            int height = getHeight();
            uo0 uo0Var = do4Var.M;
            if (uo0Var != null) {
                Matrix matrix2 = uo0Var.v;
                matrix.invert(matrix2);
                float f = width;
                float f2 = height;
                matrix2.preScale(f, f2);
                matrix2.postScale(1.0f / f, 1.0f / f2);
                uo0Var.c(matrix2);
                do4Var.b(false, false, false);
            }
        }
    }

    @Override
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }
}

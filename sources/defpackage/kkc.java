package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.SurfaceTexture;
import android.view.TextureView;
public final class kkc extends TextureView implements TextureView.SurfaceTextureListener {
    public llc a;
    public li4 b;
    public final ib9 c;
    public int d;
    public int e;
    public udb f;
    public jkc h;
    public int n;
    public int r;
    public qm0 s;

    public kkc(llc llcVar, Context context) {
        super(context);
        this.c = new Object();
        this.a = llcVar;
        setSurfaceTextureListener(this);
    }

    public final void a(float f, float f2, float f3, float f4) {
        ib9 ib9Var = this.c;
        ib9Var.a = f;
        ib9Var.b = f2;
        ib9Var.c = f3;
        ib9Var.d = f4;
    }

    public Bitmap getUiBlurBitmap() {
        vm0 vm0Var;
        li4 li4Var = this.b;
        if (li4Var == null || (vm0Var = li4Var.J) == null) {
            return null;
        }
        synchronized (vm0Var.n) {
            if (!vm0Var.q) {
                return null;
            }
            return vm0Var.p;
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
            li4 li4Var = new li4(surfaceTexture, new dzb(this, (byte) 9), this.f, this.s, i, i2);
            this.b = li4Var;
            li4Var.f(this.n, this.r);
            li4 li4Var2 = this.b;
            qm0 qm0Var = this.s;
            vm0 vm0Var = li4Var2.J;
            if (vm0Var != null) {
                qm0 qm0Var2 = vm0Var.t;
                if (qm0Var2 != null && qm0Var2.m != null) {
                    qm0Var2.m = null;
                }
                vm0Var.t = qm0Var;
                if (qm0Var != null && qm0Var.m != vm0Var) {
                    qm0Var.m = vm0Var;
                    qm0Var.d();
                }
            }
            int i4 = this.d;
            if (i4 != 0 && (i3 = this.e) != 0) {
                li4 li4Var3 = this.b;
                li4Var3.getClass();
                li4Var3.postRunnable(new hi4(li4Var3, i4, i3, (byte) 0));
            }
            this.b.b(true, true, false);
            jkc jkcVar = this.h;
            if (jkcVar != null) {
                jkcVar.a(this.b);
            }
        }
    }

    @Override
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        li4 li4Var = this.b;
        if (li4Var != null) {
            li4Var.postRunnable(new ji4(li4Var, (byte) 0));
            this.b = null;
            return true;
        }
        return true;
    }

    @Override
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        li4 li4Var = this.b;
        if (li4Var != null) {
            li4Var.postRunnable(new hi4(li4Var, i, i2, (byte) 1));
            this.b.b(false, true, false);
            this.b.postRunnable(new cyb(this, (byte) 17));
        }
    }

    public void setDelegate(jkc jkcVar) {
        this.h = jkcVar;
        li4 li4Var = this.b;
        if (li4Var != null) {
            if (jkcVar == null) {
                li4Var.c(null);
            } else {
                jkcVar.a(li4Var);
            }
        }
    }

    public void setHDRInfo(udb udbVar) {
        this.f = udbVar;
        li4 li4Var = this.b;
        if (li4Var != null) {
            li4Var.postRunnable(new ii4(li4Var, udbVar, (byte) 0));
        }
    }

    @Override
    public void setTransform(Matrix matrix) {
        super.setTransform(matrix);
        li4 li4Var = this.b;
        if (li4Var != null) {
            int width = getWidth();
            int height = getHeight();
            vm0 vm0Var = li4Var.J;
            if (vm0Var != null) {
                Matrix matrix2 = vm0Var.v;
                matrix.invert(matrix2);
                float f = width;
                float f2 = height;
                matrix2.preScale(f, f2);
                matrix2.postScale(1.0f / f, 1.0f / f2);
                vm0Var.c(matrix2);
                li4Var.b(false, false, false);
            }
        }
    }

    @Override
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }
}

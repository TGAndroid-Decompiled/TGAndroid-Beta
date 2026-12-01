package defpackage;

import android.graphics.SurfaceTexture;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.TextureView;
import java.util.ArrayList;
public final class t74 implements wkc, y30, SurfaceHolder.Callback, TextureView.SurfaceTextureListener {
    public final y74 a;

    public t74(y74 y74Var) {
        this.a = y74Var;
    }

    @Override
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        y74 y74Var = this.a;
        sf2 sf2Var = y74Var.s0;
        if (sf2Var != null) {
            sf2Var.execute(new oq1(this, surfaceTexture, i, i2, (byte) 5));
            return;
        }
        Surface surface = new Surface(surfaceTexture);
        y74Var.q1(surface);
        y74Var.U = surface;
        y74Var.f1(i, i2);
    }

    @Override
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        y74 y74Var = this.a;
        ArrayList arrayList = y74Var.t0;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            if (((lkc) ((dkc) obj)).K.onSurfaceDestroyed(surfaceTexture)) {
                return false;
            }
        }
        sf2 sf2Var = y74Var.s0;
        if (sf2Var != null) {
            sf2Var.execute(new zw3(this, surfaceTexture));
            return true;
        }
        y74Var.q1(null);
        y74Var.f1(0, 0);
        return true;
    }

    @Override
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        y74 y74Var = this.a;
        sf2 sf2Var = y74Var.s0;
        if (sf2Var != null) {
            sf2Var.execute(new zs(this, surfaceTexture, i, i2));
        } else {
            y74Var.f1(i, i2);
        }
    }

    @Override
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        y74 y74Var = this.a;
        sf2 sf2Var = y74Var.s0;
        if (sf2Var != null) {
            sf2Var.execute(new h14(this, surfaceTexture, (byte) 9));
            return;
        }
        ArrayList arrayList = y74Var.t0;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((lkc) ((dkc) obj)).K.onSurfaceTextureUpdated(surfaceTexture);
        }
    }

    @Override
    public final void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
        this.a.f1(i2, i3);
    }

    @Override
    public final void surfaceCreated(SurfaceHolder surfaceHolder) {
        y74 y74Var = this.a;
        if (y74Var.W) {
            y74Var.q1(surfaceHolder.getSurface());
        }
    }

    @Override
    public final void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        y74 y74Var = this.a;
        if (y74Var.W) {
            y74Var.q1(null);
        }
        y74Var.f1(0, 0);
    }
}

package defpackage;

import android.graphics.SurfaceTexture;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.TextureView;
import java.util.ArrayList;
public final class sd4 implements m1d, h60, SurfaceHolder.Callback, TextureView.SurfaceTextureListener {
    public final yd4 a;

    public sd4(yd4 yd4Var) {
        this.a = yd4Var;
    }

    @Override
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        yd4 yd4Var = this.a;
        bj2 bj2Var = yd4Var.s0;
        if (bj2Var != null) {
            bj2Var.execute(new ys1(this, surfaceTexture, i, i2, (byte) 5));
            return;
        }
        Surface surface = new Surface(surfaceTexture);
        yd4Var.t1(surface);
        yd4Var.U = surface;
        yd4Var.g1(i, i2);
    }

    @Override
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        yd4 yd4Var = this.a;
        ArrayList arrayList = yd4Var.t0;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            if (((a1d) ((e0d) obj)).N.onSurfaceDestroyed(surfaceTexture)) {
                return false;
            }
        }
        bj2 bj2Var = yd4Var.s0;
        if (bj2Var != null) {
            bj2Var.execute(new b24(this, surfaceTexture));
            return true;
        }
        yd4Var.t1(null);
        yd4Var.g1(0, 0);
        return true;
    }

    @Override
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        yd4 yd4Var = this.a;
        bj2 bj2Var = yd4Var.s0;
        if (bj2Var != null) {
            bj2Var.execute(new cv(this, surfaceTexture, i, i2));
        } else {
            yd4Var.g1(i, i2);
        }
    }

    @Override
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        yd4 yd4Var = this.a;
        bj2 bj2Var = yd4Var.s0;
        if (bj2Var != null) {
            bj2Var.execute(new h34(this, surfaceTexture, (byte) 11));
            return;
        }
        ArrayList arrayList = yd4Var.t0;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((a1d) ((e0d) obj)).N.onSurfaceTextureUpdated(surfaceTexture);
        }
    }

    @Override
    public final void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
        this.a.g1(i2, i3);
    }

    @Override
    public final void surfaceCreated(SurfaceHolder surfaceHolder) {
        yd4 yd4Var = this.a;
        if (yd4Var.W) {
            yd4Var.t1(surfaceHolder.getSurface());
        }
    }

    @Override
    public final void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        yd4 yd4Var = this.a;
        if (yd4Var.W) {
            yd4Var.t1(null);
        }
        yd4Var.g1(0, 0);
    }
}

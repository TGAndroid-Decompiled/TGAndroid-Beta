package defpackage;

import android.graphics.SurfaceTexture;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.TextureView;
import java.util.ArrayList;
public final class ud4 implements x2d, h60, SurfaceHolder.Callback, TextureView.SurfaceTextureListener {
    public final ae4 a;

    public ud4(ae4 ae4Var) {
        this.a = ae4Var;
    }

    @Override
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        ae4 ae4Var = this.a;
        dj2 dj2Var = ae4Var.s0;
        if (dj2Var != null) {
            dj2Var.execute(new at1(this, surfaceTexture, i, i2, (byte) 5));
            return;
        }
        Surface surface = new Surface(surfaceTexture);
        ae4Var.t1(surface);
        ae4Var.U = surface;
        ae4Var.g1(i, i2);
    }

    @Override
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        ae4 ae4Var = this.a;
        ArrayList arrayList = ae4Var.t0;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            if (((m2d) ((q1d) obj)).N.onSurfaceDestroyed(surfaceTexture)) {
                return false;
            }
        }
        dj2 dj2Var = ae4Var.s0;
        if (dj2Var != null) {
            dj2Var.execute(new j24(this, surfaceTexture));
            return true;
        }
        ae4Var.t1(null);
        ae4Var.g1(0, 0);
        return true;
    }

    @Override
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        ae4 ae4Var = this.a;
        dj2 dj2Var = ae4Var.s0;
        if (dj2Var != null) {
            dj2Var.execute(new cv(this, surfaceTexture, i, i2));
        } else {
            ae4Var.g1(i, i2);
        }
    }

    @Override
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        ae4 ae4Var = this.a;
        dj2 dj2Var = ae4Var.s0;
        if (dj2Var != null) {
            dj2Var.execute(new j34(this, surfaceTexture, (byte) 11));
            return;
        }
        ArrayList arrayList = ae4Var.t0;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((m2d) ((q1d) obj)).N.onSurfaceTextureUpdated(surfaceTexture);
        }
    }

    @Override
    public final void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
        this.a.g1(i2, i3);
    }

    @Override
    public final void surfaceCreated(SurfaceHolder surfaceHolder) {
        ae4 ae4Var = this.a;
        if (ae4Var.W) {
            ae4Var.t1(surfaceHolder.getSurface());
        }
    }

    @Override
    public final void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        ae4 ae4Var = this.a;
        if (ae4Var.W) {
            ae4Var.t1(null);
        }
        ae4Var.g1(0, 0);
    }
}

package defpackage;

import android.graphics.SurfaceTexture;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.TextureView;
import java.util.ArrayList;
public final class pc4 implements n0d, h50, SurfaceHolder.Callback, TextureView.SurfaceTextureListener {
    public final vc4 a;

    public pc4(vc4 vc4Var) {
        this.a = vc4Var;
    }

    @Override
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        vc4 vc4Var = this.a;
        zh2 zh2Var = vc4Var.s0;
        if (zh2Var != null) {
            zh2Var.execute(new cs1(this, surfaceTexture, i, i2, (byte) 5));
            return;
        }
        Surface surface = new Surface(surfaceTexture);
        vc4Var.t1(surface);
        vc4Var.U = surface;
        vc4Var.g1(i, i2);
    }

    @Override
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        vc4 vc4Var = this.a;
        ArrayList arrayList = vc4Var.t0;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            if (((b0d) ((fzc) obj)).N.onSurfaceDestroyed(surfaceTexture)) {
                return false;
            }
        }
        zh2 zh2Var = vc4Var.s0;
        if (zh2Var != null) {
            zh2Var.execute(new b24(this, surfaceTexture));
            return true;
        }
        vc4Var.t1(null);
        vc4Var.g1(0, 0);
        return true;
    }

    @Override
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        vc4 vc4Var = this.a;
        zh2 zh2Var = vc4Var.s0;
        if (zh2Var != null) {
            zh2Var.execute(new cu(this, surfaceTexture, i, i2));
        } else {
            vc4Var.g1(i, i2);
        }
    }

    @Override
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        vc4 vc4Var = this.a;
        zh2 zh2Var = vc4Var.s0;
        if (zh2Var != null) {
            zh2Var.execute(new s34(this, surfaceTexture, (byte) 10));
            return;
        }
        ArrayList arrayList = vc4Var.t0;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((b0d) ((fzc) obj)).N.onSurfaceTextureUpdated(surfaceTexture);
        }
    }

    @Override
    public final void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
        this.a.g1(i2, i3);
    }

    @Override
    public final void surfaceCreated(SurfaceHolder surfaceHolder) {
        vc4 vc4Var = this.a;
        if (vc4Var.W) {
            vc4Var.t1(surfaceHolder.getSurface());
        }
    }

    @Override
    public final void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        vc4 vc4Var = this.a;
        if (vc4Var.W) {
            vc4Var.t1(null);
        }
        vc4Var.g1(0, 0);
    }
}

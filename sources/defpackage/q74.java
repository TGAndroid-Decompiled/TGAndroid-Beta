package defpackage;

import android.graphics.SurfaceTexture;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.TextureView;
import java.util.ArrayList;
public final class q74 implements xic, o40, SurfaceHolder.Callback, TextureView.SurfaceTextureListener {
    public final v74 a;

    public q74(v74 v74Var) {
        this.a = v74Var;
    }

    @Override
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        v74 v74Var = this.a;
        vf2 vf2Var = v74Var.s0;
        if (vf2Var != null) {
            vf2Var.execute(new ar1(this, surfaceTexture, i, i2, (byte) 5));
            return;
        }
        Surface surface = new Surface(surfaceTexture);
        v74Var.q1(surface);
        v74Var.U = surface;
        v74Var.f1(i, i2);
    }

    @Override
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        v74 v74Var = this.a;
        ArrayList arrayList = v74Var.t0;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            if (((mic) ((eic) obj)).K.onSurfaceDestroyed(surfaceTexture)) {
                return false;
            }
        }
        vf2 vf2Var = v74Var.s0;
        if (vf2Var != null) {
            vf2Var.execute(new zw3(this, surfaceTexture));
            return true;
        }
        v74Var.q1(null);
        v74Var.f1(0, 0);
        return true;
    }

    @Override
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        v74 v74Var = this.a;
        vf2 vf2Var = v74Var.s0;
        if (vf2Var != null) {
            vf2Var.execute(new bu(this, surfaceTexture, i, i2));
        } else {
            v74Var.f1(i, i2);
        }
    }

    @Override
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        v74 v74Var = this.a;
        vf2 vf2Var = v74Var.s0;
        if (vf2Var != null) {
            vf2Var.execute(new lx3(this, surfaceTexture, (byte) 11));
            return;
        }
        ArrayList arrayList = v74Var.t0;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((mic) ((eic) obj)).K.onSurfaceTextureUpdated(surfaceTexture);
        }
    }

    @Override
    public final void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
        this.a.f1(i2, i3);
    }

    @Override
    public final void surfaceCreated(SurfaceHolder surfaceHolder) {
        v74 v74Var = this.a;
        if (v74Var.W) {
            v74Var.q1(surfaceHolder.getSurface());
        }
    }

    @Override
    public final void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        v74 v74Var = this.a;
        if (v74Var.W) {
            v74Var.q1(null);
        }
        v74Var.f1(0, 0);
    }
}

package defpackage;

import android.graphics.SurfaceTexture;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.TextureView;
import java.util.ArrayList;
public final class u74 implements zkc, y30, SurfaceHolder.Callback, TextureView.SurfaceTextureListener {
    public final z74 a;

    public u74(z74 z74Var) {
        this.a = z74Var;
    }

    @Override
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        z74 z74Var = this.a;
        sf2 sf2Var = z74Var.s0;
        if (sf2Var != null) {
            sf2Var.execute(new oq1(this, surfaceTexture, i, i2, (byte) 5));
            return;
        }
        Surface surface = new Surface(surfaceTexture);
        z74Var.q1(surface);
        z74Var.U = surface;
        z74Var.f1(i, i2);
    }

    @Override
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        z74 z74Var = this.a;
        ArrayList arrayList = z74Var.t0;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            if (((okc) ((gkc) obj)).K.onSurfaceDestroyed(surfaceTexture)) {
                return false;
            }
        }
        sf2 sf2Var = z74Var.s0;
        if (sf2Var != null) {
            sf2Var.execute(new px3(this, surfaceTexture));
            return true;
        }
        z74Var.q1(null);
        z74Var.f1(0, 0);
        return true;
    }

    @Override
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        z74 z74Var = this.a;
        sf2 sf2Var = z74Var.s0;
        if (sf2Var != null) {
            sf2Var.execute(new zs(this, surfaceTexture, i, i2));
        } else {
            z74Var.f1(i, i2);
        }
    }

    @Override
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        z74 z74Var = this.a;
        sf2 sf2Var = z74Var.s0;
        if (sf2Var != null) {
            sf2Var.execute(new i14(this, surfaceTexture, (byte) 9));
            return;
        }
        ArrayList arrayList = z74Var.t0;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((okc) ((gkc) obj)).K.onSurfaceTextureUpdated(surfaceTexture);
        }
    }

    @Override
    public final void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
        this.a.f1(i2, i3);
    }

    @Override
    public final void surfaceCreated(SurfaceHolder surfaceHolder) {
        z74 z74Var = this.a;
        if (z74Var.W) {
            z74Var.q1(surfaceHolder.getSurface());
        }
    }

    @Override
    public final void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        z74 z74Var = this.a;
        if (z74Var.W) {
            z74Var.q1(null);
        }
        z74Var.f1(0, 0);
    }
}

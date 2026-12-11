package defpackage;

import android.graphics.SurfaceTexture;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.TextureView;
import java.util.ArrayList;
public final class v84 implements eoc, w40, SurfaceHolder.Callback, TextureView.SurfaceTextureListener {
    public final a94 a;

    public v84(a94 a94Var) {
        this.a = a94Var;
    }

    @Override
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        a94 a94Var = this.a;
        ng2 ng2Var = a94Var.s0;
        if (ng2Var != null) {
            ng2Var.execute(new kr1(this, surfaceTexture, i, i2, (byte) 5));
            return;
        }
        Surface surface = new Surface(surfaceTexture);
        a94Var.q1(surface);
        a94Var.U = surface;
        a94Var.f1(i, i2);
    }

    @Override
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        a94 a94Var = this.a;
        ArrayList arrayList = a94Var.t0;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            if (((tnc) ((lnc) obj)).K.onSurfaceDestroyed(surfaceTexture)) {
                return false;
            }
        }
        ng2 ng2Var = a94Var.s0;
        if (ng2Var != null) {
            ng2Var.execute(new fy3(this, surfaceTexture));
            return true;
        }
        a94Var.q1(null);
        a94Var.f1(0, 0);
        return true;
    }

    @Override
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        a94 a94Var = this.a;
        ng2 ng2Var = a94Var.s0;
        if (ng2Var != null) {
            ng2Var.execute(new zt(this, surfaceTexture, i, i2));
        } else {
            a94Var.f1(i, i2);
        }
    }

    @Override
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        a94 a94Var = this.a;
        ng2 ng2Var = a94Var.s0;
        if (ng2Var != null) {
            ng2Var.execute(new g04(this, surfaceTexture, (byte) 10));
            return;
        }
        ArrayList arrayList = a94Var.t0;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((tnc) ((lnc) obj)).K.onSurfaceTextureUpdated(surfaceTexture);
        }
    }

    @Override
    public final void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
        this.a.f1(i2, i3);
    }

    @Override
    public final void surfaceCreated(SurfaceHolder surfaceHolder) {
        a94 a94Var = this.a;
        if (a94Var.W) {
            a94Var.q1(surfaceHolder.getSurface());
        }
    }

    @Override
    public final void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        a94 a94Var = this.a;
        if (a94Var.W) {
            a94Var.q1(null);
        }
        a94Var.f1(0, 0);
    }
}

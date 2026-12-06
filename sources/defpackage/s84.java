package defpackage;

import android.graphics.SurfaceTexture;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.TextureView;
import java.util.ArrayList;
public final class s84 implements tnc, r40, SurfaceHolder.Callback, TextureView.SurfaceTextureListener {
    public final x84 a;

    public s84(x84 x84Var) {
        this.a = x84Var;
    }

    @Override
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        x84 x84Var = this.a;
        kg2 kg2Var = x84Var.s0;
        if (kg2Var != null) {
            kg2Var.execute(new hr1(this, surfaceTexture, i, i2, (byte) 5));
            return;
        }
        Surface surface = new Surface(surfaceTexture);
        x84Var.q1(surface);
        x84Var.U = surface;
        x84Var.f1(i, i2);
    }

    @Override
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        x84 x84Var = this.a;
        ArrayList arrayList = x84Var.t0;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            if (((inc) ((zmc) obj)).K.onSurfaceDestroyed(surfaceTexture)) {
                return false;
            }
        }
        kg2 kg2Var = x84Var.s0;
        if (kg2Var != null) {
            kg2Var.execute(new dy3(this, surfaceTexture));
            return true;
        }
        x84Var.q1(null);
        x84Var.f1(0, 0);
        return true;
    }

    @Override
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        x84 x84Var = this.a;
        kg2 kg2Var = x84Var.s0;
        if (kg2Var != null) {
            kg2Var.execute(new tt(this, surfaceTexture, i, i2));
        } else {
            x84Var.f1(i, i2);
        }
    }

    @Override
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        x84 x84Var = this.a;
        kg2 kg2Var = x84Var.s0;
        if (kg2Var != null) {
            kg2Var.execute(new h24(this, surfaceTexture, (byte) 9));
            return;
        }
        ArrayList arrayList = x84Var.t0;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((inc) ((zmc) obj)).K.onSurfaceTextureUpdated(surfaceTexture);
        }
    }

    @Override
    public final void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
        this.a.f1(i2, i3);
    }

    @Override
    public final void surfaceCreated(SurfaceHolder surfaceHolder) {
        x84 x84Var = this.a;
        if (x84Var.W) {
            x84Var.q1(surfaceHolder.getSurface());
        }
    }

    @Override
    public final void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        x84 x84Var = this.a;
        if (x84Var.W) {
            x84Var.q1(null);
        }
        x84Var.f1(0, 0);
    }
}

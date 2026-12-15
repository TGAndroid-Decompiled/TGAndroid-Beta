package defpackage;

import android.graphics.SurfaceTexture;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.TextureView;
import java.util.ArrayList;
public final class m94 implements hqc, x40, SurfaceHolder.Callback, TextureView.SurfaceTextureListener {
    public final r94 a;

    public m94(r94 r94Var) {
        this.a = r94Var;
    }

    @Override
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        r94 r94Var = this.a;
        wg2 wg2Var = r94Var.s0;
        if (wg2Var != null) {
            wg2Var.execute(new ir1(this, surfaceTexture, i, i2, (byte) 5));
            return;
        }
        Surface surface = new Surface(surfaceTexture);
        r94Var.q1(surface);
        r94Var.U = surface;
        r94Var.f1(i, i2);
    }

    @Override
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        r94 r94Var = this.a;
        ArrayList arrayList = r94Var.t0;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            if (((vpc) ((npc) obj)).K.onSurfaceDestroyed(surfaceTexture)) {
                return false;
            }
        }
        wg2 wg2Var = r94Var.s0;
        if (wg2Var != null) {
            wg2Var.execute(new wy3(this, surfaceTexture));
            return true;
        }
        r94Var.q1(null);
        r94Var.f1(0, 0);
        return true;
    }

    @Override
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        r94 r94Var = this.a;
        wg2 wg2Var = r94Var.s0;
        if (wg2Var != null) {
            wg2Var.execute(new au(this, surfaceTexture, i, i2));
        } else {
            r94Var.f1(i, i2);
        }
    }

    @Override
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        r94 r94Var = this.a;
        wg2 wg2Var = r94Var.s0;
        if (wg2Var != null) {
            wg2Var.execute(new a34(this, surfaceTexture, (byte) 8));
            return;
        }
        ArrayList arrayList = r94Var.t0;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((vpc) ((npc) obj)).K.onSurfaceTextureUpdated(surfaceTexture);
        }
    }

    @Override
    public final void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
        this.a.f1(i2, i3);
    }

    @Override
    public final void surfaceCreated(SurfaceHolder surfaceHolder) {
        r94 r94Var = this.a;
        if (r94Var.W) {
            r94Var.q1(surfaceHolder.getSurface());
        }
    }

    @Override
    public final void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        r94 r94Var = this.a;
        if (r94Var.W) {
            r94Var.q1(null);
        }
        r94Var.f1(0, 0);
    }
}

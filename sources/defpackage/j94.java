package defpackage;

import android.graphics.SurfaceTexture;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.TextureView;
import java.util.ArrayList;
public final class j94 implements xpc, x40, SurfaceHolder.Callback, TextureView.SurfaceTextureListener {
    public final o94 a;

    public j94(o94 o94Var) {
        this.a = o94Var;
    }

    @Override
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        o94 o94Var = this.a;
        wg2 wg2Var = o94Var.s0;
        if (wg2Var != null) {
            wg2Var.execute(new ir1(this, surfaceTexture, i, i2, (byte) 5));
            return;
        }
        Surface surface = new Surface(surfaceTexture);
        o94Var.q1(surface);
        o94Var.U = surface;
        o94Var.f1(i, i2);
    }

    @Override
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        o94 o94Var = this.a;
        ArrayList arrayList = o94Var.t0;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            if (((mpc) ((epc) obj)).K.onSurfaceDestroyed(surfaceTexture)) {
                return false;
            }
        }
        wg2 wg2Var = o94Var.s0;
        if (wg2Var != null) {
            wg2Var.execute(new ty3(this, surfaceTexture));
            return true;
        }
        o94Var.q1(null);
        o94Var.f1(0, 0);
        return true;
    }

    @Override
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        o94 o94Var = this.a;
        wg2 wg2Var = o94Var.s0;
        if (wg2Var != null) {
            wg2Var.execute(new au(this, surfaceTexture, i, i2));
        } else {
            o94Var.f1(i, i2);
        }
    }

    @Override
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        o94 o94Var = this.a;
        wg2 wg2Var = o94Var.s0;
        if (wg2Var != null) {
            wg2Var.execute(new x24(this, surfaceTexture, (byte) 8));
            return;
        }
        ArrayList arrayList = o94Var.t0;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((mpc) ((epc) obj)).K.onSurfaceTextureUpdated(surfaceTexture);
        }
    }

    @Override
    public final void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
        this.a.f1(i2, i3);
    }

    @Override
    public final void surfaceCreated(SurfaceHolder surfaceHolder) {
        o94 o94Var = this.a;
        if (o94Var.W) {
            o94Var.q1(surfaceHolder.getSurface());
        }
    }

    @Override
    public final void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        o94 o94Var = this.a;
        if (o94Var.W) {
            o94Var.q1(null);
        }
        o94Var.f1(0, 0);
    }
}

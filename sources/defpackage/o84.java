package defpackage;

import android.graphics.SurfaceTexture;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.TextureView;
import java.util.ArrayList;
public final class o84 implements xlc, l40, SurfaceHolder.Callback, TextureView.SurfaceTextureListener {
    public final t84 a;

    public o84(t84 t84Var) {
        this.a = t84Var;
    }

    @Override
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        t84 t84Var = this.a;
        fg2 fg2Var = t84Var.s0;
        if (fg2Var != null) {
            fg2Var.execute(new br1(this, surfaceTexture, i, i2, (byte) 5));
            return;
        }
        Surface surface = new Surface(surfaceTexture);
        t84Var.q1(surface);
        t84Var.U = surface;
        t84Var.f1(i, i2);
    }

    @Override
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        t84 t84Var = this.a;
        ArrayList arrayList = t84Var.t0;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            if (((mlc) ((elc) obj)).K.onSurfaceDestroyed(surfaceTexture)) {
                return false;
            }
        }
        fg2 fg2Var = t84Var.s0;
        if (fg2Var != null) {
            fg2Var.execute(new xx3(this, surfaceTexture));
            return true;
        }
        t84Var.q1(null);
        t84Var.f1(0, 0);
        return true;
    }

    @Override
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        t84 t84Var = this.a;
        fg2 fg2Var = t84Var.s0;
        if (fg2Var != null) {
            fg2Var.execute(new nt(this, surfaceTexture, i, i2));
        } else {
            t84Var.f1(i, i2);
        }
    }

    @Override
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        t84 t84Var = this.a;
        fg2 fg2Var = t84Var.s0;
        if (fg2Var != null) {
            fg2Var.execute(new c24(this, surfaceTexture, (byte) 9));
            return;
        }
        ArrayList arrayList = t84Var.t0;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((mlc) ((elc) obj)).K.onSurfaceTextureUpdated(surfaceTexture);
        }
    }

    @Override
    public final void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
        this.a.f1(i2, i3);
    }

    @Override
    public final void surfaceCreated(SurfaceHolder surfaceHolder) {
        t84 t84Var = this.a;
        if (t84Var.W) {
            t84Var.q1(surfaceHolder.getSurface());
        }
    }

    @Override
    public final void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        t84 t84Var = this.a;
        if (t84Var.W) {
            t84Var.q1(null);
        }
        t84Var.f1(0, 0);
    }
}

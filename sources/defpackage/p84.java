package defpackage;

import android.graphics.SurfaceTexture;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.TextureView;
import java.util.ArrayList;
public final class p84 implements xlc, m40, SurfaceHolder.Callback, TextureView.SurfaceTextureListener {
    public final u84 a;

    public p84(u84 u84Var) {
        this.a = u84Var;
    }

    @Override
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        u84 u84Var = this.a;
        gg2 gg2Var = u84Var.s0;
        if (gg2Var != null) {
            gg2Var.execute(new cr1(this, surfaceTexture, i, i2, (byte) 5));
            return;
        }
        Surface surface = new Surface(surfaceTexture);
        u84Var.q1(surface);
        u84Var.U = surface;
        u84Var.f1(i, i2);
    }

    @Override
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        u84 u84Var = this.a;
        ArrayList arrayList = u84Var.t0;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            if (((mlc) ((elc) obj)).K.onSurfaceDestroyed(surfaceTexture)) {
                return false;
            }
        }
        gg2 gg2Var = u84Var.s0;
        if (gg2Var != null) {
            gg2Var.execute(new yx3(this, surfaceTexture));
            return true;
        }
        u84Var.q1(null);
        u84Var.f1(0, 0);
        return true;
    }

    @Override
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        u84 u84Var = this.a;
        gg2 gg2Var = u84Var.s0;
        if (gg2Var != null) {
            gg2Var.execute(new ot(this, surfaceTexture, i, i2));
        } else {
            u84Var.f1(i, i2);
        }
    }

    @Override
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        u84 u84Var = this.a;
        gg2 gg2Var = u84Var.s0;
        if (gg2Var != null) {
            gg2Var.execute(new d24(this, surfaceTexture, (byte) 9));
            return;
        }
        ArrayList arrayList = u84Var.t0;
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
        u84 u84Var = this.a;
        if (u84Var.W) {
            u84Var.q1(surfaceHolder.getSurface());
        }
    }

    @Override
    public final void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        u84 u84Var = this.a;
        if (u84Var.W) {
            u84Var.q1(null);
        }
        u84Var.f1(0, 0);
    }
}

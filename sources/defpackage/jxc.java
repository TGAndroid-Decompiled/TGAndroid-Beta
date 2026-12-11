package defpackage;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.widget.ImageView;
public final class jxc extends g0d {
    public final byte E = 0;
    public final Object F;

    public jxc(v1d v1dVar, Context context, jnc jncVar) {
        super(context, jncVar, 0);
        this.F = v1dVar;
    }

    @Override
    public final void a() {
        byte b = this.E;
        Object obj = this.F;
        switch (b) {
            case 0:
                kxc kxcVar = (kxc) obj;
                kxcVar.o = true;
                setPaused(true);
                setVisibility(8);
                kxcVar.a.invalidate();
                return;
            default:
                setPaused(true);
                setVisibility(8);
                ((v1d) obj).a.setVisibility(0);
                return;
        }
    }

    @Override
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        switch (this.E) {
            case 1:
                ImageView imageView = ((v1d) this.F).a;
                super.onSurfaceTextureUpdated(surfaceTexture);
                if (this.n && imageView.getVisibility() == 0) {
                    imageView.setVisibility(4);
                    return;
                }
                return;
            default:
                super.onSurfaceTextureUpdated(surfaceTexture);
                return;
        }
    }

    public jxc(kxc kxcVar, Context context, gxc gxcVar) {
        super(context, gxcVar, 2);
        this.F = kxcVar;
    }
}

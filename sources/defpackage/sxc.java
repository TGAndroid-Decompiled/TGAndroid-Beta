package defpackage;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.widget.ImageView;
public final class sxc extends o0d {
    public final byte E = 1;
    public final Object F;

    public sxc(f2d f2dVar, Context context, e2d e2dVar) {
        super(context, e2dVar, 0);
        this.F = f2dVar;
    }

    @Override
    public final void a() {
        byte b = this.E;
        Object obj = this.F;
        switch (b) {
            case 0:
                txc txcVar = (txc) obj;
                txcVar.o = true;
                setPaused(true);
                setVisibility(8);
                txcVar.a.invalidate();
                return;
            default:
                setPaused(true);
                setVisibility(8);
                ((f2d) obj).a.setVisibility(0);
                return;
        }
    }

    @Override
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        switch (this.E) {
            case 1:
                ImageView imageView = ((f2d) this.F).a;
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

    public sxc(txc txcVar, Context context, pxc pxcVar) {
        super(context, pxcVar, 2);
        this.F = txcVar;
    }
}

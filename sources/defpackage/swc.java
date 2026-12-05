package defpackage;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.widget.ImageView;
public final class swc extends pzc {
    public final byte E = 1;
    public final Object F;

    public swc(e1d e1dVar, Context context, nnc nncVar) {
        super(context, nncVar, 0);
        this.F = e1dVar;
    }

    @Override
    public final void a() {
        byte b = this.E;
        Object obj = this.F;
        switch (b) {
            case 0:
                twc twcVar = (twc) obj;
                twcVar.o = true;
                setPaused(true);
                setVisibility(8);
                twcVar.a.invalidate();
                return;
            default:
                setPaused(true);
                setVisibility(8);
                ((e1d) obj).a.setVisibility(0);
                return;
        }
    }

    @Override
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        switch (this.E) {
            case 1:
                ImageView imageView = ((e1d) this.F).a;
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

    public swc(twc twcVar, Context context, owc owcVar) {
        super(context, owcVar, 2);
        this.F = twcVar;
    }
}

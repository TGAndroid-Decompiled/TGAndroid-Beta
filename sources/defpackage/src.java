package defpackage;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.widget.ImageView;
public final class src extends nuc {
    public final byte E = 1;
    public final Object F;

    public src(ewc ewcVar, Context context, snc sncVar) {
        super(context, sncVar, 0);
        this.F = ewcVar;
    }

    @Override
    public final void a() {
        byte b = this.E;
        Object obj = this.F;
        switch (b) {
            case 0:
                trc trcVar = (trc) obj;
                trcVar.o = true;
                setPaused(true);
                setVisibility(8);
                trcVar.a.invalidate();
                return;
            default:
                setPaused(true);
                setVisibility(8);
                ((ewc) obj).a.setVisibility(0);
                return;
        }
    }

    @Override
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        switch (this.E) {
            case 1:
                ImageView imageView = ((ewc) this.F).a;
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

    public src(trc trcVar, Context context, prc prcVar) {
        super(context, prcVar, 2);
        this.F = trcVar;
    }
}

package defpackage;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.widget.ImageView;
public final class sve extends pye {
    public final byte H = 1;
    public final Object I;

    public sve(h0f h0fVar, Context context, mre mreVar) {
        super(context, mreVar, 0);
        this.I = h0fVar;
    }

    @Override
    public final void a() {
        byte b = this.H;
        Object obj = this.I;
        switch (b) {
            case 0:
                tve tveVar = (tve) obj;
                tveVar.o = true;
                setPaused(true);
                setVisibility(8);
                tveVar.a.invalidate();
                return;
            default:
                setPaused(true);
                setVisibility(8);
                ((h0f) obj).a.setVisibility(0);
                return;
        }
    }

    @Override
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        switch (this.H) {
            case 1:
                ImageView imageView = ((h0f) this.I).a;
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

    public sve(tve tveVar, Context context, pve pveVar) {
        super(context, pveVar, 2);
        this.I = tveVar;
    }
}

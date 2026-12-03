package defpackage;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.widget.ImageView;
public final class bvc extends xxc {
    public final byte E = 0;
    public final Object F;

    public bvc(ozc ozcVar, Context context, hqc hqcVar) {
        super(context, hqcVar, 0);
        this.F = ozcVar;
    }

    @Override
    public final void a() {
        byte b = this.E;
        Object obj = this.F;
        switch (b) {
            case 0:
                cvc cvcVar = (cvc) obj;
                cvcVar.o = true;
                setPaused(true);
                setVisibility(8);
                cvcVar.a.invalidate();
                return;
            default:
                setPaused(true);
                setVisibility(8);
                ((ozc) obj).a.setVisibility(0);
                return;
        }
    }

    @Override
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        switch (this.E) {
            case 1:
                ImageView imageView = ((ozc) this.F).a;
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

    public bvc(cvc cvcVar, Context context, yuc yucVar) {
        super(context, yucVar, 2);
        this.F = cvcVar;
    }
}

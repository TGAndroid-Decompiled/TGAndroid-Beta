package defpackage;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.widget.ImageView;
public final class csc extends xuc {
    public final byte E = 0;
    public final Object F;

    public csc(owc owcVar, Context context, boc bocVar) {
        super(context, bocVar, 0);
        this.F = owcVar;
    }

    @Override
    public final void a() {
        byte b = this.E;
        Object obj = this.F;
        switch (b) {
            case 0:
                dsc dscVar = (dsc) obj;
                dscVar.o = true;
                setPaused(true);
                setVisibility(8);
                dscVar.a.invalidate();
                return;
            default:
                setPaused(true);
                setVisibility(8);
                ((owc) obj).a.setVisibility(0);
                return;
        }
    }

    @Override
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        switch (this.E) {
            case 1:
                ImageView imageView = ((owc) this.F).a;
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

    public csc(dsc dscVar, Context context, zrc zrcVar) {
        super(context, zrcVar, 2);
        this.F = dscVar;
    }
}

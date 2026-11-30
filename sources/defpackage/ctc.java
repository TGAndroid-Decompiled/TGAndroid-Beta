package defpackage;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.widget.ImageView;
public final class ctc extends yvc {
    public final byte E = 0;
    public final Object F;

    public ctc(pxc pxcVar, Context context, zoc zocVar) {
        super(context, zocVar, 0);
        this.F = pxcVar;
    }

    @Override
    public final void a() {
        byte b = this.E;
        Object obj = this.F;
        switch (b) {
            case 0:
                dtc dtcVar = (dtc) obj;
                dtcVar.o = true;
                setPaused(true);
                setVisibility(8);
                dtcVar.a.invalidate();
                return;
            default:
                setPaused(true);
                setVisibility(8);
                ((pxc) obj).a.setVisibility(0);
                return;
        }
    }

    @Override
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        switch (this.E) {
            case 1:
                ImageView imageView = ((pxc) this.F).a;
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

    public ctc(dtc dtcVar, Context context, zsc zscVar) {
        super(context, zscVar, 2);
        this.F = dtcVar;
    }
}

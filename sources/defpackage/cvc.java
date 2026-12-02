package defpackage;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.widget.ImageView;
public final class cvc extends yxc {
    public final byte E = 0;
    public final Object F;

    public cvc(pzc pzcVar, Context context, iqc iqcVar) {
        super(context, iqcVar, 0);
        this.F = pzcVar;
    }

    @Override
    public final void a() {
        byte b = this.E;
        Object obj = this.F;
        switch (b) {
            case 0:
                dvc dvcVar = (dvc) obj;
                dvcVar.o = true;
                setPaused(true);
                setVisibility(8);
                dvcVar.a.invalidate();
                return;
            default:
                setPaused(true);
                setVisibility(8);
                ((pzc) obj).a.setVisibility(0);
                return;
        }
    }

    @Override
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        switch (this.E) {
            case 1:
                ImageView imageView = ((pzc) this.F).a;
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

    public cvc(dvc dvcVar, Context context, zuc zucVar) {
        super(context, zucVar, 2);
        this.F = dvcVar;
    }
}

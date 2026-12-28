package defpackage;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.widget.ImageView;
public final class fmf extends bpf {
    public final byte H = 0;
    public final Object I;

    public fmf(uqf uqfVar, Context context, ehf ehfVar) {
        super(context, ehfVar, 0);
        this.I = uqfVar;
    }

    @Override
    public final void a() {
        byte b = this.H;
        Object obj = this.I;
        switch (b) {
            case 0:
                gmf gmfVar = (gmf) obj;
                gmfVar.o = true;
                setPaused(true);
                setVisibility(8);
                gmfVar.a.invalidate();
                return;
            default:
                setPaused(true);
                setVisibility(8);
                ((uqf) obj).a.setVisibility(0);
                return;
        }
    }

    @Override
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        switch (this.H) {
            case 1:
                ImageView imageView = ((uqf) this.I).a;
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

    public fmf(gmf gmfVar, Context context, cmf cmfVar) {
        super(context, cmfVar, 2);
        this.I = gmfVar;
    }
}

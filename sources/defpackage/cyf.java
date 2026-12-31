package defpackage;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.widget.ImageView;
public final class cyf extends v0g {
    public final byte H = 0;
    public final Object I;

    public cyf(l2g l2gVar, Context context, tof tofVar) {
        super(context, tofVar, 0);
        this.I = l2gVar;
    }

    @Override
    public final void a() {
        byte b = this.H;
        Object obj = this.I;
        switch (b) {
            case 0:
                dyf dyfVar = (dyf) obj;
                dyfVar.o = true;
                setPaused(true);
                setVisibility(8);
                dyfVar.a.invalidate();
                return;
            default:
                setPaused(true);
                setVisibility(8);
                ((l2g) obj).a.setVisibility(0);
                return;
        }
    }

    @Override
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        switch (this.H) {
            case 1:
                ImageView imageView = ((l2g) this.I).a;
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

    public cyf(dyf dyfVar, Context context, zxf zxfVar) {
        super(context, zxfVar, 2);
        this.I = dyfVar;
    }
}

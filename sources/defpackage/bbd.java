package defpackage;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.widget.ImageView;
public final class bbd extends xdd {
    public final byte H = 0;
    public final Object I;

    public bbd(rfd rfdVar, Context context, z5d z5dVar) {
        super(context, z5dVar, 0);
        this.I = rfdVar;
    }

    @Override
    public final void a() {
        byte b = this.H;
        Object obj = this.I;
        switch (b) {
            case 0:
                cbd cbdVar = (cbd) obj;
                cbdVar.o = true;
                setPaused(true);
                setVisibility(8);
                cbdVar.a.invalidate();
                return;
            default:
                setPaused(true);
                setVisibility(8);
                ((rfd) obj).a.setVisibility(0);
                return;
        }
    }

    @Override
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        switch (this.H) {
            case 1:
                ImageView imageView = ((rfd) this.I).a;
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

    public bbd(cbd cbdVar, Context context, yad yadVar) {
        super(context, yadVar, 2);
        this.I = cbdVar;
    }
}

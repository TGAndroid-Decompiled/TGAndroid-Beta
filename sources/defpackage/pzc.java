package defpackage;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.widget.ImageView;
public final class pzc extends m2d {
    public final byte E = 1;
    public final Object F;

    public pzc(d4d d4dVar, Context context, i2d i2dVar) {
        super(context, i2dVar, 0);
        this.F = d4dVar;
    }

    @Override
    public final void a() {
        byte b = this.E;
        Object obj = this.F;
        switch (b) {
            case 0:
                qzc qzcVar = (qzc) obj;
                qzcVar.o = true;
                setPaused(true);
                setVisibility(8);
                qzcVar.a.invalidate();
                return;
            default:
                setPaused(true);
                setVisibility(8);
                ((d4d) obj).a.setVisibility(0);
                return;
        }
    }

    @Override
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        switch (this.E) {
            case 1:
                ImageView imageView = ((d4d) this.F).a;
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

    public pzc(qzc qzcVar, Context context, mzc mzcVar) {
        super(context, mzcVar, 2);
        this.F = qzcVar;
    }
}

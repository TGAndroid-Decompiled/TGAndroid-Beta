package defpackage;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.widget.ImageView;
public final class cuc extends ywc {
    public final byte E = 0;
    public final Object F;

    public cuc(qyc qycVar, Context context, gpc gpcVar) {
        super(context, gpcVar, 0);
        this.F = qycVar;
    }

    @Override
    public final void a() {
        byte b = this.E;
        Object obj = this.F;
        switch (b) {
            case 0:
                duc ducVar = (duc) obj;
                ducVar.o = true;
                setPaused(true);
                setVisibility(8);
                ducVar.a.invalidate();
                return;
            default:
                setPaused(true);
                setVisibility(8);
                ((qyc) obj).a.setVisibility(0);
                return;
        }
    }

    @Override
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        switch (this.E) {
            case 1:
                ImageView imageView = ((qyc) this.F).a;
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

    public cuc(duc ducVar, Context context, ztc ztcVar) {
        super(context, ztcVar, 2);
        this.F = ducVar;
    }
}

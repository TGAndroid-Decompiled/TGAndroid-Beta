package defpackage;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.widget.ImageView;
public final class czc extends y1d {
    public final byte E = 0;
    public final Object F;

    public czc(p3d p3dVar, Context context, q2d q2dVar) {
        super(context, q2dVar, 0);
        this.F = p3dVar;
    }

    @Override
    public final void a() {
        byte b = this.E;
        Object obj = this.F;
        switch (b) {
            case 0:
                dzc dzcVar = (dzc) obj;
                dzcVar.o = true;
                setPaused(true);
                setVisibility(8);
                dzcVar.a.invalidate();
                return;
            default:
                setPaused(true);
                setVisibility(8);
                ((p3d) obj).a.setVisibility(0);
                return;
        }
    }

    @Override
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        switch (this.E) {
            case 1:
                ImageView imageView = ((p3d) this.F).a;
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

    public czc(dzc dzcVar, Context context, zyc zycVar) {
        super(context, zycVar, 2);
        this.F = dzcVar;
    }
}

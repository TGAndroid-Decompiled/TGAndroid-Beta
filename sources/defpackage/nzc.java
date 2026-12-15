package defpackage;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.widget.ImageView;
public final class nzc extends j2d {
    public final byte E = 1;
    public final Object F;

    public nzc(b4d b4dVar, Context context, b3d b3dVar) {
        super(context, b3dVar, 0);
        this.F = b4dVar;
    }

    @Override
    public final void a() {
        byte b = this.E;
        Object obj = this.F;
        switch (b) {
            case 0:
                ozc ozcVar = (ozc) obj;
                ozcVar.o = true;
                setPaused(true);
                setVisibility(8);
                ozcVar.a.invalidate();
                return;
            default:
                setPaused(true);
                setVisibility(8);
                ((b4d) obj).a.setVisibility(0);
                return;
        }
    }

    @Override
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        switch (this.E) {
            case 1:
                ImageView imageView = ((b4d) this.F).a;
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

    public nzc(ozc ozcVar, Context context, kzc kzcVar) {
        super(context, kzcVar, 2);
        this.F = ozcVar;
    }
}

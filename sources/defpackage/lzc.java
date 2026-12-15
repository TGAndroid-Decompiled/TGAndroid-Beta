package defpackage;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.widget.ImageView;
public final class lzc extends h2d {
    public final byte E = 0;
    public final Object F;

    public lzc(z3d z3dVar, Context context, z2d z2dVar) {
        super(context, z2dVar, 0);
        this.F = z3dVar;
    }

    @Override
    public final void a() {
        byte b = this.E;
        Object obj = this.F;
        switch (b) {
            case 0:
                mzc mzcVar = (mzc) obj;
                mzcVar.o = true;
                setPaused(true);
                setVisibility(8);
                mzcVar.a.invalidate();
                return;
            default:
                setPaused(true);
                setVisibility(8);
                ((z3d) obj).a.setVisibility(0);
                return;
        }
    }

    @Override
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        switch (this.E) {
            case 1:
                ImageView imageView = ((z3d) this.F).a;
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

    public lzc(mzc mzcVar, Context context, izc izcVar) {
        super(context, izcVar, 2);
        this.F = mzcVar;
    }
}

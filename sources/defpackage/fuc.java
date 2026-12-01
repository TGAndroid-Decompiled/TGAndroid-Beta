package defpackage;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.widget.ImageView;
public final class fuc extends bxc {
    public final byte E = 0;
    public final Object F;

    public fuc(tyc tycVar, Context context, kpc kpcVar) {
        super(context, kpcVar, 0);
        this.F = tycVar;
    }

    @Override
    public final void a() {
        byte b = this.E;
        Object obj = this.F;
        switch (b) {
            case 0:
                guc gucVar = (guc) obj;
                gucVar.o = true;
                setPaused(true);
                setVisibility(8);
                gucVar.a.invalidate();
                return;
            default:
                setPaused(true);
                setVisibility(8);
                ((tyc) obj).a.setVisibility(0);
                return;
        }
    }

    @Override
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        switch (this.E) {
            case 1:
                ImageView imageView = ((tyc) this.F).a;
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

    public fuc(guc gucVar, Context context, cuc cucVar) {
        super(context, cucVar, 2);
        this.F = gucVar;
    }
}

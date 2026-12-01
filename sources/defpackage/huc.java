package defpackage;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.widget.ImageView;
public final class huc extends cxc {
    public final byte E = 0;
    public final Object F;

    public huc(uyc uycVar, Context context, lpc lpcVar) {
        super(context, lpcVar, 0);
        this.F = uycVar;
    }

    @Override
    public final void a() {
        byte b = this.E;
        Object obj = this.F;
        switch (b) {
            case 0:
                iuc iucVar = (iuc) obj;
                iucVar.o = true;
                setPaused(true);
                setVisibility(8);
                iucVar.a.invalidate();
                return;
            default:
                setPaused(true);
                setVisibility(8);
                ((uyc) obj).a.setVisibility(0);
                return;
        }
    }

    @Override
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        switch (this.E) {
            case 1:
                ImageView imageView = ((uyc) this.F).a;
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

    public huc(iuc iucVar, Context context, euc eucVar) {
        super(context, eucVar, 2);
        this.F = iucVar;
    }
}

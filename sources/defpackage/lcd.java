package defpackage;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.widget.ImageView;
public final class lcd extends ifd {
    public final byte H = 0;
    public final Object I;

    public lcd(ygd ygdVar, Context context, g8d g8dVar) {
        super(context, g8dVar, 0);
        this.I = ygdVar;
    }

    @Override
    public final void a() {
        byte b = this.H;
        Object obj = this.I;
        switch (b) {
            case 0:
                mcd mcdVar = (mcd) obj;
                mcdVar.o = true;
                setPaused(true);
                setVisibility(8);
                mcdVar.a.invalidate();
                return;
            default:
                setPaused(true);
                setVisibility(8);
                ((ygd) obj).a.setVisibility(0);
                return;
        }
    }

    @Override
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        switch (this.H) {
            case 1:
                ImageView imageView = ((ygd) this.I).a;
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

    public lcd(mcd mcdVar, Context context, icd icdVar) {
        super(context, icdVar, 2);
        this.I = mcdVar;
    }
}

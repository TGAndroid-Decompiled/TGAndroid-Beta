package defpackage;

import android.view.TextureView;
import org.telegram.messenger.video.VideoPlayerHolderBase;
public final class pm2 extends VideoPlayerHolderBase {
    public final byte a;
    public final Object b;

    public pm2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final boolean needRepeat() {
        switch (this.a) {
            case 0:
                return !((qm2) this.b).p.o0;
            default:
                return super.needRepeat();
        }
    }

    @Override
    public final void onRenderedFirstFrame() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                qm2 qm2Var = (qm2) obj;
                qm2Var.f = true;
                qm2Var.p.invalidate();
                return;
            default:
                ajc ajcVar = (ajc) obj;
                TextureView textureView = ajcVar.K;
                if (textureView != null && !ajcVar.G) {
                    textureView.setAlpha(0.0f);
                    textureView.animate().alpha(1.0f).setListener(new ocb(this, (byte) 17)).setDuration(200L);
                    return;
                }
                return;
        }
    }

    @Override
    public final void onStateChanged(boolean z, int i) {
        switch (this.a) {
            case 1:
                ajc ajcVar = (ajc) this.b;
                pm2 pm2Var = ajcVar.I;
                if (pm2Var != null) {
                    if (i == 4) {
                        pm2Var.seekTo(0L);
                        ajcVar.I.play();
                        return;
                    } else if (i == 1) {
                        pm2Var.play();
                        return;
                    } else {
                        return;
                    }
                }
                return;
            default:
                super.onStateChanged(z, i);
                return;
        }
    }

    @Override
    public final void onVideoSizeChanged(int i, int i2, int i3, float f) {
        switch (this.a) {
            case 0:
                hm.c3(new om2(this, i, i2, i3, (byte) 0));
                return;
            default:
                super.onVideoSizeChanged(i, i2, i3, f);
                return;
        }
    }
}

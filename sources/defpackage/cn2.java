package defpackage;

import android.view.TextureView;
import org.telegram.messenger.video.VideoPlayerHolderBase;
public final class cn2 extends VideoPlayerHolderBase {
    public final byte a;
    public final Object b;

    public cn2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final boolean needRepeat() {
        switch (this.a) {
            case 0:
                return !((dn2) this.b).p.r0;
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
                dn2 dn2Var = (dn2) obj;
                dn2Var.f = true;
                dn2Var.p.invalidate();
                return;
            default:
                ucf ucfVar = (ucf) obj;
                TextureView textureView = ucfVar.R;
                if (textureView != null && !ucfVar.N) {
                    textureView.setAlpha(0.0f);
                    textureView.animate().alpha(1.0f).setListener(new jxa(this, (byte) 28)).setDuration(200L);
                    return;
                }
                return;
        }
    }

    @Override
    public final void onStateChanged(boolean z, int i) {
        switch (this.a) {
            case 1:
                ucf ucfVar = (ucf) this.b;
                cn2 cn2Var = ucfVar.P;
                if (cn2Var != null) {
                    if (i == 4) {
                        cn2Var.seekTo(0L);
                        ucfVar.P.play();
                        return;
                    } else if (i == 1) {
                        cn2Var.play();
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
                nm.h3(new bn2(this, i, i2, i3, (byte) 0));
                return;
            default:
                super.onVideoSizeChanged(i, i2, i3, f);
                return;
        }
    }
}

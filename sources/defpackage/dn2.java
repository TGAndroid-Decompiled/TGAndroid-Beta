package defpackage;

import android.view.TextureView;
import org.telegram.messenger.video.VideoPlayerHolderBase;
public final class dn2 extends VideoPlayerHolderBase {
    public final byte a;
    public final Object b;

    public dn2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final boolean needRepeat() {
        switch (this.a) {
            case 0:
                return !((en2) this.b).p.r0;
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
                en2 en2Var = (en2) obj;
                en2Var.f = true;
                en2Var.p.invalidate();
                return;
            default:
                qgf qgfVar = (qgf) obj;
                TextureView textureView = qgfVar.R;
                if (textureView != null && !qgfVar.N) {
                    textureView.setAlpha(0.0f);
                    textureView.animate().alpha(1.0f).setListener(new eza(this, (byte) 28)).setDuration(200L);
                    return;
                }
                return;
        }
    }

    @Override
    public final void onStateChanged(boolean z, int i) {
        switch (this.a) {
            case 1:
                qgf qgfVar = (qgf) this.b;
                dn2 dn2Var = qgfVar.P;
                if (dn2Var != null) {
                    if (i == 4) {
                        dn2Var.seekTo(0L);
                        qgfVar.P.play();
                        return;
                    } else if (i == 1) {
                        dn2Var.play();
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
                nm.h3(new cn2(this, i, i2, i3, (byte) 0));
                return;
            default:
                super.onVideoSizeChanged(i, i2, i3, f);
                return;
        }
    }
}

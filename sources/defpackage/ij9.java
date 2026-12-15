package defpackage;

import org.webrtc.RenderSynchronizer;
public final class ij9 implements Runnable {
    public final byte a;
    public final RenderSynchronizer b;

    public ij9(RenderSynchronizer renderSynchronizer, byte b) {
        this.a = b;
        this.b = renderSynchronizer;
    }

    @Override
    public final void run() {
        byte b = this.a;
        RenderSynchronizer renderSynchronizer = this.b;
        switch (b) {
            case 0:
                RenderSynchronizer.a(renderSynchronizer);
                return;
            default:
                RenderSynchronizer.c(renderSynchronizer);
                return;
        }
    }
}

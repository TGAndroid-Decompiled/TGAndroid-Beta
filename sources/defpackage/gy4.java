package defpackage;

import org.telegram.ui.Components.FragmentContextView;
public final class gy4 implements Runnable {
    public final byte a;
    public final FragmentContextView b;

    public gy4(FragmentContextView fragmentContextView, byte b) {
        this.a = b;
        this.b = fragmentContextView;
    }

    @Override
    public final void run() {
        byte b = this.a;
        FragmentContextView fragmentContextView = this.b;
        switch (b) {
            case 0:
                float[] fArr = FragmentContextView.Z0;
                fragmentContextView.R.g = 0.0f;
                fragmentContextView.P.invalidate();
                return;
            default:
                float[] fArr2 = FragmentContextView.Z0;
                fragmentContextView.o(true);
                return;
        }
    }
}

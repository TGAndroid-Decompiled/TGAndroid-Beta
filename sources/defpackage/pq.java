package defpackage;

import android.view.ViewGroup;
import java.util.WeakHashMap;
public final class pq implements Runnable {
    public final byte a;
    public final ar b;

    public pq(ar arVar, byte b) {
        this.a = b;
        this.b = arVar;
    }

    @Override
    public final void run() {
        ViewGroup viewGroup;
        byte b = this.a;
        ar arVar = this.b;
        switch (b) {
            case 0:
                if ((arVar.m0 & 1) != 0) {
                    arVar.j(0);
                }
                if ((arVar.m0 & 4096) != 0) {
                    arVar.j(108);
                }
                arVar.l0 = false;
                arVar.m0 = 0;
                return;
            default:
                arVar.I.showAtLocation(arVar.H, 55, 0, 0);
                jpe jpeVar = arVar.K;
                if (jpeVar != null) {
                    jpeVar.b();
                }
                if (arVar.M && (viewGroup = arVar.N) != null) {
                    WeakHashMap weakHashMap = sne.a;
                    if (viewGroup.isLaidOut()) {
                        arVar.H.setAlpha(0.0f);
                        jpe a = sne.a(arVar.H);
                        a.a(1.0f);
                        arVar.K = a;
                        a.d(new qq(this, (byte) 0));
                        return;
                    }
                }
                arVar.H.setAlpha(1.0f);
                arVar.H.setVisibility(0);
                return;
        }
    }
}

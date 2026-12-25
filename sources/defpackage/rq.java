package defpackage;

import android.view.ViewGroup;
import java.util.WeakHashMap;
public final class rq implements Runnable {
    public final byte a;
    public final cr b;

    public rq(cr crVar, byte b) {
        this.a = b;
        this.b = crVar;
    }

    @Override
    public final void run() {
        ViewGroup viewGroup;
        byte b = this.a;
        cr crVar = this.b;
        switch (b) {
            case 0:
                if ((crVar.m0 & 1) != 0) {
                    crVar.j(0);
                }
                if ((crVar.m0 & 4096) != 0) {
                    crVar.j(108);
                }
                crVar.l0 = false;
                crVar.m0 = 0;
                return;
            default:
                crVar.I.showAtLocation(crVar.H, 55, 0, 0);
                s4d s4dVar = crVar.K;
                if (s4dVar != null) {
                    s4dVar.b();
                }
                if (crVar.M && (viewGroup = crVar.N) != null) {
                    WeakHashMap weakHashMap = b3d.a;
                    if (viewGroup.isLaidOut()) {
                        crVar.H.setAlpha(0.0f);
                        s4d a = b3d.a(crVar.H);
                        a.a(1.0f);
                        crVar.K = a;
                        a.d(new sq(this, (byte) 0));
                        return;
                    }
                }
                crVar.H.setAlpha(1.0f);
                crVar.H.setVisibility(0);
                return;
        }
    }
}

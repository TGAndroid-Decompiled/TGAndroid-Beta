package defpackage;

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class pwa implements Runnable {
    public final byte a;
    public final rwa b;

    public pwa(rwa rwaVar, byte b) {
        this.a = b;
        this.b = rwaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        rwa rwaVar = this.b;
        switch (b) {
            case 0:
                if (rwaVar.j.isEmpty()) {
                    rwaVar.i = true;
                    rwa.n = null;
                    qwa qwaVar = rwaVar.f;
                    if (qwaVar != null) {
                        qwaVar.a = false;
                        rwaVar.f = null;
                    }
                    rwaVar.d.removeView(rwaVar.e);
                    if (rwaVar.d.getParent() instanceof ViewGroup) {
                        ((ViewGroup) rwaVar.d.getParent()).removeView(rwaVar.d);
                        return;
                    }
                    return;
                }
                return;
            default:
                ArrayList arrayList = rwaVar.j;
                for (int i = 0; i < arrayList.size(); i++) {
                    ((View) arrayList.get(i)).invalidate();
                }
                return;
        }
    }
}

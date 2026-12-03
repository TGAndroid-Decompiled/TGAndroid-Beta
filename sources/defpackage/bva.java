package defpackage;

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class bva implements Runnable {
    public final byte a;
    public final dva b;

    public bva(dva dvaVar, byte b) {
        this.a = b;
        this.b = dvaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        dva dvaVar = this.b;
        switch (b) {
            case 0:
                if (dvaVar.j.isEmpty()) {
                    dvaVar.i = true;
                    dva.n = null;
                    cva cvaVar = dvaVar.f;
                    if (cvaVar != null) {
                        cvaVar.a = false;
                        dvaVar.f = null;
                    }
                    dvaVar.d.removeView(dvaVar.e);
                    if (dvaVar.d.getParent() instanceof ViewGroup) {
                        ((ViewGroup) dvaVar.d.getParent()).removeView(dvaVar.d);
                        return;
                    }
                    return;
                }
                return;
            default:
                ArrayList arrayList = dvaVar.j;
                for (int i = 0; i < arrayList.size(); i++) {
                    ((View) arrayList.get(i)).invalidate();
                }
                return;
        }
    }
}

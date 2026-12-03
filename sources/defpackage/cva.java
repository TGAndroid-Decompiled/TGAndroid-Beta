package defpackage;

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class cva implements Runnable {
    public final byte a;
    public final eva b;

    public cva(eva evaVar, byte b) {
        this.a = b;
        this.b = evaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        eva evaVar = this.b;
        switch (b) {
            case 0:
                if (evaVar.j.isEmpty()) {
                    evaVar.i = true;
                    eva.n = null;
                    dva dvaVar = evaVar.f;
                    if (dvaVar != null) {
                        dvaVar.a = false;
                        evaVar.f = null;
                    }
                    evaVar.d.removeView(evaVar.e);
                    if (evaVar.d.getParent() instanceof ViewGroup) {
                        ((ViewGroup) evaVar.d.getParent()).removeView(evaVar.d);
                        return;
                    }
                    return;
                }
                return;
            default:
                ArrayList arrayList = evaVar.j;
                for (int i = 0; i < arrayList.size(); i++) {
                    ((View) arrayList.get(i)).invalidate();
                }
                return;
        }
    }
}

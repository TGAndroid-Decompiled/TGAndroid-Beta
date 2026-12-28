package defpackage;

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class mxa implements Runnable {
    public final byte a;
    public final oxa b;

    public mxa(oxa oxaVar, byte b) {
        this.a = b;
        this.b = oxaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        oxa oxaVar = this.b;
        switch (b) {
            case 0:
                if (oxaVar.j.isEmpty()) {
                    oxaVar.i = true;
                    oxa.n = null;
                    nxa nxaVar = oxaVar.f;
                    if (nxaVar != null) {
                        nxaVar.a = false;
                        oxaVar.f = null;
                    }
                    oxaVar.d.removeView(oxaVar.e);
                    if (oxaVar.d.getParent() instanceof ViewGroup) {
                        ((ViewGroup) oxaVar.d.getParent()).removeView(oxaVar.d);
                        return;
                    }
                    return;
                }
                return;
            default:
                ArrayList arrayList = oxaVar.j;
                for (int i = 0; i < arrayList.size(); i++) {
                    ((View) arrayList.get(i)).invalidate();
                }
                return;
        }
    }
}

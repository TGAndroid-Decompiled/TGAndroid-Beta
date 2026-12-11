package defpackage;

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class nxa implements Runnable {
    public final byte a;
    public final pxa b;

    public nxa(pxa pxaVar, byte b) {
        this.a = b;
        this.b = pxaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        pxa pxaVar = this.b;
        switch (b) {
            case 0:
                if (pxaVar.j.isEmpty()) {
                    pxaVar.i = true;
                    pxa.n = null;
                    oxa oxaVar = pxaVar.f;
                    if (oxaVar != null) {
                        oxaVar.a = false;
                        pxaVar.f = null;
                    }
                    pxaVar.d.removeView(pxaVar.e);
                    if (pxaVar.d.getParent() instanceof ViewGroup) {
                        ((ViewGroup) pxaVar.d.getParent()).removeView(pxaVar.d);
                        return;
                    }
                    return;
                }
                return;
            default:
                ArrayList arrayList = pxaVar.j;
                for (int i = 0; i < arrayList.size(); i++) {
                    ((View) arrayList.get(i)).invalidate();
                }
                return;
        }
    }
}

package defpackage;

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class txa implements Runnable {
    public final byte a;
    public final vxa b;

    public txa(vxa vxaVar, byte b) {
        this.a = b;
        this.b = vxaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        vxa vxaVar = this.b;
        switch (b) {
            case 0:
                if (vxaVar.j.isEmpty()) {
                    vxaVar.i = true;
                    vxa.n = null;
                    uxa uxaVar = vxaVar.f;
                    if (uxaVar != null) {
                        uxaVar.a = false;
                        vxaVar.f = null;
                    }
                    vxaVar.d.removeView(vxaVar.e);
                    if (vxaVar.d.getParent() instanceof ViewGroup) {
                        ((ViewGroup) vxaVar.d.getParent()).removeView(vxaVar.d);
                        return;
                    }
                    return;
                }
                return;
            default:
                ArrayList arrayList = vxaVar.j;
                for (int i = 0; i < arrayList.size(); i++) {
                    ((View) arrayList.get(i)).invalidate();
                }
                return;
        }
    }
}

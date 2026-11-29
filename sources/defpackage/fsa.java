package defpackage;

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class fsa implements Runnable {
    public final byte a;
    public final hsa b;

    public fsa(hsa hsaVar, byte b) {
        this.a = b;
        this.b = hsaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        hsa hsaVar = this.b;
        switch (b) {
            case 0:
                if (hsaVar.j.isEmpty()) {
                    hsaVar.i = true;
                    hsa.n = null;
                    gsa gsaVar = hsaVar.f;
                    if (gsaVar != null) {
                        gsaVar.a = false;
                        hsaVar.f = null;
                    }
                    hsaVar.d.removeView(hsaVar.e);
                    if (hsaVar.d.getParent() instanceof ViewGroup) {
                        ((ViewGroup) hsaVar.d.getParent()).removeView(hsaVar.d);
                        return;
                    }
                    return;
                }
                return;
            default:
                ArrayList arrayList = hsaVar.j;
                for (int i = 0; i < arrayList.size(); i++) {
                    ((View) arrayList.get(i)).invalidate();
                }
                return;
        }
    }
}

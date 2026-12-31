package defpackage;

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class psa implements Runnable {
    public final byte a;
    public final rsa b;

    public psa(rsa rsaVar, byte b) {
        this.a = b;
        this.b = rsaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        rsa rsaVar = this.b;
        switch (b) {
            case 0:
                if (rsaVar.j.isEmpty()) {
                    rsaVar.i = true;
                    rsa.n = null;
                    qsa qsaVar = rsaVar.f;
                    if (qsaVar != null) {
                        qsaVar.a = false;
                        rsaVar.f = null;
                    }
                    rsaVar.d.removeView(rsaVar.e);
                    if (rsaVar.d.getParent() instanceof ViewGroup) {
                        ((ViewGroup) rsaVar.d.getParent()).removeView(rsaVar.d);
                        return;
                    }
                    return;
                }
                return;
            default:
                ArrayList arrayList = rsaVar.j;
                for (int i = 0; i < arrayList.size(); i++) {
                    ((View) arrayList.get(i)).invalidate();
                }
                return;
        }
    }
}

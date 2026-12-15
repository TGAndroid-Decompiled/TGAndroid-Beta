package defpackage;

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class cza implements Runnable {
    public final byte a;
    public final eza b;

    public cza(eza ezaVar, byte b) {
        this.a = b;
        this.b = ezaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        eza ezaVar = this.b;
        switch (b) {
            case 0:
                if (ezaVar.j.isEmpty()) {
                    ezaVar.i = true;
                    eza.n = null;
                    dza dzaVar = ezaVar.f;
                    if (dzaVar != null) {
                        dzaVar.a = false;
                        ezaVar.f = null;
                    }
                    ezaVar.d.removeView(ezaVar.e);
                    if (ezaVar.d.getParent() instanceof ViewGroup) {
                        ((ViewGroup) ezaVar.d.getParent()).removeView(ezaVar.d);
                        return;
                    }
                    return;
                }
                return;
            default:
                ArrayList arrayList = ezaVar.j;
                for (int i = 0; i < arrayList.size(); i++) {
                    ((View) arrayList.get(i)).invalidate();
                }
                return;
        }
    }
}

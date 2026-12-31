package defpackage;

import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public final class mn8 implements Runnable {
    public final byte a = 0;
    public final sn8 b;
    public final boolean c;
    public final toc d;
    public final e e;
    public final ArrayList f;

    public mn8(sn8 sn8Var, boolean z, toc tocVar, e eVar, ArrayList arrayList) {
        this.b = sn8Var;
        this.c = z;
        this.d = tocVar;
        this.e = eVar;
        this.f = arrayList;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.f;
        e eVar = this.e;
        toc tocVar = this.d;
        boolean z = this.c;
        sn8 sn8Var = this.b;
        switch (b) {
            case 0:
                if (!z) {
                    eVar.getSendMessagesHelper().v0(sn8Var.L, null, null);
                } else {
                    arrayList.remove(tocVar);
                    eVar.getSendMessagesHelper().v0(sn8Var.L, arrayList, null);
                }
                sn8Var.b(true);
                return;
            default:
                if (!z) {
                    ArrayList arrayList2 = new ArrayList(1);
                    arrayList2.add(tocVar);
                    eVar.getSendMessagesHelper().v0(sn8Var.L, arrayList2, null);
                } else {
                    arrayList.add(tocVar);
                    eVar.getSendMessagesHelper().v0(sn8Var.L, arrayList, null);
                }
                sn8Var.b(true);
                return;
        }
    }

    public mn8(sn8 sn8Var, boolean z, e eVar, ArrayList arrayList, toc tocVar) {
        this.b = sn8Var;
        this.c = z;
        this.e = eVar;
        this.f = arrayList;
        this.d = tocVar;
    }
}

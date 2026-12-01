package defpackage;

import android.content.Intent;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public final class q72 implements f42 {
    public final phc a;
    public final r41 b;
    public final e c;

    public q72(r41 r41Var, phc phcVar, e eVar) {
        this.a = phcVar;
        this.b = r41Var;
        this.c = eVar;
    }

    @Override
    public final void k(ArrayList arrayList, String str, ArrayList arrayList2, ArrayList arrayList3, boolean z, int i, long j, boolean z2, long j2) {
        if (!arrayList.isEmpty()) {
            this.a.a(new ol8((String) arrayList.get(0)));
        }
        this.b.W(true);
    }

    @Override
    public final void m(ArrayList arrayList, boolean z, int i, long j) {
        if (!arrayList.isEmpty()) {
            this.a.a(new pl8((jca) arrayList.get(0)));
        }
        this.b.W(true);
    }

    @Override
    public final void z() {
        try {
            Intent intent = new Intent("android.intent.action.GET_CONTENT");
            intent.setType("*/*");
            this.c.getParentActivity().startActivityForResult(intent, 28);
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }

    @Override
    public final void S() {
    }
}

package defpackage;

import android.content.Intent;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public final class d82 implements s42 {
    public final fkc a;
    public final e51 b;
    public final e c;

    public d82(e51 e51Var, fkc fkcVar, e eVar) {
        this.a = fkcVar;
        this.b = e51Var;
        this.c = eVar;
    }

    @Override
    public final void l(ArrayList arrayList, String str, ArrayList arrayList2, ArrayList arrayList3, boolean z, int i, long j, boolean z2, long j2) {
        if (!arrayList.isEmpty()) {
            this.a.a(new pn8((String) arrayList.get(0)));
        }
        this.b.W(true);
    }

    @Override
    public final void n(ArrayList arrayList, boolean z, int i, long j) {
        if (!arrayList.isEmpty()) {
            this.a.a(new qn8((jea) arrayList.get(0)));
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
            ef4.g(e, true);
        }
    }

    @Override
    public final void T() {
    }
}

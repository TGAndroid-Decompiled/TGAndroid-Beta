package defpackage;

import android.content.Intent;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public final class m92 implements z52 {
    public final yvc a;
    public final f61 b;
    public final e c;

    public m92(f61 f61Var, yvc yvcVar, e eVar) {
        this.a = yvcVar;
        this.b = f61Var;
        this.c = eVar;
    }

    @Override
    public final void D() {
        try {
            Intent intent = new Intent("android.intent.action.GET_CONTENT");
            intent.setType("*/*");
            this.c.getParentActivity().startActivityForResult(intent, 28);
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    @Override
    public final void m(ArrayList arrayList, String str, ArrayList arrayList2, ArrayList arrayList3, boolean z, int i, long j, boolean z2, long j2) {
        if (!arrayList.isEmpty()) {
            this.a.a(new qw8((String) arrayList.get(0)));
        }
        this.b.V(true);
    }

    @Override
    public final void o(ArrayList arrayList, boolean z, int i, long j) {
        if (!arrayList.isEmpty()) {
            this.a.a(new rw8((moa) arrayList.get(0)));
        }
        this.b.V(true);
    }

    @Override
    public final void Y() {
    }
}

package defpackage;

import android.content.Intent;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public final class ca2 implements p62 {
    public final qhe a;
    public final z61 b;
    public final e c;

    public ca2(z61 z61Var, qhe qheVar, e eVar) {
        this.a = qheVar;
        this.b = z61Var;
        this.c = eVar;
    }

    @Override
    public final void D() {
        try {
            Intent intent = new Intent("android.intent.action.GET_CONTENT");
            intent.setType("*/*");
            this.c.getParentActivity().startActivityForResult(intent, 28);
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    @Override
    public final void m(ArrayList arrayList, String str, ArrayList arrayList2, ArrayList arrayList3, boolean z, int i, long j, boolean z2, long j2) {
        if (!arrayList.isEmpty()) {
            this.a.a(new yx8((String) arrayList.get(0)));
        }
        this.b.V(true);
    }

    @Override
    public final void o(ArrayList arrayList, boolean z, int i, long j) {
        if (!arrayList.isEmpty()) {
            this.a.a(new zx8((vpa) arrayList.get(0)));
        }
        this.b.V(true);
    }

    @Override
    public final void Y() {
    }
}

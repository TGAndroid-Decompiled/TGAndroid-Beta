package defpackage;

import android.content.Intent;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public final class e82 implements r42 {
    public final cqc a;
    public final l51 b;
    public final e c;

    public e82(l51 l51Var, cqc cqcVar, e eVar) {
        this.a = cqcVar;
        this.b = l51Var;
        this.c = eVar;
    }

    @Override
    public final void A() {
        try {
            Intent intent = new Intent("android.intent.action.GET_CONTENT");
            intent.setType("*/*");
            this.c.getParentActivity().startActivityForResult(intent, 28);
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override
    public final void l(ArrayList arrayList, String str, ArrayList arrayList2, ArrayList arrayList3, boolean z, int i, long j, boolean z2, long j2) {
        if (!arrayList.isEmpty()) {
            this.a.a(new pr8((String) arrayList.get(0)));
        }
        this.b.V(true);
    }

    @Override
    public final void n(ArrayList arrayList, boolean z, int i, long j) {
        if (!arrayList.isEmpty()) {
            this.a.a(new qr8((oia) arrayList.get(0)));
        }
        this.b.V(true);
    }

    @Override
    public final void S() {
    }
}

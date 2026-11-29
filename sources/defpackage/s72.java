package defpackage;

import android.content.Intent;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public final class s72 implements l42 {
    public final rfc a;
    public final f51 b;
    public final e c;

    public s72(f51 f51Var, rfc rfcVar, e eVar) {
        this.a = rfcVar;
        this.b = f51Var;
        this.c = eVar;
    }

    @Override
    public final void k(ArrayList arrayList, String str, ArrayList arrayList2, ArrayList arrayList3, boolean z, int i, long j, boolean z2, long j2) {
        if (!arrayList.isEmpty()) {
            this.a.a(new oj8((String) arrayList.get(0)));
        }
        this.b.a(true);
    }

    @Override
    public final void m(ArrayList arrayList, boolean z, int i, long j) {
        if (!arrayList.isEmpty()) {
            this.a.a(new pj8((iaa) arrayList.get(0)));
        }
        this.b.a(true);
    }

    @Override
    public final void y() {
        try {
            Intent intent = new Intent("android.intent.action.GET_CONTENT");
            intent.setType("*/*");
            this.c.getParentActivity().startActivityForResult(intent, 28);
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    @Override
    public final void S() {
    }
}

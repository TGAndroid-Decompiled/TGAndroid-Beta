package defpackage;

import android.content.Intent;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public final class ja2 implements w62 {
    public final kyc a;
    public final f71 b;
    public final e c;

    public ja2(f71 f71Var, kyc kycVar, e eVar) {
        this.a = kycVar;
        this.b = f71Var;
        this.c = eVar;
    }

    @Override
    public final void E() {
        try {
            Intent intent = new Intent("android.intent.action.GET_CONTENT");
            intent.setType("*/*");
            this.c.getParentActivity().startActivityForResult(intent, 28);
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }

    @Override
    public final void m(ArrayList arrayList, String str, ArrayList arrayList2, ArrayList arrayList3, boolean z, int i, long j, boolean z2, long j2) {
        if (!arrayList.isEmpty()) {
            this.a.a(new dy8((String) arrayList.get(0)));
        }
        this.b.V(true);
    }

    @Override
    public final void o(ArrayList arrayList, boolean z, int i, long j) {
        if (!arrayList.isEmpty()) {
            this.a.a(new ey8((dqa) arrayList.get(0)));
        }
        this.b.V(true);
    }

    @Override
    public final void Y() {
    }
}

package defpackage;

import android.content.Intent;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public final class i82 implements x42 {
    public final mkc a;
    public final j51 b;
    public final e c;

    public i82(j51 j51Var, mkc mkcVar, e eVar) {
        this.a = mkcVar;
        this.b = j51Var;
        this.c = eVar;
    }

    @Override
    public final void A() {
        try {
            Intent intent = new Intent("android.intent.action.GET_CONTENT");
            intent.setType("*/*");
            this.c.getParentActivity().startActivityForResult(intent, 28);
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    @Override
    public final void l(ArrayList arrayList, String str, ArrayList arrayList2, ArrayList arrayList3, boolean z, int i, long j, boolean z2, long j2) {
        if (!arrayList.isEmpty()) {
            this.a.a(new wn8((String) arrayList.get(0)));
        }
        this.b.W(true);
    }

    @Override
    public final void n(ArrayList arrayList, boolean z, int i, long j) {
        if (!arrayList.isEmpty()) {
            this.a.a(new xn8((uea) arrayList.get(0)));
        }
        this.b.W(true);
    }

    @Override
    public final void T() {
    }
}

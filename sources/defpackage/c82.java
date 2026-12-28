package defpackage;

import android.content.Intent;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public final class c82 implements r42 {
    public final d8f a;
    public final w51 b;
    public final e c;

    public c82(w51 w51Var, d8f d8fVar, e eVar) {
        this.a = d8fVar;
        this.b = w51Var;
        this.c = eVar;
    }

    @Override
    public final void E() {
        try {
            Intent intent = new Intent("android.intent.action.GET_CONTENT");
            intent.setType("*/*");
            this.c.getParentActivity().startActivityForResult(intent, 28);
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    @Override
    public final void m(ArrayList arrayList, String str, ArrayList arrayList2, ArrayList arrayList3, boolean z, int i, long j, boolean z2, long j2) {
        if (!arrayList.isEmpty()) {
            this.a.a(new op8((String) arrayList.get(0)));
        }
        this.b.V(true);
    }

    @Override
    public final void o(ArrayList arrayList, boolean z, int i, long j) {
        if (!arrayList.isEmpty()) {
            this.a.a(new pp8((ufa) arrayList.get(0)));
        }
        this.b.V(true);
    }

    @Override
    public final void Z() {
    }
}

package defpackage;

import android.content.Intent;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public final class d82 implements s42 {
    public final pic a;
    public final d51 b;
    public final e c;

    public d82(d51 d51Var, pic picVar, e eVar) {
        this.a = picVar;
        this.b = d51Var;
        this.c = eVar;
    }

    @Override
    public final void l(ArrayList arrayList, String str, ArrayList arrayList2, ArrayList arrayList3, boolean z, int i, long j, boolean z2, long j2) {
        if (!arrayList.isEmpty()) {
            this.a.a(new hm8((String) arrayList.get(0)));
        }
        this.b.W(true);
    }

    @Override
    public final void n(ArrayList arrayList, boolean z, int i, long j) {
        if (!arrayList.isEmpty()) {
            this.a.a(new im8((bda) arrayList.get(0)));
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
            ue4.g(e, true);
        }
    }

    @Override
    public final void T() {
    }
}

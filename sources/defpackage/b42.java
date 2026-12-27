package defpackage;

import android.content.Intent;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public final class b42 implements p62 {
    public final t42 a;

    public b42(t42 t42Var) {
        this.a = t42Var;
    }

    @Override
    public final void D() {
        t42 t42Var = this.a;
        p62 p62Var = t42Var.b1;
        if (p62Var != null) {
            p62Var.D();
            return;
        }
        e eVar = t42Var.n1;
        if (eVar instanceof p62) {
            ((p62) eVar).D();
        } else if (eVar instanceof rh8) {
            rh8 rh8Var = (rh8) eVar;
            try {
                Intent intent = new Intent("android.intent.action.GET_CONTENT");
                intent.putExtra("android.intent.extra.ALLOW_MULTIPLE", true);
                intent.setType("*/*");
                rh8Var.startActivityForResult(intent, 21);
            } catch (Exception e) {
                mk4.g(e, true);
            }
        }
    }

    @Override
    public final void Y() {
        this.a.J0(true);
    }

    @Override
    public final void m(ArrayList arrayList, String str, ArrayList arrayList2, ArrayList arrayList3, boolean z, int i, long j, boolean z2, long j2) {
        t42 t42Var = this.a;
        p62 p62Var = t42Var.b1;
        if (p62Var != null) {
            p62Var.m(arrayList, str, arrayList2, arrayList3, z, i, j, z2, j2);
            return;
        }
        e eVar = t42Var.n1;
        if (eVar instanceof p62) {
            ((p62) eVar).m(arrayList, str, arrayList2, arrayList3, z, i, j, z2, j2);
        } else if (eVar instanceof rh8) {
            rh8 rh8Var = (rh8) eVar;
            ArrayList arrayList4 = new ArrayList();
            int size = arrayList.size();
            for (int i2 = 0; i2 < size; i2++) {
                ?? obj = new Object();
                obj.c = (String) arrayList.get(i2);
                arrayList4.add(obj);
            }
            rh8Var.R1(arrayList4);
        }
    }

    @Override
    public final void o(ArrayList arrayList, boolean z, int i, long j) {
        t42 t42Var = this.a;
        p62 p62Var = t42Var.b1;
        if (p62Var != null) {
            p62Var.o(arrayList, z, i, j);
            return;
        }
        e eVar = t42Var.n1;
        if (eVar instanceof rx1) {
            ((rx1) eVar).o(arrayList, z, i, j);
        } else if (eVar instanceof rh8) {
            ((rh8) eVar).R1(arrayList);
        }
    }
}

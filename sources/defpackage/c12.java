package defpackage;

import android.content.Intent;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public final class c12 implements p32 {
    public final s12 a;

    public c12(s12 s12Var) {
        this.a = s12Var;
    }

    @Override
    public final void R() {
        this.a.l1(true);
    }

    @Override
    public final void k(ArrayList arrayList, String str, ArrayList arrayList2, ArrayList arrayList3, boolean z, int i, long j, boolean z2, long j2) {
        s12 s12Var = this.a;
        p32 p32Var = s12Var.R1;
        if (p32Var != null) {
            p32Var.k(arrayList, str, arrayList2, arrayList3, z, i, j, z2, j2);
            return;
        }
        e eVar = s12Var.Z1;
        if (eVar instanceof p32) {
            ((p32) eVar).k(arrayList, str, arrayList2, arrayList3, z, i, j, z2, j2);
        } else if (eVar instanceof g48) {
            g48 g48Var = (g48) eVar;
            ArrayList arrayList4 = new ArrayList();
            int size = arrayList.size();
            for (int i2 = 0; i2 < size; i2++) {
                ?? obj = new Object();
                obj.c = (String) arrayList.get(i2);
                arrayList4.add(obj);
            }
            g48Var.I1(arrayList4);
        }
    }

    @Override
    public final void m(ArrayList arrayList, boolean z, int i, long j) {
        s12 s12Var = this.a;
        p32 p32Var = s12Var.R1;
        if (p32Var != null) {
            p32Var.m(arrayList, z, i, j);
            return;
        }
        e eVar = s12Var.Z1;
        if (eVar instanceof cv1) {
            ((cv1) eVar).m(arrayList, z, i, j);
        } else if (eVar instanceof g48) {
            ((g48) eVar).I1(arrayList);
        }
    }

    @Override
    public final void y() {
        s12 s12Var = this.a;
        p32 p32Var = s12Var.R1;
        if (p32Var != null) {
            p32Var.y();
            return;
        }
        e eVar = s12Var.Z1;
        if (eVar instanceof p32) {
            ((p32) eVar).y();
        } else if (eVar instanceof g48) {
            g48 g48Var = (g48) eVar;
            try {
                Intent intent = new Intent("android.intent.action.GET_CONTENT");
                intent.putExtra("android.intent.extra.ALLOW_MULTIPLE", true);
                intent.setType("*/*");
                g48Var.startActivityForResult(intent, 21);
            } catch (Exception e) {
                ed4.g(e, true);
            }
        }
    }
}

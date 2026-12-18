package defpackage;

import android.content.Intent;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public final class l32 implements z52 {
    public final d42 a;

    public l32(d42 d42Var) {
        this.a = d42Var;
    }

    @Override
    public final void D() {
        d42 d42Var = this.a;
        z52 z52Var = d42Var.b1;
        if (z52Var != null) {
            z52Var.D();
            return;
        }
        e eVar = d42Var.n1;
        if (eVar instanceof z52) {
            ((z52) eVar).D();
        } else if (eVar instanceof lg8) {
            lg8 lg8Var = (lg8) eVar;
            try {
                Intent intent = new Intent("android.intent.action.GET_CONTENT");
                intent.putExtra("android.intent.extra.ALLOW_MULTIPLE", true);
                intent.setType("*/*");
                lg8Var.startActivityForResult(intent, 21);
            } catch (Exception e) {
                pj4.g(e, true);
            }
        }
    }

    @Override
    public final void Y() {
        this.a.J0(true);
    }

    @Override
    public final void m(ArrayList arrayList, String str, ArrayList arrayList2, ArrayList arrayList3, boolean z, int i, long j, boolean z2, long j2) {
        d42 d42Var = this.a;
        z52 z52Var = d42Var.b1;
        if (z52Var != null) {
            z52Var.m(arrayList, str, arrayList2, arrayList3, z, i, j, z2, j2);
            return;
        }
        e eVar = d42Var.n1;
        if (eVar instanceof z52) {
            ((z52) eVar).m(arrayList, str, arrayList2, arrayList3, z, i, j, z2, j2);
        } else if (eVar instanceof lg8) {
            lg8 lg8Var = (lg8) eVar;
            ArrayList arrayList4 = new ArrayList();
            int size = arrayList.size();
            for (int i2 = 0; i2 < size; i2++) {
                ?? obj = new Object();
                obj.c = (String) arrayList.get(i2);
                arrayList4.add(obj);
            }
            lg8Var.R1(arrayList4);
        }
    }

    @Override
    public final void o(ArrayList arrayList, boolean z, int i, long j) {
        d42 d42Var = this.a;
        z52 z52Var = d42Var.b1;
        if (z52Var != null) {
            z52Var.o(arrayList, z, i, j);
            return;
        }
        e eVar = d42Var.n1;
        if (eVar instanceof zw1) {
            ((zw1) eVar).o(arrayList, z, i, j);
        } else if (eVar instanceof lg8) {
            ((lg8) eVar).R1(arrayList);
        }
    }
}

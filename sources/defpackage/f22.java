package defpackage;

import android.content.Intent;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public final class f22 implements s42 {
    public final w22 a;

    public f22(w22 w22Var) {
        this.a = w22Var;
    }

    @Override
    public final void E() {
        w22 w22Var = this.a;
        s42 s42Var = w22Var.b1;
        if (s42Var != null) {
            s42Var.E();
            return;
        }
        e eVar = w22Var.n1;
        if (eVar instanceof s42) {
            ((s42) eVar).E();
        } else if (eVar instanceof mb8) {
            mb8 mb8Var = (mb8) eVar;
            try {
                Intent intent = new Intent("android.intent.action.GET_CONTENT");
                intent.putExtra("android.intent.extra.ALLOW_MULTIPLE", true);
                intent.setType("*/*");
                mb8Var.startActivityForResult(intent, 21);
            } catch (Exception e) {
                ug4.g(e, true);
            }
        }
    }

    @Override
    public final void a0() {
        this.a.J0(true);
    }

    @Override
    public final void m(ArrayList arrayList, String str, ArrayList arrayList2, ArrayList arrayList3, boolean z, int i, long j, boolean z2, long j2) {
        w22 w22Var = this.a;
        s42 s42Var = w22Var.b1;
        if (s42Var != null) {
            s42Var.m(arrayList, str, arrayList2, arrayList3, z, i, j, z2, j2);
            return;
        }
        e eVar = w22Var.n1;
        if (eVar instanceof s42) {
            ((s42) eVar).m(arrayList, str, arrayList2, arrayList3, z, i, j, z2, j2);
        } else if (eVar instanceof mb8) {
            mb8 mb8Var = (mb8) eVar;
            ArrayList arrayList4 = new ArrayList();
            int size = arrayList.size();
            for (int i2 = 0; i2 < size; i2++) {
                ?? obj = new Object();
                obj.c = (String) arrayList.get(i2);
                arrayList4.add(obj);
            }
            mb8Var.R1(arrayList4);
        }
    }

    @Override
    public final void o(ArrayList arrayList, boolean z, int i, long j) {
        w22 w22Var = this.a;
        s42 s42Var = w22Var.b1;
        if (s42Var != null) {
            s42Var.o(arrayList, z, i, j);
            return;
        }
        e eVar = w22Var.n1;
        if (eVar instanceof yv1) {
            ((yv1) eVar).o(arrayList, z, i, j);
        } else if (eVar instanceof mb8) {
            ((mb8) eVar).R1(arrayList);
        }
    }
}

package defpackage;

import android.content.Intent;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public final class e22 implements s42 {
    public final w22 a;

    public e22(w22 w22Var) {
        this.a = w22Var;
    }

    @Override
    public final void T() {
        this.a.J0(true);
    }

    @Override
    public final void l(ArrayList arrayList, String str, ArrayList arrayList2, ArrayList arrayList3, boolean z, int i, long j, boolean z2, long j2) {
        w22 w22Var = this.a;
        s42 s42Var = w22Var.Y0;
        if (s42Var != null) {
            s42Var.l(arrayList, str, arrayList2, arrayList3, z, i, j, z2, j2);
            return;
        }
        e eVar = w22Var.k1;
        if (eVar instanceof s42) {
            ((s42) eVar).l(arrayList, str, arrayList2, arrayList3, z, i, j, z2, j2);
        } else if (eVar instanceof b68) {
            b68 b68Var = (b68) eVar;
            ArrayList arrayList4 = new ArrayList();
            int size = arrayList.size();
            for (int i2 = 0; i2 < size; i2++) {
                ?? obj = new Object();
                obj.c = (String) arrayList.get(i2);
                arrayList4.add(obj);
            }
            b68Var.J1(arrayList4);
        }
    }

    @Override
    public final void n(ArrayList arrayList, boolean z, int i, long j) {
        w22 w22Var = this.a;
        s42 s42Var = w22Var.Y0;
        if (s42Var != null) {
            s42Var.n(arrayList, z, i, j);
            return;
        }
        e eVar = w22Var.k1;
        if (eVar instanceof bw1) {
            ((bw1) eVar).n(arrayList, z, i, j);
        } else if (eVar instanceof b68) {
            ((b68) eVar).J1(arrayList);
        }
    }

    @Override
    public final void z() {
        w22 w22Var = this.a;
        s42 s42Var = w22Var.Y0;
        if (s42Var != null) {
            s42Var.z();
            return;
        }
        e eVar = w22Var.k1;
        if (eVar instanceof s42) {
            ((s42) eVar).z();
        } else if (eVar instanceof b68) {
            b68 b68Var = (b68) eVar;
            try {
                Intent intent = new Intent("android.intent.action.GET_CONTENT");
                intent.putExtra("android.intent.extra.ALLOW_MULTIPLE", true);
                intent.setType("*/*");
                b68Var.startActivityForResult(intent, 21);
            } catch (Exception e) {
                ve4.g(e, true);
            }
        }
    }
}

package defpackage;

import android.content.Intent;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public final class r12 implements f42 {
    public final j22 a;

    public r12(j22 j22Var) {
        this.a = j22Var;
    }

    @Override
    public final void S() {
        this.a.J0(true);
    }

    @Override
    public final void k(ArrayList arrayList, String str, ArrayList arrayList2, ArrayList arrayList3, boolean z, int i, long j, boolean z2, long j2) {
        j22 j22Var = this.a;
        f42 f42Var = j22Var.Y0;
        if (f42Var != null) {
            f42Var.k(arrayList, str, arrayList2, arrayList3, z, i, j, z2, j2);
            return;
        }
        e eVar = j22Var.k1;
        if (eVar instanceof f42) {
            ((f42) eVar).k(arrayList, str, arrayList2, arrayList3, z, i, j, z2, j2);
        } else if (eVar instanceof j58) {
            j58 j58Var = (j58) eVar;
            ArrayList arrayList4 = new ArrayList();
            int size = arrayList.size();
            for (int i2 = 0; i2 < size; i2++) {
                ?? obj = new Object();
                obj.c = (String) arrayList.get(i2);
                arrayList4.add(obj);
            }
            j58Var.I1(arrayList4);
        }
    }

    @Override
    public final void m(ArrayList arrayList, boolean z, int i, long j) {
        j22 j22Var = this.a;
        f42 f42Var = j22Var.Y0;
        if (f42Var != null) {
            f42Var.m(arrayList, z, i, j);
            return;
        }
        e eVar = j22Var.k1;
        if (eVar instanceof ov1) {
            ((ov1) eVar).m(arrayList, z, i, j);
        } else if (eVar instanceof j58) {
            ((j58) eVar).I1(arrayList);
        }
    }

    @Override
    public final void z() {
        j22 j22Var = this.a;
        f42 f42Var = j22Var.Y0;
        if (f42Var != null) {
            f42Var.z();
            return;
        }
        e eVar = j22Var.k1;
        if (eVar instanceof f42) {
            ((f42) eVar).z();
        } else if (eVar instanceof j58) {
            j58 j58Var = (j58) eVar;
            try {
                Intent intent = new Intent("android.intent.action.GET_CONTENT");
                intent.putExtra("android.intent.extra.ALLOW_MULTIPLE", true);
                intent.setType("*/*");
                j58Var.startActivityForResult(intent, 21);
            } catch (Exception e) {
                ae4.g(e, true);
            }
        }
    }
}

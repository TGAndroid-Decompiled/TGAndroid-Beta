package defpackage;

import android.content.Intent;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public final class g42 implements u62 {
    public final y42 a;

    public g42(y42 y42Var) {
        this.a = y42Var;
    }

    @Override
    public final void E() {
        y42 y42Var = this.a;
        u62 u62Var = y42Var.b1;
        if (u62Var != null) {
            u62Var.E();
            return;
        }
        e eVar = y42Var.n1;
        if (eVar instanceof u62) {
            ((u62) eVar).E();
        } else if (eVar instanceof wg8) {
            wg8 wg8Var = (wg8) eVar;
            try {
                Intent intent = new Intent("android.intent.action.GET_CONTENT");
                intent.putExtra("android.intent.extra.ALLOW_MULTIPLE", true);
                intent.setType("*/*");
                wg8Var.startActivityForResult(intent, 21);
            } catch (Exception e) {
                rk4.g(e, true);
            }
        }
    }

    @Override
    public final void Y() {
        this.a.J0(true);
    }

    @Override
    public final void m(ArrayList arrayList, String str, ArrayList arrayList2, ArrayList arrayList3, boolean z, int i, long j, boolean z2, long j2) {
        y42 y42Var = this.a;
        u62 u62Var = y42Var.b1;
        if (u62Var != null) {
            u62Var.m(arrayList, str, arrayList2, arrayList3, z, i, j, z2, j2);
            return;
        }
        e eVar = y42Var.n1;
        if (eVar instanceof u62) {
            ((u62) eVar).m(arrayList, str, arrayList2, arrayList3, z, i, j, z2, j2);
        } else if (eVar instanceof wg8) {
            wg8 wg8Var = (wg8) eVar;
            ArrayList arrayList4 = new ArrayList();
            int size = arrayList.size();
            for (int i2 = 0; i2 < size; i2++) {
                ?? obj = new Object();
                obj.c = (String) arrayList.get(i2);
                arrayList4.add(obj);
            }
            wg8Var.R1(arrayList4);
        }
    }

    @Override
    public final void o(ArrayList arrayList, boolean z, int i, long j) {
        y42 y42Var = this.a;
        u62 u62Var = y42Var.b1;
        if (u62Var != null) {
            u62Var.o(arrayList, z, i, j);
            return;
        }
        e eVar = y42Var.n1;
        if (eVar instanceof wx1) {
            ((wx1) eVar).o(arrayList, z, i, j);
        } else if (eVar instanceof wg8) {
            ((wg8) eVar).R1(arrayList);
        }
    }
}

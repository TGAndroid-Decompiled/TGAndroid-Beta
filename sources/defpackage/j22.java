package defpackage;

import android.content.Intent;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public final class j22 implements x42 {
    public final b32 a;

    public j22(b32 b32Var) {
        this.a = b32Var;
    }

    @Override
    public final void A() {
        b32 b32Var = this.a;
        x42 x42Var = b32Var.Y0;
        if (x42Var != null) {
            x42Var.A();
            return;
        }
        e eVar = b32Var.k1;
        if (eVar instanceof x42) {
            ((x42) eVar).A();
        } else if (eVar instanceof m88) {
            m88 m88Var = (m88) eVar;
            try {
                Intent intent = new Intent("android.intent.action.GET_CONTENT");
                intent.putExtra("android.intent.extra.ALLOW_MULTIPLE", true);
                intent.setType("*/*");
                m88Var.startActivityForResult(intent, 21);
            } catch (Exception e) {
                lf4.g(e, true);
            }
        }
    }

    @Override
    public final void T() {
        this.a.J0(true);
    }

    @Override
    public final void l(ArrayList arrayList, String str, ArrayList arrayList2, ArrayList arrayList3, boolean z, int i, long j, boolean z2, long j2) {
        b32 b32Var = this.a;
        x42 x42Var = b32Var.Y0;
        if (x42Var != null) {
            x42Var.l(arrayList, str, arrayList2, arrayList3, z, i, j, z2, j2);
            return;
        }
        e eVar = b32Var.k1;
        if (eVar instanceof x42) {
            ((x42) eVar).l(arrayList, str, arrayList2, arrayList3, z, i, j, z2, j2);
        } else if (eVar instanceof m88) {
            m88 m88Var = (m88) eVar;
            ArrayList arrayList4 = new ArrayList();
            int size = arrayList.size();
            for (int i2 = 0; i2 < size; i2++) {
                ?? obj = new Object();
                obj.c = (String) arrayList.get(i2);
                arrayList4.add(obj);
            }
            m88Var.K1(arrayList4);
        }
    }

    @Override
    public final void n(ArrayList arrayList, boolean z, int i, long j) {
        b32 b32Var = this.a;
        x42 x42Var = b32Var.Y0;
        if (x42Var != null) {
            x42Var.n(arrayList, z, i, j);
            return;
        }
        e eVar = b32Var.k1;
        if (eVar instanceof hw1) {
            ((hw1) eVar).n(arrayList, z, i, j);
        } else if (eVar instanceof m88) {
            ((m88) eVar).K1(arrayList);
        }
    }
}

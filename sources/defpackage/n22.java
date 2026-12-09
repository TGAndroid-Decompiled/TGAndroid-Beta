package defpackage;

import android.content.Intent;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public final class n22 implements b52 {
    public final f32 a;

    public n22(f32 f32Var) {
        this.a = f32Var;
    }

    @Override
    public final void A() {
        f32 f32Var = this.a;
        b52 b52Var = f32Var.Y0;
        if (b52Var != null) {
            b52Var.A();
            return;
        }
        e eVar = f32Var.k1;
        if (eVar instanceof b52) {
            ((b52) eVar).A();
        } else if (eVar instanceof w88) {
            w88 w88Var = (w88) eVar;
            try {
                Intent intent = new Intent("android.intent.action.GET_CONTENT");
                intent.putExtra("android.intent.extra.ALLOW_MULTIPLE", true);
                intent.setType("*/*");
                w88Var.startActivityForResult(intent, 21);
            } catch (Exception e) {
                mf4.g(e, true);
            }
        }
    }

    @Override
    public final void T() {
        this.a.J0(true);
    }

    @Override
    public final void l(ArrayList arrayList, String str, ArrayList arrayList2, ArrayList arrayList3, boolean z, int i, long j, boolean z2, long j2) {
        f32 f32Var = this.a;
        b52 b52Var = f32Var.Y0;
        if (b52Var != null) {
            b52Var.l(arrayList, str, arrayList2, arrayList3, z, i, j, z2, j2);
            return;
        }
        e eVar = f32Var.k1;
        if (eVar instanceof b52) {
            ((b52) eVar).l(arrayList, str, arrayList2, arrayList3, z, i, j, z2, j2);
        } else if (eVar instanceof w88) {
            w88 w88Var = (w88) eVar;
            ArrayList arrayList4 = new ArrayList();
            int size = arrayList.size();
            for (int i2 = 0; i2 < size; i2++) {
                ?? obj = new Object();
                obj.c = (String) arrayList.get(i2);
                arrayList4.add(obj);
            }
            w88Var.J1(arrayList4);
        }
    }

    @Override
    public final void n(ArrayList arrayList, boolean z, int i, long j) {
        f32 f32Var = this.a;
        b52 b52Var = f32Var.Y0;
        if (b52Var != null) {
            b52Var.n(arrayList, z, i, j);
            return;
        }
        e eVar = f32Var.k1;
        if (eVar instanceof kw1) {
            ((kw1) eVar).n(arrayList, z, i, j);
        } else if (eVar instanceof w88) {
            ((w88) eVar).J1(arrayList);
        }
    }
}

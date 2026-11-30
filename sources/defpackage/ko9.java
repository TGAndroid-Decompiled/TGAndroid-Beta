package defpackage;

import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Set;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.Components.CheckBoxBase;
public final class ko9 implements View.OnClickListener {
    public final byte a;
    public final so9 b;

    public ko9(so9 so9Var, byte b) {
        this.a = b;
        this.b = so9Var;
    }

    @Override
    public final void onClick(View view) {
        Set set;
        byte b = this.a;
        so9 so9Var = this.b;
        switch (b) {
            case 0:
                mk0 mk0Var = so9Var.y;
                if (mk0Var != null && mk0Var.e) {
                    boolean z = !mk0Var.f;
                    mk0Var.f = z;
                    ((CheckBoxBase) so9Var.e.b).f(-1, z, true);
                    po9 po9Var = so9Var.E;
                    if (po9Var != null) {
                        mk0 mk0Var2 = so9Var.y;
                        boolean z2 = mk0Var2.f;
                        xk9 xk9Var = ((hk9) po9Var).a;
                        mk0Var2.f = z2;
                        kj9 kj9Var = xk9Var.R3;
                        if (kj9Var != null) {
                            kj9Var.d();
                            xk9Var.R3.h();
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            default:
                po9 po9Var2 = so9Var.E;
                if (po9Var2 != null) {
                    mk0 mk0Var3 = so9Var.y;
                    xk9 xk9Var2 = ((hk9) po9Var2).a;
                    if (mk0Var3 != null && (mk0Var3.b instanceof TL_iv.pageBlockPreformatted) && (set = vk2.a.r) != null) {
                        ArrayList arrayList = new ArrayList(set);
                        Collections.sort(arrayList);
                        TL_iv.pageBlockPreformatted pageblockpreformatted = (TL_iv.pageBlockPreformatted) mk0Var3.b;
                        gv5 O = xk9Var2.p3.O(view);
                        O.Z(pqb.b0(gl.M(3.0f), pqb.v0(pqb.d6, xk9Var2.o3)));
                        O.k0 = true;
                        O.i0 = gl.M(350.0f);
                        O.h(new rj9(xk9Var2, mk0Var3, (byte) 22), sc6.M0(2131753984, null), TextUtils.isEmpty(pageblockpreformatted.language));
                        if (!TextUtils.isEmpty(pageblockpreformatted.language)) {
                            O.h(null, v57.b(pageblockpreformatted.language), true);
                        }
                        O.k();
                        int size = arrayList.size();
                        int i = 0;
                        while (i < size) {
                            Object obj = arrayList.get(i);
                            i++;
                            String str = (String) obj;
                            O.h(new a88(xk9Var2, mk0Var3, str, (byte) 28), v57.b(str), TextUtils.equals(str, pageblockpreformatted.language));
                        }
                        O.c0();
                        return;
                    }
                    return;
                }
                return;
        }
    }
}

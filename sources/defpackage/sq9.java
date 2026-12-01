package defpackage;

import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Set;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.Components.CheckBoxBase;
public final class sq9 implements View.OnClickListener {
    public final byte a;
    public final ar9 b;

    public sq9(ar9 ar9Var, byte b) {
        this.a = b;
        this.b = ar9Var;
    }

    @Override
    public final void onClick(View view) {
        Set set;
        byte b = this.a;
        ar9 ar9Var = this.b;
        switch (b) {
            case 0:
                xk0 xk0Var = ar9Var.y;
                if (xk0Var != null && xk0Var.e) {
                    boolean z = !xk0Var.f;
                    xk0Var.f = z;
                    ((CheckBoxBase) ar9Var.e.b).f(-1, z, true);
                    xq9 xq9Var = ar9Var.E;
                    if (xq9Var != null) {
                        xk0 xk0Var2 = ar9Var.y;
                        boolean z2 = xk0Var2.f;
                        en9 en9Var = ((om9) xq9Var).a;
                        xk0Var2.f = z2;
                        rl9 rl9Var = en9Var.R3;
                        if (rl9Var != null) {
                            rl9Var.d();
                            en9Var.R3.h();
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            default:
                xq9 xq9Var2 = ar9Var.E;
                if (xq9Var2 != null) {
                    xk0 xk0Var3 = ar9Var.y;
                    en9 en9Var2 = ((om9) xq9Var2).a;
                    if (xk0Var3 != null && (xk0Var3.b instanceof TL_iv.pageBlockPreformatted) && (set = pl2.a.r) != null) {
                        ArrayList arrayList = new ArrayList(set);
                        Collections.sort(arrayList);
                        TL_iv.pageBlockPreformatted pageblockpreformatted = (TL_iv.pageBlockPreformatted) xk0Var3.b;
                        hx5 A = en9Var2.p3.A(view);
                        A.Z(zsb.b0(gl.M(3.0f), zsb.v0(zsb.d6, en9Var2.o3)));
                        A.k0 = true;
                        A.i0 = gl.M(350.0f);
                        A.h(new yl9(en9Var2, xk0Var3, (byte) 22), ue6.M0(2131753984, null), TextUtils.isEmpty(pageblockpreformatted.language));
                        if (!TextUtils.isEmpty(pageblockpreformatted.language)) {
                            A.h(null, w77.b(pageblockpreformatted.language), true);
                        }
                        A.k();
                        int size = arrayList.size();
                        int i = 0;
                        while (i < size) {
                            Object obj = arrayList.get(i);
                            i++;
                            String str = (String) obj;
                            A.h(new ma8(en9Var2, xk0Var3, str, (byte) 27), w77.b(str), TextUtils.equals(str, pageblockpreformatted.language));
                        }
                        A.c0();
                        return;
                    }
                    return;
                }
                return;
        }
    }
}

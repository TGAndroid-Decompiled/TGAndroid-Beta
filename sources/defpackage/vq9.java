package defpackage;

import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Set;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.Components.CheckBoxBase;
public final class vq9 implements View.OnClickListener {
    public final byte a;
    public final dr9 b;

    public vq9(dr9 dr9Var, byte b) {
        this.a = b;
        this.b = dr9Var;
    }

    @Override
    public final void onClick(View view) {
        Set set;
        byte b = this.a;
        dr9 dr9Var = this.b;
        switch (b) {
            case 0:
                xk0 xk0Var = dr9Var.y;
                if (xk0Var != null && xk0Var.e) {
                    boolean z = !xk0Var.f;
                    xk0Var.f = z;
                    ((CheckBoxBase) dr9Var.e.b).f(-1, z, true);
                    ar9 ar9Var = dr9Var.E;
                    if (ar9Var != null) {
                        xk0 xk0Var2 = dr9Var.y;
                        boolean z2 = xk0Var2.f;
                        hn9 hn9Var = ((rm9) ar9Var).a;
                        xk0Var2.f = z2;
                        ul9 ul9Var = hn9Var.R3;
                        if (ul9Var != null) {
                            ul9Var.d();
                            hn9Var.R3.h();
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            default:
                ar9 ar9Var2 = dr9Var.E;
                if (ar9Var2 != null) {
                    xk0 xk0Var3 = dr9Var.y;
                    hn9 hn9Var2 = ((rm9) ar9Var2).a;
                    if (xk0Var3 != null && (xk0Var3.b instanceof TL_iv.pageBlockPreformatted) && (set = pl2.a.r) != null) {
                        ArrayList arrayList = new ArrayList(set);
                        Collections.sort(arrayList);
                        TL_iv.pageBlockPreformatted pageblockpreformatted = (TL_iv.pageBlockPreformatted) xk0Var3.b;
                        ix5 A = hn9Var2.p3.A(view);
                        A.Z(ctb.b0(gl.M(3.0f), ctb.v0(ctb.d6, hn9Var2.o3)));
                        A.k0 = true;
                        A.i0 = gl.M(350.0f);
                        A.h(new bm9(hn9Var2, xk0Var3, (byte) 22), ve6.M0(2131753984, null), TextUtils.isEmpty(pageblockpreformatted.language));
                        if (!TextUtils.isEmpty(pageblockpreformatted.language)) {
                            A.h(null, x77.b(pageblockpreformatted.language), true);
                        }
                        A.k();
                        int size = arrayList.size();
                        int i = 0;
                        while (i < size) {
                            Object obj = arrayList.get(i);
                            i++;
                            String str = (String) obj;
                            A.h(new pa8(hn9Var2, xk0Var3, str, (byte) 27), x77.b(str), TextUtils.equals(str, pageblockpreformatted.language));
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

package defpackage;

import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Set;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.Components.CheckBoxBase;
public final class mr9 implements View.OnClickListener {
    public final byte a;
    public final ur9 b;

    public mr9(ur9 ur9Var, byte b) {
        this.a = b;
        this.b = ur9Var;
    }

    @Override
    public final void onClick(View view) {
        Set set;
        byte b = this.a;
        ur9 ur9Var = this.b;
        switch (b) {
            case 0:
                jl0 jl0Var = ur9Var.y;
                if (jl0Var != null && jl0Var.e) {
                    boolean z = !jl0Var.f;
                    jl0Var.f = z;
                    ((CheckBoxBase) ur9Var.e.b).f(-1, z, true);
                    rr9 rr9Var = ur9Var.E;
                    if (rr9Var != null) {
                        jl0 jl0Var2 = ur9Var.y;
                        boolean z2 = jl0Var2.f;
                        yn9 yn9Var = ((in9) rr9Var).a;
                        jl0Var2.f = z2;
                        lm9 lm9Var = yn9Var.R3;
                        if (lm9Var != null) {
                            lm9Var.d();
                            yn9Var.R3.h();
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            default:
                rr9 rr9Var2 = ur9Var.E;
                if (rr9Var2 != null) {
                    jl0 jl0Var3 = ur9Var.y;
                    yn9 yn9Var2 = ((in9) rr9Var2).a;
                    if (jl0Var3 != null && (jl0Var3.b instanceof TL_iv.pageBlockPreformatted) && (set = cm2.a.r) != null) {
                        ArrayList arrayList = new ArrayList(set);
                        Collections.sort(arrayList);
                        TL_iv.pageBlockPreformatted pageblockpreformatted = (TL_iv.pageBlockPreformatted) jl0Var3.b;
                        cy5 J = yn9Var2.p3.J(view);
                        J.Z(xtb.b0(ol.M(3.0f), xtb.v0(xtb.d6, yn9Var2.o3)));
                        J.k0 = true;
                        J.i0 = ol.M(350.0f);
                        J.h(new sm9(yn9Var2, jl0Var3, (byte) 22), pf6.M0(2131753984, null), TextUtils.isEmpty(pageblockpreformatted.language));
                        if (!TextUtils.isEmpty(pageblockpreformatted.language)) {
                            J.h(null, q87.b(pageblockpreformatted.language), true);
                        }
                        J.k();
                        int size = arrayList.size();
                        int i = 0;
                        while (i < size) {
                            Object obj = arrayList.get(i);
                            i++;
                            String str = (String) obj;
                            J.h(new bb8(yn9Var2, jl0Var3, str, (byte) 28), q87.b(str), TextUtils.equals(str, pageblockpreformatted.language));
                        }
                        J.c0();
                        return;
                    }
                    return;
                }
                return;
        }
    }
}

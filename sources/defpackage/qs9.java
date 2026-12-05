package defpackage;

import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Set;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.Components.CheckBoxBase;
public final class qs9 implements View.OnClickListener {
    public final byte a;
    public final zs9 b;

    public qs9(zs9 zs9Var, byte b) {
        this.a = b;
        this.b = zs9Var;
    }

    @Override
    public final void onClick(View view) {
        Set set;
        byte b = this.a;
        zs9 zs9Var = this.b;
        switch (b) {
            case 0:
                kl0 kl0Var = zs9Var.y;
                if (kl0Var != null && kl0Var.e) {
                    boolean z = !kl0Var.f;
                    kl0Var.f = z;
                    ((CheckBoxBase) zs9Var.e.b).f(-1, z, true);
                    ws9 ws9Var = zs9Var.E;
                    if (ws9Var != null) {
                        kl0 kl0Var2 = zs9Var.y;
                        boolean z2 = kl0Var2.f;
                        dp9 dp9Var = ((no9) ws9Var).a;
                        kl0Var2.f = z2;
                        rn9 rn9Var = dp9Var.R3;
                        if (rn9Var != null) {
                            rn9Var.d();
                            dp9Var.R3.h();
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            default:
                ws9 ws9Var2 = zs9Var.E;
                if (ws9Var2 != null) {
                    kl0 kl0Var3 = zs9Var.y;
                    dp9 dp9Var2 = ((no9) ws9Var2).a;
                    if (kl0Var3 != null && (kl0Var3.b instanceof TL_iv.pageBlockPreformatted) && (set = cm2.a.r) != null) {
                        ArrayList arrayList = new ArrayList(set);
                        Collections.sort(arrayList);
                        TL_iv.pageBlockPreformatted pageblockpreformatted = (TL_iv.pageBlockPreformatted) kl0Var3.b;
                        ny5 C = dp9Var2.p3.C(view);
                        C.Z(lvb.b0(pl.M(3.0f), lvb.v0(lvb.d6, dp9Var2.o3)));
                        C.q0 = true;
                        C.o0 = pl.M(350.0f);
                        C.h(new yn9(dp9Var2, kl0Var3, (byte) 22), ag6.M0(2131753984, null), TextUtils.isEmpty(pageblockpreformatted.language));
                        if (!TextUtils.isEmpty(pageblockpreformatted.language)) {
                            C.h(null, b97.b(pageblockpreformatted.language), true);
                        }
                        C.k();
                        int size = arrayList.size();
                        int i = 0;
                        while (i < size) {
                            Object obj = arrayList.get(i);
                            i++;
                            String str = (String) obj;
                            C.h(new bc8(dp9Var2, kl0Var3, str, (byte) 29), b97.b(str), TextUtils.equals(str, pageblockpreformatted.language));
                        }
                        C.c0();
                        return;
                    }
                    return;
                }
                return;
        }
    }
}

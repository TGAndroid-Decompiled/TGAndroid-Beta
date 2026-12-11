package defpackage;

import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Set;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.Components.CheckBoxBase;
public final class pt9 implements View.OnClickListener {
    public final byte a;
    public final xt9 b;

    public pt9(xt9 xt9Var, byte b) {
        this.a = b;
        this.b = xt9Var;
    }

    @Override
    public final void onClick(View view) {
        Set set;
        byte b = this.a;
        xt9 xt9Var = this.b;
        switch (b) {
            case 0:
                wl0 wl0Var = xt9Var.y;
                if (wl0Var != null && wl0Var.e) {
                    boolean z = !wl0Var.f;
                    wl0Var.f = z;
                    ((CheckBoxBase) xt9Var.e.b).f(-1, z, true);
                    ut9 ut9Var = xt9Var.E;
                    if (ut9Var != null) {
                        wl0 wl0Var2 = xt9Var.y;
                        boolean z2 = wl0Var2.f;
                        cq9 cq9Var = ((lp9) ut9Var).a;
                        wl0Var2.f = z2;
                        oo9 oo9Var = cq9Var.S3;
                        if (oo9Var != null) {
                            oo9Var.d();
                            cq9Var.S3.h();
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            default:
                ut9 ut9Var2 = xt9Var.E;
                if (ut9Var2 != null) {
                    wl0 wl0Var3 = xt9Var.y;
                    cq9 cq9Var2 = ((lp9) ut9Var2).a;
                    if (wl0Var3 != null && (wl0Var3.b instanceof TL_iv.pageBlockPreformatted) && (set = lm2.a.r) != null) {
                        ArrayList arrayList = new ArrayList(set);
                        Collections.sort(arrayList);
                        TL_iv.pageBlockPreformatted pageblockpreformatted = (TL_iv.pageBlockPreformatted) wl0Var3.b;
                        uz5 J = cq9Var2.q3.J(view);
                        J.Z(jwb.b0(am.M(3.0f), jwb.w0(jwb.d6, cq9Var2.p3)));
                        J.r0 = true;
                        J.p0 = am.M(350.0f);
                        J.h(new vo9(cq9Var2, wl0Var3, (byte) 22), jh6.M0(2131753984, null), TextUtils.isEmpty(pageblockpreformatted.language));
                        if (!TextUtils.isEmpty(pageblockpreformatted.language)) {
                            J.h(null, z97.b(pageblockpreformatted.language), true);
                        }
                        J.k();
                        int size = arrayList.size();
                        int i = 0;
                        while (i < size) {
                            Object obj = arrayList.get(i);
                            i++;
                            String str = (String) obj;
                            J.h(new ep9(cq9Var2, wl0Var3, str, (byte) 0), z97.b(str), TextUtils.equals(str, pageblockpreformatted.language));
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

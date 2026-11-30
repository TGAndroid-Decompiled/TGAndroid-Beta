package defpackage;

import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Set;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.Components.CheckBoxBase;
public final class sp9 implements View.OnClickListener {
    public final byte a;
    public final aq9 b;

    public sp9(aq9 aq9Var, byte b) {
        this.a = b;
        this.b = aq9Var;
    }

    @Override
    public final void onClick(View view) {
        Set set;
        byte b = this.a;
        aq9 aq9Var = this.b;
        switch (b) {
            case 0:
                mk0 mk0Var = aq9Var.y;
                if (mk0Var != null && mk0Var.e) {
                    boolean z = !mk0Var.f;
                    mk0Var.f = z;
                    ((CheckBoxBase) aq9Var.e.b).f(-1, z, true);
                    xp9 xp9Var = aq9Var.E;
                    if (xp9Var != null) {
                        mk0 mk0Var2 = aq9Var.y;
                        boolean z2 = mk0Var2.f;
                        em9 em9Var = ((ol9) xp9Var).a;
                        mk0Var2.f = z2;
                        rk9 rk9Var = em9Var.R3;
                        if (rk9Var != null) {
                            rk9Var.d();
                            em9Var.R3.h();
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            default:
                xp9 xp9Var2 = aq9Var.E;
                if (xp9Var2 != null) {
                    mk0 mk0Var3 = aq9Var.y;
                    em9 em9Var2 = ((ol9) xp9Var2).a;
                    if (mk0Var3 != null && (mk0Var3.b instanceof TL_iv.pageBlockPreformatted) && (set = wk2.a.r) != null) {
                        ArrayList arrayList = new ArrayList(set);
                        Collections.sort(arrayList);
                        TL_iv.pageBlockPreformatted pageblockpreformatted = (TL_iv.pageBlockPreformatted) mk0Var3.b;
                        jw5 N = em9Var2.p3.N(view);
                        N.Z(xrb.b0(hl.M(3.0f), xrb.v0(xrb.d6, em9Var2.o3)));
                        N.k0 = true;
                        N.i0 = hl.M(350.0f);
                        N.h(new yk9(em9Var2, mk0Var3, (byte) 22), xd6.M0(2131753984, null), TextUtils.isEmpty(pageblockpreformatted.language));
                        if (!TextUtils.isEmpty(pageblockpreformatted.language)) {
                            N.h(null, x67.b(pageblockpreformatted.language), true);
                        }
                        N.k();
                        int size = arrayList.size();
                        int i = 0;
                        while (i < size) {
                            Object obj = arrayList.get(i);
                            i++;
                            String str = (String) obj;
                            N.h(new h98(em9Var2, mk0Var3, str, (byte) 28), x67.b(str), TextUtils.equals(str, pageblockpreformatted.language));
                        }
                        N.c0();
                        return;
                    }
                    return;
                }
                return;
        }
    }
}

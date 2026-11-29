package defpackage;

import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Set;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.Components.CheckBoxBase;
public final class uo9 implements View.OnClickListener {
    public final byte a;
    public final cp9 b;

    public uo9(cp9 cp9Var, byte b) {
        this.a = b;
        this.b = cp9Var;
    }

    @Override
    public final void onClick(View view) {
        Set set;
        byte b = this.a;
        cp9 cp9Var = this.b;
        switch (b) {
            case 0:
                ml0 ml0Var = cp9Var.y;
                if (ml0Var != null && ml0Var.e) {
                    boolean z = !ml0Var.f;
                    ml0Var.f = z;
                    ((CheckBoxBase) cp9Var.e.b).f(-1, z, true);
                    zo9 zo9Var = cp9Var.E;
                    if (zo9Var != null) {
                        ml0 ml0Var2 = cp9Var.y;
                        boolean z2 = ml0Var2.f;
                        hl9 hl9Var = ((rk9) zo9Var).a;
                        ml0Var2.f = z2;
                        uj9 uj9Var = hl9Var.R3;
                        if (uj9Var != null) {
                            uj9Var.d();
                            hl9Var.R3.h();
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            default:
                zo9 zo9Var2 = cp9Var.E;
                if (zo9Var2 != null) {
                    ml0 ml0Var3 = cp9Var.y;
                    hl9 hl9Var2 = ((rk9) zo9Var2).a;
                    if (ml0Var3 != null && (ml0Var3.b instanceof TL_iv.pageBlockPreformatted) && (set = tl2.a.r) != null) {
                        ArrayList arrayList = new ArrayList(set);
                        Collections.sort(arrayList);
                        TL_iv.pageBlockPreformatted pageblockpreformatted = (TL_iv.pageBlockPreformatted) ml0Var3.b;
                        bw5 L = hl9Var2.p3.L(view);
                        L.X(brb.b0(hm.L(3.0f), brb.v0(brb.d6, hl9Var2.o3)));
                        L.f0 = true;
                        L.d0 = hm.L(350.0f);
                        L.h(new bk9(hl9Var2, ml0Var3, (byte) 22), nd6.M0(2131753960, null), TextUtils.isEmpty(pageblockpreformatted.language));
                        if (!TextUtils.isEmpty(pageblockpreformatted.language)) {
                            L.h(null, p67.b(pageblockpreformatted.language), true);
                        }
                        L.j();
                        int size = arrayList.size();
                        int i = 0;
                        while (i < size) {
                            Object obj = arrayList.get(i);
                            i++;
                            String str = (String) obj;
                            L.h(new bd8(hl9Var2, ml0Var3, str, (byte) 22), p67.b(str), TextUtils.equals(str, pageblockpreformatted.language));
                        }
                        L.a0();
                        return;
                    }
                    return;
                }
                return;
        }
    }
}

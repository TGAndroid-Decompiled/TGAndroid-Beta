package defpackage;

import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Set;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.Components.CheckBoxBase;
public final class bt9 implements View.OnClickListener {
    public final byte a;
    public final kt9 b;

    public bt9(kt9 kt9Var, byte b) {
        this.a = b;
        this.b = kt9Var;
    }

    @Override
    public final void onClick(View view) {
        Set set;
        byte b = this.a;
        kt9 kt9Var = this.b;
        switch (b) {
            case 0:
                ql0 ql0Var = kt9Var.y;
                if (ql0Var != null && ql0Var.e) {
                    boolean z = !ql0Var.f;
                    ql0Var.f = z;
                    ((CheckBoxBase) kt9Var.e.b).f(-1, z, true);
                    ht9 ht9Var = kt9Var.E;
                    if (ht9Var != null) {
                        ql0 ql0Var2 = kt9Var.y;
                        boolean z2 = ql0Var2.f;
                        op9 op9Var = ((yo9) ht9Var).a;
                        ql0Var2.f = z2;
                        co9 co9Var = op9Var.S3;
                        if (co9Var != null) {
                            co9Var.d();
                            op9Var.S3.h();
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            default:
                ht9 ht9Var2 = kt9Var.E;
                if (ht9Var2 != null) {
                    ql0 ql0Var3 = kt9Var.y;
                    op9 op9Var2 = ((yo9) ht9Var2).a;
                    if (ql0Var3 != null && (ql0Var3.b instanceof TL_iv.pageBlockPreformatted) && (set = hm2.a.r) != null) {
                        ArrayList arrayList = new ArrayList(set);
                        Collections.sort(arrayList);
                        TL_iv.pageBlockPreformatted pageblockpreformatted = (TL_iv.pageBlockPreformatted) ql0Var3.b;
                        sy5 H = op9Var2.q3.H(view);
                        H.Z(svb.b0(ul.M(3.0f), svb.w0(svb.d6, op9Var2.p3)));
                        H.r0 = true;
                        H.p0 = ul.M(350.0f);
                        H.h(new jo9(op9Var2, ql0Var3, (byte) 22), fg6.M0(2131753984, null), TextUtils.isEmpty(pageblockpreformatted.language));
                        if (!TextUtils.isEmpty(pageblockpreformatted.language)) {
                            H.h(null, h97.b(pageblockpreformatted.language), true);
                        }
                        H.k();
                        int size = arrayList.size();
                        int i = 0;
                        while (i < size) {
                            Object obj = arrayList.get(i);
                            i++;
                            String str = (String) obj;
                            H.h(new ic8(op9Var2, ql0Var3, str, (byte) 29), h97.b(str), TextUtils.equals(str, pageblockpreformatted.language));
                        }
                        H.c0();
                        return;
                    }
                    return;
                }
                return;
        }
    }
}

package defpackage;

import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Set;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.Components.CheckBoxBase;
public final class bv9 implements View.OnClickListener {
    public final byte a;
    public final jv9 b;

    public bv9(jv9 jv9Var, byte b) {
        this.a = b;
        this.b = jv9Var;
    }

    @Override
    public final void onClick(View view) {
        Set set;
        byte b = this.a;
        jv9 jv9Var = this.b;
        switch (b) {
            case 0:
                wl0 wl0Var = jv9Var.y;
                if (wl0Var != null && wl0Var.e) {
                    boolean z = !wl0Var.f;
                    wl0Var.f = z;
                    ((CheckBoxBase) jv9Var.e.b).f(-1, z, true);
                    gv9 gv9Var = jv9Var.E;
                    if (gv9Var != null) {
                        wl0 wl0Var2 = jv9Var.y;
                        boolean z2 = wl0Var2.f;
                        mr9 mr9Var = ((wq9) gv9Var).a;
                        wl0Var2.f = z2;
                        aq9 aq9Var = mr9Var.S3;
                        if (aq9Var != null) {
                            aq9Var.d();
                            mr9Var.S3.h();
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            default:
                gv9 gv9Var2 = jv9Var.E;
                if (gv9Var2 != null) {
                    wl0 wl0Var3 = jv9Var.y;
                    mr9 mr9Var2 = ((wq9) gv9Var2).a;
                    if (wl0Var3 != null && (wl0Var3.b instanceof TL_iv.pageBlockPreformatted) && (set = xm2.a.r) != null) {
                        ArrayList arrayList = new ArrayList(set);
                        Collections.sort(arrayList);
                        TL_iv.pageBlockPreformatted pageblockpreformatted = (TL_iv.pageBlockPreformatted) wl0Var3.b;
                        v06 G = mr9Var2.q3.G(view);
                        G.Z(gyb.Y(bm.M(3.0f), gyb.u0(gyb.X5, mr9Var2.p3)));
                        G.r0 = true;
                        G.p0 = bm.M(350.0f);
                        G.h(new iq9(mr9Var2, wl0Var3, (byte) 22), ki6.M0(2131753984, null), TextUtils.isEmpty(pageblockpreformatted.language));
                        if (!TextUtils.isEmpty(pageblockpreformatted.language)) {
                            G.h(null, ab7.b(pageblockpreformatted.language), true);
                        }
                        G.k();
                        int size = arrayList.size();
                        int i = 0;
                        while (i < size) {
                            Object obj = arrayList.get(i);
                            i++;
                            String str = (String) obj;
                            G.h(new hq9(mr9Var2, wl0Var3, str, (byte) 2), ab7.b(str), TextUtils.equals(str, pageblockpreformatted.language));
                        }
                        G.c0();
                        return;
                    }
                    return;
                }
                return;
        }
    }
}

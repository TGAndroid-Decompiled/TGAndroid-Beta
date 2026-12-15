package defpackage;

import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Set;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.Components.CheckBoxBase;
public final class uu9 implements View.OnClickListener {
    public final byte a;
    public final cv9 b;

    public uu9(cv9 cv9Var, byte b) {
        this.a = b;
        this.b = cv9Var;
    }

    @Override
    public final void onClick(View view) {
        Set set;
        byte b = this.a;
        cv9 cv9Var = this.b;
        switch (b) {
            case 0:
                wl0 wl0Var = cv9Var.y;
                if (wl0Var != null && wl0Var.e) {
                    boolean z = !wl0Var.f;
                    wl0Var.f = z;
                    ((CheckBoxBase) cv9Var.e.b).f(-1, z, true);
                    zu9 zu9Var = cv9Var.E;
                    if (zu9Var != null) {
                        wl0 wl0Var2 = cv9Var.y;
                        boolean z2 = wl0Var2.f;
                        gr9 gr9Var = ((qq9) zu9Var).a;
                        wl0Var2.f = z2;
                        tp9 tp9Var = gr9Var.S3;
                        if (tp9Var != null) {
                            tp9Var.d();
                            gr9Var.S3.h();
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            default:
                zu9 zu9Var2 = cv9Var.E;
                if (zu9Var2 != null) {
                    wl0 wl0Var3 = cv9Var.y;
                    gr9 gr9Var2 = ((qq9) zu9Var2).a;
                    if (wl0Var3 != null && (wl0Var3.b instanceof TL_iv.pageBlockPreformatted) && (set = xm2.a.r) != null) {
                        ArrayList arrayList = new ArrayList(set);
                        Collections.sort(arrayList);
                        TL_iv.pageBlockPreformatted pageblockpreformatted = (TL_iv.pageBlockPreformatted) wl0Var3.b;
                        q06 G = gr9Var2.q3.G(view);
                        G.Z(vxb.Y(bm.M(3.0f), vxb.u0(vxb.X5, gr9Var2.p3)));
                        G.r0 = true;
                        G.p0 = bm.M(350.0f);
                        G.h(new bq9(gr9Var2, wl0Var3, (byte) 22), fi6.M0(2131753984, null), TextUtils.isEmpty(pageblockpreformatted.language));
                        if (!TextUtils.isEmpty(pageblockpreformatted.language)) {
                            G.h(null, ua7.b(pageblockpreformatted.language), true);
                        }
                        G.k();
                        int size = arrayList.size();
                        int i = 0;
                        while (i < size) {
                            Object obj = arrayList.get(i);
                            i++;
                            String str = (String) obj;
                            G.h(new aq9(gr9Var2, wl0Var3, str, (byte) 2), ua7.b(str), TextUtils.equals(str, pageblockpreformatted.language));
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

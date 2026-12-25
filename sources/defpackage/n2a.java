package defpackage;

import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Set;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.Components.CheckBoxBase;
public final class n2a implements View.OnClickListener {
    public final byte a;
    public final v2a b;

    public n2a(v2a v2aVar, byte b) {
        this.a = b;
        this.b = v2aVar;
    }

    @Override
    public final void onClick(View view) {
        Set set;
        byte b = this.a;
        v2a v2aVar = this.b;
        switch (b) {
            case 0:
                mn0 mn0Var = v2aVar.y;
                if (mn0Var != null && mn0Var.e) {
                    boolean z = !mn0Var.f;
                    mn0Var.f = z;
                    ((CheckBoxBase) v2aVar.e.b).f(-1, z, true);
                    s2a s2aVar = v2aVar.H;
                    if (s2aVar != null) {
                        mn0 mn0Var2 = v2aVar.y;
                        boolean z2 = mn0Var2.f;
                        az9 az9Var = ((jy9) s2aVar).a;
                        mn0Var2.f = z2;
                        ox9 ox9Var = az9Var.U3;
                        if (ox9Var != null) {
                            ox9Var.d();
                            az9Var.U3.h();
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            default:
                s2a s2aVar2 = v2aVar.H;
                if (s2aVar2 != null) {
                    mn0 mn0Var3 = v2aVar.y;
                    az9 az9Var2 = ((jy9) s2aVar2).a;
                    if (mn0Var3 != null && (mn0Var3.b instanceof TL_iv.pageBlockPreformatted) && (set = ap2.a.r) != null) {
                        ArrayList arrayList = new ArrayList(set);
                        Collections.sort(arrayList);
                        TL_iv.pageBlockPreformatted pageblockpreformatted = (TL_iv.pageBlockPreformatted) mn0Var3.b;
                        d76 W = az9Var2.s3.W(view);
                        W.Z(d7c.Z(cn.M(3.0f), d7c.u0(d7c.X5, az9Var2.r3)));
                        W.r0 = true;
                        W.p0 = cn.M(350.0f);
                        W.h(new vx9(az9Var2, mn0Var3, (byte) 22), uo6.M0(2131753952, null), TextUtils.isEmpty(pageblockpreformatted.language));
                        if (!TextUtils.isEmpty(pageblockpreformatted.language)) {
                            W.h(null, nh7.b(pageblockpreformatted.language), true);
                        }
                        W.k();
                        int size = arrayList.size();
                        int i = 0;
                        while (i < size) {
                            Object obj = arrayList.get(i);
                            i++;
                            String str = (String) obj;
                            W.h(new ig9(az9Var2, mn0Var3, str, (byte) 9), nh7.b(str), TextUtils.equals(str, pageblockpreformatted.language));
                        }
                        W.c0();
                        return;
                    }
                    return;
                }
                return;
        }
    }
}

package defpackage;

import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Set;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.Components.CheckBoxBase;
public final class o3a implements View.OnClickListener {
    public final byte a;
    public final w3a b;

    public o3a(w3a w3aVar, byte b) {
        this.a = b;
        this.b = w3aVar;
    }

    @Override
    public final void onClick(View view) {
        Set set;
        byte b = this.a;
        w3a w3aVar = this.b;
        switch (b) {
            case 0:
                nn0 nn0Var = w3aVar.y;
                if (nn0Var != null && nn0Var.e) {
                    boolean z = !nn0Var.f;
                    nn0Var.f = z;
                    ((CheckBoxBase) w3aVar.e.b).f(-1, z, true);
                    t3a t3aVar = w3aVar.H;
                    if (t3aVar != null) {
                        nn0 nn0Var2 = w3aVar.y;
                        boolean z2 = nn0Var2.f;
                        b0a b0aVar = ((lz9) t3aVar).a;
                        nn0Var2.f = z2;
                        py9 py9Var = b0aVar.U3;
                        if (py9Var != null) {
                            py9Var.d();
                            b0aVar.U3.h();
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            default:
                t3a t3aVar2 = w3aVar.H;
                if (t3aVar2 != null) {
                    nn0 nn0Var3 = w3aVar.y;
                    b0a b0aVar2 = ((lz9) t3aVar2).a;
                    if (nn0Var3 != null && (nn0Var3.b instanceof TL_iv.pageBlockPreformatted) && (set = cp2.a.r) != null) {
                        ArrayList arrayList = new ArrayList(set);
                        Collections.sort(arrayList);
                        TL_iv.pageBlockPreformatted pageblockpreformatted = (TL_iv.pageBlockPreformatted) nn0Var3.b;
                        g76 W = b0aVar2.s3.W(view);
                        W.Z(l8c.Z(cn.M(3.0f), l8c.u0(l8c.X5, b0aVar2.r3)));
                        W.r0 = true;
                        W.p0 = cn.M(350.0f);
                        W.h(new wy9(b0aVar2, nn0Var3, (byte) 22), xo6.M0(2131753952, null), TextUtils.isEmpty(pageblockpreformatted.language));
                        if (!TextUtils.isEmpty(pageblockpreformatted.language)) {
                            W.h(null, ci7.b(pageblockpreformatted.language), true);
                        }
                        W.k();
                        int size = arrayList.size();
                        int i = 0;
                        while (i < size) {
                            Object obj = arrayList.get(i);
                            i++;
                            String str = (String) obj;
                            W.h(new dd9(b0aVar2, nn0Var3, str, (byte) 10), ci7.b(str), TextUtils.equals(str, pageblockpreformatted.language));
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

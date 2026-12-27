package defpackage;

import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Set;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.Components.CheckBoxBase;
public final class h3a implements View.OnClickListener {
    public final byte a;
    public final p3a b;

    public h3a(p3a p3aVar, byte b) {
        this.a = b;
        this.b = p3aVar;
    }

    @Override
    public final void onClick(View view) {
        Set set;
        byte b = this.a;
        p3a p3aVar = this.b;
        switch (b) {
            case 0:
                jn0 jn0Var = p3aVar.y;
                if (jn0Var != null && jn0Var.e) {
                    boolean z = !jn0Var.f;
                    jn0Var.f = z;
                    ((CheckBoxBase) p3aVar.e.b).f(-1, z, true);
                    m3a m3aVar = p3aVar.H;
                    if (m3aVar != null) {
                        jn0 jn0Var2 = p3aVar.y;
                        boolean z2 = jn0Var2.f;
                        uz9 uz9Var = ((ez9) m3aVar).a;
                        jn0Var2.f = z2;
                        iy9 iy9Var = uz9Var.U3;
                        if (iy9Var != null) {
                            iy9Var.d();
                            uz9Var.U3.h();
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            default:
                m3a m3aVar2 = p3aVar.H;
                if (m3aVar2 != null) {
                    jn0 jn0Var3 = p3aVar.y;
                    uz9 uz9Var2 = ((ez9) m3aVar2).a;
                    if (jn0Var3 != null && (jn0Var3.b instanceof TL_iv.pageBlockPreformatted) && (set = uo2.a.r) != null) {
                        ArrayList arrayList = new ArrayList(set);
                        Collections.sort(arrayList);
                        TL_iv.pageBlockPreformatted pageblockpreformatted = (TL_iv.pageBlockPreformatted) jn0Var3.b;
                        y66 z0 = uz9Var2.s3.z0(view);
                        z0.Z(ord.Z(an.M(3.0f), ord.u0(ord.X5, uz9Var2.r3)));
                        z0.r0 = true;
                        z0.p0 = an.M(350.0f);
                        z0.h(new py9(uz9Var2, jn0Var3, (byte) 22), qo6.M0(2131753952, null), TextUtils.isEmpty(pageblockpreformatted.language));
                        if (!TextUtils.isEmpty(pageblockpreformatted.language)) {
                            z0.h(null, sh7.b(pageblockpreformatted.language), true);
                        }
                        z0.k();
                        int size = arrayList.size();
                        int i = 0;
                        while (i < size) {
                            Object obj = arrayList.get(i);
                            i++;
                            String str = (String) obj;
                            z0.h(new zc9(uz9Var2, jn0Var3, str, (byte) 10), sh7.b(str), TextUtils.equals(str, pageblockpreformatted.language));
                        }
                        z0.c0();
                        return;
                    }
                    return;
                }
                return;
        }
    }
}

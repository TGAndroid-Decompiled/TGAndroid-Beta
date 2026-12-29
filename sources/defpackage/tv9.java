package defpackage;

import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Set;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.Components.CheckBoxBase;
public final class tv9 implements View.OnClickListener {
    public final byte a;
    public final bw9 b;

    public tv9(bw9 bw9Var, byte b) {
        this.a = b;
        this.b = bw9Var;
    }

    @Override
    public final void onClick(View view) {
        Set set;
        byte b = this.a;
        bw9 bw9Var = this.b;
        switch (b) {
            case 0:
                nm0 nm0Var = bw9Var.y;
                if (nm0Var != null && nm0Var.e) {
                    boolean z = !nm0Var.f;
                    nm0Var.f = z;
                    ((CheckBoxBase) bw9Var.e.b).f(-1, z, true);
                    yv9 yv9Var = bw9Var.H;
                    if (yv9Var != null) {
                        nm0 nm0Var2 = bw9Var.y;
                        boolean z2 = nm0Var2.f;
                        fs9 fs9Var = ((pr9) yv9Var).a;
                        nm0Var2.f = z2;
                        uq9 uq9Var = fs9Var.U3;
                        if (uq9Var != null) {
                            uq9Var.d();
                            fs9Var.U3.h();
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            default:
                yv9 yv9Var2 = bw9Var.H;
                if (yv9Var2 != null) {
                    nm0 nm0Var3 = bw9Var.y;
                    fs9 fs9Var2 = ((pr9) yv9Var2).a;
                    if (nm0Var3 != null && (nm0Var3.b instanceof TL_iv.pageBlockPreformatted) && (set = gm2.a.r) != null) {
                        ArrayList arrayList = new ArrayList(set);
                        Collections.sort(arrayList);
                        TL_iv.pageBlockPreformatted pageblockpreformatted = (TL_iv.pageBlockPreformatted) nm0Var3.b;
                        h16 b0 = fs9Var2.s3.b0(view);
                        b0.Z(yle.Z(nm.M(3.0f), yle.u0(yle.X5, fs9Var2.r3)));
                        b0.r0 = true;
                        b0.p0 = nm.M(350.0f);
                        b0.h(new br9(fs9Var2, nm0Var3, (byte) 22), fj6.M0(2131753952, null), TextUtils.isEmpty(pageblockpreformatted.language));
                        if (!TextUtils.isEmpty(pageblockpreformatted.language)) {
                            b0.h(null, zb7.b(pageblockpreformatted.language), true);
                        }
                        b0.k();
                        int size = arrayList.size();
                        int i = 0;
                        while (i < size) {
                            Object obj = arrayList.get(i);
                            i++;
                            String str = (String) obj;
                            b0.h(new e49(fs9Var2, nm0Var3, str, (byte) 11), zb7.b(str), TextUtils.equals(str, pageblockpreformatted.language));
                        }
                        b0.c0();
                        return;
                    }
                    return;
                }
                return;
        }
    }
}

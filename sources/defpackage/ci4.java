package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
public final class ci4 extends kce {
    static {
        kce.h(new kce());
    }

    public static lce i(di4 di4Var) {
        boolean z;
        char c;
        lce M = lce.M(ci4.class);
        M.H = di4Var;
        StringBuilder sb = new StringBuilder(di4Var.b);
        sb.append('|');
        sb.append(di4Var.d);
        sb.append('|');
        sb.append((CharSequence) di4Var.c);
        sb.append("|null|");
        sb.append(di4Var.g);
        sb.append('|');
        boolean z2 = false;
        if (di4Var.h != null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        ArrayList arrayList = di4Var.i;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            bi4 bi4Var = (bi4) obj;
            sb.append('|');
            sb.append(bi4Var.a);
            if (di4Var.j.contains(bi4Var.a)) {
                c = '+';
            } else {
                c = '-';
            }
            sb.append(c);
        }
        ArrayList arrayList2 = di4Var.l;
        int size2 = arrayList2.size();
        int i2 = 0;
        while (i2 < size2) {
            Object obj2 = arrayList2.get(i2);
            i2++;
            sb.append('|');
            sb.append((CharSequence) ((zh4) obj2).a);
            sb.append(true);
        }
        sb.append('|');
        if (di4Var.m != null) {
            z2 = true;
        }
        sb.append(z2);
        M.I = sb.toString();
        return M;
    }

    @Override
    public final void b(android.view.View r18, defpackage.lce r19, boolean r20, defpackage.wde r21, defpackage.cee r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ci4.b(android.view.View, lce, boolean, wde, cee):void");
    }

    @Override
    public final boolean c(lce lceVar, lce lceVar2) {
        return TextUtils.equals((String) lceVar.I, (String) lceVar2.I);
    }

    @Override
    public final View d(Context context, oo9 oo9Var, int i, krd krdVar) {
        return new fi4(i, krdVar, context);
    }

    @Override
    public final boolean e(lce lceVar, lce lceVar2) {
        return ((di4) lceVar.H).a.equals(((di4) lceVar2.H).a);
    }

    @Override
    public final boolean f() {
        return false;
    }
}

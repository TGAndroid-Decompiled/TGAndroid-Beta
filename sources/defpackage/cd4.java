package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
public final class cd4 extends rgc {
    static {
        rgc.h(new rgc());
    }

    public static sgc i(dd4 dd4Var) {
        boolean z;
        char c;
        sgc L = sgc.L(cd4.class);
        L.H = dd4Var;
        StringBuilder sb = new StringBuilder(dd4Var.b);
        sb.append('|');
        sb.append(dd4Var.d);
        sb.append('|');
        sb.append((CharSequence) dd4Var.c);
        sb.append("|null|");
        sb.append(dd4Var.g);
        sb.append('|');
        boolean z2 = false;
        if (dd4Var.h != null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        ArrayList arrayList = dd4Var.i;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            bd4 bd4Var = (bd4) obj;
            sb.append('|');
            sb.append(bd4Var.a);
            if (dd4Var.j.contains(bd4Var.a)) {
                c = '+';
            } else {
                c = '-';
            }
            sb.append(c);
        }
        ArrayList arrayList2 = dd4Var.l;
        int size2 = arrayList2.size();
        int i2 = 0;
        while (i2 < size2) {
            Object obj2 = arrayList2.get(i2);
            i2++;
            sb.append('|');
            sb.append((CharSequence) ((zc4) obj2).a);
            sb.append(true);
        }
        sb.append('|');
        if (dd4Var.m != null) {
            z2 = true;
        }
        sb.append(z2);
        L.I = sb.toString();
        return L;
    }

    @Override
    public final void b(android.view.View r18, defpackage.sgc r19, boolean r20, defpackage.bic r21, defpackage.gic r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cd4.b(android.view.View, sgc, boolean, bic, gic):void");
    }

    @Override
    public final boolean c(sgc sgcVar, sgc sgcVar2) {
        return TextUtils.equals((String) sgcVar.I, (String) sgcVar2.I);
    }

    @Override
    public final View d(Context context, hf9 hf9Var, int i, iwb iwbVar) {
        return new fd4(i, iwbVar, context);
    }

    @Override
    public final boolean e(sgc sgcVar, sgc sgcVar2) {
        return ((dd4) sgcVar.H).a.equals(((dd4) sgcVar2.H).a);
    }

    @Override
    public final boolean f() {
        return false;
    }
}

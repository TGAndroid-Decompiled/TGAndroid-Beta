package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
public final class fh4 extends yqc {
    static {
        yqc.h(new yqc());
    }

    public static zqc i(gh4 gh4Var) {
        boolean z;
        char c;
        zqc M = zqc.M(fh4.class);
        M.H = gh4Var;
        StringBuilder sb = new StringBuilder(gh4Var.b);
        sb.append('|');
        sb.append(gh4Var.d);
        sb.append('|');
        sb.append((CharSequence) gh4Var.c);
        sb.append("|null|");
        sb.append(gh4Var.g);
        sb.append('|');
        boolean z2 = false;
        if (gh4Var.h != null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        ArrayList arrayList = gh4Var.i;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            eh4 eh4Var = (eh4) obj;
            sb.append('|');
            sb.append(eh4Var.a);
            if (gh4Var.j.contains(eh4Var.a)) {
                c = '+';
            } else {
                c = '-';
            }
            sb.append(c);
        }
        ArrayList arrayList2 = gh4Var.l;
        int size2 = arrayList2.size();
        int i2 = 0;
        while (i2 < size2) {
            Object obj2 = arrayList2.get(i2);
            i2++;
            sb.append('|');
            sb.append((CharSequence) ((ch4) obj2).a);
            sb.append(true);
        }
        sb.append('|');
        if (gh4Var.m != null) {
            z2 = true;
        }
        sb.append(z2);
        M.I = sb.toString();
        return M;
    }

    @Override
    public final void b(android.view.View r16, defpackage.zqc r17, boolean r18, defpackage.ksc r19, defpackage.qsc r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fh4.b(android.view.View, zqc, boolean, ksc, qsc):void");
    }

    @Override
    public final boolean c(zqc zqcVar, zqc zqcVar2) {
        return TextUtils.equals((String) zqcVar.I, (String) zqcVar2.I);
    }

    @Override
    public final View d(Context context, bn9 bn9Var, int i, f6c f6cVar) {
        return new ih4(i, f6cVar, context);
    }

    @Override
    public final boolean e(zqc zqcVar, zqc zqcVar2) {
        return ((gh4) zqcVar.H).a.equals(((gh4) zqcVar2.H).a);
    }

    @Override
    public final boolean f() {
        return false;
    }
}

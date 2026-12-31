package defpackage;

import java.io.Serializable;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class mv6 implements Runnable {
    public final byte a = 0;
    public final int b;
    public final boolean c;
    public final boolean d;
    public final Object e;
    public final Object f;
    public final Serializable h;

    public mv6(cw6 cw6Var, boolean z, dpd dpdVar, int i, String str, boolean z2) {
        this.e = cw6Var;
        this.c = z;
        this.f = dpdVar;
        this.b = i;
        this.h = str;
        this.d = z2;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Object obj = this.f;
        Serializable serializable = this.h;
        Object obj2 = this.e;
        switch (b) {
            case 0:
                cw6 cw6Var = (cw6) obj2;
                dpd dpdVar = (dpd) obj;
                String str = (String) serializable;
                boolean z = this.c;
                int i = this.b;
                if (z) {
                    long j = 1000;
                    if (dpdVar == null || Math.abs((System.currentTimeMillis() / 1000) - i) >= 86400) {
                        pm.i3(new bv6(cw6Var, str, this.d, (byte) 1), (dpdVar != null || z) ? 0L : 0L);
                        if (dpdVar == null) {
                            return;
                        }
                    }
                }
                if (dpdVar != null) {
                    if (!z) {
                        cw6Var.K1(str, dpdVar, i);
                    }
                    pm.h3(new dk6(cw6Var, str, dpdVar, (byte) 14));
                    return;
                } else if (!z) {
                    cw6Var.K1(str, null, i);
                    return;
                } else {
                    return;
                }
            case 1:
                ((d57) obj2).U((CharSequence) obj, this.b, (ArrayList) serializable, this.c, this.d);
                return;
            default:
                pm.h3(new ocb(ave.o1((vue) obj2, (String) serializable, this.b, this.c, (TLRPC.Document) obj, this.d), (byte) 19));
                return;
        }
    }

    public mv6(d57 d57Var, CharSequence charSequence, int i, ArrayList arrayList, boolean z, boolean z2) {
        this.e = d57Var;
        this.f = charSequence;
        this.b = i;
        this.h = arrayList;
        this.c = z;
        this.d = z2;
    }

    public mv6(vue vueVar, String str, int i, boolean z, TLRPC.Document document, boolean z2) {
        this.e = vueVar;
        this.h = str;
        this.b = i;
        this.c = z;
        this.f = document;
        this.d = z2;
    }
}

package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
public final class cf7 implements RequestDelegate {
    public final byte a;
    public final i81 b;

    public cf7(i81 i81Var, byte b) {
        this.a = b;
        this.b = i81Var;
    }

    @Override
    public final void run(TLObject tLObject, jxb jxbVar) {
        int i;
        ijd ijdVar;
        int i2;
        dld dldVar;
        pmd pmdVar;
        byte b = this.a;
        boolean z = true;
        String str = "";
        i81 i81Var = this.b;
        switch (b) {
            case 0:
                if (tLObject instanceof jjd) {
                    Boolean bool = Boolean.TRUE;
                    i81Var.a(bool, null, 0L, bool);
                    return;
                } else if (tLObject instanceof ijd) {
                    i81Var.a(Boolean.FALSE, (ijd) tLObject, Long.valueOf(ijdVar.hash), Boolean.TRUE);
                    return;
                } else {
                    if (jxbVar != null) {
                        str = jxbVar.code + " " + jxbVar.text;
                    }
                    qe4.d("getting appconfig error ".concat(str));
                    Boolean bool2 = Boolean.FALSE;
                    if (jxbVar != null && ((i = jxbVar.code) == -2000 || i == -2001)) {
                        z = false;
                    }
                    i81Var.a(bool2, null, 0L, Boolean.valueOf(z));
                    return;
                }
            case 1:
                if (tLObject instanceof eld) {
                    Boolean bool3 = Boolean.TRUE;
                    i81Var.a(bool3, null, 0L, bool3);
                    return;
                } else if (tLObject instanceof dld) {
                    i81Var.a(Boolean.FALSE, (dld) tLObject, Long.valueOf(dldVar.hash), Boolean.TRUE);
                    return;
                } else {
                    if (jxbVar != null) {
                        str = jxbVar.code + " " + jxbVar.text;
                    }
                    qe4.d("getting available effects error ".concat(str));
                    Boolean bool4 = Boolean.FALSE;
                    if (jxbVar != null && ((i2 = jxbVar.code) == -2000 || i2 == -2001)) {
                        z = false;
                    }
                    i81Var.a(bool4, null, 0L, Boolean.valueOf(z));
                    return;
                }
            case 2:
                if (tLObject instanceof qmd) {
                    Boolean bool5 = Boolean.TRUE;
                    i81Var.a(bool5, null, 0L, bool5);
                    return;
                }
                boolean z2 = tLObject instanceof pmd;
                Boolean bool6 = Boolean.FALSE;
                if (z2) {
                    i81Var.a(bool6, (pmd) tLObject, Long.valueOf(pmdVar.hash), Boolean.TRUE);
                    return;
                }
                i81Var.a(bool6, null, 0L, Boolean.TRUE);
                return;
            default:
                if (tLObject instanceof qwb) {
                    Boolean bool7 = Boolean.TRUE;
                    i81Var.a(bool7, null, 0L, bool7);
                    return;
                }
                boolean z3 = tLObject instanceof pwb;
                Boolean bool8 = Boolean.FALSE;
                if (z3) {
                    pwb pwbVar = (pwb) tLObject;
                    i81Var.a(bool8, pwbVar, Long.valueOf(pwbVar.hash), Boolean.TRUE);
                    return;
                }
                i81Var.a(bool8, null, 0L, Boolean.TRUE);
                return;
        }
    }
}

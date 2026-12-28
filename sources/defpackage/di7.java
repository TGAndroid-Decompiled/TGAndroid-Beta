package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class di7 implements RequestDelegate {
    public final byte a;
    public final t81 b;

    public di7(t81 t81Var, byte b) {
        this.a = b;
        this.b = t81Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        int i;
        l8d l8dVar;
        int i2;
        dad dadVar;
        obd obdVar;
        byte b = this.a;
        boolean z = true;
        String str = "";
        t81 t81Var = this.b;
        switch (b) {
            case 0:
                if (tLObject instanceof m8d) {
                    Boolean bool = Boolean.TRUE;
                    t81Var.a(bool, null, 0L, bool);
                    return;
                } else if (tLObject instanceof l8d) {
                    t81Var.a(Boolean.FALSE, (l8d) tLObject, Long.valueOf(l8dVar.hash), Boolean.TRUE);
                    return;
                } else {
                    if (tL_error != null) {
                        str = tL_error.code + " " + tL_error.text;
                    }
                    tg4.d("getting appconfig error ".concat(str));
                    Boolean bool2 = Boolean.FALSE;
                    if (tL_error != null && ((i = tL_error.code) == -2000 || i == -2001)) {
                        z = false;
                    }
                    t81Var.a(bool2, null, 0L, Boolean.valueOf(z));
                    return;
                }
            case 1:
                if (tLObject instanceof ead) {
                    Boolean bool3 = Boolean.TRUE;
                    t81Var.a(bool3, null, 0L, bool3);
                    return;
                } else if (tLObject instanceof dad) {
                    t81Var.a(Boolean.FALSE, (dad) tLObject, Long.valueOf(dadVar.hash), Boolean.TRUE);
                    return;
                } else {
                    if (tL_error != null) {
                        str = tL_error.code + " " + tL_error.text;
                    }
                    tg4.d("getting available effects error ".concat(str));
                    Boolean bool4 = Boolean.FALSE;
                    if (tL_error != null && ((i2 = tL_error.code) == -2000 || i2 == -2001)) {
                        z = false;
                    }
                    t81Var.a(bool4, null, 0L, Boolean.valueOf(z));
                    return;
                }
            case 2:
                if (tLObject instanceof pbd) {
                    Boolean bool5 = Boolean.TRUE;
                    t81Var.a(bool5, null, 0L, bool5);
                    return;
                }
                boolean z2 = tLObject instanceof obd;
                Boolean bool6 = Boolean.FALSE;
                if (z2) {
                    t81Var.a(bool6, (obd) tLObject, Long.valueOf(obdVar.hash), Boolean.TRUE);
                    return;
                }
                t81Var.a(bool6, null, 0L, Boolean.TRUE);
                return;
            default:
                if (tLObject instanceof kzb) {
                    Boolean bool7 = Boolean.TRUE;
                    t81Var.a(bool7, null, 0L, bool7);
                    return;
                }
                boolean z3 = tLObject instanceof jzb;
                Boolean bool8 = Boolean.FALSE;
                if (z3) {
                    jzb jzbVar = (jzb) tLObject;
                    t81Var.a(bool8, jzbVar, Long.valueOf(jzbVar.hash), Boolean.TRUE);
                    return;
                }
                t81Var.a(bool8, null, 0L, Boolean.TRUE);
                return;
        }
    }
}

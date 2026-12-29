package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class ij7 implements RequestDelegate {
    public final byte a;
    public final u81 b;

    public ij7(u81 u81Var, byte b) {
        this.a = b;
        this.b = u81Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        int i;
        fbd fbdVar;
        int i2;
        xcd xcdVar;
        ied iedVar;
        byte b = this.a;
        boolean z = true;
        String str = "";
        u81 u81Var = this.b;
        switch (b) {
            case 0:
                if (tLObject instanceof gbd) {
                    Boolean bool = Boolean.TRUE;
                    u81Var.a(bool, null, 0L, bool);
                    return;
                } else if (tLObject instanceof fbd) {
                    u81Var.a(Boolean.FALSE, (fbd) tLObject, Long.valueOf(fbdVar.hash), Boolean.TRUE);
                    return;
                } else {
                    if (tL_error != null) {
                        str = tL_error.code + " " + tL_error.text;
                    }
                    ug4.d("getting appconfig error ".concat(str));
                    Boolean bool2 = Boolean.FALSE;
                    if (tL_error != null && ((i = tL_error.code) == -2000 || i == -2001)) {
                        z = false;
                    }
                    u81Var.a(bool2, null, 0L, Boolean.valueOf(z));
                    return;
                }
            case 1:
                if (tLObject instanceof ycd) {
                    Boolean bool3 = Boolean.TRUE;
                    u81Var.a(bool3, null, 0L, bool3);
                    return;
                } else if (tLObject instanceof xcd) {
                    u81Var.a(Boolean.FALSE, (xcd) tLObject, Long.valueOf(xcdVar.hash), Boolean.TRUE);
                    return;
                } else {
                    if (tL_error != null) {
                        str = tL_error.code + " " + tL_error.text;
                    }
                    ug4.d("getting available effects error ".concat(str));
                    Boolean bool4 = Boolean.FALSE;
                    if (tL_error != null && ((i2 = tL_error.code) == -2000 || i2 == -2001)) {
                        z = false;
                    }
                    u81Var.a(bool4, null, 0L, Boolean.valueOf(z));
                    return;
                }
            case 2:
                if (tLObject instanceof jed) {
                    Boolean bool5 = Boolean.TRUE;
                    u81Var.a(bool5, null, 0L, bool5);
                    return;
                }
                boolean z2 = tLObject instanceof ied;
                Boolean bool6 = Boolean.FALSE;
                if (z2) {
                    u81Var.a(bool6, (ied) tLObject, Long.valueOf(iedVar.hash), Boolean.TRUE);
                    return;
                }
                u81Var.a(bool6, null, 0L, Boolean.TRUE);
                return;
            default:
                if (tLObject instanceof b2c) {
                    Boolean bool7 = Boolean.TRUE;
                    u81Var.a(bool7, null, 0L, bool7);
                    return;
                }
                boolean z3 = tLObject instanceof a2c;
                Boolean bool8 = Boolean.FALSE;
                if (z3) {
                    a2c a2cVar = (a2c) tLObject;
                    u81Var.a(bool8, a2cVar, Long.valueOf(a2cVar.hash), Boolean.TRUE);
                    return;
                }
                u81Var.a(bool8, null, 0L, Boolean.TRUE);
                return;
        }
    }
}

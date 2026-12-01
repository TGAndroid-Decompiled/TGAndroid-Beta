package defpackage;

import org.telegram.tgnet.TLRPC;
public final class mc0 implements su2 {
    public final byte a;
    public final Object b;
    public final Object c;

    public mc0(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void accept(Object obj) {
        byte b = this.a;
        String str = null;
        boolean z = true;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                nc0 nc0Var = (nc0) obj3;
                ic0 ic0Var = (ic0) obj2;
                oc0[] oc0VarArr = ic0Var.i;
                kc0 kc0Var = ic0Var.j;
                if (!nc0Var.F) {
                    if (obj instanceof TLRPC.UserFull) {
                        nc0Var.a(ic0.c((TLRPC.User) kc0Var.c, (TLRPC.UserFull) obj, oc0VarArr));
                        return;
                    } else if (obj instanceof TLRPC.ChatFull) {
                        nc0Var.a(ic0.a((TLRPC.Chat) kc0Var.c, (TLRPC.ChatFull) obj, oc0VarArr));
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 1:
                shc shcVar = (shc) obj2;
                ri0 ri0Var = (ri0) obj;
                if (((ri0) obj3).a == 0) {
                    gl.d3(new un0(shcVar, (byte) 0));
                    return;
                }
                return;
            case 2:
                eo0 eo0Var = (eo0) obj2;
                ri0 ri0Var2 = (ri0) obj;
                if (((ri0) obj3).a == 0) {
                    gl.d3(new rz(eo0Var, (byte) 17));
                    return;
                }
                return;
            case 3:
                ((yfb) obj3).v0((jb8) obj2, (Integer) obj);
                return;
            case 4:
                xx4 xx4Var = (xx4) obj2;
                ri0 ri0Var3 = (ri0) obj;
                int i = ((ri0) obj3).a;
                if (i != 0) {
                    z = false;
                }
                if (!z) {
                    str = ni0.i(i);
                }
                gl.d3(new zu6(xx4Var, z, str, (byte) 24));
                return;
            default:
                tf2 tf2Var = (tf2) obj2;
                ri0 ri0Var4 = (ri0) obj;
                int i2 = ((ri0) obj3).a;
                if (i2 != 0) {
                    z = false;
                }
                if (!z) {
                    str = ni0.i(i2);
                }
                gl.d3(new zu6(tf2Var, z, str, (byte) 25));
                return;
        }
    }
}

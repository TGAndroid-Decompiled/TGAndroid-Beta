package defpackage;

import org.telegram.tgnet.TLEnumObject;
public final class kp2 implements rjf {
    public final byte a;
    public final np2 b;

    public kp2(np2 np2Var, byte b) {
        this.a = b;
        this.b = np2Var;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        boolean z = false;
        np2 np2Var = this.b;
        switch (b) {
            case 0:
                TLEnumObject tLEnumObject = (TLEnumObject) obj;
                jxb jxbVar = (jxb) obj2;
                np2Var.q.dismiss();
                np2Var.q = null;
                np2Var.r = 0;
                if (jxbVar != null) {
                    np2Var.c.f0(jxbVar, false);
                    return;
                }
                mp2 mp2Var = np2Var.h;
                if (mp2Var != null) {
                    mp2Var.close();
                    return;
                }
                return;
            case 1:
                xhd xhdVar = (xhd) obj;
                jxb jxbVar2 = (jxb) obj2;
                np2Var.m = false;
                if (xhdVar != null) {
                    np2Var.j.addAll(xhdVar.requests);
                    String str = xhdVar.next_offset;
                    np2Var.k = str;
                    np2Var.l = xhdVar.total_count;
                    if (str == null) {
                        z = true;
                    }
                    np2Var.n = z;
                    np2Var.a();
                    mp2 mp2Var2 = np2Var.h;
                    if (mp2Var2 != null) {
                        mp2Var2.D0();
                        return;
                    }
                    return;
                }
                return;
            default:
                TLEnumObject tLEnumObject2 = (TLEnumObject) obj;
                jxb jxbVar3 = (jxb) obj2;
                if (jxbVar3 != null) {
                    np2Var.c.f0(jxbVar3, false);
                    return;
                }
                return;
        }
    }
}

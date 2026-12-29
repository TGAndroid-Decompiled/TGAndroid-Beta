package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLEnumObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Wallet.c;
public final class jc5 implements nbf {
    public final byte a;
    public final uc5 b;
    public final long c;
    public final int d;
    public final Object e;

    public jc5(uc5 uc5Var, Object obj, long j, int i, byte b) {
        this.a = b;
        this.b = uc5Var;
        this.e = obj;
        this.c = j;
        this.d = i;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        long j;
        int i;
        kvc kvcVar;
        lvc lvcVar;
        byte b = this.a;
        Object obj3 = this.e;
        switch (b) {
            case 0:
                ac5 ac5Var = (ac5) obj3;
                dmd dmdVar = (dmd) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                uc5 uc5Var = this.b;
                c cVar = uc5Var.b;
                byte[] bArr = null;
                if (tL_error == null && dmdVar != null) {
                    ArrayList<kvc> arrayList = dmdVar.requests;
                    int size = arrayList.size();
                    int i2 = 0;
                    while (true) {
                        j = this.c;
                        i = this.d;
                        if (i2 < size) {
                            kvc kvcVar2 = arrayList.get(i2);
                            i2++;
                            kvc kvcVar3 = kvcVar2;
                            if (kvcVar3.session_id == j && kvcVar3.msg_id == i) {
                                kvcVar = kvcVar3;
                            }
                        } else {
                            kvcVar = null;
                        }
                    }
                    if (kvcVar != null && (lvcVar = dmdVar.session) != null && lvcVar.id == j && kvcVar.expires > uc5Var.f.getCurrentTime()) {
                        String A = cVar.A();
                        if (cVar.G() != null) {
                            bArr = (byte[]) cVar.G().clone();
                        }
                        cVar.H(true, false, false, new kc5(uc5Var, ac5Var, dmdVar, kvcVar, A, bArr, j, i));
                        return;
                    }
                    uc5Var.h = false;
                    ac5Var.a(null, "This request has expired or has already been answered");
                    return;
                }
                uc5Var.h = false;
                ac5Var.a(null, uc5.z(tL_error, "getPending"));
                return;
            default:
                ubf ubfVar = (ubf) obj3;
                TLEnumObject tLEnumObject = (TLEnumObject) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (tL_error2 == null && mob.d(psb.boolTrue, tLEnumObject)) {
                    this.b.d(this.d, this.c, ubfVar);
                    return;
                } else {
                    ubfVar.a(uc5.z(tL_error2, "closeSession"));
                    return;
                }
        }
    }
}

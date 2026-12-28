package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLEnumObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Wallet.c;
public final class hc5 implements w7f {
    public final byte a;
    public final sc5 b;
    public final long c;
    public final int d;
    public final Object e;

    public hc5(sc5 sc5Var, Object obj, long j, int i, byte b) {
        this.a = b;
        this.b = sc5Var;
        this.e = obj;
        this.c = j;
        this.d = i;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        long j;
        int i;
        rsc rscVar;
        ssc sscVar;
        byte b = this.a;
        Object obj3 = this.e;
        switch (b) {
            case 0:
                yb5 yb5Var = (yb5) obj3;
                jjd jjdVar = (jjd) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                sc5 sc5Var = this.b;
                c cVar = sc5Var.b;
                byte[] bArr = null;
                if (tL_error == null && jjdVar != null) {
                    ArrayList<rsc> arrayList = jjdVar.requests;
                    int size = arrayList.size();
                    int i2 = 0;
                    while (true) {
                        j = this.c;
                        i = this.d;
                        if (i2 < size) {
                            rsc rscVar2 = arrayList.get(i2);
                            i2++;
                            rsc rscVar3 = rscVar2;
                            if (rscVar3.session_id == j && rscVar3.msg_id == i) {
                                rscVar = rscVar3;
                            }
                        } else {
                            rscVar = null;
                        }
                    }
                    if (rscVar != null && (sscVar = jjdVar.session) != null && sscVar.id == j && rscVar.expires > sc5Var.f.getCurrentTime()) {
                        String A = cVar.A();
                        if (cVar.G() != null) {
                            bArr = (byte[]) cVar.G().clone();
                        }
                        cVar.H(true, false, false, new ic5(sc5Var, yb5Var, jjdVar, rscVar, A, bArr, j, i));
                        return;
                    }
                    sc5Var.h = false;
                    yb5Var.a(null, "This request has expired or has already been answered");
                    return;
                }
                sc5Var.h = false;
                yb5Var.a(null, sc5.z(tL_error, "getPending"));
                return;
            default:
                d8f d8fVar = (d8f) obj3;
                TLEnumObject tLEnumObject = (TLEnumObject) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (tL_error2 == null && emb.d(hqb.boolTrue, tLEnumObject)) {
                    this.b.d(this.d, this.c, d8fVar);
                    return;
                } else {
                    d8fVar.a(sc5.z(tL_error2, "closeSession"));
                    return;
                }
        }
    }
}

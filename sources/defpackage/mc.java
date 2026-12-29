package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class mc implements nbf {
    public final byte a;
    public final nc b;

    public mc(nc ncVar, byte b) {
        this.a = b;
        this.b = ncVar;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        nc ncVar = this.b;
        switch (b) {
            case 0:
                y7d y7dVar = (y7d) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                ncVar.h = -1;
                if (y7dVar != null) {
                    ncVar.e = true;
                    ncVar.a(y7dVar);
                    return;
                }
                return;
            case 1:
                v7d v7dVar = (v7d) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                ArrayList arrayList = ncVar.b;
                ncVar.f = -1;
                if (v7dVar instanceof w7d) {
                    ncVar.g = System.currentTimeMillis();
                    w7d w7dVar = (w7d) v7dVar;
                    ncVar.c = w7dVar.hash;
                    arrayList.clear();
                    arrayList.addAll(w7dVar.providers);
                    ncVar.i();
                    return;
                } else if (v7dVar instanceof x7d) {
                    ncVar.g = System.currentTimeMillis();
                    return;
                } else {
                    return;
                }
            case 2:
                y7d y7dVar2 = (y7d) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                if (y7dVar2 != null) {
                    ncVar.a(y7dVar2);
                    return;
                } else {
                    ncVar.h();
                    return;
                }
            case 3:
                y7d y7dVar3 = (y7d) obj;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj2;
                if (y7dVar3 != null) {
                    ncVar.a(y7dVar3);
                    return;
                } else {
                    ncVar.h();
                    return;
                }
            case 4:
                y7d y7dVar4 = (y7d) obj;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) obj2;
                if (y7dVar4 != null) {
                    ncVar.a(y7dVar4);
                    return;
                }
                return;
            default:
                y7d y7dVar5 = (y7d) obj;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) obj2;
                if (y7dVar5 != null) {
                    ncVar.a(y7dVar5);
                    return;
                } else {
                    ncVar.h();
                    return;
                }
        }
    }
}

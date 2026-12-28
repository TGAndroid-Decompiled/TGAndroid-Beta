package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class mc implements w7f {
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
                e5d e5dVar = (e5d) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                ncVar.h = -1;
                if (e5dVar != null) {
                    ncVar.e = true;
                    ncVar.a(e5dVar);
                    return;
                }
                return;
            case 1:
                b5d b5dVar = (b5d) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                ArrayList arrayList = ncVar.b;
                ncVar.f = -1;
                if (b5dVar instanceof c5d) {
                    ncVar.g = System.currentTimeMillis();
                    c5d c5dVar = (c5d) b5dVar;
                    ncVar.c = c5dVar.hash;
                    arrayList.clear();
                    arrayList.addAll(c5dVar.providers);
                    ncVar.i();
                    return;
                } else if (b5dVar instanceof d5d) {
                    ncVar.g = System.currentTimeMillis();
                    return;
                } else {
                    return;
                }
            case 2:
                e5d e5dVar2 = (e5d) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                if (e5dVar2 != null) {
                    ncVar.a(e5dVar2);
                    return;
                } else {
                    ncVar.h();
                    return;
                }
            case 3:
                e5d e5dVar3 = (e5d) obj;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj2;
                if (e5dVar3 != null) {
                    ncVar.a(e5dVar3);
                    return;
                } else {
                    ncVar.h();
                    return;
                }
            case 4:
                e5d e5dVar4 = (e5d) obj;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) obj2;
                if (e5dVar4 != null) {
                    ncVar.a(e5dVar4);
                    return;
                }
                return;
            default:
                e5d e5dVar5 = (e5d) obj;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) obj2;
                if (e5dVar5 != null) {
                    ncVar.a(e5dVar5);
                    return;
                } else {
                    ncVar.h();
                    return;
                }
        }
    }
}

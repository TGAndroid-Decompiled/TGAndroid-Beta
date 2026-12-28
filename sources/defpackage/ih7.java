package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class ih7 implements RequestDelegate {
    public final byte a = 0;
    public final int b;
    public final boolean c;
    public final qzc d;
    public final uv7 e;
    public final Object f;

    public ih7(gj7 gj7Var, int i, tub tubVar, qzc qzcVar, boolean z) {
        this.e = gj7Var;
        this.b = i;
        this.f = tubVar;
        this.d = qzcVar;
        this.c = z;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        long j;
        byte b = this.a;
        Object obj = this.f;
        uv7 uv7Var = this.e;
        switch (b) {
            case 0:
                gj7 gj7Var = (gj7) uv7Var;
                tub tubVar = (tub) obj;
                gj7Var.getClass();
                if (tL_error == null) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(Integer.valueOf(this.b));
                    xl7 messagesStorage = gj7Var.getMessagesStorage();
                    if (tubVar != null) {
                        j = -tubVar.id;
                    } else {
                        j = this.d.id;
                    }
                    messagesStorage.j2(j, arrayList, !this.c, -1, 0, false, null);
                    gj7Var.f4((ezc) tLObject, false);
                    return;
                }
                return;
            default:
                nm.h3(new ca5((sh8) uv7Var, (String) obj, this.b, tLObject, this.c, this.d));
                return;
        }
    }

    public ih7(sh8 sh8Var, String str, int i, boolean z, qzc qzcVar) {
        this.e = sh8Var;
        this.f = str;
        this.b = i;
        this.c = z;
        this.d = qzcVar;
    }
}

package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
public final class b5b implements xkc {
    public final o5b a;
    public final long b;
    public final int c;
    public final boolean[] d;
    public final qkc e;
    public final Context f;
    public final ewb g;
    public final TLRPC.ChatInvite h;
    public final String i;

    public b5b(o5b o5bVar, long j, int i, boolean[] zArr, qkc qkcVar, Context context, ewb ewbVar, TLRPC.ChatInvite chatInvite, String str) {
        this.a = o5bVar;
        this.b = j;
        this.c = i;
        this.d = zArr;
        this.e = qkcVar;
        this.f = context;
        this.g = ewbVar;
        this.h = chatInvite;
        this.i = str;
    }

    @Override
    public final void a(Object obj) {
        xkc xkcVar = (xkc) obj;
        o5b o5bVar = this.a;
        long j = o5bVar.f.amount;
        long j2 = this.b;
        int i = (j > j2 ? 1 : (j == j2 ? 0 : -1));
        boolean[] zArr = this.d;
        qkc qkcVar = this.e;
        TLRPC.ChatInvite chatInvite = this.h;
        String str = this.i;
        if (i < 0) {
            boolean j5 = li7.s1(this.c).j5();
            Context context = this.f;
            ewb ewbVar = this.g;
            if (!j5) {
                if (xkcVar != null) {
                    xkcVar.a(Boolean.FALSE);
                }
                if (!zArr[0]) {
                    qkcVar.a("cancelled", 0L);
                    zArr[0] = true;
                }
                o5b.d0(context, ewbVar);
                return;
            }
            boolean[] zArr2 = {false};
            i7b i7bVar = new i7b(context, ewbVar, j2, 1, chatInvite.title, new eg7(o5bVar, zArr2, str, chatInvite, zArr, qkcVar, xkcVar, (byte) 18), 0L);
            i7bVar.setOnDismissListener(new vv0(o5bVar, xkcVar, zArr2, zArr, qkcVar, (byte) 2));
            i7bVar.show();
            return;
        }
        o5bVar.Z(str, chatInvite, new t3b(xkcVar, zArr, qkcVar));
    }
}

package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
public final class rza implements rfc {
    public final e0b a;
    public final long b;
    public final int c;
    public final boolean[] d;
    public final kfc e;
    public final Context f;
    public final wqb g;
    public final TLRPC.ChatInvite h;
    public final String i;

    public rza(e0b e0bVar, long j, int i, boolean[] zArr, kfc kfcVar, Context context, wqb wqbVar, TLRPC.ChatInvite chatInvite, String str) {
        this.a = e0bVar;
        this.b = j;
        this.c = i;
        this.d = zArr;
        this.e = kfcVar;
        this.f = context;
        this.g = wqbVar;
        this.h = chatInvite;
        this.i = str;
    }

    @Override
    public final void a(Object obj) {
        rfc rfcVar = (rfc) obj;
        e0b e0bVar = this.a;
        long j = e0bVar.f.amount;
        long j2 = this.b;
        int i = (j > j2 ? 1 : (j == j2 ? 0 : -1));
        boolean[] zArr = this.d;
        kfc kfcVar = this.e;
        TLRPC.ChatInvite chatInvite = this.h;
        String str = this.i;
        if (i < 0) {
            boolean j5 = ye7.t1(this.c).j5();
            Context context = this.f;
            wqb wqbVar = this.g;
            if (!j5) {
                if (rfcVar != null) {
                    rfcVar.a(Boolean.FALSE);
                }
                if (!zArr[0]) {
                    kfcVar.a("cancelled", 0L);
                    zArr[0] = true;
                }
                e0b.d0(context, wqbVar);
                return;
            }
            boolean[] zArr2 = {false};
            x1b x1bVar = new x1b(context, wqbVar, j2, 1, chatInvite.title, new vc7(e0bVar, zArr2, str, chatInvite, zArr, kfcVar, rfcVar, (byte) 18), 0L);
            x1bVar.setOnDismissListener(new mv0(e0bVar, rfcVar, zArr2, zArr, kfcVar, (byte) 2));
            x1bVar.show();
            return;
        }
        e0bVar.Z(str, chatInvite, new iya(rfcVar, zArr, kfcVar));
    }
}

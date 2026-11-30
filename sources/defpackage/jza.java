package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
public final class jza implements gfc {
    public final wza a;
    public final long b;
    public final int c;
    public final boolean[] d;
    public final zec e;
    public final Context f;
    public final kqb g;
    public final TLRPC.ChatInvite h;
    public final String i;

    public jza(wza wzaVar, long j, int i, boolean[] zArr, zec zecVar, Context context, kqb kqbVar, TLRPC.ChatInvite chatInvite, String str) {
        this.a = wzaVar;
        this.b = j;
        this.c = i;
        this.d = zArr;
        this.e = zecVar;
        this.f = context;
        this.g = kqbVar;
        this.h = chatInvite;
        this.i = str;
    }

    @Override
    public final void a(Object obj) {
        gfc gfcVar = (gfc) obj;
        wza wzaVar = this.a;
        long j = wzaVar.f.amount;
        long j2 = this.b;
        int i = (j > j2 ? 1 : (j == j2 ? 0 : -1));
        boolean[] zArr = this.d;
        zec zecVar = this.e;
        TLRPC.ChatInvite chatInvite = this.h;
        String str = this.i;
        if (i < 0) {
            boolean i5 = ce7.s1(this.c).i5();
            Context context = this.f;
            kqb kqbVar = this.g;
            if (!i5) {
                if (gfcVar != null) {
                    gfcVar.a(Boolean.FALSE);
                }
                if (!zArr[0]) {
                    zecVar.a("cancelled", 0L);
                    zArr[0] = true;
                }
                wza.d0(context, kqbVar);
                return;
            }
            boolean[] zArr2 = {false};
            r1b r1bVar = new r1b(context, kqbVar, j2, 1, chatInvite.title, new zb7(wzaVar, zArr2, str, chatInvite, zArr, zecVar, gfcVar, (byte) 18), 0L);
            r1bVar.setOnDismissListener(new mu0(wzaVar, gfcVar, zArr2, zArr, zecVar, (byte) 2));
            r1bVar.show();
            return;
        }
        wzaVar.Z(str, chatInvite, new bya(gfcVar, zArr, zecVar));
    }
}

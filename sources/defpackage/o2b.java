package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
public final class o2b implements qic {
    public final c3b a;
    public final long b;
    public final int c;
    public final boolean[] d;
    public final jic e;
    public final Context f;
    public final stb g;
    public final TLRPC.ChatInvite h;
    public final String i;

    public o2b(c3b c3bVar, long j, int i, boolean[] zArr, jic jicVar, Context context, stb stbVar, TLRPC.ChatInvite chatInvite, String str) {
        this.a = c3bVar;
        this.b = j;
        this.c = i;
        this.d = zArr;
        this.e = jicVar;
        this.f = context;
        this.g = stbVar;
        this.h = chatInvite;
        this.i = str;
    }

    @Override
    public final void a(Object obj) {
        qic qicVar = (qic) obj;
        c3b c3bVar = this.a;
        long j = c3bVar.f.amount;
        long j2 = this.b;
        int i = (j > j2 ? 1 : (j == j2 ? 0 : -1));
        boolean[] zArr = this.d;
        jic jicVar = this.e;
        TLRPC.ChatInvite chatInvite = this.h;
        String str = this.i;
        if (i < 0) {
            boolean h5 = zg7.s1(this.c).h5();
            Context context = this.f;
            stb stbVar = this.g;
            if (!h5) {
                if (qicVar != null) {
                    qicVar.a(Boolean.FALSE);
                }
                if (!zArr[0]) {
                    jicVar.a("cancelled", 0L);
                    zArr[0] = true;
                }
                c3b.d0(context, stbVar);
                return;
            }
            boolean[] zArr2 = {false};
            v4b v4bVar = new v4b(context, stbVar, j2, 1, chatInvite.title, new ve7(c3bVar, zArr2, str, chatInvite, zArr, jicVar, qicVar, (byte) 18), 0L);
            v4bVar.setOnDismissListener(new kv0(c3bVar, qicVar, zArr2, zArr, jicVar, (byte) 2));
            v4bVar.show();
            return;
        }
        c3bVar.Z(str, chatInvite, new g1b(qicVar, zArr, jicVar));
    }
}

package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
public final class b4b implements fkc {
    public final o4b a;
    public final long b;
    public final int c;
    public final boolean[] d;
    public final yjc e;
    public final Context f;
    public final hvb g;
    public final TLRPC.ChatInvite h;
    public final String i;

    public b4b(o4b o4bVar, long j, int i, boolean[] zArr, yjc yjcVar, Context context, hvb hvbVar, TLRPC.ChatInvite chatInvite, String str) {
        this.a = o4bVar;
        this.b = j;
        this.c = i;
        this.d = zArr;
        this.e = yjcVar;
        this.f = context;
        this.g = hvbVar;
        this.h = chatInvite;
        this.i = str;
    }

    @Override
    public final void a(Object obj) {
        fkc fkcVar = (fkc) obj;
        o4b o4bVar = this.a;
        long j = o4bVar.f.amount;
        long j2 = this.b;
        int i = (j > j2 ? 1 : (j == j2 ? 0 : -1));
        boolean[] zArr = this.d;
        yjc yjcVar = this.e;
        TLRPC.ChatInvite chatInvite = this.h;
        String str = this.i;
        if (i < 0) {
            boolean j5 = kh7.s1(this.c).j5();
            Context context = this.f;
            hvb hvbVar = this.g;
            if (!j5) {
                if (fkcVar != null) {
                    fkcVar.a(Boolean.FALSE);
                }
                if (!zArr[0]) {
                    yjcVar.a("cancelled", 0L);
                    zArr[0] = true;
                }
                o4b.d0(context, hvbVar);
                return;
            }
            boolean[] zArr2 = {false};
            h6b h6bVar = new h6b(context, hvbVar, j2, 1, chatInvite.title, new gf7(o4bVar, zArr2, str, chatInvite, zArr, yjcVar, fkcVar, (byte) 18), 0L);
            h6bVar.setOnDismissListener(new lv0(o4bVar, fkcVar, zArr2, zArr, yjcVar, (byte) 2));
            h6bVar.show();
            return;
        }
        o4bVar.Z(str, chatInvite, new t2b(fkcVar, zArr, yjcVar));
    }
}

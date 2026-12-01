package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
public final class v1b implements vhc {
    public final j2b a;
    public final long b;
    public final int c;
    public final boolean[] d;
    public final ohc e;
    public final Context f;
    public final atb g;
    public final TLRPC.ChatInvite h;
    public final String i;

    public v1b(j2b j2bVar, long j, int i, boolean[] zArr, ohc ohcVar, Context context, atb atbVar, TLRPC.ChatInvite chatInvite, String str) {
        this.a = j2bVar;
        this.b = j;
        this.c = i;
        this.d = zArr;
        this.e = ohcVar;
        this.f = context;
        this.g = atbVar;
        this.h = chatInvite;
        this.i = str;
    }

    @Override
    public final void a(Object obj) {
        vhc vhcVar = (vhc) obj;
        j2b j2bVar = this.a;
        long j = j2bVar.f.amount;
        long j2 = this.b;
        int i = (j > j2 ? 1 : (j == j2 ? 0 : -1));
        boolean[] zArr = this.d;
        ohc ohcVar = this.e;
        TLRPC.ChatInvite chatInvite = this.h;
        String str = this.i;
        if (i < 0) {
            boolean i5 = fg7.s1(this.c).i5();
            Context context = this.f;
            atb atbVar = this.g;
            if (!i5) {
                if (vhcVar != null) {
                    vhcVar.a(Boolean.FALSE);
                }
                if (!zArr[0]) {
                    ohcVar.a("cancelled", 0L);
                    zArr[0] = true;
                }
                j2b.d0(context, atbVar);
                return;
            }
            boolean[] zArr2 = {false};
            c4b c4bVar = new c4b(context, atbVar, j2, 1, chatInvite.title, new ce7(j2bVar, zArr2, str, chatInvite, zArr, ohcVar, vhcVar, (byte) 18), 0L);
            c4bVar.setOnDismissListener(new yu0(j2bVar, vhcVar, zArr2, zArr, ohcVar, (byte) 2));
            c4bVar.show();
            return;
        }
        j2bVar.Z(str, chatInvite, new n0b(vhcVar, zArr, ohcVar));
    }
}

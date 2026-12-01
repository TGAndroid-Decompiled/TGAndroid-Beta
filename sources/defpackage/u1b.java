package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
public final class u1b implements shc {
    public final i2b a;
    public final long b;
    public final int c;
    public final boolean[] d;
    public final lhc e;
    public final Context f;
    public final ysb g;
    public final TLRPC.ChatInvite h;
    public final String i;

    public u1b(i2b i2bVar, long j, int i, boolean[] zArr, lhc lhcVar, Context context, ysb ysbVar, TLRPC.ChatInvite chatInvite, String str) {
        this.a = i2bVar;
        this.b = j;
        this.c = i;
        this.d = zArr;
        this.e = lhcVar;
        this.f = context;
        this.g = ysbVar;
        this.h = chatInvite;
        this.i = str;
    }

    @Override
    public final void a(Object obj) {
        shc shcVar = (shc) obj;
        i2b i2bVar = this.a;
        long j = i2bVar.f.amount;
        long j2 = this.b;
        int i = (j > j2 ? 1 : (j == j2 ? 0 : -1));
        boolean[] zArr = this.d;
        lhc lhcVar = this.e;
        TLRPC.ChatInvite chatInvite = this.h;
        String str = this.i;
        if (i < 0) {
            boolean i5 = fg7.s1(this.c).i5();
            Context context = this.f;
            ysb ysbVar = this.g;
            if (!i5) {
                if (shcVar != null) {
                    shcVar.a(Boolean.FALSE);
                }
                if (!zArr[0]) {
                    lhcVar.a("cancelled", 0L);
                    zArr[0] = true;
                }
                i2b.d0(context, ysbVar);
                return;
            }
            boolean[] zArr2 = {false};
            b4b b4bVar = new b4b(context, ysbVar, j2, 1, chatInvite.title, new ce7(i2bVar, zArr2, str, chatInvite, zArr, lhcVar, shcVar, (byte) 18), 0L);
            b4bVar.setOnDismissListener(new yu0(i2bVar, shcVar, zArr2, zArr, lhcVar, (byte) 2));
            b4bVar.show();
            return;
        }
        i2bVar.Z(str, chatInvite, new m0b(shcVar, zArr, lhcVar));
    }
}

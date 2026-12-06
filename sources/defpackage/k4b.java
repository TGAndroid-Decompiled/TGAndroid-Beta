package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
public final class k4b implements mkc {
    public final x4b a;
    public final long b;
    public final int c;
    public final boolean[] d;
    public final fkc e;
    public final Context f;
    public final nvb g;
    public final TLRPC.ChatInvite h;
    public final String i;

    public k4b(x4b x4bVar, long j, int i, boolean[] zArr, fkc fkcVar, Context context, nvb nvbVar, TLRPC.ChatInvite chatInvite, String str) {
        this.a = x4bVar;
        this.b = j;
        this.c = i;
        this.d = zArr;
        this.e = fkcVar;
        this.f = context;
        this.g = nvbVar;
        this.h = chatInvite;
        this.i = str;
    }

    @Override
    public final void a(Object obj) {
        mkc mkcVar = (mkc) obj;
        x4b x4bVar = this.a;
        long j = x4bVar.f.amount;
        long j2 = this.b;
        int i = (j > j2 ? 1 : (j == j2 ? 0 : -1));
        boolean[] zArr = this.d;
        fkc fkcVar = this.e;
        TLRPC.ChatInvite chatInvite = this.h;
        String str = this.i;
        if (i < 0) {
            boolean j5 = qh7.s1(this.c).j5();
            Context context = this.f;
            nvb nvbVar = this.g;
            if (!j5) {
                if (mkcVar != null) {
                    mkcVar.a(Boolean.FALSE);
                }
                if (!zArr[0]) {
                    fkcVar.a("cancelled", 0L);
                    zArr[0] = true;
                }
                x4b.d0(context, nvbVar);
                return;
            }
            boolean[] zArr2 = {false};
            q6b q6bVar = new q6b(context, nvbVar, j2, 1, chatInvite.title, new lf7(x4bVar, zArr2, str, chatInvite, zArr, fkcVar, mkcVar, (byte) 18), 0L);
            q6bVar.setOnDismissListener(new qv0(x4bVar, mkcVar, zArr2, zArr, fkcVar, (byte) 2));
            q6bVar.show();
            return;
        }
        x4bVar.Z(str, chatInvite, new c3b(mkcVar, zArr, fkcVar));
    }
}

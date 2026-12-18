package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
public final class neb implements yvc {
    public final afb a;
    public final long b;
    public final int c;
    public final boolean[] d;
    public final rvc e;
    public final Context f;
    public final f6c g;
    public final TLRPC.ChatInvite h;
    public final String i;

    public neb(afb afbVar, long j, int i, boolean[] zArr, rvc rvcVar, Context context, f6c f6cVar, TLRPC.ChatInvite chatInvite, String str) {
        this.a = afbVar;
        this.b = j;
        this.c = i;
        this.d = zArr;
        this.e = rvcVar;
        this.f = context;
        this.g = f6cVar;
        this.h = chatInvite;
        this.i = str;
    }

    @Override
    public final void a(Object obj) {
        yvc yvcVar = (yvc) obj;
        afb afbVar = this.a;
        long j = afbVar.f.amount;
        long j2 = this.b;
        int i = (j > j2 ? 1 : (j == j2 ? 0 : -1));
        boolean[] zArr = this.d;
        rvc rvcVar = this.e;
        TLRPC.ChatInvite chatInvite = this.h;
        String str = this.i;
        if (i < 0) {
            boolean j5 = ep7.s1(this.c).j5();
            Context context = this.f;
            f6c f6cVar = this.g;
            if (!j5) {
                if (yvcVar != null) {
                    yvcVar.a(Boolean.FALSE);
                }
                if (!zArr[0]) {
                    rvcVar.a("cancelled", 0L);
                    zArr[0] = true;
                }
                afb.d0(context, f6cVar);
                return;
            }
            boolean[] zArr2 = {false};
            ugb ugbVar = new ugb(context, f6cVar, j2, 1, chatInvite.title, new wm7(afbVar, zArr2, str, chatInvite, zArr, rvcVar, yvcVar, (byte) 18), 0L);
            ugbVar.setOnDismissListener(new jw0(afbVar, yvcVar, zArr2, zArr, rvcVar, (byte) 2));
            ugbVar.show();
            return;
        }
        afbVar.Z(str, chatInvite, new fdb(yvcVar, zArr, rvcVar));
    }
}

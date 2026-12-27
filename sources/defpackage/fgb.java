package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
public final class fgb implements qhe {
    public final sgb a;
    public final long b;
    public final int c;
    public final boolean[] d;
    public final jhe e;
    public final Context f;
    public final krd g;
    public final TLRPC.ChatInvite h;
    public final String i;

    public fgb(sgb sgbVar, long j, int i, boolean[] zArr, jhe jheVar, Context context, krd krdVar, TLRPC.ChatInvite chatInvite, String str) {
        this.a = sgbVar;
        this.b = j;
        this.c = i;
        this.d = zArr;
        this.e = jheVar;
        this.f = context;
        this.g = krdVar;
        this.h = chatInvite;
        this.i = str;
    }

    @Override
    public final void a(Object obj) {
        qhe qheVar = (qhe) obj;
        sgb sgbVar = this.a;
        long j = sgbVar.f.amount;
        long j2 = this.b;
        int i = (j > j2 ? 1 : (j == j2 ? 0 : -1));
        boolean[] zArr = this.d;
        jhe jheVar = this.e;
        TLRPC.ChatInvite chatInvite = this.h;
        String str = this.i;
        if (i < 0) {
            boolean p5 = kq7.w1(this.c).p5();
            Context context = this.f;
            krd krdVar = this.g;
            if (!p5) {
                if (qheVar != null) {
                    qheVar.a(Boolean.FALSE);
                }
                if (!zArr[0]) {
                    jheVar.a("cancelled", 0L);
                    zArr[0] = true;
                }
                sgb.d0(context, krdVar);
                return;
            }
            boolean[] zArr2 = {false};
            lib libVar = new lib(context, krdVar, j2, 1, chatInvite.title, new bo7(sgbVar, zArr2, str, chatInvite, zArr, jheVar, qheVar, (byte) 17), 0L);
            libVar.setOnDismissListener(new dx0(sgbVar, qheVar, zArr2, zArr, jheVar, (byte) 2));
            libVar.show();
            return;
        }
        sgbVar.Z(str, chatInvite, new web(qheVar, zArr, jheVar));
    }
}

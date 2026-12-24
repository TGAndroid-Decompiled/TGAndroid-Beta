package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
public final class lgb implements kyc {
    public final ygb a;
    public final long b;
    public final int c;
    public final boolean[] d;
    public final dyc e;
    public final Context f;
    public final h8c g;
    public final TLRPC.ChatInvite h;
    public final String i;

    public lgb(ygb ygbVar, long j, int i, boolean[] zArr, dyc dycVar, Context context, h8c h8cVar, TLRPC.ChatInvite chatInvite, String str) {
        this.a = ygbVar;
        this.b = j;
        this.c = i;
        this.d = zArr;
        this.e = dycVar;
        this.f = context;
        this.g = h8cVar;
        this.h = chatInvite;
        this.i = str;
    }

    @Override
    public final void a(Object obj) {
        kyc kycVar = (kyc) obj;
        ygb ygbVar = this.a;
        long j = ygbVar.f.amount;
        long j2 = this.b;
        int i = (j > j2 ? 1 : (j == j2 ? 0 : -1));
        boolean[] zArr = this.d;
        dyc dycVar = this.e;
        TLRPC.ChatInvite chatInvite = this.h;
        String str = this.i;
        if (i < 0) {
            boolean n5 = pq7.v1(this.c).n5();
            Context context = this.f;
            h8c h8cVar = this.g;
            if (!n5) {
                if (kycVar != null) {
                    kycVar.a(Boolean.FALSE);
                }
                if (!zArr[0]) {
                    dycVar.a("cancelled", 0L);
                    zArr[0] = true;
                }
                ygb.d0(context, h8cVar);
                return;
            }
            boolean[] zArr2 = {false};
            sib sibVar = new sib(context, h8cVar, j2, 1, chatInvite.title, new lo7(ygbVar, zArr2, str, chatInvite, zArr, dycVar, kycVar, (byte) 17), 0L);
            sibVar.setOnDismissListener(new ix0(ygbVar, kycVar, zArr2, zArr, dycVar, (byte) 2));
            sibVar.show();
            return;
        }
        ygbVar.Z(str, chatInvite, new cfb(kycVar, zArr, dycVar));
    }
}

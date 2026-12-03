package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
public final class n2b implements pic {
    public final b3b a;
    public final long b;
    public final int c;
    public final boolean[] d;
    public final iic e;
    public final Context f;
    public final rtb g;
    public final TLRPC.ChatInvite h;
    public final String i;

    public n2b(b3b b3bVar, long j, int i, boolean[] zArr, iic iicVar, Context context, rtb rtbVar, TLRPC.ChatInvite chatInvite, String str) {
        this.a = b3bVar;
        this.b = j;
        this.c = i;
        this.d = zArr;
        this.e = iicVar;
        this.f = context;
        this.g = rtbVar;
        this.h = chatInvite;
        this.i = str;
    }

    @Override
    public final void a(Object obj) {
        pic picVar = (pic) obj;
        b3b b3bVar = this.a;
        long j = b3bVar.f.amount;
        long j2 = this.b;
        int i = (j > j2 ? 1 : (j == j2 ? 0 : -1));
        boolean[] zArr = this.d;
        iic iicVar = this.e;
        TLRPC.ChatInvite chatInvite = this.h;
        String str = this.i;
        if (i < 0) {
            boolean h5 = yg7.s1(this.c).h5();
            Context context = this.f;
            rtb rtbVar = this.g;
            if (!h5) {
                if (picVar != null) {
                    picVar.a(Boolean.FALSE);
                }
                if (!zArr[0]) {
                    iicVar.a("cancelled", 0L);
                    zArr[0] = true;
                }
                b3b.d0(context, rtbVar);
                return;
            }
            boolean[] zArr2 = {false};
            u4b u4bVar = new u4b(context, rtbVar, j2, 1, chatInvite.title, new ue7(b3bVar, zArr2, str, chatInvite, zArr, iicVar, picVar, (byte) 18), 0L);
            u4bVar.setOnDismissListener(new kv0(b3bVar, picVar, zArr2, zArr, iicVar, (byte) 2));
            u4bVar.show();
            return;
        }
        b3bVar.Z(str, chatInvite, new f1b(picVar, zArr, iicVar));
    }
}

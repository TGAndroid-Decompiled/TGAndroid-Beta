package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
public final class mfb implements cxc {
    public final zfb a;
    public final long b;
    public final int c;
    public final boolean[] d;
    public final vwc e;
    public final Context f;
    public final z6c g;
    public final TLRPC.ChatInvite h;
    public final String i;

    public mfb(zfb zfbVar, long j, int i, boolean[] zArr, vwc vwcVar, Context context, z6c z6cVar, TLRPC.ChatInvite chatInvite, String str) {
        this.a = zfbVar;
        this.b = j;
        this.c = i;
        this.d = zArr;
        this.e = vwcVar;
        this.f = context;
        this.g = z6cVar;
        this.h = chatInvite;
        this.i = str;
    }

    @Override
    public final void a(Object obj) {
        cxc cxcVar = (cxc) obj;
        zfb zfbVar = this.a;
        long j = zfbVar.f.amount;
        long j2 = this.b;
        int i = (j > j2 ? 1 : (j == j2 ? 0 : -1));
        boolean[] zArr = this.d;
        vwc vwcVar = this.e;
        TLRPC.ChatInvite chatInvite = this.h;
        String str = this.i;
        if (i < 0) {
            boolean o5 = cq7.w1(this.c).o5();
            Context context = this.f;
            z6c z6cVar = this.g;
            if (!o5) {
                if (cxcVar != null) {
                    cxcVar.a(Boolean.FALSE);
                }
                if (!zArr[0]) {
                    vwcVar.a("cancelled", 0L);
                    zArr[0] = true;
                }
                zfb.d0(context, z6cVar);
                return;
            }
            boolean[] zArr2 = {false};
            thb thbVar = new thb(context, z6cVar, j2, 1, chatInvite.title, new xn7(zfbVar, zArr2, str, chatInvite, zArr, vwcVar, cxcVar, (byte) 17), 0L);
            thbVar.setOnDismissListener(new hx0(zfbVar, cxcVar, zArr2, zArr, vwcVar, (byte) 2));
            thbVar.show();
            return;
        }
        zfbVar.Z(str, chatInvite, new deb(cxcVar, zArr, vwcVar));
    }
}

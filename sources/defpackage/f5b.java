package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
public final class f5b implements glc {
    public final s5b a;
    public final long b;
    public final int c;
    public final boolean[] d;
    public final zkc e;
    public final Context f;
    public final iwb g;
    public final TLRPC.ChatInvite h;
    public final String i;

    public f5b(s5b s5bVar, long j, int i, boolean[] zArr, zkc zkcVar, Context context, iwb iwbVar, TLRPC.ChatInvite chatInvite, String str) {
        this.a = s5bVar;
        this.b = j;
        this.c = i;
        this.d = zArr;
        this.e = zkcVar;
        this.f = context;
        this.g = iwbVar;
        this.h = chatInvite;
        this.i = str;
    }

    @Override
    public final void a(Object obj) {
        glc glcVar = (glc) obj;
        s5b s5bVar = this.a;
        long j = s5bVar.f.amount;
        long j2 = this.b;
        int i = (j > j2 ? 1 : (j == j2 ? 0 : -1));
        boolean[] zArr = this.d;
        zkc zkcVar = this.e;
        TLRPC.ChatInvite chatInvite = this.h;
        String str = this.i;
        if (i < 0) {
            boolean j5 = xi7.s1(this.c).j5();
            Context context = this.f;
            iwb iwbVar = this.g;
            if (!j5) {
                if (glcVar != null) {
                    glcVar.a(Boolean.FALSE);
                }
                if (!zArr[0]) {
                    zkcVar.a("cancelled", 0L);
                    zArr[0] = true;
                }
                s5b.d0(context, iwbVar);
                return;
            }
            boolean[] zArr2 = {false};
            m7b m7bVar = new m7b(context, iwbVar, j2, 1, chatInvite.title, new rg7(s5bVar, zArr2, str, chatInvite, zArr, zkcVar, glcVar, (byte) 18), 0L);
            m7bVar.setOnDismissListener(new vv0(s5bVar, glcVar, zArr2, zArr, zkcVar, (byte) 2));
            m7bVar.show();
            return;
        }
        s5bVar.Z(str, chatInvite, new x3b(glcVar, zArr, zkcVar));
    }
}

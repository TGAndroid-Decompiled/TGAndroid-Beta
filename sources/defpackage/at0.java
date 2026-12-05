package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
public final class at0 implements fkc {
    public final qd a;
    public final Context b;
    public final int c;
    public final long d;
    public final TLRPC.TL_messages_preparedInlineMessage e;
    public final hvb f;
    public final av0 g;
    public final p h;

    public at0(qd qdVar, Context context, int i, long j, TLRPC.TL_messages_preparedInlineMessage tL_messages_preparedInlineMessage, hvb hvbVar, av0 av0Var, p pVar) {
        this.a = qdVar;
        this.b = context;
        this.c = i;
        this.d = j;
        this.e = tL_messages_preparedInlineMessage;
        this.f = hvbVar;
        this.g = av0Var;
        this.h = pVar;
    }

    @Override
    public final void a(Object obj) {
        this.a.dismiss();
        new kt0(this.b, this.c, this.d, this.e, null, (TLRPC.WebPage) obj, this.f, this.g, this.h).show();
    }
}

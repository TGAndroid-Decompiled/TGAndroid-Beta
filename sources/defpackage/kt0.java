package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
public final class kt0 implements xkc {
    public final ce a;
    public final Context b;
    public final int c;
    public final long d;
    public final TLRPC.TL_messages_preparedInlineMessage e;
    public final ewb f;
    public final kv0 g;
    public final p h;

    public kt0(ce ceVar, Context context, int i, long j, TLRPC.TL_messages_preparedInlineMessage tL_messages_preparedInlineMessage, ewb ewbVar, kv0 kv0Var, p pVar) {
        this.a = ceVar;
        this.b = context;
        this.c = i;
        this.d = j;
        this.e = tL_messages_preparedInlineMessage;
        this.f = ewbVar;
        this.g = kv0Var;
        this.h = pVar;
    }

    @Override
    public final void a(Object obj) {
        this.a.dismiss();
        new ut0(this.b, this.c, this.d, this.e, null, (TLRPC.WebPage) obj, this.f, this.g, this.h).show();
    }
}

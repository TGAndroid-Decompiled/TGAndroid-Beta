package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
public final class ct0 implements rfc {
    public final ie a;
    public final Context b;
    public final int c;
    public final long d;
    public final TLRPC.TL_messages_preparedInlineMessage e;
    public final wqb f;
    public final bv0 g;
    public final p h;

    public ct0(ie ieVar, Context context, int i, long j, TLRPC.TL_messages_preparedInlineMessage tL_messages_preparedInlineMessage, wqb wqbVar, bv0 bv0Var, p pVar) {
        this.a = ieVar;
        this.b = context;
        this.c = i;
        this.d = j;
        this.e = tL_messages_preparedInlineMessage;
        this.f = wqbVar;
        this.g = bv0Var;
        this.h = pVar;
    }

    @Override
    public final void a(Object obj) {
        this.a.dismiss();
        new mt0(this.b, this.c, this.d, this.e, null, (TLRPC.WebPage) obj, this.f, this.g, this.h).show();
    }
}

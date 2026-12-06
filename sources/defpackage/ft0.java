package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
public final class ft0 implements mkc {
    public final wd a;
    public final Context b;
    public final int c;
    public final long d;
    public final TLRPC.TL_messages_preparedInlineMessage e;
    public final nvb f;
    public final fv0 g;
    public final p h;

    public ft0(wd wdVar, Context context, int i, long j, TLRPC.TL_messages_preparedInlineMessage tL_messages_preparedInlineMessage, nvb nvbVar, fv0 fv0Var, p pVar) {
        this.a = wdVar;
        this.b = context;
        this.c = i;
        this.d = j;
        this.e = tL_messages_preparedInlineMessage;
        this.f = nvbVar;
        this.g = fv0Var;
        this.h = pVar;
    }

    @Override
    public final void a(Object obj) {
        this.a.dismiss();
        new pt0(this.b, this.c, this.d, this.e, null, (TLRPC.WebPage) obj, this.f, this.g, this.h).show();
    }
}

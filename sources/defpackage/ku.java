package defpackage;

import android.content.Context;
import android.net.Uri;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.o;
public final class ku implements RequestDelegate {
    public final byte a = 0;
    public final int b;
    public final boolean c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object g;

    public ku(u11 u11Var, ce[] ceVarArr, int i, Uri uri, Context context, boolean z) {
        this.d = u11Var;
        this.e = ceVarArr;
        this.b = i;
        this.f = uri;
        this.g = context;
        this.c = z;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        Object obj = this.g;
        Object obj2 = this.f;
        Object obj3 = this.e;
        Object obj4 = this.d;
        switch (b) {
            case 0:
                am.f3(new cu((o) obj4, tLObject, this.b, (TLRPC.WebPage) obj3, (ca7) obj2, this.c, (String) obj));
                return;
            default:
                am.f3(new cu((u11) obj4, (ce[]) obj3, tLObject, this.b, (Uri) obj2, (Context) obj, this.c));
                return;
        }
    }

    public ku(o oVar, int i, TLRPC.WebPage webPage, ca7 ca7Var, boolean z, String str) {
        this.d = oVar;
        this.b = i;
        this.e = webPage;
        this.f = ca7Var;
        this.c = z;
        this.g = str;
    }
}

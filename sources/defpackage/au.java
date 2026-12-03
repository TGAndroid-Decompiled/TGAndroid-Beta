package defpackage;

import android.content.Context;
import android.net.Uri;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.o;
public final class au implements RequestDelegate {
    public final byte a = 1;
    public final int b;
    public final boolean c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object g;

    public au(k11 k11Var, qd[] qdVarArr, int i, Uri uri, Context context, boolean z) {
        this.d = k11Var;
        this.e = qdVarArr;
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
                pl.e3(new rt((o) obj4, tLObject, this.b, (TLRPC.WebPage) obj3, (u87) obj2, this.c, (String) obj));
                return;
            default:
                pl.e3(new rt((k11) obj4, (qd[]) obj3, tLObject, this.b, (Uri) obj2, (Context) obj, this.c));
                return;
        }
    }

    public au(o oVar, int i, TLRPC.WebPage webPage, u87 u87Var, boolean z, String str) {
        this.d = oVar;
        this.b = i;
        this.e = webPage;
        this.f = u87Var;
        this.c = z;
        this.g = str;
    }
}

package defpackage;

import android.content.Context;
import android.net.Uri;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.o;
public final class lu implements RequestDelegate {
    public final byte a = 0;
    public final int b;
    public final boolean c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object g;

    public lu(u11 u11Var, de[] deVarArr, int i, Uri uri, Context context, boolean z) {
        this.d = u11Var;
        this.e = deVarArr;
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
                bm.f3(new du((o) obj4, tLObject, this.b, (TLRPC.WebPage) obj3, (bb7) obj2, this.c, (String) obj));
                return;
            default:
                bm.f3(new du((u11) obj4, (de[]) obj3, tLObject, this.b, (Uri) obj2, (Context) obj, this.c));
                return;
        }
    }

    public lu(o oVar, int i, TLRPC.WebPage webPage, bb7 bb7Var, boolean z, String str) {
        this.d = oVar;
        this.b = i;
        this.e = webPage;
        this.f = bb7Var;
        this.c = z;
        this.g = str;
    }
}

package defpackage;

import android.content.Context;
import android.net.Uri;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.o;
public final class nu implements RequestDelegate {
    public final byte a = 1;
    public final int b;
    public final boolean c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object g;

    public nu(k21 k21Var, ee[] eeVarArr, int i, Uri uri, Context context, boolean z) {
        this.d = k21Var;
        this.e = eeVarArr;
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
                cm.f3(new fu((o) obj4, tLObject, this.b, (TLRPC.WebPage) obj3, (ug7) obj2, this.c, (String) obj));
                return;
            default:
                cm.f3(new fu((k21) obj4, (ee[]) obj3, tLObject, this.b, (Uri) obj2, (Context) obj, this.c));
                return;
        }
    }

    public nu(o oVar, int i, TLRPC.WebPage webPage, ug7 ug7Var, boolean z, String str) {
        this.d = oVar;
        this.b = i;
        this.e = webPage;
        this.f = ug7Var;
        this.c = z;
        this.g = str;
    }
}

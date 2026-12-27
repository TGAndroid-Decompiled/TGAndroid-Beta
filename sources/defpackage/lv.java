package defpackage;

import android.content.Context;
import android.net.Uri;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.o;
public final class lv implements RequestDelegate {
    public final byte a = 1;
    public final int b;
    public final boolean c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object g;

    public lv(f31 f31Var, df[] dfVarArr, int i, Uri uri, Context context, boolean z) {
        this.d = f31Var;
        this.e = dfVarArr;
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
                an.h3(new dv((o) obj4, tLObject, this.b, (TLRPC.WebPage) obj3, (vh7) obj2, this.c, (String) obj));
                return;
            default:
                an.h3(new dv((f31) obj4, (df[]) obj3, tLObject, this.b, (Uri) obj2, (Context) obj, this.c));
                return;
        }
    }

    public lv(o oVar, int i, TLRPC.WebPage webPage, vh7 vh7Var, boolean z, String str) {
        this.d = oVar;
        this.b = i;
        this.e = webPage;
        this.f = vh7Var;
        this.c = z;
        this.g = str;
    }
}

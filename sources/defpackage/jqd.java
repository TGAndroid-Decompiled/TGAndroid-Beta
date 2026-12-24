package defpackage;

import android.content.Context;
import j$.util.DesugarCollections;
import java.util.List;
public final class jqd {
    public final Context a;
    public final String b;
    public final wod c;
    public final ve1 d;
    public final vvd e;

    public jqd(Context context, ve1 ve1Var, vvd vvdVar) {
        String e;
        boolean isEmpty = DesugarCollections.unmodifiableList(ve1Var.b).isEmpty();
        String str = ve1Var.a;
        if (isEmpty) {
            e = p9e.a(str);
        } else {
            List unmodifiableList = DesugarCollections.unmodifiableList(ve1Var.b);
            if (str != null) {
                if (unmodifiableList != null) {
                    e = awb.e(new awb(str, unmodifiableList));
                } else {
                    vi6.i("namespaces cannot be null");
                    throw null;
                }
            } else {
                vi6.i("applicationId cannot be null");
                throw null;
            }
        }
        this.c = new wod(this);
        this.a = context.getApplicationContext();
        raf.f(e);
        this.b = e;
        this.d = ve1Var;
        this.e = vvdVar;
    }
}

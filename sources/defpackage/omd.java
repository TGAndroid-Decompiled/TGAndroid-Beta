package defpackage;

import android.content.Context;
import j$.util.DesugarCollections;
import java.util.List;
public final class omd {
    public final Context a;
    public final String b;
    public final bld c;
    public final ze1 d;
    public final yrd e;

    public omd(Context context, ze1 ze1Var, yrd yrdVar) {
        String s;
        boolean isEmpty = DesugarCollections.unmodifiableList(ze1Var.b).isEmpty();
        String str = ze1Var.a;
        if (isEmpty) {
            s = a6e.a(str);
        } else {
            List unmodifiableList = DesugarCollections.unmodifiableList(ze1Var.b);
            if (str != null) {
                if (unmodifiableList != null) {
                    s = jgc.s(new jgc(str, unmodifiableList));
                } else {
                    ei6.j("namespaces cannot be null");
                    throw null;
                }
            } else {
                ei6.j("applicationId cannot be null");
                throw null;
            }
        }
        this.c = new bld(this);
        this.a = context.getApplicationContext();
        z6f.f(s);
        this.b = s;
        this.d = ze1Var;
        this.e = yrdVar;
    }
}

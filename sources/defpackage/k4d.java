package defpackage;

import android.view.ContentInfo;
import android.view.View;
import j$.util.Objects;
public abstract class k4d {
    public static String[] a(View view) {
        return view.getReceiveContentMimeTypes();
    }

    public static z03 b(View view, z03 z03Var) {
        ContentInfo e = z03Var.a.e();
        Objects.requireNonNull(e);
        ContentInfo performReceiveContent = view.performReceiveContent(e);
        if (performReceiveContent == null) {
            return null;
        }
        if (performReceiveContent == e) {
            return z03Var;
        }
        return new z03(new x03(performReceiveContent));
    }
}

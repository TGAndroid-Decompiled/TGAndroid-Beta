package defpackage;

import android.view.ContentInfo;
import android.view.View;
import j$.util.Objects;
public abstract class a2d {
    public static String[] a(View view) {
        return view.getReceiveContentMimeTypes();
    }

    public static xz2 b(View view, xz2 xz2Var) {
        ContentInfo e = xz2Var.a.e();
        Objects.requireNonNull(e);
        ContentInfo performReceiveContent = view.performReceiveContent(e);
        if (performReceiveContent == null) {
            return null;
        }
        if (performReceiveContent == e) {
            return xz2Var;
        }
        return new xz2(new vz2(performReceiveContent));
    }
}

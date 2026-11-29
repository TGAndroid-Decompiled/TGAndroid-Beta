package defpackage;

import android.view.ContentInfo;
import android.view.View;
import j$.util.Objects;
public abstract class jkc {
    public static String[] a(View view) {
        return view.getReceiveContentMimeTypes();
    }

    public static hx2 b(View view, hx2 hx2Var) {
        ContentInfo e = hx2Var.a.e();
        Objects.requireNonNull(e);
        ContentInfo performReceiveContent = view.performReceiveContent(e);
        if (performReceiveContent == null) {
            return null;
        }
        if (performReceiveContent == e) {
            return hx2Var;
        }
        return new hx2(new fx2(performReceiveContent));
    }
}

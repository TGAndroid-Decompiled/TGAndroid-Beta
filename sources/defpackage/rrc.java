package defpackage;

import android.view.ContentInfo;
import android.view.View;
import j$.util.Objects;
public abstract class rrc {
    public static String[] a(View view) {
        return view.getReceiveContentMimeTypes();
    }

    public static ry2 b(View view, ry2 ry2Var) {
        ContentInfo e = ry2Var.a.e();
        Objects.requireNonNull(e);
        ContentInfo performReceiveContent = view.performReceiveContent(e);
        if (performReceiveContent == null) {
            return null;
        }
        if (performReceiveContent == e) {
            return ry2Var;
        }
        return new ry2(new py2(performReceiveContent));
    }
}

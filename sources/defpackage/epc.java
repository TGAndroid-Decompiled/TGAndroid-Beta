package defpackage;

import android.view.ContentInfo;
import android.view.View;
import j$.util.Objects;
public abstract class epc {
    public static String[] a(View view) {
        return view.getReceiveContentMimeTypes();
    }

    public static dy2 b(View view, dy2 dy2Var) {
        ContentInfo e = dy2Var.a.e();
        Objects.requireNonNull(e);
        ContentInfo performReceiveContent = view.performReceiveContent(e);
        if (performReceiveContent == null) {
            return null;
        }
        if (performReceiveContent == e) {
            return dy2Var;
        }
        return new dy2(new by2(performReceiveContent));
    }
}

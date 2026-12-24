package defpackage;

import android.view.ContentInfo;
import android.view.View;
import j$.util.Objects;
public abstract class avc {
    public static String[] a(View view) {
        return view.getReceiveContentMimeTypes();
    }

    public static oy2 b(View view, oy2 oy2Var) {
        ContentInfo e = oy2Var.a.e();
        Objects.requireNonNull(e);
        ContentInfo performReceiveContent = view.performReceiveContent(e);
        if (performReceiveContent == null) {
            return null;
        }
        if (performReceiveContent == e) {
            return oy2Var;
        }
        return new oy2(new my2(performReceiveContent));
    }
}

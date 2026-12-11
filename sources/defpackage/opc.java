package defpackage;

import android.view.ContentInfo;
import android.view.View;
import j$.util.Objects;
public abstract class opc {
    public static String[] a(View view) {
        return view.getReceiveContentMimeTypes();
    }

    public static fy2 b(View view, fy2 fy2Var) {
        ContentInfo e = fy2Var.a.e();
        Objects.requireNonNull(e);
        ContentInfo performReceiveContent = view.performReceiveContent(e);
        if (performReceiveContent == null) {
            return null;
        }
        if (performReceiveContent == e) {
            return fy2Var;
        }
        return new fy2(new dy2(performReceiveContent));
    }
}

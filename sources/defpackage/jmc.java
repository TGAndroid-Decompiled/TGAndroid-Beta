package defpackage;

import android.view.ContentInfo;
import android.view.View;
import j$.util.Objects;
public abstract class jmc {
    public static String[] a(View view) {
        return view.getReceiveContentMimeTypes();
    }

    public static fx2 b(View view, fx2 fx2Var) {
        ContentInfo e = fx2Var.a.e();
        Objects.requireNonNull(e);
        ContentInfo performReceiveContent = view.performReceiveContent(e);
        if (performReceiveContent == null) {
            return null;
        }
        if (performReceiveContent == e) {
            return fx2Var;
        }
        return new fx2(new dx2(performReceiveContent));
    }
}

package defpackage;

import android.view.ContentInfo;
import android.view.View;
import j$.util.Objects;
public abstract class def {
    public static String[] a(View view) {
        return view.getReceiveContentMimeTypes();
    }

    public static xx2 b(View view, xx2 xx2Var) {
        ContentInfo e = xx2Var.a.e();
        Objects.requireNonNull(e);
        ContentInfo performReceiveContent = view.performReceiveContent(e);
        if (performReceiveContent == null) {
            return null;
        }
        if (performReceiveContent == e) {
            return xx2Var;
        }
        return new xx2(new vx2(performReceiveContent));
    }
}

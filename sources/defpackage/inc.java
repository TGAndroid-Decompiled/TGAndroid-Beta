package defpackage;

import android.view.ContentInfo;
import android.view.View;
import j$.util.Objects;
public abstract class inc {
    public static String[] a(View view) {
        return view.getReceiveContentMimeTypes();
    }

    public static zx2 b(View view, zx2 zx2Var) {
        ContentInfo e = zx2Var.a.e();
        Objects.requireNonNull(e);
        ContentInfo performReceiveContent = view.performReceiveContent(e);
        if (performReceiveContent == null) {
            return null;
        }
        if (performReceiveContent == e) {
            return zx2Var;
        }
        return new zx2(new xx2(performReceiveContent));
    }
}

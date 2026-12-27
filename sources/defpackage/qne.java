package defpackage;

import android.view.ContentInfo;
import android.view.View;
import j$.util.Objects;
public abstract class qne {
    public static String[] a(View view) {
        return view.getReceiveContentMimeTypes();
    }

    public static r03 b(View view, r03 r03Var) {
        ContentInfo e = r03Var.a.e();
        Objects.requireNonNull(e);
        ContentInfo performReceiveContent = view.performReceiveContent(e);
        if (performReceiveContent == null) {
            return null;
        }
        if (performReceiveContent == e) {
            return r03Var;
        }
        return new r03(new p03(performReceiveContent));
    }
}

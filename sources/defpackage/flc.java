package defpackage;

import android.view.ContentInfo;
import android.view.View;
import j$.util.Objects;
public abstract class flc {
    public static String[] a(View view) {
        return view.getReceiveContentMimeTypes();
    }

    public static mw2 b(View view, mw2 mw2Var) {
        ContentInfo e = mw2Var.a.e();
        Objects.requireNonNull(e);
        ContentInfo performReceiveContent = view.performReceiveContent(e);
        if (performReceiveContent == null) {
            return null;
        }
        if (performReceiveContent == e) {
            return mw2Var;
        }
        return new mw2(new kw2(performReceiveContent));
    }
}

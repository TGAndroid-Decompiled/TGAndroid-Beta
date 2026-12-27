package defpackage;

import android.content.ClipDescription;
import android.net.Uri;
import android.view.inputmethod.InputContentInfo;
public final class n26 implements o26 {
    public final InputContentInfo a;

    public n26(Uri uri, ClipDescription clipDescription, Uri uri2) {
        this.a = new InputContentInfo(uri, clipDescription, uri2);
    }

    @Override
    public final Uri c() {
        return this.a.getContentUri();
    }

    @Override
    public final void d() {
        this.a.requestPermission();
    }

    @Override
    public final Uri e() {
        return this.a.getLinkUri();
    }

    @Override
    public final Object f() {
        return this.a;
    }

    @Override
    public final ClipDescription getDescription() {
        return this.a.getDescription();
    }

    @Override
    public final void h() {
        this.a.releasePermission();
    }

    public n26(Object obj) {
        this.a = (InputContentInfo) obj;
    }
}

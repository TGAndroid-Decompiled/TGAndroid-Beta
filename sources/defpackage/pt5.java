package defpackage;

import android.content.ClipDescription;
import android.net.Uri;
import android.view.inputmethod.InputContentInfo;
public final class pt5 implements qt5 {
    public final InputContentInfo a;

    public pt5(Uri uri, ClipDescription clipDescription, Uri uri2) {
        this.a = new InputContentInfo(uri, clipDescription, uri2);
    }

    @Override
    public final Uri a() {
        return this.a.getContentUri();
    }

    @Override
    public final void b() {
        this.a.requestPermission();
    }

    @Override
    public final Uri c() {
        return this.a.getLinkUri();
    }

    @Override
    public final Object d() {
        return this.a;
    }

    @Override
    public final void e() {
        this.a.releasePermission();
    }

    @Override
    public final ClipDescription getDescription() {
        return this.a.getDescription();
    }

    public pt5(Object obj) {
        this.a = (InputContentInfo) obj;
    }
}

package defpackage;

import android.content.ClipDescription;
import android.net.Uri;
import android.view.inputmethod.InputContentInfo;
public final class v26 implements w26 {
    public final InputContentInfo a;

    public v26(Uri uri, ClipDescription clipDescription, Uri uri2) {
        this.a = new InputContentInfo(uri, clipDescription, uri2);
    }

    @Override
    public final Uri b() {
        return this.a.getContentUri();
    }

    @Override
    public final void c() {
        this.a.requestPermission();
    }

    @Override
    public final Uri d() {
        return this.a.getLinkUri();
    }

    @Override
    public final Object e() {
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

    public v26(Object obj) {
        this.a = (InputContentInfo) obj;
    }
}

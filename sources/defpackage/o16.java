package defpackage;

import android.content.ClipDescription;
import android.net.Uri;
import android.view.inputmethod.InputContentInfo;
public final class o16 implements p16 {
    public final InputContentInfo a;

    public o16(Uri uri, ClipDescription clipDescription, Uri uri2) {
        this.a = new InputContentInfo(uri, clipDescription, uri2);
    }

    @Override
    public final Uri d() {
        return this.a.getContentUri();
    }

    @Override
    public final void e() {
        this.a.requestPermission();
    }

    @Override
    public final Uri f() {
        return this.a.getLinkUri();
    }

    @Override
    public final ClipDescription getDescription() {
        return this.a.getDescription();
    }

    @Override
    public final Object h() {
        return this.a;
    }

    @Override
    public final void j() {
        this.a.releasePermission();
    }

    public o16(Object obj) {
        this.a = (InputContentInfo) obj;
    }
}

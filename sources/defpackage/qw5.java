package defpackage;

import android.content.ClipDescription;
import android.net.Uri;
import android.view.inputmethod.InputContentInfo;
public final class qw5 implements rw5 {
    public final InputContentInfo a;

    public qw5(Uri uri, ClipDescription clipDescription, Uri uri2) {
        this.a = new InputContentInfo(uri, clipDescription, uri2);
    }

    @Override
    public final Uri e() {
        return this.a.getContentUri();
    }

    @Override
    public final ClipDescription getDescription() {
        return this.a.getDescription();
    }

    @Override
    public final void h() {
        this.a.requestPermission();
    }

    @Override
    public final Uri i() {
        return this.a.getLinkUri();
    }

    @Override
    public final Object j() {
        return this.a;
    }

    @Override
    public final void n() {
        this.a.releasePermission();
    }

    public qw5(Object obj) {
        this.a = (InputContentInfo) obj;
    }
}

package defpackage;

import android.content.ClipDescription;
import android.net.Uri;
import android.view.inputmethod.InputContentInfo;
public final class ht5 implements it5 {
    public final InputContentInfo a;

    public ht5(Uri uri, ClipDescription clipDescription, Uri uri2) {
        this.a = new InputContentInfo(uri, clipDescription, uri2);
    }

    @Override
    public final Uri g() {
        return this.a.getContentUri();
    }

    @Override
    public final ClipDescription getDescription() {
        return this.a.getDescription();
    }

    @Override
    public final void i() {
        this.a.requestPermission();
    }

    @Override
    public final Uri j() {
        return this.a.getLinkUri();
    }

    @Override
    public final Object l() {
        return this.a;
    }

    @Override
    public final void n() {
        this.a.releasePermission();
    }

    public ht5(Object obj) {
        this.a = (InputContentInfo) obj;
    }
}

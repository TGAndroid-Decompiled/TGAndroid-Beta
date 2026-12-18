package defpackage;

import android.content.ClipData;
import android.net.Uri;
import android.os.Bundle;
import android.view.ContentInfo;
public final class sz2 implements tz2 {
    public final ContentInfo.Builder a;

    public sz2(ClipData clipData, int i) {
        this.a = rz2.a(clipData, i);
    }

    @Override
    public final xz2 build() {
        return new xz2(new vz2(this.a.build()));
    }

    @Override
    public final void c(Uri uri) {
        this.a.setLinkUri(uri);
    }

    @Override
    public final void d(int i) {
        this.a.setFlags(i);
    }

    @Override
    public final void setExtras(Bundle bundle) {
        this.a.setExtras(bundle);
    }
}

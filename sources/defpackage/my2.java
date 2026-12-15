package defpackage;

import android.content.ClipData;
import android.net.Uri;
import android.os.Bundle;
import android.view.ContentInfo;
public final class my2 implements ny2 {
    public final ContentInfo.Builder a;

    public my2(ClipData clipData, int i) {
        this.a = ly2.a(clipData, i);
    }

    @Override
    public final ry2 build() {
        return new ry2(new py2(this.a.build()));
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

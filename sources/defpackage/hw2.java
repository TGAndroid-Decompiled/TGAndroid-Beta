package defpackage;

import android.content.ClipData;
import android.net.Uri;
import android.os.Bundle;
import android.view.ContentInfo;
public final class hw2 implements iw2 {
    public final ContentInfo.Builder a;

    public hw2(ClipData clipData, int i) {
        this.a = gw2.a(clipData, i);
    }

    @Override
    public final mw2 build() {
        return new mw2(new kw2(this.a.build()));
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

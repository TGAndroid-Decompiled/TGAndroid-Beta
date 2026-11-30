package defpackage;

import android.content.ClipData;
import android.net.Uri;
import android.os.Bundle;
import android.view.ContentInfo;
public final class fw2 implements gw2 {
    public final ContentInfo.Builder a;

    public fw2(ClipData clipData, int i) {
        this.a = ew2.a(clipData, i);
    }

    @Override
    public final kw2 build() {
        return new kw2(new iw2(this.a.build()));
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

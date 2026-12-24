package defpackage;

import android.content.ClipData;
import android.net.Uri;
import android.os.Bundle;
import android.view.ContentInfo;
public final class u03 implements v03 {
    public final ContentInfo.Builder a;

    public u03(ClipData clipData, int i) {
        this.a = t03.a(clipData, i);
    }

    @Override
    public final z03 build() {
        return new z03(new x03(this.a.build()));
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

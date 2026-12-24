package defpackage;

import android.content.ClipData;
import android.net.Uri;
import android.os.Bundle;
import android.view.ContentInfo;
public final class jy2 implements ky2 {
    public final ContentInfo.Builder a;

    public jy2(ClipData clipData, int i) {
        this.a = iy2.a(clipData, i);
    }

    @Override
    public final oy2 build() {
        return new oy2(new my2(this.a.build()));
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

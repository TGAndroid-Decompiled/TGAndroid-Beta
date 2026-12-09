package defpackage;

import android.content.ClipData;
import android.net.Uri;
import android.os.Bundle;
import android.view.ContentInfo;
public final class dy2 implements ey2 {
    public final ContentInfo.Builder a;

    public dy2(ClipData clipData, int i) {
        this.a = cy2.a(clipData, i);
    }

    @Override
    public final iy2 build() {
        return new iy2(new gy2(this.a.build()));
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

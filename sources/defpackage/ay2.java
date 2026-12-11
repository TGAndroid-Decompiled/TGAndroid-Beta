package defpackage;

import android.content.ClipData;
import android.net.Uri;
import android.os.Bundle;
import android.view.ContentInfo;
public final class ay2 implements by2 {
    public final ContentInfo.Builder a;

    public ay2(ClipData clipData, int i) {
        this.a = zx2.a(clipData, i);
    }

    @Override
    public final fy2 build() {
        return new fy2(new dy2(this.a.build()));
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

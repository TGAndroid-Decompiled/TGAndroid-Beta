package defpackage;

import android.content.ClipData;
import android.net.Uri;
import android.os.Bundle;
import android.view.ContentInfo;
public final class cx2 implements dx2 {
    public final ContentInfo.Builder a;

    public cx2(ClipData clipData, int i) {
        this.a = bx2.a(clipData, i);
    }

    @Override
    public final hx2 build() {
        return new hx2(new fx2(this.a.build()));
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

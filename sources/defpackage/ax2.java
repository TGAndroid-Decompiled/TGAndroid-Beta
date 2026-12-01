package defpackage;

import android.content.ClipData;
import android.net.Uri;
import android.os.Bundle;
import android.view.ContentInfo;
public final class ax2 implements bx2 {
    public final ContentInfo.Builder a;

    public ax2(ClipData clipData, int i) {
        this.a = zw2.a(clipData, i);
    }

    @Override
    public final fx2 build() {
        return new fx2(new dx2(this.a.build()));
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

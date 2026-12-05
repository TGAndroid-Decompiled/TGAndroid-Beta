package defpackage;

import android.content.ClipData;
import android.net.Uri;
import android.os.Bundle;
import android.view.ContentInfo;
public final class tx2 implements ux2 {
    public final ContentInfo.Builder a;

    public tx2(ClipData clipData, int i) {
        this.a = sx2.a(clipData, i);
    }

    @Override
    public final yx2 build() {
        return new yx2(new wx2(this.a.build()));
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

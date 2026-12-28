package defpackage;

import android.content.ClipData;
import android.net.Uri;
import android.os.Bundle;
import android.view.ContentInfo;
public final class sx2 implements tx2 {
    public final ContentInfo.Builder a;

    public sx2(ClipData clipData, int i) {
        this.a = rx2.a(clipData, i);
    }

    @Override
    public final xx2 build() {
        return new xx2(new vx2(this.a.build()));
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

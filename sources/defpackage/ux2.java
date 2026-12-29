package defpackage;

import android.content.ClipData;
import android.net.Uri;
import android.os.Bundle;
import android.view.ContentInfo;
public final class ux2 implements vx2 {
    public final ContentInfo.Builder a;

    public ux2(ClipData clipData, int i) {
        this.a = tx2.a(clipData, i);
    }

    @Override
    public final zx2 build() {
        return new zx2(new xx2(this.a.build()));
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

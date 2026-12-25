package defpackage;

import android.content.ClipData;
import android.net.Uri;
import android.os.Bundle;
import android.view.ContentInfo;
public final class s03 implements t03 {
    public final ContentInfo.Builder a;

    public s03(ClipData clipData, int i) {
        this.a = r03.a(clipData, i);
    }

    @Override
    public final x03 build() {
        return new x03(new v03(this.a.build()));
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

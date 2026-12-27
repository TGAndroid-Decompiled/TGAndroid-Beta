package defpackage;

import android.content.ClipData;
import android.net.Uri;
import android.os.Bundle;
import android.view.ContentInfo;
public final class m03 implements n03 {
    public final ContentInfo.Builder a;

    public m03(ClipData clipData, int i) {
        this.a = l03.a(clipData, i);
    }

    @Override
    public final r03 build() {
        return new r03(new p03(this.a.build()));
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

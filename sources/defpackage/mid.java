package defpackage;

import android.graphics.Bitmap;
import java.io.File;
import org.telegram.ui.WallpapersListActivity;
public final class mid implements jid {
    public final WallpapersListActivity a;

    public mid(WallpapersListActivity wallpapersListActivity) {
        this.a = wallpapersListActivity;
    }

    @Override
    public final void b(File file, Bitmap bitmap, boolean z) {
        y9c y9cVar = new y9c(new rid(file, file, ""), bitmap, false);
        y9cVar.p1(0L);
        this.a.presentFragment(y9cVar, z);
    }

    @Override
    public final void a() {
    }
}

package defpackage;

import android.graphics.Bitmap;
import java.io.File;
import org.telegram.ui.WallpapersListActivity;
public final class vjd implements sjd {
    public final WallpapersListActivity a;

    public vjd(WallpapersListActivity wallpapersListActivity) {
        this.a = wallpapersListActivity;
    }

    @Override
    public final void b(File file, Bitmap bitmap, boolean z) {
        hbc hbcVar = new hbc(new akd(file, file, ""), bitmap, false);
        hbcVar.p1(0L);
        this.a.presentFragment(hbcVar, z);
    }

    @Override
    public final void a() {
    }
}

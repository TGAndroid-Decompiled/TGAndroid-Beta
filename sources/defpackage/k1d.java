package defpackage;

import android.graphics.Bitmap;
import java.io.File;
import org.telegram.ui.WallpapersListActivity;
public final class k1d implements g1d {
    public final WallpapersListActivity a;

    public k1d(WallpapersListActivity wallpapersListActivity) {
        this.a = wallpapersListActivity;
    }

    @Override
    public final void b(File file, Bitmap bitmap, boolean z) {
        svb svbVar = new svb(new p1d(file, file, ""), bitmap, false);
        svbVar.g1(0L);
        this.a.presentFragment(svbVar, z);
    }

    @Override
    public final void a() {
    }
}

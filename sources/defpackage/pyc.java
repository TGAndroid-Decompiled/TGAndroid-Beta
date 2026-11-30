package defpackage;

import android.graphics.Bitmap;
import java.io.File;
import org.telegram.ui.WallpapersListActivity;
public final class pyc implements lyc {
    public final WallpapersListActivity a;

    public pyc(WallpapersListActivity wallpapersListActivity) {
        this.a = wallpapersListActivity;
    }

    @Override
    public final void b(File file, Bitmap bitmap, boolean z) {
        ftb ftbVar = new ftb(new vyc(file, file, ""), bitmap, false);
        ftbVar.g1(0L);
        this.a.presentFragment(ftbVar, z);
    }

    @Override
    public final void a() {
    }
}

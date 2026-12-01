package defpackage;

import android.graphics.Bitmap;
import java.io.File;
import org.telegram.ui.WallpapersListActivity;
public final class h1d implements d1d {
    public final WallpapersListActivity a;

    public h1d(WallpapersListActivity wallpapersListActivity) {
        this.a = wallpapersListActivity;
    }

    @Override
    public final void b(File file, Bitmap bitmap, boolean z) {
        pvb pvbVar = new pvb(new m1d(file, file, ""), bitmap, false);
        pvbVar.g1(0L);
        this.a.presentFragment(pvbVar, z);
    }

    @Override
    public final void a() {
    }
}

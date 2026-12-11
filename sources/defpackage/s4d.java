package defpackage;

import android.graphics.Bitmap;
import java.io.File;
import org.telegram.ui.WallpapersListActivity;
public final class s4d implements o4d {
    public final WallpapersListActivity a;

    public s4d(WallpapersListActivity wallpapersListActivity) {
        this.a = wallpapersListActivity;
    }

    @Override
    public final void b(File file, Bitmap bitmap, boolean z) {
        zyb zybVar = new zyb(new x4d(file, file, ""), bitmap, false);
        zybVar.i1(0L);
        this.a.presentFragment(zybVar, z);
    }

    @Override
    public final void a() {
    }
}

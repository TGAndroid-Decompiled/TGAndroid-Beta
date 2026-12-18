package defpackage;

import android.graphics.Bitmap;
import java.io.File;
import org.telegram.ui.WallpapersListActivity;
public final class hhd implements dhd {
    public final WallpapersListActivity a;

    public hhd(WallpapersListActivity wallpapersListActivity) {
        this.a = wallpapersListActivity;
    }

    @Override
    public final void b(File file, Bitmap bitmap, boolean z) {
        f9c f9cVar = new f9c(new mhd(file, file, ""), bitmap, false);
        f9cVar.p1(0L);
        this.a.presentFragment(f9cVar, z);
    }

    @Override
    public final void a() {
    }
}

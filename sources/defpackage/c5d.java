package defpackage;

import android.graphics.Bitmap;
import java.io.File;
import org.telegram.ui.WallpapersListActivity;
public final class c5d implements y4d {
    public final WallpapersListActivity a;

    public c5d(WallpapersListActivity wallpapersListActivity) {
        this.a = wallpapersListActivity;
    }

    @Override
    public final void b(File file, Bitmap bitmap, boolean z) {
        dzb dzbVar = new dzb(new h5d(file, file, ""), bitmap, false);
        dzbVar.h1(0L);
        this.a.presentFragment(dzbVar, z);
    }

    @Override
    public final void a() {
    }
}

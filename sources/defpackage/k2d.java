package defpackage;

import android.graphics.Bitmap;
import java.io.File;
import org.telegram.ui.WallpapersListActivity;
public final class k2d implements g2d {
    public final WallpapersListActivity a;

    public k2d(WallpapersListActivity wallpapersListActivity) {
        this.a = wallpapersListActivity;
    }

    @Override
    public final void b(File file, Bitmap bitmap, boolean z) {
        nwb nwbVar = new nwb(new p2d(file, file, ""), bitmap, false);
        nwbVar.h1(0L);
        this.a.presentFragment(nwbVar, z);
    }

    @Override
    public final void a() {
    }
}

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
        mwb mwbVar = new mwb(new p2d(file, file, ""), bitmap, false);
        mwbVar.h1(0L);
        this.a.presentFragment(mwbVar, z);
    }

    @Override
    public final void a() {
    }
}

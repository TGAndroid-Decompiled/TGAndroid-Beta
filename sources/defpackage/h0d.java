package defpackage;

import android.graphics.Bitmap;
import java.io.File;
import org.telegram.ui.WallpapersListActivity;
public final class h0d implements d0d {
    public final WallpapersListActivity a;

    public h0d(WallpapersListActivity wallpapersListActivity) {
        this.a = wallpapersListActivity;
    }

    @Override
    public final void b(File file, Bitmap bitmap, boolean z) {
        nub nubVar = new nub(new m0d(file, file, ""), bitmap, false);
        nubVar.g1(0L);
        this.a.presentFragment(nubVar, z);
    }

    @Override
    public final void a() {
    }
}

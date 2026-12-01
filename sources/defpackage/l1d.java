package defpackage;

import android.graphics.Bitmap;
import java.io.File;
import org.telegram.ui.WallpapersListActivity;
public final class l1d implements h1d {
    public final WallpapersListActivity a;

    public l1d(WallpapersListActivity wallpapersListActivity) {
        this.a = wallpapersListActivity;
    }

    @Override
    public final void b(File file, Bitmap bitmap, boolean z) {
        uvb uvbVar = new uvb(new q1d(file, file, ""), bitmap, false);
        uvbVar.h1(0L);
        this.a.presentFragment(uvbVar, z);
    }

    @Override
    public final void a() {
    }
}

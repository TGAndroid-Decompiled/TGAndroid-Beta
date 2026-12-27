package defpackage;

import android.graphics.Bitmap;
import java.io.File;
import org.telegram.ui.WallpapersListActivity;
public final class c3f implements z2f {
    public final WallpapersListActivity a;

    public c3f(WallpapersListActivity wallpapersListActivity) {
        this.a = wallpapersListActivity;
    }

    @Override
    public final void b(File file, Bitmap bitmap, boolean z) {
        jud judVar = new jud(new h3f(file, file, ""), bitmap, false);
        judVar.p1(0L);
        this.a.presentFragment(judVar, z);
    }

    @Override
    public final void a() {
    }
}

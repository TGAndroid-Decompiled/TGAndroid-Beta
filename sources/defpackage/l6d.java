package defpackage;

import android.graphics.Bitmap;
import java.io.File;
import org.telegram.ui.WallpapersListActivity;
public final class l6d implements h6d {
    public final WallpapersListActivity a;

    public l6d(WallpapersListActivity wallpapersListActivity) {
        this.a = wallpapersListActivity;
    }

    @Override
    public final void b(File file, Bitmap bitmap, boolean z) {
        p0c p0cVar = new p0c(new q6d(file, file, ""), bitmap, false);
        p0cVar.i1(0L);
        this.a.presentFragment(p0cVar, z);
    }

    @Override
    public final void a() {
    }
}

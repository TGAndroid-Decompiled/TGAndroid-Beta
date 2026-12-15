package defpackage;

import android.graphics.Bitmap;
import java.io.File;
import org.telegram.ui.WallpapersListActivity;
public final class v6d implements r6d {
    public final WallpapersListActivity a;

    public v6d(WallpapersListActivity wallpapersListActivity) {
        this.a = wallpapersListActivity;
    }

    @Override
    public final void b(File file, Bitmap bitmap, boolean z) {
        w0c w0cVar = new w0c(new a7d(file, file, ""), bitmap, false);
        w0cVar.i1(0L);
        this.a.presentFragment(w0cVar, z);
    }

    @Override
    public final void a() {
    }
}

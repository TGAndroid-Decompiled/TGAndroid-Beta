package defpackage;

import android.graphics.Bitmap;
import java.io.File;
import org.telegram.ui.WallpapersListActivity;
public final class gad implements cad {
    public final WallpapersListActivity a;

    public gad(WallpapersListActivity wallpapersListActivity) {
        this.a = wallpapersListActivity;
    }

    @Override
    public final void b(File file, Bitmap bitmap, boolean z) {
        k3c k3cVar = new k3c(new lad(file, file, ""), bitmap, false);
        k3cVar.i1(0L);
        this.a.presentFragment(k3cVar, z);
    }

    @Override
    public final void a() {
    }
}

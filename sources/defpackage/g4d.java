package defpackage;

import android.graphics.Bitmap;
import java.io.File;
import org.telegram.ui.WallpapersListActivity;
public final class g4d implements d4d {
    public final WallpapersListActivity a;

    public g4d(WallpapersListActivity wallpapersListActivity) {
        this.a = wallpapersListActivity;
    }

    @Override
    public final void b(File file, Bitmap bitmap, boolean z) {
        jyb jybVar = new jyb(new l4d(file, file, ""), bitmap, false);
        jybVar.h1(0L);
        this.a.presentFragment(jybVar, z);
    }

    @Override
    public final void a() {
    }
}

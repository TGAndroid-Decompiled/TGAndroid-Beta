package defpackage;

import android.graphics.Bitmap;
import java.io.File;
import org.telegram.ui.WallpapersListActivity;
public final class azc implements vyc {
    public final WallpapersListActivity a;

    public azc(WallpapersListActivity wallpapersListActivity) {
        this.a = wallpapersListActivity;
    }

    @Override
    public final void b(File file, Bitmap bitmap, boolean z) {
        stb stbVar = new stb(new fzc(file, file, ""), bitmap, false);
        stbVar.h1(0L);
        this.a.presentFragment(stbVar, z);
    }

    @Override
    public final void a() {
    }
}

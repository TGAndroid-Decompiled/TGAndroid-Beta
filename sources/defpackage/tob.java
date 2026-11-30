package defpackage;

import android.graphics.Path;
public class tob extends Path {
    private Path a;

    public tob(Path path) {
        this.a = path;
    }

    @Override
    public final void addRect(float f, float f2, float f3, float f4, Path.Direction direction) {
        this.a.addRect(f, f2, f3, f4, direction);
    }
}

package defpackage;

import android.content.SharedPreferences;
import java.util.function.IntSupplier;
public final class qs2 extends ls2 {
    public final IntSupplier d;
    public final int e;
    public final int f;
    public final Integer g;
    public final int h;
    public volatile boolean i;
    public volatile int j;

    public qs2(String str, IntSupplier intSupplier, int i, int i2, Integer num, int i3) {
        super(str);
        this.d = intSupplier;
        this.e = i;
        this.f = i2;
        this.g = num;
        this.h = i3;
    }

    @Override
    public final boolean b(SharedPreferences.Editor editor, u8c u8cVar) {
        double d;
        if (u8cVar instanceof y8c) {
            d = ((y8c) u8cVar).value;
        } else {
            Integer num = this.g;
            if (num != null) {
                if (u8cVar instanceof w8c) {
                    if (((w8c) u8cVar).value) {
                        d = num.intValue();
                    } else {
                        d = 0.0d;
                    }
                } else {
                    return c(editor);
                }
            } else {
                return false;
            }
        }
        if (d == Math.rint(d) && d >= -2.147483648E9d && d <= 2.147483647E9d) {
            int max = Math.max(this.e, Math.min(this.f, (int) d));
            if (max != f()) {
                this.j = max;
                this.i = true;
                editor.putInt(e(), max);
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final boolean c(SharedPreferences.Editor editor) {
        if (this.h == 2 && this.i) {
            int i = this.j;
            this.i = false;
            editor.remove(e());
            if (i != f()) {
                return true;
            }
        }
        return false;
    }

    @Override
    public final void d(SharedPreferences sharedPreferences) {
        try {
            if (sharedPreferences.contains(e())) {
                this.j = Math.max(this.e, Math.min(this.f, sharedPreferences.getInt(e(), 0)));
                this.i = true;
                return;
            }
            this.i = false;
        } catch (ClassCastException e) {
            qe4.g(e, true);
            this.i = false;
        }
    }

    public final int f() {
        if (this.i) {
            return this.j;
        }
        return Math.max(this.e, Math.min(this.f, this.d.getAsInt()));
    }

    public final String toString() {
        return this.a + "=" + f();
    }
}

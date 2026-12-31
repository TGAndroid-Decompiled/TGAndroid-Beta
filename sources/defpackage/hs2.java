package defpackage;

import android.content.SharedPreferences;
public final class hs2 extends ls2 {
    public final boolean d;
    public final int e;
    public volatile boolean f;

    public hs2(int i, String str, boolean z) {
        super(str);
        this.d = z;
        this.e = i;
        this.f = z;
    }

    @Override
    public final boolean b(SharedPreferences.Editor editor, u8c u8cVar) {
        boolean z;
        if (!(u8cVar instanceof w8c) || (z = ((w8c) u8cVar).value) == this.f) {
            return false;
        }
        this.f = z;
        editor.putBoolean(e(), z);
        return true;
    }

    @Override
    public final boolean c(SharedPreferences.Editor editor) {
        if (this.e == 2) {
            boolean z = this.f;
            boolean z2 = this.d;
            if (z != z2) {
                this.f = z2;
                editor.remove(e());
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void d(SharedPreferences sharedPreferences) {
        try {
            this.f = sharedPreferences.getBoolean(e(), this.d);
        } catch (ClassCastException e) {
            qe4.g(e, true);
            this.f = this.d;
        }
    }

    public final boolean f() {
        return this.f;
    }

    public final String toString() {
        return this.a + "=" + this.f;
    }
}

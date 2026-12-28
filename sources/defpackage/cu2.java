package defpackage;

import android.content.SharedPreferences;
public final class cu2 extends au2 {
    public final float d;
    public final int e;
    public volatile float f;

    public cu2(String str, int i, float f) {
        super(str);
        this.d = f;
        this.e = i;
        this.f = f;
    }

    @Override
    public final boolean b(SharedPreferences.Editor editor, y9c y9cVar) {
        if (y9cVar instanceof cac) {
            float f = (float) ((cac) y9cVar).value;
            if (!Float.isNaN(f) && !Float.isInfinite(f)) {
                float max = Math.max(-3.4028235E38f, Math.min(Float.MAX_VALUE, f));
                if (max != this.f) {
                    this.f = max;
                    editor.putFloat(e(), max);
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    @Override
    public final boolean c(SharedPreferences.Editor editor) {
        if (this.e == 2) {
            float f = this.f;
            float f2 = this.d;
            if (f != f2) {
                this.f = f2;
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
            this.f = Math.max(-3.4028235E38f, Math.min(Float.MAX_VALUE, sharedPreferences.getFloat(e(), this.d)));
        } catch (ClassCastException e) {
            tg4.g(e, true);
            this.f = this.d;
        }
    }

    public final float f() {
        return this.f;
    }

    public final String toString() {
        return this.a + "=" + this.f;
    }
}

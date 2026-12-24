package defpackage;

import android.view.View;
public final class in implements ee6, nh3 {
    public final View a;
    public boolean b;
    public boolean c;
    public byte d;
    public int e;

    public in(View view) {
        this.a = view;
    }

    @Override
    public final void a() {
        if (!this.b) {
            this.a.setVisibility(8);
        }
        this.c = false;
    }

    @Override
    public final int b(boolean z) {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof in) {
            return this.a.equals(((in) obj).a);
        }
        return false;
    }

    @Override
    public final int getHeight() {
        return this.a.getMeasuredHeight();
    }

    @Override
    public final int getWidth() {
        return this.a.getMeasuredWidth();
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}

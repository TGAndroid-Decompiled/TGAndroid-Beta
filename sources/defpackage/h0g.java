package defpackage;

import android.view.View;
import android.view.Window;
public class h0g extends t2i {
    public final Window a;
    public final p77 b;

    public h0g(Window window, p77 p77Var) {
        this.a = window;
        this.b = p77Var;
    }

    @Override
    public final void a() {
        for (int i = 1; i <= 512; i <<= 1) {
            if ((519 & i) != 0) {
                if (i != 1) {
                    if (i != 2) {
                        if (i == 8) {
                            ((ph8) this.b.b).a2();
                        }
                    } else {
                        h(2);
                    }
                } else {
                    h(4);
                }
            }
        }
    }

    @Override
    public final boolean c() {
        if ((this.a.getDecorView().getSystemUiVisibility() & 8192) != 0) {
            return true;
        }
        return false;
    }

    @Override
    public final void e(boolean z) {
        if (z) {
            Window window = this.a;
            window.clearFlags(67108864);
            window.addFlags(Integer.MIN_VALUE);
            h(8192);
            return;
        }
        i(8192);
    }

    @Override
    public final void f() {
        this.a.getDecorView().setTag(356039078, 2);
        i(2048);
        h(4096);
    }

    @Override
    public final void g() {
        for (int i = 1; i <= 512; i <<= 1) {
            if ((519 & i) != 0) {
                if (i != 1) {
                    if (i != 2) {
                        if (i == 8) {
                            ((ph8) this.b.b).y2();
                        }
                    } else {
                        i(2);
                    }
                } else {
                    i(4);
                    this.a.clearFlags(1024);
                }
            }
        }
    }

    public final void h(int i) {
        View decorView = this.a.getDecorView();
        decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() | i);
    }

    public final void i(int i) {
        View decorView = this.a.getDecorView();
        decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() & (~i));
    }
}

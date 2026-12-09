package defpackage;

import android.view.View;
import android.view.Window;
import android.view.WindowInsetsController;
public class vbd extends scf {
    public final WindowInsetsController a;
    public final Window b;

    public vbd(Window window, sm9 sm9Var) {
        this.a = window.getInsetsController();
        this.b = window;
    }

    @Override
    public final void a() {
        this.a.hide(519);
    }

    @Override
    public boolean b() {
        this.a.setSystemBarsAppearance(0, 0);
        if ((this.a.getSystemBarsAppearance() & 16) == 0) {
            return false;
        }
        return true;
    }

    @Override
    public boolean c() {
        this.a.setSystemBarsAppearance(0, 0);
        if ((this.a.getSystemBarsAppearance() & 8) == 0) {
            return false;
        }
        return true;
    }

    @Override
    public final void d() {
        i(16);
        this.a.setSystemBarsAppearance(0, 16);
    }

    @Override
    public final void e(boolean z) {
        if (z) {
            h(8192);
            this.a.setSystemBarsAppearance(8, 8);
            return;
        }
        i(8192);
        this.a.setSystemBarsAppearance(0, 8);
    }

    @Override
    public void f() {
        this.b.getDecorView().setTag(356039078, 2);
        i(2048);
        h(4096);
    }

    @Override
    public final void g() {
        this.a.show(519);
    }

    public final void h(int i) {
        View decorView = this.b.getDecorView();
        decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() | i);
    }

    public final void i(int i) {
        View decorView = this.b.getDecorView();
        decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() & (~i));
    }
}

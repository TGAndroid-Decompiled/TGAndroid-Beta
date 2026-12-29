package defpackage;

import androidx.appcompat.widget.SearchView;
public final class q6a implements Runnable {
    public final byte a;
    public final SearchView b;

    public q6a(SearchView searchView, byte b) {
        this.a = b;
        this.b = searchView;
    }

    @Override
    public final void run() {
        byte b = this.a;
        SearchView searchView = this.b;
        switch (b) {
            case 0:
                searchView.r();
                return;
            default:
                t63 t63Var = searchView.l0;
                if (t63Var instanceof spb) {
                    t63Var.b(null);
                    return;
                }
                return;
        }
    }
}

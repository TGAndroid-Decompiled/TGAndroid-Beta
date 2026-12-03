package defpackage;

import androidx.appcompat.widget.SearchView;
public final class e2a implements Runnable {
    public final byte a;
    public final SearchView b;

    public e2a(SearchView searchView, byte b) {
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
                v63 v63Var = searchView.i0;
                if (v63Var instanceof clb) {
                    v63Var.b(null);
                    return;
                }
                return;
        }
    }
}

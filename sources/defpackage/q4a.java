package defpackage;

import androidx.appcompat.widget.SearchView;
public final class q4a implements Runnable {
    public final byte a;
    public final SearchView b;

    public q4a(SearchView searchView, byte b) {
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
                e73 e73Var = searchView.i0;
                if (e73Var instanceof tnb) {
                    e73Var.b(null);
                    return;
                }
                return;
        }
    }
}

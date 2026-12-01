package defpackage;

import androidx.appcompat.widget.SearchView;
public final class k1a implements Runnable {
    public final byte a;
    public final SearchView b;

    public k1a(SearchView searchView, byte b) {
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
                b63 b63Var = searchView.i0;
                if (b63Var instanceof fkb) {
                    b63Var.b(null);
                    return;
                }
                return;
        }
    }
}

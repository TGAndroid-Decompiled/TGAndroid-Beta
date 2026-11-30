package defpackage;

import androidx.appcompat.widget.SearchView;
public final class k0a implements Runnable {
    public final byte a;
    public final SearchView b;

    public k0a(SearchView searchView, byte b) {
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
                g53 g53Var = searchView.i0;
                if (g53Var instanceof djb) {
                    g53Var.b(null);
                    return;
                }
                return;
        }
    }
}

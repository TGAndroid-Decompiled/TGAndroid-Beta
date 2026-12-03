package defpackage;

import androidx.appcompat.widget.SearchView;
public final class d2a implements Runnable {
    public final byte a;
    public final SearchView b;

    public d2a(SearchView searchView, byte b) {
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
                u63 u63Var = searchView.i0;
                if (u63Var instanceof blb) {
                    u63Var.b(null);
                    return;
                }
                return;
        }
    }
}

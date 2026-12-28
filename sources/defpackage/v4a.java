package defpackage;

import androidx.appcompat.widget.SearchView;
public final class v4a implements Runnable {
    public final byte a;
    public final SearchView b;

    public v4a(SearchView searchView, byte b) {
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
                s63 s63Var = searchView.l0;
                if (s63Var instanceof knb) {
                    s63Var.b(null);
                    return;
                }
                return;
        }
    }
}

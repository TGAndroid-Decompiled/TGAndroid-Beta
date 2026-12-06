package defpackage;

import androidx.appcompat.widget.SearchView;
public final class v3a implements Runnable {
    public final byte a;
    public final SearchView b;

    public v3a(SearchView searchView, byte b) {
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
                y63 y63Var = searchView.i0;
                if (y63Var instanceof xmb) {
                    y63Var.b(null);
                    return;
                }
                return;
        }
    }
}

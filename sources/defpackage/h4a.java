package defpackage;

import androidx.appcompat.widget.SearchView;
public final class h4a implements Runnable {
    public final byte a;
    public final SearchView b;

    public h4a(SearchView searchView, byte b) {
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
                c73 c73Var = searchView.i0;
                if (c73Var instanceof pnb) {
                    c73Var.b(null);
                    return;
                }
                return;
        }
    }
}

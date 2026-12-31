package defpackage;

import androidx.appcompat.widget.SearchView;
public final class r0a implements Runnable {
    public final byte a;
    public final SearchView b;

    public r0a(SearchView searchView, byte b) {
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
                e53 e53Var = searchView.l0;
                if (e53Var instanceof hib) {
                    e53Var.b(null);
                    return;
                }
                return;
        }
    }
}

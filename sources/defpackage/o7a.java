package defpackage;

import androidx.appcompat.widget.SearchView;
public final class o7a implements Runnable {
    public final byte a;
    public final SearchView b;

    public o7a(SearchView searchView, byte b) {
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
                l73 l73Var = searchView.i0;
                if (l73Var instanceof trb) {
                    l73Var.b(null);
                    return;
                }
                return;
        }
    }
}

package defpackage;

import androidx.appcompat.widget.SearchView;
public final class mz9 implements Runnable {
    public final byte a;
    public final SearchView b;

    public mz9(SearchView searchView, byte b) {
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
                c63 c63Var = searchView.i0;
                if (c63Var instanceof gib) {
                    c63Var.b(null);
                    return;
                }
                return;
        }
    }
}

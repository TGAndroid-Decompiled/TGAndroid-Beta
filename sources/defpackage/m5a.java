package defpackage;

import androidx.appcompat.widget.SearchView;
public final class m5a implements Runnable {
    public final byte a;
    public final SearchView b;

    public m5a(SearchView searchView, byte b) {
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
                q73 q73Var = searchView.i0;
                if (q73Var instanceof apb) {
                    q73Var.b(null);
                    return;
                }
                return;
        }
    }
}

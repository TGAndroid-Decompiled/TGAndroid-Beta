package defpackage;

import androidx.appcompat.widget.SearchView;
public final class qea implements Runnable {
    public final byte a;
    public final SearchView b;

    public qea(SearchView searchView, byte b) {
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
                o93 o93Var = searchView.l0;
                if (o93Var instanceof izb) {
                    o93Var.b(null);
                    return;
                }
                return;
        }
    }
}

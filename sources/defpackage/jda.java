package defpackage;

import androidx.appcompat.widget.SearchView;
public final class jda implements Runnable {
    public final byte a;
    public final SearchView b;

    public jda(SearchView searchView, byte b) {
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
                t83 t83Var = searchView.l0;
                if (t83Var instanceof mxb) {
                    t83Var.b(null);
                    return;
                }
                return;
        }
    }
}

package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class nf9 implements Runnable {
    public final byte a;
    public final RecyclerView b;

    public nf9(RecyclerView recyclerView, byte b) {
        this.a = b;
        this.b = recyclerView;
    }

    @Override
    public final void run() {
        byte b = this.a;
        RecyclerView recyclerView = this.b;
        switch (b) {
            case 0:
                if (recyclerView.M && !recyclerView.isLayoutRequested()) {
                    if (!recyclerView.K) {
                        recyclerView.requestLayout();
                        return;
                    } else if (recyclerView.P) {
                        recyclerView.O = true;
                        return;
                    } else {
                        recyclerView.s();
                        return;
                    }
                }
                return;
            default:
                tf9 tf9Var = recyclerView.g0;
                if (tf9Var != null) {
                    tf9Var.m();
                }
                recyclerView.E0 = false;
                return;
        }
    }
}

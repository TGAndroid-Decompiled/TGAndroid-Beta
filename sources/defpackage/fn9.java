package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class fn9 implements Runnable {
    public final byte a;
    public final RecyclerView b;

    public fn9(RecyclerView recyclerView, byte b) {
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
                ln9 ln9Var = recyclerView.g0;
                if (ln9Var != null) {
                    ln9Var.m();
                }
                recyclerView.E0 = false;
                return;
        }
    }
}

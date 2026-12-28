package defpackage;
public final class plg implements Runnable {
    public final wqg a;
    public final dpg b;

    public plg(wqg wqgVar, dpg dpgVar) {
        this.a = wqgVar;
        this.b = dpgVar;
    }

    @Override
    public final void run() {
        if (this.a.a == this) {
            dpg dpgVar = this.b;
            if (gmg.h.f(this.a, this, wqg.h(dpgVar))) {
                wqg.j(this.a);
            }
        }
    }
}

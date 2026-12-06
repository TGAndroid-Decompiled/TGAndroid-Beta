package defpackage;
public final class nia implements Runnable {
    public final byte a;
    public final yia b;

    public nia(yia yiaVar, byte b) {
        this.a = b;
        this.b = yiaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        yia yiaVar = this.b;
        switch (b) {
            case 0:
                yiaVar.c0();
                return;
            case 1:
                q11.u(yiaVar.getParentActivity(), fg6.M0(2131752112, null));
                return;
            default:
                yiaVar.c.h3.O(true);
                return;
        }
    }
}

package defpackage;
public final class hgb implements Runnable {
    public final byte a;
    public final igb b;
    public final flc c;

    public hgb(igb igbVar, flc flcVar, byte b) {
        this.a = b;
        this.b = igbVar;
        this.c = flcVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        flc flcVar = this.c;
        igb igbVar = this.b;
        switch (b) {
            case 0:
                for (int i = 0; i < flcVar.stories.size(); i++) {
                    igbVar.l(gj3.n(flcVar.peer), flcVar.stories.get(i));
                }
                return;
            default:
                igbVar.g(gj3.n(flcVar.peer), flcVar);
                return;
        }
    }
}

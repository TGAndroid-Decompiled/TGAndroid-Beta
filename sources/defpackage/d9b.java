package defpackage;
public final class d9b implements Runnable {
    public final byte a;
    public final e9b b;
    public final qnc c;

    public d9b(e9b e9bVar, qnc qncVar, byte b) {
        this.a = b;
        this.b = e9bVar;
        this.c = qncVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        qnc qncVar = this.c;
        e9b e9bVar = this.b;
        switch (b) {
            case 0:
                for (int i = 0; i < qncVar.stories.size(); i++) {
                    e9bVar.l(nth.n(qncVar.peer), qncVar.stories.get(i));
                }
                return;
            default:
                e9bVar.g(nth.n(qncVar.peer), qncVar);
                return;
        }
    }
}

package defpackage;
public final class neb implements Runnable {
    public final byte a;
    public final peb b;
    public final nic c;

    public neb(peb pebVar, nic nicVar, byte b) {
        this.a = b;
        this.b = pebVar;
        this.c = nicVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        nic nicVar = this.c;
        peb pebVar = this.b;
        switch (b) {
            case 0:
                for (int i = 0; i < nicVar.stories.size(); i++) {
                    pebVar.l(fj3.n(nicVar.peer), nicVar.stories.get(i));
                }
                return;
            default:
                pebVar.g(fj3.n(nicVar.peer), nicVar);
                return;
        }
    }
}

package defpackage;
public final class tpb implements Runnable {
    public final byte a;
    public final vpb b;
    public final upb c;

    public tpb(vpb vpbVar, upb upbVar, byte b) {
        this.a = b;
        this.b = vpbVar;
        this.c = upbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        upb upbVar = this.c;
        vpb vpbVar = this.b;
        switch (b) {
            case 0:
                vpbVar.a(upbVar);
                return;
            case 1:
                vpbVar.a(upbVar);
                return;
            default:
                vpbVar.a(upbVar);
                return;
        }
    }
}

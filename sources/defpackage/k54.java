package defpackage;
public final class k54 extends l54 {
    public final dvb c;

    public k54(long j, dvb dvbVar) {
        super(j);
        this.c = dvbVar;
    }

    @Override
    public final void run() {
        this.c.run();
    }

    @Override
    public final String toString() {
        return super.toString() + this.c;
    }
}

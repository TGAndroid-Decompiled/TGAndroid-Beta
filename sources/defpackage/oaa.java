package defpackage;

import java.util.ArrayList;
public final class oaa implements Runnable {
    public final byte a;
    public final qaa b;

    public oaa(qaa qaaVar, byte b) {
        this.a = b;
        this.b = qaaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        qaa qaaVar = this.b;
        switch (b) {
            case 0:
                qaaVar.o = false;
                qaaVar.l = false;
                return;
            case 1:
                qaaVar.o = false;
                return;
            case 2:
                qaaVar.k();
                return;
            case 3:
                qaaVar.g(false);
                return;
            default:
                if (!qaaVar.o) {
                    qaaVar.o = true;
                    ArrayList arrayList = new ArrayList(qaaVar.j);
                    qs7 a0 = qs7.a0(qaaVar.a);
                    a0.a.b(new ig9(qaaVar, a0, arrayList, (byte) 18));
                    return;
                }
                return;
        }
    }
}

package defpackage;

import java.lang.ref.WeakReference;
public final class r3g extends j3g {
    public final WeakReference c;

    public r3g(t3g t3gVar) {
        super((byte) 1);
        this.c = new WeakReference(t3gVar);
    }

    @Override
    public final void U(m5g m5gVar) {
        t3g t3gVar = (t3g) this.c.get();
        if (t3gVar == null) {
            return;
        }
        p3g p3gVar = new p3g(this, t3gVar, t3gVar, m5gVar);
        u3g u3gVar = t3gVar.a.e;
        u3gVar.sendMessage(u3gVar.obtainMessage(1, p3gVar));
    }
}

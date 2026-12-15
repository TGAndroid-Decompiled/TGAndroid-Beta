package defpackage;
public final class nfc implements iwa {
    public int a;
    public boolean b;
    public final ofc c;

    public nfc(ofc ofcVar) {
        this.c = ofcVar;
    }

    @Override
    public final void M(int i, boolean z) {
        if (this.a != i || this.b != z) {
            this.a = i;
            this.b = z;
            if (i > bm.M(20.0f)) {
                ofc ofcVar = this.c;
                if (!ofcVar.V) {
                    ofcVar.f0.p0 = false;
                    ofcVar.V = true;
                }
            }
        }
    }
}

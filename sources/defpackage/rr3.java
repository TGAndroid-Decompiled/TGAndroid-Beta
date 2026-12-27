package defpackage;

import org.telegram.tgnet.TLObject;
public final class rr3 extends oda {
    public final dfa t;

    public rr3(dfa dfaVar) {
        super(false);
        this.t = dfaVar;
    }

    @Override
    public final boolean d(TLObject tLObject) {
        return this.t.F(tLObject);
    }
}

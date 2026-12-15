package defpackage;

import org.telegram.tgnet.TLObject;
public final class eo3 extends s4a {
    public final f6a t;

    public eo3(f6a f6aVar) {
        super(false);
        this.t = f6aVar;
    }

    @Override
    public final boolean d(TLObject tLObject) {
        return this.t.F(tLObject);
    }
}

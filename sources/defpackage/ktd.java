package defpackage;

import java.util.AbstractMap;
public final class ktd extends hsd {
    public final qtd r;

    public ktd(qtd qtdVar) {
        super((byte) 4);
        this.r = qtdVar;
    }

    @Override
    public final Object get(int i) {
        ytd ytdVar = this.r.s;
        return new AbstractMap.SimpleImmutableEntry(ytdVar.c.x.get(i), ytdVar.d.get(i));
    }

    @Override
    public final int size() {
        return this.r.s.d.size();
    }
}

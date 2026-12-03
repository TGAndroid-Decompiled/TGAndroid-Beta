package defpackage;

import org.telegram.tgnet.tl.TL_stars;
public final class b0b extends xza {
    public final TL_stars.starGiftAttributePattern c;

    public b0b(TL_stars.starGiftAttributePattern stargiftattributepattern) {
        this.a = stargiftattributepattern.name;
        this.b = stargiftattributepattern.getRarityPermille();
        this.c = stargiftattributepattern;
    }
}

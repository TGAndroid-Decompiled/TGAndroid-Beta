package defpackage;

import org.telegram.tgnet.tl.TL_stars;
public final class o1b extends k1b {
    public final TL_stars.starGiftAttributePattern c;

    public o1b(TL_stars.starGiftAttributePattern stargiftattributepattern) {
        this.a = stargiftattributepattern.name;
        this.b = stargiftattributepattern.getRarityPermille();
        this.c = stargiftattributepattern;
    }
}

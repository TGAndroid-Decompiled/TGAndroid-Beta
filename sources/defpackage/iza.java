package defpackage;

import org.telegram.tgnet.tl.TL_stars;
public final class iza extends eza {
    public final TL_stars.starGiftAttributePattern c;

    public iza(TL_stars.starGiftAttributePattern stargiftattributepattern) {
        this.a = stargiftattributepattern.name;
        this.b = stargiftattributepattern.getRarityPermille();
        this.c = stargiftattributepattern;
    }
}

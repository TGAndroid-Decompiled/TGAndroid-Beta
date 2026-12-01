package defpackage;

import org.telegram.tgnet.tl.TL_stars;
public final class eza extends aza {
    public final TL_stars.starGiftAttributePattern c;

    public eza(TL_stars.starGiftAttributePattern stargiftattributepattern) {
        this.a = stargiftattributepattern.name;
        this.b = stargiftattributepattern.getRarityPermille();
        this.c = stargiftattributepattern;
    }
}

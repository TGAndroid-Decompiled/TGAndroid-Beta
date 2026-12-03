package defpackage;

import org.telegram.tgnet.tl.TL_stars;
public final class a0b extends wza {
    public final TL_stars.starGiftAttributePattern c;

    public a0b(TL_stars.starGiftAttributePattern stargiftattributepattern) {
        this.a = stargiftattributepattern.name;
        this.b = stargiftattributepattern.getRarityPermille();
        this.c = stargiftattributepattern;
    }
}

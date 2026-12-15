package defpackage;

import org.telegram.tgnet.tl.TL_stars;
public final class d4b extends z3b {
    public final TL_stars.starGiftAttributePattern c;

    public d4b(TL_stars.starGiftAttributePattern stargiftattributepattern) {
        this.a = stargiftattributepattern.name;
        this.b = stargiftattributepattern.getRarityPermille();
        this.c = stargiftattributepattern;
    }
}

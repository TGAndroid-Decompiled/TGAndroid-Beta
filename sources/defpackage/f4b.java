package defpackage;

import org.telegram.tgnet.tl.TL_stars;
public final class f4b extends b4b {
    public final TL_stars.starGiftAttributePattern c;

    public f4b(TL_stars.starGiftAttributePattern stargiftattributepattern) {
        this.a = stargiftattributepattern.name;
        this.b = stargiftattributepattern.getRarityPermille();
        this.c = stargiftattributepattern;
    }
}

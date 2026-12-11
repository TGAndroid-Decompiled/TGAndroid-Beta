package defpackage;

import org.telegram.tgnet.tl.TL_stars;
public final class n2b extends j2b {
    public final TL_stars.starGiftAttributePattern c;

    public n2b(TL_stars.starGiftAttributePattern stargiftattributepattern) {
        this.a = stargiftattributepattern.name;
        this.b = stargiftattributepattern.getRarityPermille();
        this.c = stargiftattributepattern;
    }
}

package defpackage;

import android.graphics.Paint;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class l39 {
    public final long a;
    public final TLRPC.Document b;
    public final long c;
    public final int d;
    public final int e;
    public final String f;
    public v9b g;
    public RadialGradient i;
    public Paint j;
    public Paint k;
    public qm l;
    public gn m;
    public final e61 o;
    public float p;
    public float q;
    public float r;
    public float s;
    public float t;
    public int h = -1;
    public final RectF n = new RectF();

    public l39(m39 m39Var, TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        long j;
        this.o = new e61(m39Var);
        this.a = tL_starGiftUnique.id;
        TLRPC.Document document = tL_starGiftUnique.getDocument();
        this.b = document;
        if (document == null) {
            j = 0;
        } else {
            j = document.id;
        }
        this.c = j;
        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) e7b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeBackdrop.class);
        this.d = stargiftattributebackdrop.center_color | (-16777216);
        this.e = stargiftattributebackdrop.edge_color | (-16777216);
        this.f = tL_starGiftUnique.slug;
        this.g = new v9b(1, 6);
        float M = bm.M(36.0f);
        float f = (-M) / 2.0f;
        float f2 = M / 2.0f;
        this.g.c.set(f, f, f2, f2);
    }
}

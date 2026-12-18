package defpackage;

import android.graphics.Paint;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class fa9 {
    public final long a;
    public final TLRPC.Document b;
    public final long c;
    public final int d;
    public final int e;
    public final String f;
    public qhb g;
    public RadialGradient i;
    public Paint j;
    public Paint k;
    public rm l;
    public hn m;
    public final v61 o;
    public float p;
    public float q;
    public float r;
    public float s;
    public float t;
    public int h = -1;
    public final RectF n = new RectF();

    public fa9(ga9 ga9Var, TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        long j;
        this.o = new v61(ga9Var);
        this.a = tL_starGiftUnique.id;
        TLRPC.Document document = tL_starGiftUnique.getDocument();
        this.b = document;
        if (document == null) {
            j = 0;
        } else {
            j = document.id;
        }
        this.c = j;
        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) afb.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeBackdrop.class);
        this.d = stargiftattributebackdrop.center_color | (-16777216);
        this.e = stargiftattributebackdrop.edge_color | (-16777216);
        this.f = tL_starGiftUnique.slug;
        this.g = new qhb(1, 6);
        float M = cm.M(36.0f);
        float f = (-M) / 2.0f;
        float f2 = M / 2.0f;
        this.g.c.set(f, f, f2, f2);
    }
}

package defpackage;

import android.graphics.Paint;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class pb9 {
    public final long a;
    public final TLRPC.Document b;
    public final long c;
    public final int d;
    public final String e;
    public final TLRPC.Document f;
    public hjb g;
    public RadialGradient i;
    public Paint j;
    public l55 k;
    public pn l;
    public go m;
    public final p71 o;
    public float p;
    public float q;
    public float r;
    public float s;
    public float t;
    public float u;
    public ma9 v;
    public oa9 w;
    public pa9 x;
    public boolean y;
    public final rb9 z;
    public int h = -1;
    public final RectF n = new RectF();

    public pb9(rb9 rb9Var, TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        long j;
        TLRPC.Document document;
        this.z = rb9Var;
        this.o = new p71(rb9Var);
        this.a = tL_starGiftUnique.id;
        TLRPC.Document document2 = tL_starGiftUnique.getDocument();
        this.b = document2;
        if (document2 == null) {
            j = 0;
        } else {
            j = document2.id;
        }
        this.c = j;
        this.d = ((TL_stars.starGiftAttributeBackdrop) sgb.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeBackdrop.class)).center_color | (-16777216);
        this.e = tL_starGiftUnique.slug;
        TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) sgb.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributePattern.class);
        if (stargiftattributepattern == null) {
            document = null;
        } else {
            document = stargiftattributepattern.document;
        }
        this.f = document;
        this.g = new hjb(1, 6);
        float M = an.M(36.0f);
        float f = (-M) / 2.0f;
        float f2 = M / 2.0f;
        this.g.c.set(f, f, f2, f2);
    }
}

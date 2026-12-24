package defpackage;

import android.graphics.Paint;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class tb9 {
    public final long a;
    public final TLRPC.Document b;
    public final long c;
    public final int d;
    public final String e;
    public final TLRPC.Document f;
    public ojb g;
    public RadialGradient i;
    public Paint j;
    public q55 k;
    public rn l;
    public io m;
    public final v71 o;
    public float p;
    public float q;
    public float r;
    public float s;
    public float t;
    public float u;
    public qa9 v;
    public sa9 w;
    public ta9 x;
    public boolean y;
    public final vb9 z;
    public int h = -1;
    public final RectF n = new RectF();

    public tb9(vb9 vb9Var, TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        long j;
        TLRPC.Document document;
        this.z = vb9Var;
        this.o = new v71(vb9Var);
        this.a = tL_starGiftUnique.id;
        TLRPC.Document document2 = tL_starGiftUnique.getDocument();
        this.b = document2;
        if (document2 == null) {
            j = 0;
        } else {
            j = document2.id;
        }
        this.c = j;
        this.d = ((TL_stars.starGiftAttributeBackdrop) ygb.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeBackdrop.class)).center_color | (-16777216);
        this.e = tL_starGiftUnique.slug;
        TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) ygb.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributePattern.class);
        if (stargiftattributepattern == null) {
            document = null;
        } else {
            document = stargiftattributepattern.document;
        }
        this.f = document;
        this.g = new ojb(1, 6);
        float M = cn.M(36.0f);
        float f = (-M) / 2.0f;
        float f2 = M / 2.0f;
        this.g.c.set(f, f, f2, f2);
    }
}

package defpackage;

import java.util.ArrayList;
import java.util.IdentityHashMap;
import org.telegram.tgnet.tl.TL_iv;
public final class v2a {
    public final t2a a;
    public final ArrayList b;
    public final int c;
    public final int d;
    public final w2a e;
    public int f;
    public int g;
    public w2a h;

    public v2a(t2a t2aVar, ArrayList arrayList, int i, int i2, w2a w2aVar, int i3, int i4, w2a w2aVar2) {
        this.a = t2aVar;
        this.b = arrayList;
        this.c = i;
        this.d = i2;
        this.e = w2aVar;
        this.f = i3;
        this.g = i4;
        this.h = w2aVar2;
    }

    public final TL_iv.RichText a(int i) {
        int i2;
        int i3;
        if (i == this.c) {
            i2 = this.d;
        } else {
            i2 = 0;
        }
        if (i == this.f) {
            i3 = this.g;
        } else {
            i3 = Integer.MAX_VALUE;
        }
        if (i2 == 0 && i3 == Integer.MAX_VALUE) {
            return (TL_iv.RichText) this.b.get(i);
        }
        return b(i).b(i2, i3);
    }

    public final w2a b(int i) {
        if (i == this.c) {
            return this.e;
        }
        int i2 = this.f;
        ArrayList arrayList = this.b;
        t2a t2aVar = this.a;
        if (i == i2) {
            w2a w2aVar = this.h;
            if (w2aVar == null) {
                TL_iv.RichText richText = (TL_iv.RichText) arrayList.get(i);
                IdentityHashMap identityHashMap = new IdentityHashMap();
                w2a w2aVar2 = new w2a(richText, identityHashMap, t2aVar.o(richText, 0, identityHashMap).length(), 0);
                this.h = w2aVar2;
                return w2aVar2;
            }
            return w2aVar;
        }
        TL_iv.RichText richText2 = (TL_iv.RichText) arrayList.get(i);
        IdentityHashMap identityHashMap2 = new IdentityHashMap();
        return new w2a(richText2, identityHashMap2, t2aVar.o(richText2, 0, identityHashMap2).length(), 0);
    }
}

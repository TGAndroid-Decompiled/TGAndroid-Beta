package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.tl.TL_stars;
public final class b19 implements View.OnClickListener {
    public final byte a;
    public final Object b;
    public final Object c;

    public b19(Context context, TL_stars.StarsTransaction starsTransaction) {
        this.a = (byte) 21;
        this.b = context;
        this.c = starsTransaction;
    }

    @Override
    public final void onClick(android.view.View r45) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.b19.onClick(android.view.View):void");
    }

    public b19(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }
}

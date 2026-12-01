package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.tl.TL_stars;
public final class b29 implements View.OnClickListener {
    public final byte a;
    public final Object b;
    public final Object c;

    public b29(Context context, TL_stars.StarsTransaction starsTransaction) {
        this.a = (byte) 22;
        this.b = context;
        this.c = starsTransaction;
    }

    @Override
    public final void onClick(android.view.View r45) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.b29.onClick(android.view.View):void");
    }

    public b29(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }
}

package defpackage;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stars;
public final class q00 implements View.OnClickListener {
    public final byte a;
    public final long b;
    public final Context c;
    public final Object d;
    public final Object e;
    public final Object f;

    public q00(Context context, f6c f6cVar, long j, TL_stars.StarGift starGift, ArrayList arrayList) {
        this.a = (byte) 2;
        this.c = context;
        this.d = f6cVar;
        this.b = j;
        this.f = starGift;
        this.e = arrayList;
    }

    @Override
    public final void onClick(android.view.View r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.q00.onClick(android.view.View):void");
    }

    public q00(k01 k01Var, long j, Context context, Object obj, Object obj2, byte b) {
        this.a = b;
        this.f = k01Var;
        this.b = j;
        this.c = context;
        this.d = obj;
        this.e = obj2;
    }
}

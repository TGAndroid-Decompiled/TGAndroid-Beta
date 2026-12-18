package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLObject;
public final class qx3 extends bh0 {
    public final t3b s;
    public TLObject w;

    public qx3(Context context, f6c f6cVar) {
        super(context, f6cVar);
        int i;
        float f;
        float f2;
        this.c.setVisibility(8);
        t3b t3bVar = this.e;
        int i2 = j6c.v6;
        m7c.W(t3bVar, i2, f6cVar);
        t3b t3bVar2 = new t3b(context);
        this.s = t3bVar2;
        t3bVar2.setTextSize(16);
        m7c.W(t3bVar2, i2, f6cVar);
        if (on6.a0) {
            i = 3;
        } else {
            i = 5;
        }
        t3bVar2.setGravity(i);
        addView(t3bVar2);
        boolean z = on6.a0;
        int i3 = (z ? 3 : 5) | 16;
        if (z) {
            f = 20.0f;
        } else {
            f = 0.0f;
        }
        if (z) {
            f2 = 0.0f;
        } else {
            f2 = 20.0f;
        }
        t3bVar2.setLayoutParams(zdf.d(-1, -2.0f, i3, f, 0.0f, f2, 0.0f));
    }

    @Override
    public final boolean b() {
        return true;
    }

    public Object getGifCode() {
        return this.w;
    }
}

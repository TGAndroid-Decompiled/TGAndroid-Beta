package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLObject;
public final class sy3 extends zh0 {
    public final i5b s;
    public TLObject w;

    public sy3(Context context, krd krdVar) {
        super(context, krdVar);
        int i;
        float f;
        float f2;
        this.c.setVisibility(8);
        i5b i5bVar = this.e;
        int i2 = ord.v6;
        qsd.W(i5bVar, i2, krdVar);
        i5b i5bVar2 = new i5b(context);
        this.s = i5bVar2;
        i5bVar2.setTextSize(16);
        qsd.W(i5bVar2, i2, krdVar);
        if (qo6.a0) {
            i = 3;
        } else {
            i = 5;
        }
        i5bVar2.setGravity(i);
        addView(i5bVar2);
        boolean z = qo6.a0;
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
        i5bVar2.setLayoutParams(tzg.d(-1, -2.0f, i3, f, 0.0f, f2, 0.0f));
    }

    @Override
    public final boolean b() {
        return true;
    }

    public Object getGifCode() {
        return this.w;
    }
}

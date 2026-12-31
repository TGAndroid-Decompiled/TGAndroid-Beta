package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLObject;
public final class cu3 extends ah0 {
    public final kpa s;
    public TLObject w;

    public cu3(Context context, wue wueVar) {
        super(context, wueVar);
        int i;
        float f;
        float f2;
        this.c.setVisibility(8);
        kpa kpaVar = this.e;
        int i2 = ave.v6;
        bwe.W(kpaVar, i2, wueVar);
        kpa kpaVar2 = new kpa(context);
        this.s = kpaVar2;
        kpaVar2.setTextSize(16);
        bwe.W(kpaVar2, i2, wueVar);
        if (rf6.a0) {
            i = 3;
        } else {
            i = 5;
        }
        kpaVar2.setGravity(i);
        addView(kpaVar2);
        boolean z = rf6.a0;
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
        kpaVar2.setLayoutParams(g2i.d(-1, -2.0f, i3, f, 0.0f, f2, 0.0f));
    }

    @Override
    public final boolean b() {
        return true;
    }

    public Object getGifCode() {
        return this.w;
    }
}

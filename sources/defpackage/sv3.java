package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLObject;
public final class sv3 extends gh0 {
    public final bwa s;
    public TLObject w;

    public sv3(Context context, ule uleVar) {
        super(context, uleVar);
        int i;
        float f;
        float f2;
        this.c.setVisibility(8);
        bwa bwaVar = this.e;
        int i2 = yle.v6;
        ane.W(bwaVar, i2, uleVar);
        bwa bwaVar2 = new bwa(context);
        this.s = bwaVar2;
        bwaVar2.setTextSize(16);
        ane.W(bwaVar2, i2, uleVar);
        if (fj6.a0) {
            i = 3;
        } else {
            i = 5;
        }
        bwaVar2.setGravity(i);
        addView(bwaVar2);
        boolean z = fj6.a0;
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
        bwaVar2.setLayoutParams(euh.d(-1, -2.0f, i3, f, 0.0f, f2, 0.0f));
    }

    @Override
    public final boolean b() {
        return true;
    }

    public Object getGifCode() {
        return this.w;
    }
}

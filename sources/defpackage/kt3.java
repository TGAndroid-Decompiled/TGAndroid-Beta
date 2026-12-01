package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLObject;
public final class kt3 extends sf0 {
    public final ara s;
    public TLObject w;

    public kt3(Context context, vsb vsbVar) {
        super(context, vsbVar);
        int i;
        float f;
        float f2;
        this.c.setVisibility(8);
        ara araVar = this.e;
        int i2 = zsb.B6;
        xtb.W(araVar, i2, vsbVar);
        ara araVar2 = new ara(context);
        this.s = araVar2;
        araVar2.setTextSize(16);
        xtb.W(araVar2, i2, vsbVar);
        if (ue6.a0) {
            i = 3;
        } else {
            i = 5;
        }
        araVar2.setGravity(i);
        addView(araVar2);
        boolean z = ue6.a0;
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
        araVar2.setLayoutParams(rxe.d(-1, -2.0f, i3, f, 0.0f, f2, 0.0f));
    }

    @Override
    public final boolean b() {
        return true;
    }

    public Object getGifCode() {
        return this.w;
    }
}

package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLObject;
public final class kt3 extends sf0 {
    public final era s;
    public TLObject w;

    public kt3(Context context, atb atbVar) {
        super(context, atbVar);
        int i;
        float f;
        float f2;
        this.c.setVisibility(8);
        era eraVar = this.e;
        int i2 = etb.B6;
        cub.W(eraVar, i2, atbVar);
        era eraVar2 = new era(context);
        this.s = eraVar2;
        eraVar2.setTextSize(16);
        cub.W(eraVar2, i2, atbVar);
        if (ue6.a0) {
            i = 3;
        } else {
            i = 5;
        }
        eraVar2.setGravity(i);
        addView(eraVar2);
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
        eraVar2.setLayoutParams(vxe.d(-1, -2.0f, i3, f, 0.0f, f2, 0.0f));
    }

    @Override
    public final boolean b() {
        return true;
    }

    public Object getGifCode() {
        return this.w;
    }
}

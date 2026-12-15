package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLObject;
public final class dv3 extends qg0 {
    public final wva s;
    public TLObject w;

    public dv3(Context context, ayb aybVar) {
        super(context, aybVar);
        int i;
        float f;
        float f2;
        this.c.setVisibility(8);
        wva wvaVar = this.e;
        int i2 = eyb.v6;
        gzb.W(wvaVar, i2, aybVar);
        wva wvaVar2 = new wva(context);
        this.s = wvaVar2;
        wvaVar2.setTextSize(16);
        gzb.W(wvaVar2, i2, aybVar);
        if (ii6.a0) {
            i = 3;
        } else {
            i = 5;
        }
        wvaVar2.setGravity(i);
        addView(wvaVar2);
        boolean z = ii6.a0;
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
        wvaVar2.setLayoutParams(j3f.d(-1, -2.0f, i3, f, 0.0f, f2, 0.0f));
    }

    @Override
    public final boolean b() {
        return true;
    }

    public Object getGifCode() {
        return this.w;
    }
}

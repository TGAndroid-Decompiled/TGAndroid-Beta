package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLObject;
public final class eu3 extends fg0 {
    public final ura s;
    public TLObject w;

    public eu3(Context context, stb stbVar) {
        super(context, stbVar);
        int i;
        float f;
        float f2;
        this.c.setVisibility(8);
        ura uraVar = this.e;
        int i2 = xtb.B6;
        vub.W(uraVar, i2, stbVar);
        ura uraVar2 = new ura(context);
        this.s = uraVar2;
        uraVar2.setTextSize(16);
        vub.W(uraVar2, i2, stbVar);
        if (pf6.a0) {
            i = 3;
        } else {
            i = 5;
        }
        uraVar2.setGravity(i);
        addView(uraVar2);
        boolean z = pf6.a0;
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
        uraVar2.setLayoutParams(tye.d(-1, -2.0f, i3, f, 0.0f, f2, 0.0f));
    }

    @Override
    public final boolean b() {
        return true;
    }

    public Object getGifCode() {
        return this.w;
    }
}

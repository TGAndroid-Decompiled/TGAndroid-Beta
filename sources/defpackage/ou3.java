package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLObject;
public final class ou3 extends qg0 {
    public final qua s;
    public TLObject w;

    public ou3(Context context, iwb iwbVar) {
        super(context, iwbVar);
        int i;
        float f;
        float f2;
        this.c.setVisibility(8);
        qua quaVar = this.e;
        int i2 = nwb.B6;
        lxb.W(quaVar, i2, iwbVar);
        qua quaVar2 = new qua(context);
        this.s = quaVar2;
        quaVar2.setTextSize(16);
        lxb.W(quaVar2, i2, iwbVar);
        if (kh6.a0) {
            i = 3;
        } else {
            i = 5;
        }
        quaVar2.setGravity(i);
        addView(quaVar2);
        boolean z = kh6.a0;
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
        quaVar2.setLayoutParams(k1f.d(-1, -2.0f, i3, f, 0.0f, f2, 0.0f));
    }

    @Override
    public final boolean b() {
        return true;
    }

    public Object getGifCode() {
        return this.w;
    }
}

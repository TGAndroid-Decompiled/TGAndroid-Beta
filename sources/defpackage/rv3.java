package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLObject;
public final class rv3 extends gh0 {
    public final hua s;
    public TLObject w;

    public rv3(Context context, wie wieVar) {
        super(context, wieVar);
        int i;
        float f;
        float f2;
        this.c.setVisibility(8);
        hua huaVar = this.e;
        int i2 = aje.v6;
        cke.W(huaVar, i2, wieVar);
        hua huaVar2 = new hua(context);
        this.s = huaVar2;
        huaVar2.setTextSize(16);
        cke.W(huaVar2, i2, wieVar);
        if (ki6.a0) {
            i = 3;
        } else {
            i = 5;
        }
        huaVar2.setGravity(i);
        addView(huaVar2);
        boolean z = ki6.a0;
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
        huaVar2.setLayoutParams(nqh.d(-1, -2.0f, i3, f, 0.0f, f2, 0.0f));
    }

    @Override
    public final boolean b() {
        return true;
    }

    public Object getGifCode() {
        return this.w;
    }
}

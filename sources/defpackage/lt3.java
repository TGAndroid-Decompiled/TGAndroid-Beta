package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLObject;
public final class lt3 extends ig0 {
    public final yoa s;
    public TLObject w;

    public lt3(Context context, wqb wqbVar) {
        super(context, wqbVar);
        int i;
        float f;
        float f2;
        this.c.setVisibility(8);
        yoa yoaVar = this.e;
        int i2 = brb.B6;
        asb.W(yoaVar, i2, wqbVar);
        yoa yoaVar2 = new yoa(context);
        this.s = yoaVar2;
        yoaVar2.setTextSize(16);
        asb.W(yoaVar2, i2, wqbVar);
        if (nd6.a0) {
            i = 3;
        } else {
            i = 5;
        }
        yoaVar2.setGravity(i);
        addView(yoaVar2);
        boolean z = nd6.a0;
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
        yoaVar2.setLayoutParams(dve.d(-1, -2.0f, i3, f, 0.0f, f2, 0.0f));
    }

    @Override
    public final boolean b() {
        return true;
    }

    public Object getGifCode() {
        return this.w;
    }
}

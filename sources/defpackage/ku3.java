package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLObject;
public final class ku3 extends lg0 {
    public final tta s;
    public TLObject w;

    public ku3(Context context, nvb nvbVar) {
        super(context, nvbVar);
        int i;
        float f;
        float f2;
        this.c.setVisibility(8);
        tta ttaVar = this.e;
        int i2 = svb.B6;
        qwb.W(ttaVar, i2, nvbVar);
        tta ttaVar2 = new tta(context);
        this.s = ttaVar2;
        ttaVar2.setTextSize(16);
        qwb.W(ttaVar2, i2, nvbVar);
        if (fg6.a0) {
            i = 3;
        } else {
            i = 5;
        }
        ttaVar2.setGravity(i);
        addView(ttaVar2);
        boolean z = fg6.a0;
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
        ttaVar2.setLayoutParams(n0f.d(-1, -2.0f, i3, f, 0.0f, f2, 0.0f));
    }

    @Override
    public final boolean b() {
        return true;
    }

    public Object getGifCode() {
        return this.w;
    }
}

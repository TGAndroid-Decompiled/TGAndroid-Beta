package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLObject;
public final class qs3 extends if0 {
    public final xpa s;
    public TLObject w;

    public qs3(Context context, trb trbVar) {
        super(context, trbVar);
        int i;
        float f;
        float f2;
        this.c.setVisibility(8);
        xpa xpaVar = this.e;
        int i2 = xrb.B6;
        vsb.W(xpaVar, i2, trbVar);
        xpa xpaVar2 = new xpa(context);
        this.s = xpaVar2;
        xpaVar2.setTextSize(16);
        vsb.W(xpaVar2, i2, trbVar);
        if (xd6.a0) {
            i = 3;
        } else {
            i = 5;
        }
        xpaVar2.setGravity(i);
        addView(xpaVar2);
        boolean z = xd6.a0;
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
        xpaVar2.setLayoutParams(rwe.d(-1, -2.0f, i3, f, 0.0f, f2, 0.0f));
    }

    @Override
    public final boolean b() {
        return true;
    }

    public Object getGifCode() {
        return this.w;
    }
}

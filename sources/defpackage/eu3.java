package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLObject;
public final class eu3 extends fg0 {
    public final tra s;
    public TLObject w;

    public eu3(Context context, rtb rtbVar) {
        super(context, rtbVar);
        int i;
        float f;
        float f2;
        this.c.setVisibility(8);
        tra traVar = this.e;
        int i2 = wtb.B6;
        uub.W(traVar, i2, rtbVar);
        tra traVar2 = new tra(context);
        this.s = traVar2;
        traVar2.setTextSize(16);
        uub.W(traVar2, i2, rtbVar);
        if (of6.a0) {
            i = 3;
        } else {
            i = 5;
        }
        traVar2.setGravity(i);
        addView(traVar2);
        boolean z = of6.a0;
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
        traVar2.setLayoutParams(sye.d(-1, -2.0f, i3, f, 0.0f, f2, 0.0f));
    }

    @Override
    public final boolean b() {
        return true;
    }

    public Object getGifCode() {
        return this.w;
    }
}

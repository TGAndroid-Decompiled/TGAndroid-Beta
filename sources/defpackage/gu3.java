package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLObject;
public final class gu3 extends gg0 {
    public final gta s;
    public TLObject w;

    public gu3(Context context, hvb hvbVar) {
        super(context, hvbVar);
        int i;
        float f;
        float f2;
        this.c.setVisibility(8);
        gta gtaVar = this.e;
        int i2 = lvb.B6;
        jwb.W(gtaVar, i2, hvbVar);
        gta gtaVar2 = new gta(context);
        this.s = gtaVar2;
        gtaVar2.setTextSize(16);
        jwb.W(gtaVar2, i2, hvbVar);
        if (ag6.a0) {
            i = 3;
        } else {
            i = 5;
        }
        gtaVar2.setGravity(i);
        addView(gtaVar2);
        boolean z = ag6.a0;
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
        gtaVar2.setLayoutParams(j0f.d(-1, -2.0f, i3, f, 0.0f, f2, 0.0f));
    }

    @Override
    public final boolean b() {
        return true;
    }

    public Object getGifCode() {
        return this.w;
    }
}

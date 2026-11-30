package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLObject;
public final class ms3 extends if0 {
    public final qoa s;
    public TLObject w;

    public ms3(Context context, kqb kqbVar) {
        super(context, kqbVar);
        int i;
        float f;
        float f2;
        this.c.setVisibility(8);
        qoa qoaVar = this.e;
        int i2 = pqb.B6;
        nrb.W(qoaVar, i2, kqbVar);
        qoa qoaVar2 = new qoa(context);
        this.s = qoaVar2;
        qoaVar2.setTextSize(16);
        nrb.W(qoaVar2, i2, kqbVar);
        if (sc6.a0) {
            i = 3;
        } else {
            i = 5;
        }
        qoaVar2.setGravity(i);
        addView(qoaVar2);
        boolean z = sc6.a0;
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
        qoaVar2.setLayoutParams(que.d(-1, -2.0f, i3, f, 0.0f, f2, 0.0f));
    }

    @Override
    public final boolean b() {
        return true;
    }

    public Object getGifCode() {
        return this.w;
    }
}

package defpackage;

import android.content.Context;
import android.widget.LinearLayout;
import org.telegram.tgnet.TLRPC;
public final class hz2 extends LinearLayout {
    public final mf0 a;
    public final sva b;
    public final rxb c;
    public TLRPC.StickerSetCovered d;

    public hz2(Context context, rxb rxbVar) {
        super(context);
        this.c = rxbVar;
        mf0 mf0Var = new mf0(context);
        this.a = mf0Var;
        sva svaVar = new sva(context);
        this.b = svaVar;
        svaVar.setTextSize(16);
        svaVar.setTextColor(-1);
        setOrientation(0);
        addView(mf0Var, x2f.t(24, 24, 17, 17, 0, 17, 0));
        addView(svaVar, x2f.t(-2, -2, 17, 0, 0, 12, 0));
    }
}

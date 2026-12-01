package defpackage;

import android.content.Context;
import android.widget.LinearLayout;
import org.telegram.tgnet.TLRPC;
public final class ux2 extends LinearLayout {
    public final ne0 a;
    public final ara b;
    public final vsb c;
    public TLRPC.StickerSetCovered d;

    public ux2(Context context, vsb vsbVar) {
        super(context);
        this.c = vsbVar;
        ne0 ne0Var = new ne0(context);
        this.a = ne0Var;
        ara araVar = new ara(context);
        this.b = araVar;
        araVar.setTextSize(16);
        araVar.setTextColor(-1);
        setOrientation(0);
        addView(ne0Var, rxe.t(24, 24, 17, 17, 0, 17, 0));
        addView(araVar, rxe.t(-2, -2, 17, 0, 0, 12, 0));
    }
}

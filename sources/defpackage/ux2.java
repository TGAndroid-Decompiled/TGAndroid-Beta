package defpackage;

import android.content.Context;
import android.widget.LinearLayout;
import org.telegram.tgnet.TLRPC;
public final class ux2 extends LinearLayout {
    public final ne0 a;
    public final dra b;
    public final ysb c;
    public TLRPC.StickerSetCovered d;

    public ux2(Context context, ysb ysbVar) {
        super(context);
        this.c = ysbVar;
        ne0 ne0Var = new ne0(context);
        this.a = ne0Var;
        dra draVar = new dra(context);
        this.b = draVar;
        draVar.setTextSize(16);
        draVar.setTextColor(-1);
        setOrientation(0);
        addView(ne0Var, uxe.t(24, 24, 17, 17, 0, 17, 0));
        addView(draVar, uxe.t(-2, -2, 17, 0, 0, 12, 0));
    }
}

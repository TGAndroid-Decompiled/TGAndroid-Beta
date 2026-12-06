package defpackage;

import android.content.Context;
import android.widget.LinearLayout;
import org.telegram.tgnet.TLRPC;
public final class sy2 extends LinearLayout {
    public final gf0 a;
    public final tta b;
    public final nvb c;
    public TLRPC.StickerSetCovered d;

    public sy2(Context context, nvb nvbVar) {
        super(context);
        this.c = nvbVar;
        gf0 gf0Var = new gf0(context);
        this.a = gf0Var;
        tta ttaVar = new tta(context);
        this.b = ttaVar;
        ttaVar.setTextSize(16);
        ttaVar.setTextColor(-1);
        setOrientation(0);
        addView(gf0Var, n0f.t(24, 24, 17, 17, 0, 17, 0));
        addView(ttaVar, n0f.t(-2, -2, 17, 0, 0, 12, 0));
    }
}

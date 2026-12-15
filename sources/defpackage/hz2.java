package defpackage;

import android.content.Context;
import android.widget.LinearLayout;
import org.telegram.tgnet.TLRPC;
public final class hz2 extends LinearLayout {
    public final mf0 a;
    public final wva b;
    public final ayb c;
    public TLRPC.StickerSetCovered d;

    public hz2(Context context, ayb aybVar) {
        super(context);
        this.c = aybVar;
        mf0 mf0Var = new mf0(context);
        this.a = mf0Var;
        wva wvaVar = new wva(context);
        this.b = wvaVar;
        wvaVar.setTextSize(16);
        wvaVar.setTextColor(-1);
        setOrientation(0);
        addView(mf0Var, j3f.t(24, 24, 17, 17, 0, 17, 0));
        addView(wvaVar, j3f.t(-2, -2, 17, 0, 0, 12, 0));
    }
}

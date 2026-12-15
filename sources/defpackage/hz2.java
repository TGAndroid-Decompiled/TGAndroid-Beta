package defpackage;

import android.content.Context;
import android.widget.LinearLayout;
import org.telegram.tgnet.TLRPC;
public final class hz2 extends LinearLayout {
    public final mf0 a;
    public final vva b;
    public final yxb c;
    public TLRPC.StickerSetCovered d;

    public hz2(Context context, yxb yxbVar) {
        super(context);
        this.c = yxbVar;
        mf0 mf0Var = new mf0(context);
        this.a = mf0Var;
        vva vvaVar = new vva(context);
        this.b = vvaVar;
        vvaVar.setTextSize(16);
        vvaVar.setTextColor(-1);
        setOrientation(0);
        addView(mf0Var, h3f.t(24, 24, 17, 17, 0, 17, 0));
        addView(vvaVar, h3f.t(-2, -2, 17, 0, 0, 12, 0));
    }
}

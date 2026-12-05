package defpackage;

import android.content.Context;
import android.widget.LinearLayout;
import org.telegram.tgnet.TLRPC;
public final class ny2 extends LinearLayout {
    public final bf0 a;
    public final gta b;
    public final hvb c;
    public TLRPC.StickerSetCovered d;

    public ny2(Context context, hvb hvbVar) {
        super(context);
        this.c = hvbVar;
        bf0 bf0Var = new bf0(context);
        this.a = bf0Var;
        gta gtaVar = new gta(context);
        this.b = gtaVar;
        gtaVar.setTextSize(16);
        gtaVar.setTextColor(-1);
        setOrientation(0);
        addView(bf0Var, j0f.t(24, 24, 17, 17, 0, 17, 0));
        addView(gtaVar, j0f.t(-2, -2, 17, 0, 0, 12, 0));
    }
}

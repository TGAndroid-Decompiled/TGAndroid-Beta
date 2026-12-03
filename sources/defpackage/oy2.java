package defpackage;

import android.content.Context;
import android.widget.LinearLayout;
import org.telegram.tgnet.TLRPC;
public final class oy2 extends LinearLayout {
    public final bf0 a;
    public final ura b;
    public final stb c;
    public TLRPC.StickerSetCovered d;

    public oy2(Context context, stb stbVar) {
        super(context);
        this.c = stbVar;
        bf0 bf0Var = new bf0(context);
        this.a = bf0Var;
        ura uraVar = new ura(context);
        this.b = uraVar;
        uraVar.setTextSize(16);
        uraVar.setTextColor(-1);
        setOrientation(0);
        addView(bf0Var, sye.t(24, 24, 17, 17, 0, 17, 0));
        addView(uraVar, sye.t(-2, -2, 17, 0, 0, 12, 0));
    }
}

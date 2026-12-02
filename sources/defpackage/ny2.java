package defpackage;

import android.content.Context;
import android.widget.LinearLayout;
import org.telegram.tgnet.TLRPC;
public final class ny2 extends LinearLayout {
    public final af0 a;
    public final ura b;
    public final stb c;
    public TLRPC.StickerSetCovered d;

    public ny2(Context context, stb stbVar) {
        super(context);
        this.c = stbVar;
        af0 af0Var = new af0(context);
        this.a = af0Var;
        ura uraVar = new ura(context);
        this.b = uraVar;
        uraVar.setTextSize(16);
        uraVar.setTextColor(-1);
        setOrientation(0);
        addView(af0Var, tye.t(24, 24, 17, 17, 0, 17, 0));
        addView(uraVar, tye.t(-2, -2, 17, 0, 0, 12, 0));
    }
}

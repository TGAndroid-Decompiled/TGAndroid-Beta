package defpackage;

import android.content.Context;
import android.widget.LinearLayout;
import org.telegram.tgnet.TLRPC;
public final class ny2 extends LinearLayout {
    public final af0 a;
    public final tra b;
    public final rtb c;
    public TLRPC.StickerSetCovered d;

    public ny2(Context context, rtb rtbVar) {
        super(context);
        this.c = rtbVar;
        af0 af0Var = new af0(context);
        this.a = af0Var;
        tra traVar = new tra(context);
        this.b = traVar;
        traVar.setTextSize(16);
        traVar.setTextColor(-1);
        setOrientation(0);
        addView(af0Var, sye.t(24, 24, 17, 17, 0, 17, 0));
        addView(traVar, sye.t(-2, -2, 17, 0, 0, 12, 0));
    }
}

package defpackage;

import android.content.Context;
import android.widget.LinearLayout;
import org.telegram.tgnet.TLRPC;
public final class m13 extends LinearLayout {
    public final yg0 a;
    public final q4b b;
    public final z6c c;
    public TLRPC.StickerSetCovered d;

    public m13(Context context, z6c z6cVar) {
        super(context);
        this.c = z6cVar;
        yg0 yg0Var = new yg0(context);
        this.a = yg0Var;
        q4b q4bVar = new q4b(context);
        this.b = q4bVar;
        q4bVar.setTextSize(16);
        q4bVar.setTextColor(-1);
        setOrientation(0);
        addView(yg0Var, eff.t(24, 24, 17, 17, 0, 17, 0));
        addView(q4bVar, eff.t(-2, -2, 17, 0, 0, 12, 0));
    }
}

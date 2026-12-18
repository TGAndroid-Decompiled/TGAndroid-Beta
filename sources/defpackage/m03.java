package defpackage;

import android.content.Context;
import android.widget.LinearLayout;
import org.telegram.tgnet.TLRPC;
public final class m03 extends LinearLayout {
    public final xf0 a;
    public final t3b b;
    public final f6c c;
    public TLRPC.StickerSetCovered d;

    public m03(Context context, f6c f6cVar) {
        super(context);
        this.c = f6cVar;
        xf0 xf0Var = new xf0(context);
        this.a = xf0Var;
        t3b t3bVar = new t3b(context);
        this.b = t3bVar;
        t3bVar.setTextSize(16);
        t3bVar.setTextColor(-1);
        setOrientation(0);
        addView(xf0Var, zdf.t(24, 24, 17, 17, 0, 17, 0));
        addView(t3bVar, zdf.t(-2, -2, 17, 0, 0, 12, 0));
    }
}

package defpackage;

import android.content.Context;
import android.widget.LinearLayout;
import org.telegram.tgnet.TLRPC;
public final class o13 extends LinearLayout {
    public final yg0 a;
    public final p5b b;
    public final h8c c;
    public TLRPC.StickerSetCovered d;

    public o13(Context context, h8c h8cVar) {
        super(context);
        this.c = h8cVar;
        yg0 yg0Var = new yg0(context);
        this.a = yg0Var;
        p5b p5bVar = new p5b(context);
        this.b = p5bVar;
        p5bVar.setTextSize(16);
        p5bVar.setTextColor(-1);
        setOrientation(0);
        addView(yg0Var, mgf.t(24, 24, 17, 17, 0, 17, 0));
        addView(p5bVar, mgf.t(-2, -2, 17, 0, 0, 12, 0));
    }
}

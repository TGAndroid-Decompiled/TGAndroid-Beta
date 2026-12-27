package defpackage;

import android.content.Context;
import android.widget.LinearLayout;
import org.telegram.tgnet.TLRPC;
public final class g13 extends LinearLayout {
    public final vg0 a;
    public final i5b b;
    public final krd c;
    public TLRPC.StickerSetCovered d;

    public g13(Context context, krd krdVar) {
        super(context);
        this.c = krdVar;
        vg0 vg0Var = new vg0(context);
        this.a = vg0Var;
        i5b i5bVar = new i5b(context);
        this.b = i5bVar;
        i5bVar.setTextSize(16);
        i5bVar.setTextColor(-1);
        setOrientation(0);
        addView(vg0Var, tzg.t(24, 24, 17, 17, 0, 17, 0));
        addView(i5bVar, tzg.t(-2, -2, 17, 0, 0, 12, 0));
    }
}

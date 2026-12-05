package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public final class ia1 extends FrameLayout implements evb {
    public final t19 a;
    public final l29 b;
    public TLRPC.Chat c;

    public ia1(Context context) {
        super(context);
        int i;
        int M;
        String M0 = ag6.M0(2131743035, null);
        l29 l29Var = new l29(context);
        this.b = l29Var;
        int ceil = (int) Math.ceil(l29Var.getPaint().measureText(M0));
        t19 t19Var = new t19(context, null);
        this.a = t19Var;
        t19Var.O0 = true;
        t19Var.G0 = true;
        if (ag6.a0) {
            i = pl.M(44.0f) + ceil;
        } else {
            i = 0;
        }
        if (ag6.a0) {
            M = 0;
        } else {
            M = pl.M(44.0f) + ceil;
        }
        t19Var.setPadding(i, 0, M, 0);
        t19Var.c0 = 0;
        t19Var.d0 = -pl.M(4.0f);
        addView(t19Var, j0f.c(-1.0f, -1));
        l29Var.setText(M0);
        l29Var.setTextSize(1, 14.0f);
        jwb.X(l29Var, lvb.Ji, null);
        l29Var.setProgressColor(lvb.w0(null, lvb.Ei, false));
        int i2 = lvb.Yl;
        int w0 = lvb.w0(null, i2, false);
        lvb.w0(null, lvb.Hi, false);
        l29Var.setBackground(dvb.e(w0, 16.0f));
        Drawable background = l29Var.getBackground();
        fwb M2 = jwb.M(i2);
        l29Var.setBackground(background);
        jwb.j(l29Var, background, M2, null, null);
        l29Var.setPadding(pl.M(14.0f), 0, pl.M(14.0f), 0);
        addView(l29Var, j0f.i(-2.0f, 28.0f, 8388661, 0.0f, 16.0f, 14.0f, 0.0f));
    }

    @Override
    public final void updateColors() {
        try {
            this.b.setProgressColor(lvb.w0(null, lvb.Ei, false));
            invalidate();
        } catch (Exception e) {
            ef4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}

package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public final class v91 extends FrameLayout implements ssb {
    public final qz8 a;
    public final j09 b;
    public TLRPC.Chat c;

    public v91(Context context) {
        super(context);
        int i;
        int M;
        String M0 = ue6.M0(2131743086, null);
        j09 j09Var = new j09(context);
        this.b = j09Var;
        int ceil = (int) Math.ceil(j09Var.getPaint().measureText(M0));
        qz8 qz8Var = new qz8(context, null);
        this.a = qz8Var;
        qz8Var.O0 = true;
        qz8Var.G0 = true;
        if (ue6.a0) {
            i = gl.M(44.0f) + ceil;
        } else {
            i = 0;
        }
        if (ue6.a0) {
            M = 0;
        } else {
            M = gl.M(44.0f) + ceil;
        }
        qz8Var.setPadding(i, 0, M, 0);
        qz8Var.c0 = 0;
        qz8Var.d0 = -gl.M(4.0f);
        addView(qz8Var, rxe.c(-1.0f, -1));
        j09Var.setText(M0);
        j09Var.setTextSize(1, 14.0f);
        xtb.X(j09Var, zsb.Ji, null);
        j09Var.setProgressColor(zsb.w0(null, zsb.Ei, false));
        int i2 = zsb.Yl;
        int w0 = zsb.w0(null, i2, false);
        zsb.w0(null, zsb.Hi, false);
        j09Var.setBackground(rsb.e(w0, 16.0f));
        Drawable background = j09Var.getBackground();
        ttb M2 = xtb.M(i2);
        j09Var.setBackground(background);
        xtb.j(j09Var, background, M2, null, null);
        j09Var.setPadding(gl.M(14.0f), 0, gl.M(14.0f), 0);
        addView(j09Var, rxe.i(-2.0f, 28.0f, 8388661, 0.0f, 16.0f, 14.0f, 0.0f));
    }

    @Override
    public final void updateColors() {
        try {
            this.b.setProgressColor(zsb.w0(null, zsb.Ei, false));
            invalidate();
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}

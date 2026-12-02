package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public final class v91 extends FrameLayout implements xsb {
    public final uz8 a;
    public final n09 b;
    public TLRPC.Chat c;

    public v91(Context context) {
        super(context);
        int i;
        int M;
        String M0 = ue6.M0(2131743081, null);
        n09 n09Var = new n09(context);
        this.b = n09Var;
        int ceil = (int) Math.ceil(n09Var.getPaint().measureText(M0));
        uz8 uz8Var = new uz8(context, null);
        this.a = uz8Var;
        uz8Var.O0 = true;
        uz8Var.G0 = true;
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
        uz8Var.setPadding(i, 0, M, 0);
        uz8Var.c0 = 0;
        uz8Var.d0 = -gl.M(4.0f);
        addView(uz8Var, vxe.c(-1.0f, -1));
        n09Var.setText(M0);
        n09Var.setTextSize(1, 14.0f);
        cub.X(n09Var, etb.Ji, null);
        n09Var.setProgressColor(etb.w0(null, etb.Ei, false));
        int i2 = etb.Yl;
        int w0 = etb.w0(null, i2, false);
        etb.w0(null, etb.Hi, false);
        n09Var.setBackground(wsb.e(w0, 16.0f));
        Drawable background = n09Var.getBackground();
        ytb M2 = cub.M(i2);
        n09Var.setBackground(background);
        cub.j(n09Var, background, M2, null, null);
        n09Var.setPadding(gl.M(14.0f), 0, gl.M(14.0f), 0);
        addView(n09Var, vxe.i(-2.0f, 28.0f, 8388661, 0.0f, 16.0f, 14.0f, 0.0f));
    }

    @Override
    public final void updateColors() {
        try {
            this.b.setProgressColor(etb.w0(null, etb.Ei, false));
            invalidate();
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}

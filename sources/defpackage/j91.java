package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public final class j91 extends FrameLayout implements hqb {
    public final hx8 a;
    public final ay8 b;
    public TLRPC.Chat c;

    public j91(Context context) {
        super(context);
        int i;
        int M;
        String M0 = sc6.M0(2131743086, null);
        ay8 ay8Var = new ay8(context);
        this.b = ay8Var;
        int ceil = (int) Math.ceil(ay8Var.getPaint().measureText(M0));
        hx8 hx8Var = new hx8(context, null);
        this.a = hx8Var;
        hx8Var.O0 = true;
        hx8Var.G0 = true;
        if (sc6.a0) {
            i = gl.M(44.0f) + ceil;
        } else {
            i = 0;
        }
        if (sc6.a0) {
            M = 0;
        } else {
            M = gl.M(44.0f) + ceil;
        }
        hx8Var.setPadding(i, 0, M, 0);
        hx8Var.c0 = 0;
        hx8Var.d0 = -gl.M(4.0f);
        addView(hx8Var, que.c(-1.0f, -1));
        ay8Var.setText(M0);
        ay8Var.setTextSize(1, 14.0f);
        nrb.X(ay8Var, pqb.Ji, null);
        ay8Var.setProgressColor(pqb.w0(null, pqb.Ei, false));
        int i2 = pqb.Yl;
        int w0 = pqb.w0(null, i2, false);
        pqb.w0(null, pqb.Hi, false);
        ay8Var.setBackground(gqb.e(w0, 16.0f));
        Drawable background = ay8Var.getBackground();
        jrb M2 = nrb.M(i2);
        ay8Var.setBackground(background);
        nrb.j(ay8Var, background, M2, null, null);
        ay8Var.setPadding(gl.M(14.0f), 0, gl.M(14.0f), 0);
        addView(ay8Var, que.i(-2.0f, 28.0f, 8388661, 0.0f, 16.0f, 14.0f, 0.0f));
    }

    @Override
    public final void updateColors() {
        try {
            this.b.setProgressColor(pqb.w0(null, pqb.Ei, false));
            invalidate();
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}

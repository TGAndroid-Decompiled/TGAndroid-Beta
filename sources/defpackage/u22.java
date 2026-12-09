package defpackage;

import android.content.Context;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
public final class u22 extends w22 {
    public TLRPC.User b;
    public TLRPC.TL_attachMenuBot c;
    public final f32 d;

    public u22(f32 f32Var, Context context) {
        super(context);
        this.d = f32Var;
        setWillNotDraw(false);
        setFocusable(true);
        setFocusableInTouchMode(true);
        iwb iwbVar = f32Var.a;
        y45 y45Var = new y45(context);
        y45Var.d = iwbVar;
        y45Var.U = true;
        TextView textView = y45Var.a;
        textView.setTextSize(1, 11.0f);
        textView.setPadding(bm.M(8.0f), 0, bm.M(8.0f), 0);
        y45Var.b.setVisibility(8);
        y45Var.b(false);
        lf0 lf0Var = new lf0(context);
        y45Var.c = lf0Var;
        y45Var.addView(lf0Var, k1f.d(24, 24.0f, 49, 0.0f, 4.0f, 0.0f, 0.0f));
        y45Var.x = nwb.w0(nwb.Rl, iwbVar);
        y45Var.s = nwb.w0(nwb.Pl, iwbVar);
        y45Var.w = nwb.w0(nwb.Ql, iwbVar);
        y45Var.a();
        this.a = y45Var;
        y45Var.getBackupImageView().a.h1 = new zn0((byte) 29);
        addView(this.a, k1f.c(-1.0f, -1));
    }

    public final void a(boolean z) {
        boolean z2;
        if (this.c != null && (-this.b.id) == this.d.f2) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.a.f(z2, z);
        ia9 y = this.a.getBackupImageView().getImageReceiver().y();
        if (z) {
            if (z2 && y != null) {
                y.G(0);
                y.L(-1);
                y.P(false, 0.0f);
                y.start();
            }
        } else if (y != null) {
            y.stop();
            y.P(false, 0.0f);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        a(false);
    }
}

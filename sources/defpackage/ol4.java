package defpackage;

import android.content.Context;
import android.graphics.drawable.ShapeDrawable;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class ol4 extends FrameLayout implements vxb {
    public final yxb a;
    public final mf0 b;
    public final TextView c;
    public lp2 d;
    public pl4 e;

    public ol4(Context context, yxb yxbVar) {
        super(context);
        this.a = yxbVar;
        mf0 mf0Var = new mf0(context);
        this.b = mf0Var;
        addView(mf0Var, h3f.c(30.0f, 30));
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTextSize(1, 14.0f);
        addView(textView, h3f.d(-2, -2.0f, 16, 36.0f, 0.0f, 14.0f, 0.0f));
        updateColors();
    }

    public void setData(pl4 pl4Var) {
        this.e = pl4Var;
        mf0 mf0Var = this.b;
        mf0Var.getImageReceiver().f();
        byte b = pl4Var.d;
        String str = pl4Var.c;
        TextView textView = this.c;
        yxb yxbVar = this.a;
        float f = 16.0f;
        if (b == 7) {
            lp2 J = cyb.J(bm.M(32.0f), 2131230998);
            this.d = J;
            int M = bm.M(16.0f);
            int M2 = bm.M(16.0f);
            J.e = M;
            J.f = M2;
            cyb.z1(this.d, cyb.u0(cyb.xi, yxbVar), false);
            cyb.z1(this.d, cyb.u0(cyb.Bi, yxbVar), true);
            mf0Var.setImageDrawable(this.d);
            textView.setText(str);
            return;
        }
        lp2 J2 = cyb.J(bm.M(32.0f), pl4Var.a);
        this.d = J2;
        int i = cyb.xi;
        cyb.z1(J2, cyb.u0(i, yxbVar), false);
        lp2 lp2Var = this.d;
        int i2 = cyb.Bi;
        cyb.z1(lp2Var, cyb.u0(i2, yxbVar), true);
        if (pl4Var.d == 4) {
            TLObject tLObject = pl4Var.f;
            if (tLObject instanceof TLRPC.User) {
                TLRPC.User user = (TLRPC.User) tLObject;
                if (dlc.h(dlc.t0).f().id == user.id) {
                    lp2 J3 = cyb.J(bm.M(32.0f), 2131231005);
                    int M3 = bm.M(16.0f);
                    int M4 = bm.M(16.0f);
                    J3.e = M3;
                    J3.f = M4;
                    cyb.z1(J3, cyb.u0(i, yxbVar), false);
                    cyb.z1(J3, cyb.u0(i2, yxbVar), true);
                    mf0Var.setImageDrawable(J3);
                } else {
                    mf0Var.getImageReceiver().q0(bm.M(16.0f));
                    mf0Var.getImageReceiver().U(user, this.d, null);
                }
            } else if (tLObject instanceof TLRPC.Chat) {
                TLRPC.Chat chat = (TLRPC.Chat) tLObject;
                ImageReceiver imageReceiver = mf0Var.getImageReceiver();
                if (bf2.Y(chat)) {
                    f = 10.0f;
                }
                imageReceiver.q0(bm.M(f));
                mf0Var.getImageReceiver().U(chat, this.d, null);
            }
        } else {
            mf0Var.setImageDrawable(this.d);
        }
        textView.setText(str);
    }

    @Override
    public final void updateColors() {
        pl4 pl4Var;
        boolean z = getBackground() instanceof ShapeDrawable;
        yxb yxbVar = this.a;
        if (z) {
            cyb.A1(cyb.u0(cyb.Li, yxbVar), getBackground());
            invalidate();
        } else {
            setBackground(cyb.Y(bm.M(28.0f), cyb.u0(cyb.Li, yxbVar)));
        }
        TextView textView = this.c;
        if (textView != null) {
            textView.setTextColor(cyb.u0(cyb.A6, yxbVar));
        }
        lp2 lp2Var = this.d;
        if (lp2Var != null && (pl4Var = this.e) != null) {
            if (pl4Var.d == 7) {
                cyb.z1(lp2Var, cyb.u0(cyb.xi, yxbVar), false);
                cyb.z1(this.d, cyb.u0(cyb.Bi, yxbVar), true);
                return;
            }
            cyb.z1(lp2Var, cyb.u0(cyb.xi, yxbVar), false);
            cyb.z1(this.d, cyb.u0(cyb.Bi, yxbVar), true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}

package defpackage;

import android.content.Context;
import android.graphics.drawable.ShapeDrawable;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class ml4 extends FrameLayout implements oxb {
    public final rxb a;
    public final mf0 b;
    public final TextView c;
    public lp2 d;
    public nl4 e;

    public ml4(Context context, rxb rxbVar) {
        super(context);
        this.a = rxbVar;
        mf0 mf0Var = new mf0(context);
        this.b = mf0Var;
        addView(mf0Var, x2f.c(30.0f, 30));
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTextSize(1, 14.0f);
        addView(textView, x2f.d(-2, -2.0f, 16, 36.0f, 0.0f, 14.0f, 0.0f));
        updateColors();
    }

    public void setData(nl4 nl4Var) {
        this.e = nl4Var;
        mf0 mf0Var = this.b;
        mf0Var.getImageReceiver().f();
        byte b = nl4Var.d;
        String str = nl4Var.c;
        TextView textView = this.c;
        rxb rxbVar = this.a;
        float f = 16.0f;
        if (b == 7) {
            lp2 J = vxb.J(bm.M(32.0f), 2131230998);
            this.d = J;
            int M = bm.M(16.0f);
            int M2 = bm.M(16.0f);
            J.e = M;
            J.f = M2;
            vxb.z1(this.d, vxb.u0(vxb.xi, rxbVar), false);
            vxb.z1(this.d, vxb.u0(vxb.Bi, rxbVar), true);
            mf0Var.setImageDrawable(this.d);
            textView.setText(str);
            return;
        }
        lp2 J2 = vxb.J(bm.M(32.0f), nl4Var.a);
        this.d = J2;
        int i = vxb.xi;
        vxb.z1(J2, vxb.u0(i, rxbVar), false);
        lp2 lp2Var = this.d;
        int i2 = vxb.Bi;
        vxb.z1(lp2Var, vxb.u0(i2, rxbVar), true);
        if (nl4Var.d == 4) {
            TLObject tLObject = nl4Var.f;
            if (tLObject instanceof TLRPC.User) {
                TLRPC.User user = (TLRPC.User) tLObject;
                if (wkc.h(wkc.t0).f().id == user.id) {
                    lp2 J3 = vxb.J(bm.M(32.0f), 2131231005);
                    int M3 = bm.M(16.0f);
                    int M4 = bm.M(16.0f);
                    J3.e = M3;
                    J3.f = M4;
                    vxb.z1(J3, vxb.u0(i, rxbVar), false);
                    vxb.z1(J3, vxb.u0(i2, rxbVar), true);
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
        nl4 nl4Var;
        boolean z = getBackground() instanceof ShapeDrawable;
        rxb rxbVar = this.a;
        if (z) {
            vxb.A1(vxb.u0(vxb.Li, rxbVar), getBackground());
            invalidate();
        } else {
            setBackground(vxb.Y(bm.M(28.0f), vxb.u0(vxb.Li, rxbVar)));
        }
        TextView textView = this.c;
        if (textView != null) {
            textView.setTextColor(vxb.u0(vxb.A6, rxbVar));
        }
        lp2 lp2Var = this.d;
        if (lp2Var != null && (nl4Var = this.e) != null) {
            if (nl4Var.d == 7) {
                vxb.z1(lp2Var, vxb.u0(vxb.xi, rxbVar), false);
                vxb.z1(this.d, vxb.u0(vxb.Bi, rxbVar), true);
                return;
            }
            vxb.z1(lp2Var, vxb.u0(vxb.xi, rxbVar), false);
            vxb.z1(this.d, vxb.u0(vxb.Bi, rxbVar), true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}

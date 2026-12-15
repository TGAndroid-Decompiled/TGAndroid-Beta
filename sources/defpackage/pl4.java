package defpackage;

import android.content.Context;
import android.graphics.drawable.ShapeDrawable;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class pl4 extends FrameLayout implements zxb {
    public final cyb a;
    public final mf0 b;
    public final TextView c;
    public lp2 d;
    public ql4 e;

    public pl4(Context context, cyb cybVar) {
        super(context);
        this.a = cybVar;
        mf0 mf0Var = new mf0(context);
        this.b = mf0Var;
        addView(mf0Var, l3f.c(30.0f, 30));
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTextSize(1, 14.0f);
        addView(textView, l3f.d(-2, -2.0f, 16, 36.0f, 0.0f, 14.0f, 0.0f));
        updateColors();
    }

    public void setData(ql4 ql4Var) {
        this.e = ql4Var;
        mf0 mf0Var = this.b;
        mf0Var.getImageReceiver().f();
        byte b = ql4Var.d;
        String str = ql4Var.c;
        TextView textView = this.c;
        cyb cybVar = this.a;
        float f = 16.0f;
        if (b == 7) {
            lp2 J = gyb.J(bm.M(32.0f), 2131230998);
            this.d = J;
            int M = bm.M(16.0f);
            int M2 = bm.M(16.0f);
            J.e = M;
            J.f = M2;
            gyb.z1(this.d, gyb.u0(gyb.xi, cybVar), false);
            gyb.z1(this.d, gyb.u0(gyb.Bi, cybVar), true);
            mf0Var.setImageDrawable(this.d);
            textView.setText(str);
            return;
        }
        lp2 J2 = gyb.J(bm.M(32.0f), ql4Var.a);
        this.d = J2;
        int i = gyb.xi;
        gyb.z1(J2, gyb.u0(i, cybVar), false);
        lp2 lp2Var = this.d;
        int i2 = gyb.Bi;
        gyb.z1(lp2Var, gyb.u0(i2, cybVar), true);
        if (ql4Var.d == 4) {
            TLObject tLObject = ql4Var.f;
            if (tLObject instanceof TLRPC.User) {
                TLRPC.User user = (TLRPC.User) tLObject;
                if (ilc.h(ilc.t0).f().id == user.id) {
                    lp2 J3 = gyb.J(bm.M(32.0f), 2131231005);
                    int M3 = bm.M(16.0f);
                    int M4 = bm.M(16.0f);
                    J3.e = M3;
                    J3.f = M4;
                    gyb.z1(J3, gyb.u0(i, cybVar), false);
                    gyb.z1(J3, gyb.u0(i2, cybVar), true);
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
        ql4 ql4Var;
        boolean z = getBackground() instanceof ShapeDrawable;
        cyb cybVar = this.a;
        if (z) {
            gyb.A1(gyb.u0(gyb.Li, cybVar), getBackground());
            invalidate();
        } else {
            setBackground(gyb.Y(bm.M(28.0f), gyb.u0(gyb.Li, cybVar)));
        }
        TextView textView = this.c;
        if (textView != null) {
            textView.setTextColor(gyb.u0(gyb.A6, cybVar));
        }
        lp2 lp2Var = this.d;
        if (lp2Var != null && (ql4Var = this.e) != null) {
            if (ql4Var.d == 7) {
                gyb.z1(lp2Var, gyb.u0(gyb.xi, cybVar), false);
                gyb.z1(this.d, gyb.u0(gyb.Bi, cybVar), true);
                return;
            }
            gyb.z1(lp2Var, gyb.u0(gyb.xi, cybVar), false);
            gyb.z1(this.d, gyb.u0(gyb.Bi, cybVar), true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}

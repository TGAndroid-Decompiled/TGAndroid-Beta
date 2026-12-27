package defpackage;

import android.content.Context;
import android.graphics.drawable.ShapeDrawable;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class dq4 extends FrameLayout implements hrd {
    public final krd a;
    public final vg0 b;
    public final TextView c;
    public kr2 d;
    public eq4 e;

    public dq4(Context context, krd krdVar) {
        super(context);
        this.a = krdVar;
        vg0 vg0Var = new vg0(context);
        this.b = vg0Var;
        addView(vg0Var, tzg.c(30.0f, 30));
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTextSize(1, 14.0f);
        addView(textView, tzg.d(-2, -2.0f, 16, 36.0f, 0.0f, 14.0f, 0.0f));
        updateColors();
    }

    public void setData(eq4 eq4Var) {
        this.e = eq4Var;
        vg0 vg0Var = this.b;
        vg0Var.getImageReceiver().f();
        byte b = eq4Var.d;
        String str = eq4Var.c;
        TextView textView = this.c;
        krd krdVar = this.a;
        float f = 16.0f;
        if (b == 7) {
            kr2 K = ord.K(an.M(32.0f), 2131230999);
            this.d = K;
            int M = an.M(16.0f);
            int M2 = an.M(16.0f);
            K.e = M;
            K.f = M2;
            ord.A1(this.d, ord.u0(ord.xi, krdVar), false);
            ord.A1(this.d, ord.u0(ord.Bi, krdVar), true);
            vg0Var.setImageDrawable(this.d);
            textView.setText(str);
            return;
        }
        kr2 K2 = ord.K(an.M(32.0f), eq4Var.a);
        this.d = K2;
        int i = ord.xi;
        ord.A1(K2, ord.u0(i, krdVar), false);
        kr2 kr2Var = this.d;
        int i2 = ord.Bi;
        ord.A1(kr2Var, ord.u0(i2, krdVar), true);
        if (eq4Var.d == 4) {
            TLObject tLObject = eq4Var.f;
            if (tLObject instanceof TLRPC.User) {
                TLRPC.User user = (TLRPC.User) tLObject;
                if (mfe.h(mfe.w0).f().id == user.id) {
                    kr2 K3 = ord.K(an.M(32.0f), 2131231006);
                    int M3 = an.M(16.0f);
                    int M4 = an.M(16.0f);
                    K3.e = M3;
                    K3.f = M4;
                    ord.A1(K3, ord.u0(i, krdVar), false);
                    ord.A1(K3, ord.u0(i2, krdVar), true);
                    vg0Var.setImageDrawable(K3);
                } else {
                    vg0Var.getImageReceiver().p0(an.M(16.0f));
                    vg0Var.getImageReceiver().T(user, this.d, null);
                }
            } else if (tLObject instanceof TLRPC.Chat) {
                TLRPC.Chat chat = (TLRPC.Chat) tLObject;
                ImageReceiver imageReceiver = vg0Var.getImageReceiver();
                if (yg2.Y(chat)) {
                    f = 10.0f;
                }
                imageReceiver.p0(an.M(f));
                vg0Var.getImageReceiver().T(chat, this.d, null);
            }
        } else {
            vg0Var.setImageDrawable(this.d);
        }
        textView.setText(str);
    }

    @Override
    public final void updateColors() {
        eq4 eq4Var;
        boolean z = getBackground() instanceof ShapeDrawable;
        krd krdVar = this.a;
        if (z) {
            ord.B1(ord.u0(ord.Li, krdVar), getBackground());
            invalidate();
        } else {
            setBackground(ord.Z(an.M(28.0f), ord.u0(ord.Li, krdVar)));
        }
        TextView textView = this.c;
        if (textView != null) {
            textView.setTextColor(ord.u0(ord.A6, krdVar));
        }
        kr2 kr2Var = this.d;
        if (kr2Var != null && (eq4Var = this.e) != null) {
            if (eq4Var.d == 7) {
                ord.A1(kr2Var, ord.u0(ord.xi, krdVar), false);
                ord.A1(this.d, ord.u0(ord.Bi, krdVar), true);
                return;
            }
            ord.A1(kr2Var, ord.u0(ord.xi, krdVar), false);
            ord.A1(this.d, ord.u0(ord.Bi, krdVar), true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}

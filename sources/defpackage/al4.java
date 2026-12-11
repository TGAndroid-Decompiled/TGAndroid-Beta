package defpackage;

import android.content.Context;
import android.graphics.drawable.ShapeDrawable;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class al4 extends FrameLayout implements bwb {
    public final ewb a;
    public final lf0 b;
    public final TextView c;
    public zo2 d;
    public bl4 e;

    public al4(Context context, ewb ewbVar) {
        super(context);
        this.a = ewbVar;
        lf0 lf0Var = new lf0(context);
        this.b = lf0Var;
        addView(lf0Var, b1f.c(30.0f, 30));
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTextSize(1, 14.0f);
        addView(textView, b1f.d(-2, -2.0f, 16, 36.0f, 0.0f, 14.0f, 0.0f));
        updateColors();
    }

    public void setData(bl4 bl4Var) {
        this.e = bl4Var;
        lf0 lf0Var = this.b;
        lf0Var.getImageReceiver().f();
        byte b = bl4Var.d;
        String str = bl4Var.c;
        TextView textView = this.c;
        ewb ewbVar = this.a;
        float f = 16.0f;
        if (b == 7) {
            zo2 M = jwb.M(am.M(32.0f), 2131230998);
            this.d = M;
            int M2 = am.M(16.0f);
            int M3 = am.M(16.0f);
            M.e = M2;
            M.f = M3;
            jwb.B1(this.d, jwb.w0(jwb.Di, ewbVar), false);
            jwb.B1(this.d, jwb.w0(jwb.Hi, ewbVar), true);
            lf0Var.setImageDrawable(this.d);
            textView.setText(str);
            return;
        }
        zo2 M4 = jwb.M(am.M(32.0f), bl4Var.a);
        this.d = M4;
        int i = jwb.Di;
        jwb.B1(M4, jwb.w0(i, ewbVar), false);
        zo2 zo2Var = this.d;
        int i2 = jwb.Hi;
        jwb.B1(zo2Var, jwb.w0(i2, ewbVar), true);
        if (bl4Var.d == 4) {
            TLObject tLObject = bl4Var.f;
            if (tLObject instanceof TLRPC.User) {
                TLRPC.User user = (TLRPC.User) tLObject;
                if (djc.h(djc.t0).f().id == user.id) {
                    zo2 M5 = jwb.M(am.M(32.0f), 2131231005);
                    int M6 = am.M(16.0f);
                    int M7 = am.M(16.0f);
                    M5.e = M6;
                    M5.f = M7;
                    jwb.B1(M5, jwb.w0(i, ewbVar), false);
                    jwb.B1(M5, jwb.w0(i2, ewbVar), true);
                    lf0Var.setImageDrawable(M5);
                } else {
                    lf0Var.getImageReceiver().q0(am.M(16.0f));
                    lf0Var.getImageReceiver().U(user, this.d, null);
                }
            } else if (tLObject instanceof TLRPC.Chat) {
                TLRPC.Chat chat = (TLRPC.Chat) tLObject;
                ImageReceiver imageReceiver = lf0Var.getImageReceiver();
                if (ve2.Y(chat)) {
                    f = 10.0f;
                }
                imageReceiver.q0(am.M(f));
                lf0Var.getImageReceiver().U(chat, this.d, null);
            }
        } else {
            lf0Var.setImageDrawable(this.d);
        }
        textView.setText(str);
    }

    @Override
    public final void updateColors() {
        bl4 bl4Var;
        boolean z = getBackground() instanceof ShapeDrawable;
        ewb ewbVar = this.a;
        if (z) {
            jwb.C1(jwb.w0(jwb.Ri, ewbVar), getBackground());
            invalidate();
        } else {
            setBackground(jwb.b0(am.M(28.0f), jwb.w0(jwb.Ri, ewbVar)));
        }
        TextView textView = this.c;
        if (textView != null) {
            textView.setTextColor(jwb.w0(jwb.G6, ewbVar));
        }
        zo2 zo2Var = this.d;
        if (zo2Var != null && (bl4Var = this.e) != null) {
            if (bl4Var.d == 7) {
                jwb.B1(zo2Var, jwb.w0(jwb.Di, ewbVar), false);
                jwb.B1(this.d, jwb.w0(jwb.Hi, ewbVar), true);
                return;
            }
            jwb.B1(zo2Var, jwb.w0(jwb.Di, ewbVar), false);
            jwb.B1(this.d, jwb.w0(jwb.Hi, ewbVar), true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}

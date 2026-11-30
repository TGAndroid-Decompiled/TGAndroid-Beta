package defpackage;

import android.content.Context;
import android.graphics.drawable.ShapeDrawable;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class si4 extends FrameLayout implements qrb {
    public final trb a;
    public final de0 b;
    public final TextView c;
    public jn2 d;
    public ti4 e;

    public si4(Context context, trb trbVar) {
        super(context);
        this.a = trbVar;
        de0 de0Var = new de0(context);
        this.b = de0Var;
        addView(de0Var, rwe.c(30.0f, 30));
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTextSize(1, 14.0f);
        addView(textView, rwe.d(-2, -2.0f, 16, 36.0f, 0.0f, 14.0f, 0.0f));
        updateColors();
    }

    public void setData(ti4 ti4Var) {
        this.e = ti4Var;
        de0 de0Var = this.b;
        de0Var.getImageReceiver().f();
        byte b = ti4Var.d;
        String str = ti4Var.c;
        TextView textView = this.c;
        trb trbVar = this.a;
        float f = 16.0f;
        if (b == 7) {
            jn2 M = xrb.M(hl.M(32.0f), 2131230998);
            this.d = M;
            int M2 = hl.M(16.0f);
            int M3 = hl.M(16.0f);
            M.e = M2;
            M.f = M3;
            xrb.z1(this.d, xrb.v0(xrb.Fi, trbVar), false);
            xrb.z1(this.d, xrb.v0(xrb.Ji, trbVar), true);
            de0Var.setImageDrawable(this.d);
            textView.setText(str);
            return;
        }
        jn2 M4 = xrb.M(hl.M(32.0f), ti4Var.a);
        this.d = M4;
        int i = xrb.Fi;
        xrb.z1(M4, xrb.v0(i, trbVar), false);
        jn2 jn2Var = this.d;
        int i2 = xrb.Ji;
        xrb.z1(jn2Var, xrb.v0(i2, trbVar), true);
        if (ti4Var.d == 4) {
            TLObject tLObject = ti4Var.f;
            if (tLObject instanceof TLRPC.User) {
                TLRPC.User user = (TLRPC.User) tLObject;
                if (wec.h(wec.t0).f().id == user.id) {
                    jn2 M5 = xrb.M(hl.M(32.0f), 2131231005);
                    int M6 = hl.M(16.0f);
                    int M7 = hl.M(16.0f);
                    M5.e = M6;
                    M5.f = M7;
                    xrb.z1(M5, xrb.v0(i, trbVar), false);
                    xrb.z1(M5, xrb.v0(i2, trbVar), true);
                    de0Var.setImageDrawable(M5);
                } else {
                    de0Var.getImageReceiver().q0(hl.M(16.0f));
                    de0Var.getImageReceiver().U(user, this.d, null);
                }
            } else if (tLObject instanceof TLRPC.Chat) {
                TLRPC.Chat chat = (TLRPC.Chat) tLObject;
                ImageReceiver imageReceiver = de0Var.getImageReceiver();
                if (gd2.Y(chat)) {
                    f = 10.0f;
                }
                imageReceiver.q0(hl.M(f));
                de0Var.getImageReceiver().U(chat, this.d, null);
            }
        } else {
            de0Var.setImageDrawable(this.d);
        }
        textView.setText(str);
    }

    @Override
    public final void updateColors() {
        ti4 ti4Var;
        boolean z = getBackground() instanceof ShapeDrawable;
        trb trbVar = this.a;
        if (z) {
            xrb.A1(xrb.v0(xrb.Ti, trbVar), getBackground());
            invalidate();
        } else {
            setBackground(xrb.b0(hl.M(28.0f), xrb.v0(xrb.Ti, trbVar)));
        }
        TextView textView = this.c;
        if (textView != null) {
            textView.setTextColor(xrb.v0(xrb.G6, trbVar));
        }
        jn2 jn2Var = this.d;
        if (jn2Var != null && (ti4Var = this.e) != null) {
            if (ti4Var.d == 7) {
                xrb.z1(jn2Var, xrb.v0(xrb.Fi, trbVar), false);
                xrb.z1(this.d, xrb.v0(xrb.Ji, trbVar), true);
                return;
            }
            xrb.z1(jn2Var, xrb.v0(xrb.Fi, trbVar), false);
            xrb.z1(this.d, xrb.v0(xrb.Ji, trbVar), true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}

package defpackage;

import android.content.Context;
import android.graphics.drawable.ShapeDrawable;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class jk4 extends FrameLayout implements ptb {
    public final stb a;
    public final af0 b;
    public final TextView c;
    public po2 d;
    public kk4 e;

    public jk4(Context context, stb stbVar) {
        super(context);
        this.a = stbVar;
        af0 af0Var = new af0(context);
        this.b = af0Var;
        addView(af0Var, tye.c(30.0f, 30));
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTextSize(1, 14.0f);
        addView(textView, tye.d(-2, -2.0f, 16, 36.0f, 0.0f, 14.0f, 0.0f));
        updateColors();
    }

    public void setData(kk4 kk4Var) {
        this.e = kk4Var;
        af0 af0Var = this.b;
        af0Var.getImageReceiver().f();
        byte b = kk4Var.d;
        String str = kk4Var.c;
        TextView textView = this.c;
        stb stbVar = this.a;
        float f = 16.0f;
        if (b == 7) {
            po2 M = xtb.M(ol.M(32.0f), 2131230998);
            this.d = M;
            int M2 = ol.M(16.0f);
            int M3 = ol.M(16.0f);
            M.e = M2;
            M.f = M3;
            xtb.z1(this.d, xtb.v0(xtb.Fi, stbVar), false);
            xtb.z1(this.d, xtb.v0(xtb.Ji, stbVar), true);
            af0Var.setImageDrawable(this.d);
            textView.setText(str);
            return;
        }
        po2 M4 = xtb.M(ol.M(32.0f), kk4Var.a);
        this.d = M4;
        int i = xtb.Fi;
        xtb.z1(M4, xtb.v0(i, stbVar), false);
        po2 po2Var = this.d;
        int i2 = xtb.Ji;
        xtb.z1(po2Var, xtb.v0(i2, stbVar), true);
        if (kk4Var.d == 4) {
            TLObject tLObject = kk4Var.f;
            if (tLObject instanceof TLRPC.User) {
                TLRPC.User user = (TLRPC.User) tLObject;
                if (ygc.h(ygc.t0).f().id == user.id) {
                    po2 M5 = xtb.M(ol.M(32.0f), 2131231005);
                    int M6 = ol.M(16.0f);
                    int M7 = ol.M(16.0f);
                    M5.e = M6;
                    M5.f = M7;
                    xtb.z1(M5, xtb.v0(i, stbVar), false);
                    xtb.z1(M5, xtb.v0(i2, stbVar), true);
                    af0Var.setImageDrawable(M5);
                } else {
                    af0Var.getImageReceiver().q0(ol.M(16.0f));
                    af0Var.getImageReceiver().U(user, this.d, null);
                }
            } else if (tLObject instanceof TLRPC.Chat) {
                TLRPC.Chat chat = (TLRPC.Chat) tLObject;
                ImageReceiver imageReceiver = af0Var.getImageReceiver();
                if (ne2.Y(chat)) {
                    f = 10.0f;
                }
                imageReceiver.q0(ol.M(f));
                af0Var.getImageReceiver().U(chat, this.d, null);
            }
        } else {
            af0Var.setImageDrawable(this.d);
        }
        textView.setText(str);
    }

    @Override
    public final void updateColors() {
        kk4 kk4Var;
        boolean z = getBackground() instanceof ShapeDrawable;
        stb stbVar = this.a;
        if (z) {
            xtb.A1(xtb.v0(xtb.Ti, stbVar), getBackground());
            invalidate();
        } else {
            setBackground(xtb.b0(ol.M(28.0f), xtb.v0(xtb.Ti, stbVar)));
        }
        TextView textView = this.c;
        if (textView != null) {
            textView.setTextColor(xtb.v0(xtb.G6, stbVar));
        }
        po2 po2Var = this.d;
        if (po2Var != null && (kk4Var = this.e) != null) {
            if (kk4Var.d == 7) {
                xtb.z1(po2Var, xtb.v0(xtb.Fi, stbVar), false);
                xtb.z1(this.d, xtb.v0(xtb.Ji, stbVar), true);
                return;
            }
            xtb.z1(po2Var, xtb.v0(xtb.Fi, stbVar), false);
            xtb.z1(this.d, xtb.v0(xtb.Ji, stbVar), true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}

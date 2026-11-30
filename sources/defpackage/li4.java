package defpackage;

import android.content.Context;
import android.graphics.drawable.ShapeDrawable;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class li4 extends FrameLayout implements hqb {
    public final kqb a;
    public final de0 b;
    public final TextView c;
    public in2 d;
    public mi4 e;

    public li4(Context context, kqb kqbVar) {
        super(context);
        this.a = kqbVar;
        de0 de0Var = new de0(context);
        this.b = de0Var;
        addView(de0Var, que.c(30.0f, 30));
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTextSize(1, 14.0f);
        addView(textView, que.d(-2, -2.0f, 16, 36.0f, 0.0f, 14.0f, 0.0f));
        updateColors();
    }

    public void setData(mi4 mi4Var) {
        this.e = mi4Var;
        de0 de0Var = this.b;
        de0Var.getImageReceiver().f();
        byte b = mi4Var.d;
        String str = mi4Var.c;
        TextView textView = this.c;
        kqb kqbVar = this.a;
        float f = 16.0f;
        if (b == 7) {
            in2 M = pqb.M(gl.M(32.0f), 2131230998);
            this.d = M;
            int M2 = gl.M(16.0f);
            int M3 = gl.M(16.0f);
            M.e = M2;
            M.f = M3;
            pqb.z1(this.d, pqb.v0(pqb.Fi, kqbVar), false);
            pqb.z1(this.d, pqb.v0(pqb.Ji, kqbVar), true);
            de0Var.setImageDrawable(this.d);
            textView.setText(str);
            return;
        }
        in2 M4 = pqb.M(gl.M(32.0f), mi4Var.a);
        this.d = M4;
        int i = pqb.Fi;
        pqb.z1(M4, pqb.v0(i, kqbVar), false);
        in2 in2Var = this.d;
        int i2 = pqb.Ji;
        pqb.z1(in2Var, pqb.v0(i2, kqbVar), true);
        if (mi4Var.d == 4) {
            TLObject tLObject = mi4Var.f;
            if (tLObject instanceof TLRPC.User) {
                TLRPC.User user = (TLRPC.User) tLObject;
                if (pdc.h(pdc.t0).f().id == user.id) {
                    in2 M5 = pqb.M(gl.M(32.0f), 2131231005);
                    int M6 = gl.M(16.0f);
                    int M7 = gl.M(16.0f);
                    M5.e = M6;
                    M5.f = M7;
                    pqb.z1(M5, pqb.v0(i, kqbVar), false);
                    pqb.z1(M5, pqb.v0(i2, kqbVar), true);
                    de0Var.setImageDrawable(M5);
                } else {
                    de0Var.getImageReceiver().q0(gl.M(16.0f));
                    de0Var.getImageReceiver().U(user, this.d, null);
                }
            } else if (tLObject instanceof TLRPC.Chat) {
                TLRPC.Chat chat = (TLRPC.Chat) tLObject;
                ImageReceiver imageReceiver = de0Var.getImageReceiver();
                if (fd2.Y(chat)) {
                    f = 10.0f;
                }
                imageReceiver.q0(gl.M(f));
                de0Var.getImageReceiver().U(chat, this.d, null);
            }
        } else {
            de0Var.setImageDrawable(this.d);
        }
        textView.setText(str);
    }

    @Override
    public final void updateColors() {
        mi4 mi4Var;
        boolean z = getBackground() instanceof ShapeDrawable;
        kqb kqbVar = this.a;
        if (z) {
            pqb.A1(pqb.v0(pqb.Ti, kqbVar), getBackground());
            invalidate();
        } else {
            setBackground(pqb.b0(gl.M(28.0f), pqb.v0(pqb.Ti, kqbVar)));
        }
        TextView textView = this.c;
        if (textView != null) {
            textView.setTextColor(pqb.v0(pqb.G6, kqbVar));
        }
        in2 in2Var = this.d;
        if (in2Var != null && (mi4Var = this.e) != null) {
            if (mi4Var.d == 7) {
                pqb.z1(in2Var, pqb.v0(pqb.Fi, kqbVar), false);
                pqb.z1(this.d, pqb.v0(pqb.Ji, kqbVar), true);
                return;
            }
            pqb.z1(in2Var, pqb.v0(pqb.Fi, kqbVar), false);
            pqb.z1(this.d, pqb.v0(pqb.Ji, kqbVar), true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}

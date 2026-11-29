package defpackage;

import android.content.Context;
import android.graphics.drawable.ShapeDrawable;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class ui4 extends FrameLayout implements tqb {
    public final wqb a;
    public final df0 b;
    public final TextView c;
    public go2 d;
    public vi4 e;

    public ui4(Context context, wqb wqbVar) {
        super(context);
        this.a = wqbVar;
        df0 df0Var = new df0(context);
        this.b = df0Var;
        addView(df0Var, dve.c(30.0f, 30));
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTextSize(1, 14.0f);
        addView(textView, dve.d(-2, -2.0f, 16, 36.0f, 0.0f, 14.0f, 0.0f));
        updateColors();
    }

    public void setData(vi4 vi4Var) {
        this.e = vi4Var;
        df0 df0Var = this.b;
        df0Var.getImageReceiver().f();
        byte b = vi4Var.d;
        String str = vi4Var.c;
        TextView textView = this.c;
        wqb wqbVar = this.a;
        float f = 16.0f;
        if (b == 7) {
            go2 M = brb.M(hm.L(32.0f), 2131230996);
            this.d = M;
            int L = hm.L(16.0f);
            int L2 = hm.L(16.0f);
            M.e = L;
            M.f = L2;
            brb.z1(this.d, brb.v0(brb.Fi, wqbVar), false);
            brb.z1(this.d, brb.v0(brb.Ji, wqbVar), true);
            df0Var.setImageDrawable(this.d);
            textView.setText(str);
            return;
        }
        go2 M2 = brb.M(hm.L(32.0f), vi4Var.a);
        this.d = M2;
        int i = brb.Fi;
        brb.z1(M2, brb.v0(i, wqbVar), false);
        go2 go2Var = this.d;
        int i2 = brb.Ji;
        brb.z1(go2Var, brb.v0(i2, wqbVar), true);
        if (vi4Var.d == 4) {
            TLObject tLObject = vi4Var.f;
            if (tLObject instanceof TLRPC.User) {
                TLRPC.User user = (TLRPC.User) tLObject;
                if (aec.h(aec.t0).f().id == user.id) {
                    go2 M3 = brb.M(hm.L(32.0f), 2131231003);
                    int L3 = hm.L(16.0f);
                    int L4 = hm.L(16.0f);
                    M3.e = L3;
                    M3.f = L4;
                    brb.z1(M3, brb.v0(i, wqbVar), false);
                    brb.z1(M3, brb.v0(i2, wqbVar), true);
                    df0Var.setImageDrawable(M3);
                } else {
                    df0Var.getImageReceiver().q0(hm.L(16.0f));
                    df0Var.getImageReceiver().U(user, this.d, null);
                }
            } else if (tLObject instanceof TLRPC.Chat) {
                TLRPC.Chat chat = (TLRPC.Chat) tLObject;
                ImageReceiver imageReceiver = df0Var.getImageReceiver();
                if (de2.Y(chat)) {
                    f = 10.0f;
                }
                imageReceiver.q0(hm.L(f));
                df0Var.getImageReceiver().U(chat, this.d, null);
            }
        } else {
            df0Var.setImageDrawable(this.d);
        }
        textView.setText(str);
    }

    @Override
    public final void updateColors() {
        vi4 vi4Var;
        boolean z = getBackground() instanceof ShapeDrawable;
        wqb wqbVar = this.a;
        if (z) {
            brb.A1(brb.v0(brb.Ti, wqbVar), getBackground());
            invalidate();
        } else {
            setBackground(brb.b0(hm.L(28.0f), brb.v0(brb.Ti, wqbVar)));
        }
        TextView textView = this.c;
        if (textView != null) {
            textView.setTextColor(brb.v0(brb.G6, wqbVar));
        }
        go2 go2Var = this.d;
        if (go2Var != null && (vi4Var = this.e) != null) {
            if (vi4Var.d == 7) {
                brb.z1(go2Var, brb.v0(brb.Fi, wqbVar), false);
                brb.z1(this.d, brb.v0(brb.Ji, wqbVar), true);
                return;
            }
            brb.z1(go2Var, brb.v0(brb.Fi, wqbVar), false);
            brb.z1(this.d, brb.v0(brb.Ji, wqbVar), true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}

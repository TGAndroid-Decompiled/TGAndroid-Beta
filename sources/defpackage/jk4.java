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
    public final bf0 b;
    public final TextView c;
    public qo2 d;
    public kk4 e;

    public jk4(Context context, stb stbVar) {
        super(context);
        this.a = stbVar;
        bf0 bf0Var = new bf0(context);
        this.b = bf0Var;
        addView(bf0Var, sye.c(30.0f, 30));
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTextSize(1, 14.0f);
        addView(textView, sye.d(-2, -2.0f, 16, 36.0f, 0.0f, 14.0f, 0.0f));
        updateColors();
    }

    public void setData(kk4 kk4Var) {
        this.e = kk4Var;
        bf0 bf0Var = this.b;
        bf0Var.getImageReceiver().f();
        byte b = kk4Var.d;
        String str = kk4Var.c;
        TextView textView = this.c;
        stb stbVar = this.a;
        float f = 16.0f;
        if (b == 7) {
            qo2 M = wtb.M(pl.M(32.0f), 2131230998);
            this.d = M;
            int M2 = pl.M(16.0f);
            int M3 = pl.M(16.0f);
            M.e = M2;
            M.f = M3;
            wtb.z1(this.d, wtb.v0(wtb.Fi, stbVar), false);
            wtb.z1(this.d, wtb.v0(wtb.Ji, stbVar), true);
            bf0Var.setImageDrawable(this.d);
            textView.setText(str);
            return;
        }
        qo2 M4 = wtb.M(pl.M(32.0f), kk4Var.a);
        this.d = M4;
        int i = wtb.Fi;
        wtb.z1(M4, wtb.v0(i, stbVar), false);
        qo2 qo2Var = this.d;
        int i2 = wtb.Ji;
        wtb.z1(qo2Var, wtb.v0(i2, stbVar), true);
        if (kk4Var.d == 4) {
            TLObject tLObject = kk4Var.f;
            if (tLObject instanceof TLRPC.User) {
                TLRPC.User user = (TLRPC.User) tLObject;
                if (ygc.h(ygc.t0).f().id == user.id) {
                    qo2 M5 = wtb.M(pl.M(32.0f), 2131231005);
                    int M6 = pl.M(16.0f);
                    int M7 = pl.M(16.0f);
                    M5.e = M6;
                    M5.f = M7;
                    wtb.z1(M5, wtb.v0(i, stbVar), false);
                    wtb.z1(M5, wtb.v0(i2, stbVar), true);
                    bf0Var.setImageDrawable(M5);
                } else {
                    bf0Var.getImageReceiver().q0(pl.M(16.0f));
                    bf0Var.getImageReceiver().U(user, this.d, null);
                }
            } else if (tLObject instanceof TLRPC.Chat) {
                TLRPC.Chat chat = (TLRPC.Chat) tLObject;
                ImageReceiver imageReceiver = bf0Var.getImageReceiver();
                if (oe2.Y(chat)) {
                    f = 10.0f;
                }
                imageReceiver.q0(pl.M(f));
                bf0Var.getImageReceiver().U(chat, this.d, null);
            }
        } else {
            bf0Var.setImageDrawable(this.d);
        }
        textView.setText(str);
    }

    @Override
    public final void updateColors() {
        kk4 kk4Var;
        boolean z = getBackground() instanceof ShapeDrawable;
        stb stbVar = this.a;
        if (z) {
            wtb.A1(wtb.v0(wtb.Ti, stbVar), getBackground());
            invalidate();
        } else {
            setBackground(wtb.b0(pl.M(28.0f), wtb.v0(wtb.Ti, stbVar)));
        }
        TextView textView = this.c;
        if (textView != null) {
            textView.setTextColor(wtb.v0(wtb.G6, stbVar));
        }
        qo2 qo2Var = this.d;
        if (qo2Var != null && (kk4Var = this.e) != null) {
            if (kk4Var.d == 7) {
                wtb.z1(qo2Var, wtb.v0(wtb.Fi, stbVar), false);
                wtb.z1(this.d, wtb.v0(wtb.Ji, stbVar), true);
                return;
            }
            wtb.z1(qo2Var, wtb.v0(wtb.Fi, stbVar), false);
            wtb.z1(this.d, wtb.v0(wtb.Ji, stbVar), true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}

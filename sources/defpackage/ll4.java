package defpackage;

import android.content.Context;
import android.graphics.drawable.ShapeDrawable;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class ll4 extends FrameLayout implements h0c {
    public final k0c a;
    public final mf0 b;
    public final TextView c;
    public jp2 d;
    public ml4 e;

    public ll4(Context context, k0c k0cVar) {
        super(context);
        this.a = k0cVar;
        mf0 mf0Var = new mf0(context);
        this.b = mf0Var;
        addView(mf0Var, n6f.c(30.0f, 30));
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTextSize(1, 14.0f);
        addView(textView, n6f.d(-2, -2.0f, 16, 36.0f, 0.0f, 14.0f, 0.0f));
        updateColors();
    }

    public void setData(ml4 ml4Var) {
        this.e = ml4Var;
        mf0 mf0Var = this.b;
        mf0Var.getImageReceiver().f();
        byte b = ml4Var.d;
        String str = ml4Var.c;
        TextView textView = this.c;
        k0c k0cVar = this.a;
        float f = 16.0f;
        if (b == 7) {
            jp2 K = p0c.K(bm.M(32.0f), 2131230998);
            this.d = K;
            int M = bm.M(16.0f);
            int M2 = bm.M(16.0f);
            K.e = M;
            K.f = M2;
            p0c.z1(this.d, p0c.u0(p0c.xi, k0cVar), false);
            p0c.z1(this.d, p0c.u0(p0c.Bi, k0cVar), true);
            mf0Var.setImageDrawable(this.d);
            textView.setText(str);
            return;
        }
        jp2 K2 = p0c.K(bm.M(32.0f), ml4Var.a);
        this.d = K2;
        int i = p0c.xi;
        p0c.z1(K2, p0c.u0(i, k0cVar), false);
        jp2 jp2Var = this.d;
        int i2 = p0c.Bi;
        p0c.z1(jp2Var, p0c.u0(i2, k0cVar), true);
        if (ml4Var.d == 4) {
            TLObject tLObject = ml4Var.f;
            if (tLObject instanceof TLRPC.User) {
                TLRPC.User user = (TLRPC.User) tLObject;
                if (znc.h(znc.t0).f().id == user.id) {
                    jp2 K3 = p0c.K(bm.M(32.0f), 2131231005);
                    int M3 = bm.M(16.0f);
                    int M4 = bm.M(16.0f);
                    K3.e = M3;
                    K3.f = M4;
                    p0c.z1(K3, p0c.u0(i, k0cVar), false);
                    p0c.z1(K3, p0c.u0(i2, k0cVar), true);
                    mf0Var.setImageDrawable(K3);
                } else {
                    mf0Var.getImageReceiver().o0(bm.M(16.0f));
                    mf0Var.getImageReceiver().S(user, this.d, null);
                }
            } else if (tLObject instanceof TLRPC.Chat) {
                TLRPC.Chat chat = (TLRPC.Chat) tLObject;
                ImageReceiver imageReceiver = mf0Var.getImageReceiver();
                if (bf2.Y(chat)) {
                    f = 10.0f;
                }
                imageReceiver.o0(bm.M(f));
                mf0Var.getImageReceiver().S(chat, this.d, null);
            }
        } else {
            mf0Var.setImageDrawable(this.d);
        }
        textView.setText(str);
    }

    @Override
    public final void updateColors() {
        ml4 ml4Var;
        boolean z = getBackground() instanceof ShapeDrawable;
        k0c k0cVar = this.a;
        if (z) {
            p0c.A1(p0c.u0(p0c.Li, k0cVar), getBackground());
            invalidate();
        } else {
            setBackground(p0c.Z(bm.M(28.0f), p0c.u0(p0c.Li, k0cVar)));
        }
        TextView textView = this.c;
        if (textView != null) {
            textView.setTextColor(p0c.u0(p0c.A6, k0cVar));
        }
        jp2 jp2Var = this.d;
        if (jp2Var != null && (ml4Var = this.e) != null) {
            if (ml4Var.d == 7) {
                p0c.z1(jp2Var, p0c.u0(p0c.xi, k0cVar), false);
                p0c.z1(this.d, p0c.u0(p0c.Bi, k0cVar), true);
                return;
            }
            p0c.z1(jp2Var, p0c.u0(p0c.xi, k0cVar), false);
            p0c.z1(this.d, p0c.u0(p0c.Bi, k0cVar), true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}

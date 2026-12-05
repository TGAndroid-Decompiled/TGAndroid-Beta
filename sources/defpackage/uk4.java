package defpackage;

import android.content.Context;
import android.graphics.drawable.ShapeDrawable;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class uk4 extends FrameLayout implements evb {
    public final hvb a;
    public final bf0 b;
    public final TextView c;
    public qo2 d;
    public vk4 e;

    public uk4(Context context, hvb hvbVar) {
        super(context);
        this.a = hvbVar;
        bf0 bf0Var = new bf0(context);
        this.b = bf0Var;
        addView(bf0Var, j0f.c(30.0f, 30));
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTextSize(1, 14.0f);
        addView(textView, j0f.d(-2, -2.0f, 16, 36.0f, 0.0f, 14.0f, 0.0f));
        updateColors();
    }

    public void setData(vk4 vk4Var) {
        this.e = vk4Var;
        bf0 bf0Var = this.b;
        bf0Var.getImageReceiver().f();
        byte b = vk4Var.d;
        String str = vk4Var.c;
        TextView textView = this.c;
        hvb hvbVar = this.a;
        float f = 16.0f;
        if (b == 7) {
            qo2 M = lvb.M(pl.M(32.0f), 2131230998);
            this.d = M;
            int M2 = pl.M(16.0f);
            int M3 = pl.M(16.0f);
            M.e = M2;
            M.f = M3;
            lvb.z1(this.d, lvb.v0(lvb.Fi, hvbVar), false);
            lvb.z1(this.d, lvb.v0(lvb.Ji, hvbVar), true);
            bf0Var.setImageDrawable(this.d);
            textView.setText(str);
            return;
        }
        qo2 M4 = lvb.M(pl.M(32.0f), vk4Var.a);
        this.d = M4;
        int i = lvb.Fi;
        lvb.z1(M4, lvb.v0(i, hvbVar), false);
        qo2 qo2Var = this.d;
        int i2 = lvb.Ji;
        lvb.z1(qo2Var, lvb.v0(i2, hvbVar), true);
        if (vk4Var.d == 4) {
            TLObject tLObject = vk4Var.f;
            if (tLObject instanceof TLRPC.User) {
                TLRPC.User user = (TLRPC.User) tLObject;
                if (nic.h(nic.t0).f().id == user.id) {
                    qo2 M5 = lvb.M(pl.M(32.0f), 2131231005);
                    int M6 = pl.M(16.0f);
                    int M7 = pl.M(16.0f);
                    M5.e = M6;
                    M5.f = M7;
                    lvb.z1(M5, lvb.v0(i, hvbVar), false);
                    lvb.z1(M5, lvb.v0(i2, hvbVar), true);
                    bf0Var.setImageDrawable(M5);
                } else {
                    bf0Var.getImageReceiver().q0(pl.M(16.0f));
                    bf0Var.getImageReceiver().U(user, this.d, null);
                }
            } else if (tLObject instanceof TLRPC.Chat) {
                TLRPC.Chat chat = (TLRPC.Chat) tLObject;
                ImageReceiver imageReceiver = bf0Var.getImageReceiver();
                if (ne2.Y(chat)) {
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
        vk4 vk4Var;
        boolean z = getBackground() instanceof ShapeDrawable;
        hvb hvbVar = this.a;
        if (z) {
            lvb.A1(lvb.v0(lvb.Ti, hvbVar), getBackground());
            invalidate();
        } else {
            setBackground(lvb.b0(pl.M(28.0f), lvb.v0(lvb.Ti, hvbVar)));
        }
        TextView textView = this.c;
        if (textView != null) {
            textView.setTextColor(lvb.v0(lvb.G6, hvbVar));
        }
        qo2 qo2Var = this.d;
        if (qo2Var != null && (vk4Var = this.e) != null) {
            if (vk4Var.d == 7) {
                lvb.z1(qo2Var, lvb.v0(lvb.Fi, hvbVar), false);
                lvb.z1(this.d, lvb.v0(lvb.Ji, hvbVar), true);
                return;
            }
            lvb.z1(qo2Var, lvb.v0(lvb.Fi, hvbVar), false);
            lvb.z1(this.d, lvb.v0(lvb.Ji, hvbVar), true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}

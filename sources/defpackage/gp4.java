package defpackage;

import android.content.Context;
import android.graphics.drawable.ShapeDrawable;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class gp4 extends FrameLayout implements c6c {
    public final f6c a;
    public final xf0 b;
    public final TextView c;
    public pq2 d;
    public hp4 e;

    public gp4(Context context, f6c f6cVar) {
        super(context);
        this.a = f6cVar;
        xf0 xf0Var = new xf0(context);
        this.b = xf0Var;
        addView(xf0Var, zdf.c(30.0f, 30));
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTextSize(1, 14.0f);
        addView(textView, zdf.d(-2, -2.0f, 16, 36.0f, 0.0f, 14.0f, 0.0f));
        updateColors();
    }

    public void setData(hp4 hp4Var) {
        this.e = hp4Var;
        xf0 xf0Var = this.b;
        xf0Var.getImageReceiver().f();
        byte b = hp4Var.d;
        String str = hp4Var.c;
        TextView textView = this.c;
        f6c f6cVar = this.a;
        float f = 16.0f;
        if (b == 7) {
            pq2 J = j6c.J(cm.M(32.0f), 2131230998);
            this.d = J;
            int M = cm.M(16.0f);
            int M2 = cm.M(16.0f);
            J.e = M;
            J.f = M2;
            j6c.z1(this.d, j6c.u0(j6c.xi, f6cVar), false);
            j6c.z1(this.d, j6c.u0(j6c.Bi, f6cVar), true);
            xf0Var.setImageDrawable(this.d);
            textView.setText(str);
            return;
        }
        pq2 J2 = j6c.J(cm.M(32.0f), hp4Var.a);
        this.d = J2;
        int i = j6c.xi;
        j6c.z1(J2, j6c.u0(i, f6cVar), false);
        pq2 pq2Var = this.d;
        int i2 = j6c.Bi;
        j6c.z1(pq2Var, j6c.u0(i2, f6cVar), true);
        if (hp4Var.d == 4) {
            TLObject tLObject = hp4Var.f;
            if (tLObject instanceof TLRPC.User) {
                TLRPC.User user = (TLRPC.User) tLObject;
                if (ztc.h(ztc.w0).f().id == user.id) {
                    pq2 J3 = j6c.J(cm.M(32.0f), 2131231005);
                    int M3 = cm.M(16.0f);
                    int M4 = cm.M(16.0f);
                    J3.e = M3;
                    J3.f = M4;
                    j6c.z1(J3, j6c.u0(i, f6cVar), false);
                    j6c.z1(J3, j6c.u0(i2, f6cVar), true);
                    xf0Var.setImageDrawable(J3);
                } else {
                    xf0Var.getImageReceiver().p0(cm.M(16.0f));
                    xf0Var.getImageReceiver().T(user, this.d, null);
                }
            } else if (tLObject instanceof TLRPC.Chat) {
                TLRPC.Chat chat = (TLRPC.Chat) tLObject;
                ImageReceiver imageReceiver = xf0Var.getImageReceiver();
                if (dg2.Y(chat)) {
                    f = 10.0f;
                }
                imageReceiver.p0(cm.M(f));
                xf0Var.getImageReceiver().T(chat, this.d, null);
            }
        } else {
            xf0Var.setImageDrawable(this.d);
        }
        textView.setText(str);
    }

    @Override
    public final void updateColors() {
        hp4 hp4Var;
        boolean z = getBackground() instanceof ShapeDrawable;
        f6c f6cVar = this.a;
        if (z) {
            j6c.A1(j6c.u0(j6c.Li, f6cVar), getBackground());
            invalidate();
        } else {
            setBackground(j6c.Y(cm.M(28.0f), j6c.u0(j6c.Li, f6cVar)));
        }
        TextView textView = this.c;
        if (textView != null) {
            textView.setTextColor(j6c.u0(j6c.A6, f6cVar));
        }
        pq2 pq2Var = this.d;
        if (pq2Var != null && (hp4Var = this.e) != null) {
            if (hp4Var.d == 7) {
                j6c.z1(pq2Var, j6c.u0(j6c.xi, f6cVar), false);
                j6c.z1(this.d, j6c.u0(j6c.Bi, f6cVar), true);
                return;
            }
            j6c.z1(pq2Var, j6c.u0(j6c.xi, f6cVar), false);
            j6c.z1(this.d, j6c.u0(j6c.Bi, f6cVar), true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}

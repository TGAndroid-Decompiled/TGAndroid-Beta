package defpackage;

import android.content.Context;
import android.graphics.drawable.ShapeDrawable;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class pj4 extends FrameLayout implements vsb {
    public final ysb a;
    public final ne0 b;
    public final TextView c;
    public co2 d;
    public qj4 e;

    public pj4(Context context, ysb ysbVar) {
        super(context);
        this.a = ysbVar;
        ne0 ne0Var = new ne0(context);
        this.b = ne0Var;
        addView(ne0Var, uxe.c(30.0f, 30));
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTextSize(1, 14.0f);
        addView(textView, uxe.d(-2, -2.0f, 16, 36.0f, 0.0f, 14.0f, 0.0f));
        updateColors();
    }

    public void setData(qj4 qj4Var) {
        this.e = qj4Var;
        ne0 ne0Var = this.b;
        ne0Var.getImageReceiver().f();
        byte b = qj4Var.d;
        String str = qj4Var.c;
        TextView textView = this.c;
        ysb ysbVar = this.a;
        float f = 16.0f;
        if (b == 7) {
            co2 M = ctb.M(gl.M(32.0f), 2131230998);
            this.d = M;
            int M2 = gl.M(16.0f);
            int M3 = gl.M(16.0f);
            M.e = M2;
            M.f = M3;
            ctb.z1(this.d, ctb.v0(ctb.Fi, ysbVar), false);
            ctb.z1(this.d, ctb.v0(ctb.Ji, ysbVar), true);
            ne0Var.setImageDrawable(this.d);
            textView.setText(str);
            return;
        }
        co2 M4 = ctb.M(gl.M(32.0f), qj4Var.a);
        this.d = M4;
        int i = ctb.Fi;
        ctb.z1(M4, ctb.v0(i, ysbVar), false);
        co2 co2Var = this.d;
        int i2 = ctb.Ji;
        ctb.z1(co2Var, ctb.v0(i2, ysbVar), true);
        if (qj4Var.d == 4) {
            TLObject tLObject = qj4Var.f;
            if (tLObject instanceof TLRPC.User) {
                TLRPC.User user = (TLRPC.User) tLObject;
                if (bgc.h(bgc.t0).f().id == user.id) {
                    co2 M5 = ctb.M(gl.M(32.0f), 2131231005);
                    int M6 = gl.M(16.0f);
                    int M7 = gl.M(16.0f);
                    M5.e = M6;
                    M5.f = M7;
                    ctb.z1(M5, ctb.v0(i, ysbVar), false);
                    ctb.z1(M5, ctb.v0(i2, ysbVar), true);
                    ne0Var.setImageDrawable(M5);
                } else {
                    ne0Var.getImageReceiver().q0(gl.M(16.0f));
                    ne0Var.getImageReceiver().U(user, this.d, null);
                }
            } else if (tLObject instanceof TLRPC.Chat) {
                TLRPC.Chat chat = (TLRPC.Chat) tLObject;
                ImageReceiver imageReceiver = ne0Var.getImageReceiver();
                if (ae2.Y(chat)) {
                    f = 10.0f;
                }
                imageReceiver.q0(gl.M(f));
                ne0Var.getImageReceiver().U(chat, this.d, null);
            }
        } else {
            ne0Var.setImageDrawable(this.d);
        }
        textView.setText(str);
    }

    @Override
    public final void updateColors() {
        qj4 qj4Var;
        boolean z = getBackground() instanceof ShapeDrawable;
        ysb ysbVar = this.a;
        if (z) {
            ctb.A1(ctb.v0(ctb.Ti, ysbVar), getBackground());
            invalidate();
        } else {
            setBackground(ctb.b0(gl.M(28.0f), ctb.v0(ctb.Ti, ysbVar)));
        }
        TextView textView = this.c;
        if (textView != null) {
            textView.setTextColor(ctb.v0(ctb.G6, ysbVar));
        }
        co2 co2Var = this.d;
        if (co2Var != null && (qj4Var = this.e) != null) {
            if (qj4Var.d == 7) {
                ctb.z1(co2Var, ctb.v0(ctb.Fi, ysbVar), false);
                ctb.z1(this.d, ctb.v0(ctb.Ji, ysbVar), true);
                return;
            }
            ctb.z1(co2Var, ctb.v0(ctb.Fi, ysbVar), false);
            ctb.z1(this.d, ctb.v0(ctb.Ji, ysbVar), true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}

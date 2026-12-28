package defpackage;

import android.content.Context;
import android.graphics.drawable.ShapeDrawable;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLObject;
public final class jm4 extends FrameLayout implements tie {
    public final wie a;
    public final cg0 b;
    public final TextView c;
    public vo2 d;
    public km4 e;

    public jm4(Context context, wie wieVar) {
        super(context);
        this.a = wieVar;
        cg0 cg0Var = new cg0(context);
        this.b = cg0Var;
        addView(cg0Var, nqh.c(30.0f, 30));
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTextSize(1, 14.0f);
        addView(textView, nqh.d(-2, -2.0f, 16, 36.0f, 0.0f, 14.0f, 0.0f));
        updateColors();
    }

    public void setData(km4 km4Var) {
        this.e = km4Var;
        cg0 cg0Var = this.b;
        cg0Var.getImageReceiver().f();
        byte b = km4Var.d;
        String str = km4Var.c;
        TextView textView = this.c;
        wie wieVar = this.a;
        float f = 16.0f;
        if (b == 7) {
            vo2 K = aje.K(nm.M(32.0f), 2131230999);
            this.d = K;
            int M = nm.M(16.0f);
            int M2 = nm.M(16.0f);
            K.e = M;
            K.f = M2;
            aje.A1(this.d, aje.u0(aje.xi, wieVar), false);
            aje.A1(this.d, aje.u0(aje.Bi, wieVar), true);
            cg0Var.setImageDrawable(this.d);
            textView.setText(str);
            return;
        }
        vo2 K2 = aje.K(nm.M(32.0f), km4Var.a);
        this.d = K2;
        int i = aje.xi;
        aje.A1(K2, aje.u0(i, wieVar), false);
        vo2 vo2Var = this.d;
        int i2 = aje.Bi;
        aje.A1(vo2Var, aje.u0(i2, wieVar), true);
        if (km4Var.d == 4) {
            TLObject tLObject = km4Var.f;
            if (tLObject instanceof qzc) {
                qzc qzcVar = (qzc) tLObject;
                if (b6f.h(b6f.w0).f().id == qzcVar.id) {
                    vo2 K3 = aje.K(nm.M(32.0f), 2131231006);
                    int M3 = nm.M(16.0f);
                    int M4 = nm.M(16.0f);
                    K3.e = M3;
                    K3.f = M4;
                    aje.A1(K3, aje.u0(i, wieVar), false);
                    aje.A1(K3, aje.u0(i2, wieVar), true);
                    cg0Var.setImageDrawable(K3);
                } else {
                    cg0Var.getImageReceiver().o0(nm.M(16.0f));
                    cg0Var.getImageReceiver().S(qzcVar, this.d, null);
                }
            } else if (tLObject instanceof tub) {
                tub tubVar = (tub) tLObject;
                ImageReceiver imageReceiver = cg0Var.getImageReceiver();
                if (pe2.Y(tubVar)) {
                    f = 10.0f;
                }
                imageReceiver.o0(nm.M(f));
                cg0Var.getImageReceiver().S(tubVar, this.d, null);
            }
        } else {
            cg0Var.setImageDrawable(this.d);
        }
        textView.setText(str);
    }

    @Override
    public final void updateColors() {
        km4 km4Var;
        boolean z = getBackground() instanceof ShapeDrawable;
        wie wieVar = this.a;
        if (z) {
            aje.B1(aje.u0(aje.Li, wieVar), getBackground());
            invalidate();
        } else {
            setBackground(aje.Z(nm.M(28.0f), aje.u0(aje.Li, wieVar)));
        }
        TextView textView = this.c;
        if (textView != null) {
            textView.setTextColor(aje.u0(aje.A6, wieVar));
        }
        vo2 vo2Var = this.d;
        if (vo2Var != null && (km4Var = this.e) != null) {
            if (km4Var.d == 7) {
                aje.A1(vo2Var, aje.u0(aje.xi, wieVar), false);
                aje.A1(this.d, aje.u0(aje.Bi, wieVar), true);
                return;
            }
            aje.A1(vo2Var, aje.u0(aje.xi, wieVar), false);
            aje.A1(this.d, aje.u0(aje.Bi, wieVar), true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}

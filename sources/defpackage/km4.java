package defpackage;

import android.content.Context;
import android.graphics.drawable.ShapeDrawable;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLObject;
public final class km4 extends FrameLayout implements rle {
    public final ule a;
    public final cg0 b;
    public final TextView c;
    public wo2 d;
    public lm4 e;

    public km4(Context context, ule uleVar) {
        super(context);
        this.a = uleVar;
        cg0 cg0Var = new cg0(context);
        this.b = cg0Var;
        addView(cg0Var, euh.c(30.0f, 30));
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTextSize(1, 14.0f);
        addView(textView, euh.d(-2, -2.0f, 16, 36.0f, 0.0f, 14.0f, 0.0f));
        updateColors();
    }

    public void setData(lm4 lm4Var) {
        this.e = lm4Var;
        cg0 cg0Var = this.b;
        cg0Var.getImageReceiver().f();
        byte b = lm4Var.d;
        String str = lm4Var.c;
        TextView textView = this.c;
        ule uleVar = this.a;
        float f = 16.0f;
        if (b == 7) {
            wo2 K = yle.K(nm.M(32.0f), 2131230999);
            this.d = K;
            int M = nm.M(16.0f);
            int M2 = nm.M(16.0f);
            K.e = M;
            K.f = M2;
            yle.A1(this.d, yle.u0(yle.xi, uleVar), false);
            yle.A1(this.d, yle.u0(yle.Bi, uleVar), true);
            cg0Var.setImageDrawable(this.d);
            textView.setText(str);
            return;
        }
        wo2 K2 = yle.K(nm.M(32.0f), lm4Var.a);
        this.d = K2;
        int i = yle.xi;
        yle.A1(K2, yle.u0(i, uleVar), false);
        wo2 wo2Var = this.d;
        int i2 = yle.Bi;
        yle.A1(wo2Var, yle.u0(i2, uleVar), true);
        if (lm4Var.d == 4) {
            TLObject tLObject = lm4Var.f;
            if (tLObject instanceof k2d) {
                k2d k2dVar = (k2d) tLObject;
                if (t9f.h(t9f.w0).f().id == k2dVar.id) {
                    wo2 K3 = yle.K(nm.M(32.0f), 2131231006);
                    int M3 = nm.M(16.0f);
                    int M4 = nm.M(16.0f);
                    K3.e = M3;
                    K3.f = M4;
                    yle.A1(K3, yle.u0(i, uleVar), false);
                    yle.A1(K3, yle.u0(i2, uleVar), true);
                    cg0Var.setImageDrawable(K3);
                } else {
                    cg0Var.getImageReceiver().o0(nm.M(16.0f));
                    cg0Var.getImageReceiver().S(k2dVar, this.d, null);
                }
            } else if (tLObject instanceof bxb) {
                bxb bxbVar = (bxb) tLObject;
                ImageReceiver imageReceiver = cg0Var.getImageReceiver();
                if (qe2.Y(bxbVar)) {
                    f = 10.0f;
                }
                imageReceiver.o0(nm.M(f));
                cg0Var.getImageReceiver().S(bxbVar, this.d, null);
            }
        } else {
            cg0Var.setImageDrawable(this.d);
        }
        textView.setText(str);
    }

    @Override
    public final void updateColors() {
        lm4 lm4Var;
        boolean z = getBackground() instanceof ShapeDrawable;
        ule uleVar = this.a;
        if (z) {
            yle.B1(yle.u0(yle.Li, uleVar), getBackground());
            invalidate();
        } else {
            setBackground(yle.Z(nm.M(28.0f), yle.u0(yle.Li, uleVar)));
        }
        TextView textView = this.c;
        if (textView != null) {
            textView.setTextColor(yle.u0(yle.A6, uleVar));
        }
        wo2 wo2Var = this.d;
        if (wo2Var != null && (lm4Var = this.e) != null) {
            if (lm4Var.d == 7) {
                yle.A1(wo2Var, yle.u0(yle.xi, uleVar), false);
                yle.A1(this.d, yle.u0(yle.Bi, uleVar), true);
                return;
            }
            yle.A1(wo2Var, yle.u0(yle.xi, uleVar), false);
            yle.A1(this.d, yle.u0(yle.Bi, uleVar), true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}

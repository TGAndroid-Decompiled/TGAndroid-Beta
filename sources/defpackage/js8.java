package defpackage;

import android.app.Dialog;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ProfileActivity;
public final class js8 implements View.OnClickListener {
    public final byte a;
    public final kd7 b;
    public final yv1 c;
    public final ch9 d;
    public final LinearLayout e;
    public final h16 f;
    public final h16 h;
    public final Dialog n;

    public js8(Dialog dialog, kd7 kd7Var, yv1 yv1Var, ch9 ch9Var, LinearLayout linearLayout, h16 h16Var, h16 h16Var2, byte b) {
        this.a = b;
        this.n = dialog;
        this.b = kd7Var;
        this.c = yv1Var;
        this.d = ch9Var;
        this.e = linearLayout;
        this.f = h16Var;
        this.h = h16Var2;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        h16 h16Var = this.h;
        h16 h16Var2 = this.f;
        LinearLayout linearLayout = this.e;
        kd7 kd7Var = this.b;
        yv1 yv1Var = this.c;
        Dialog dialog = this.n;
        ch9 ch9Var = this.d;
        switch (b) {
            case 0:
                ns8 ns8Var = (ns8) dialog;
                ArrayList arrayList = kd7Var.b;
                ArrayList arrayList2 = kd7Var.c;
                if (!arrayList2.isEmpty()) {
                    if (arrayList2.size() == 1 && (arrayList.size() <= 0 || ((Integer) arrayList.get(0)).intValue() <= 0)) {
                        TLObject tLObject = (TLObject) arrayList2.get(0);
                        if (tLObject != null) {
                            Bundle bundle = new Bundle();
                            if (tLObject instanceof k2d) {
                                bundle.putLong("user_id", ((k2d) tLObject).id);
                            } else if (tLObject instanceof bxb) {
                                bundle.putLong("chat_id", ((bxb) tLObject).id);
                            }
                            yv1Var.presentFragment(new ProfileActivity(bundle, null));
                            ns8Var.b(false);
                            return;
                        }
                        return;
                    }
                    if (apa.Y0 > 0 && yv1Var.q1.getKeyboardHeight() < nm.M(20.0f)) {
                        o41 t = new v41(i31.a(ns8Var.getContext()), ns8Var.b).t(nm.X2(fj6.M0(2131748094, null)), null);
                        yv1Var.G1 = t;
                        t.j = 4000;
                        t.j();
                        apa.Q(apa.Y0 - 1);
                    }
                    ch9Var.requestLayout();
                    linearLayout.requestLayout();
                    ch9Var.getAdapter().f();
                    h16Var2.N(h16Var);
                    return;
                }
                return;
            default:
                pre preVar = (pre) dialog;
                ArrayList arrayList3 = kd7Var.b;
                ArrayList arrayList4 = kd7Var.c;
                if (!arrayList4.isEmpty()) {
                    if (arrayList4.size() == 1 && (arrayList3.size() <= 0 || ((Integer) arrayList3.get(0)).intValue() <= 0)) {
                        TLObject tLObject2 = (TLObject) arrayList4.get(0);
                        if (tLObject2 != null) {
                            Bundle bundle2 = new Bundle();
                            if (tLObject2 instanceof k2d) {
                                bundle2.putLong("user_id", ((k2d) tLObject2).id);
                            } else if (tLObject2 instanceof bxb) {
                                bundle2.putLong("chat_id", ((bxb) tLObject2).id);
                            }
                            yv1Var.presentFragment(new ProfileActivity(bundle2, null));
                            preVar.b(false);
                            return;
                        }
                        return;
                    }
                    if (apa.Y0 > 0 && yv1Var.q1.getKeyboardHeight() < nm.M(20.0f)) {
                        o41 t2 = new v41(i31.a(preVar.getContext()), preVar.a).t(nm.X2(fj6.M0(2131748094, null)), null);
                        yv1Var.G1 = t2;
                        t2.j = 4000;
                        t2.j();
                        apa.Q(apa.Y0 - 1);
                    }
                    ch9Var.requestLayout();
                    linearLayout.requestLayout();
                    ch9Var.getAdapter().f();
                    h16Var2.N(h16Var);
                    return;
                }
                return;
        }
    }
}

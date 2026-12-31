package defpackage;

import android.app.Dialog;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ProfileActivity;
public final class on8 implements View.OnClickListener {
    public final byte a;
    public final g97 b;
    public final wu1 c;
    public final rb9 d;
    public final LinearLayout e;
    public final wx5 f;
    public final wx5 h;
    public final Dialog n;

    public on8(Dialog dialog, g97 g97Var, wu1 wu1Var, rb9 rb9Var, LinearLayout linearLayout, wx5 wx5Var, wx5 wx5Var2, byte b) {
        this.a = b;
        this.n = dialog;
        this.b = g97Var;
        this.c = wu1Var;
        this.d = rb9Var;
        this.e = linearLayout;
        this.f = wx5Var;
        this.h = wx5Var2;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        wx5 wx5Var = this.h;
        wx5 wx5Var2 = this.f;
        LinearLayout linearLayout = this.e;
        g97 g97Var = this.b;
        wu1 wu1Var = this.c;
        Dialog dialog = this.n;
        rb9 rb9Var = this.d;
        switch (b) {
            case 0:
                sn8 sn8Var = (sn8) dialog;
                ArrayList arrayList = g97Var.b;
                ArrayList arrayList2 = g97Var.c;
                if (!arrayList2.isEmpty()) {
                    if (arrayList2.size() == 1 && (arrayList.size() <= 0 || ((Integer) arrayList.get(0)).intValue() <= 0)) {
                        TLObject tLObject = (TLObject) arrayList2.get(0);
                        if (tLObject != null) {
                            Bundle bundle = new Bundle();
                            if (tLObject instanceof s8d) {
                                bundle.putLong("user_id", ((s8d) tLObject).id);
                            } else if (tLObject instanceof iqb) {
                                bundle.putLong("chat_id", ((iqb) tLObject).id);
                            }
                            wu1Var.presentFragment(new ProfileActivity(bundle, null));
                            sn8Var.b(false);
                            return;
                        }
                        return;
                    }
                    if (oia.Y0 > 0 && wu1Var.q1.getKeyboardHeight() < pm.M(20.0f)) {
                        c41 t = new j41(w21.a(sn8Var.getContext()), sn8Var.b).t(pm.X2(rf6.M0(2131748094, null)), null);
                        wu1Var.G1 = t;
                        t.j = 4000;
                        t.j();
                        oia.Q(oia.Y0 - 1);
                    }
                    rb9Var.requestLayout();
                    linearLayout.requestLayout();
                    rb9Var.getAdapter().f();
                    wx5Var2.N(wx5Var);
                    return;
                }
                return;
            default:
                l0f l0fVar = (l0f) dialog;
                ArrayList arrayList3 = g97Var.b;
                ArrayList arrayList4 = g97Var.c;
                if (!arrayList4.isEmpty()) {
                    if (arrayList4.size() == 1 && (arrayList3.size() <= 0 || ((Integer) arrayList3.get(0)).intValue() <= 0)) {
                        TLObject tLObject2 = (TLObject) arrayList4.get(0);
                        if (tLObject2 != null) {
                            Bundle bundle2 = new Bundle();
                            if (tLObject2 instanceof s8d) {
                                bundle2.putLong("user_id", ((s8d) tLObject2).id);
                            } else if (tLObject2 instanceof iqb) {
                                bundle2.putLong("chat_id", ((iqb) tLObject2).id);
                            }
                            wu1Var.presentFragment(new ProfileActivity(bundle2, null));
                            l0fVar.b(false);
                            return;
                        }
                        return;
                    }
                    if (oia.Y0 > 0 && wu1Var.q1.getKeyboardHeight() < pm.M(20.0f)) {
                        c41 t2 = new j41(w21.a(l0fVar.getContext()), l0fVar.a).t(pm.X2(rf6.M0(2131748094, null)), null);
                        wu1Var.G1 = t2;
                        t2.j = 4000;
                        t2.j();
                        oia.Q(oia.Y0 - 1);
                    }
                    rb9Var.requestLayout();
                    linearLayout.requestLayout();
                    rb9Var.getAdapter().f();
                    wx5Var2.N(wx5Var);
                    return;
                }
                return;
        }
    }
}

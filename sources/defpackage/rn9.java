package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
public abstract class rn9 {
    public static EditTextBoldCursor a(Context context, vsb vsbVar, String str, String str2) {
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        editTextBoldCursor.setTextSize(1, 18.0f);
        xtb.X(editTextBoldCursor, zsb.j5, vsbVar);
        editTextBoldCursor.setHintText(str);
        xtb.l(editTextBoldCursor, 34, zsb.H6, vsbVar);
        xtb.l(editTextBoldCursor, 35, zsb.L6, vsbVar);
        editTextBoldCursor.setSingleLine(true);
        editTextBoldCursor.setFocusable(true);
        editTextBoldCursor.setTransformHintToHeaderOnFocus(false);
        editTextBoldCursor.setTransformHintToHeader(true);
        if (str2 == null) {
            str2 = "";
        }
        editTextBoldCursor.setText(str2);
        xtb.F(editTextBoldCursor, zsb.k6, zsb.l6, zsb.p7, vsbVar);
        editTextBoldCursor.setImeOptions(5);
        editTextBoldCursor.setBackgroundDrawable(null);
        editTextBoldCursor.setPadding(0, 0, 0, 0);
        xtb.C(editTextBoldCursor, zsb.lg, vsbVar);
        xtb.l(editTextBoldCursor, 36, zsb.mg, vsbVar);
        return editTextBoldCursor;
    }

    public static hx5 b(hx5 hx5Var, e eVar, final dn9 dn9Var, final boolean z) {
        TL_keyboard.InlineButtonType inlineButtonType;
        TL_iv.textButton textbutton;
        sn9 sn9Var = dn9Var.d;
        if (sn9Var != null && (textbutton = sn9Var.a) != null) {
            inlineButtonType = textbutton.type;
        } else {
            inlineButtonType = null;
        }
        if (inlineButtonType != null) {
            if (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeUrl) {
                i(dn9Var, z);
                return null;
            } else if (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeCopy) {
                h(dn9Var, z);
                return null;
            } else {
                if (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeUserProfile) {
                    dn9Var.f.q3(true);
                    k(eVar, z, new on9(dn9Var, (byte) 2));
                }
                return null;
            }
        }
        hx5Var.b(2131231752, ue6.M0(2131752183, null), new Runnable() {
            @Override
            public final void run() {
                byte b = r3;
                boolean z2 = z;
                dn9 dn9Var2 = dn9Var;
                switch (b) {
                    case 0:
                        rn9.i(dn9Var2, z2);
                        return;
                    default:
                        rn9.h(dn9Var2, z2);
                        return;
                }
            }
        }, false);
        hx5Var.b(2131232111, ue6.M0(2131751724, null), new Runnable() {
            @Override
            public final void run() {
                byte b = r3;
                boolean z2 = z;
                dn9 dn9Var2 = dn9Var;
                switch (b) {
                    case 0:
                        rn9.i(dn9Var2, z2);
                        return;
                    default:
                        rn9.h(dn9Var2, z2);
                        return;
                }
            }
        }, false);
        hx5Var.b(2131231628, ue6.M0(2131745718, null), new yu6(eVar, dn9Var, z, (byte) 18), false);
        hx5Var.c0();
        return hx5Var;
    }

    public static hx5 c(hx5 hx5Var, e eVar, final Context context, final vsb vsbVar, final bn9 bn9Var, final boolean z) {
        TL_keyboard.PageButton pageButton;
        TL_keyboard.InlineButtonType inlineButtonType;
        int i = bn9Var.b;
        TL_iv.pageBlockButtonRow d = bn9Var.d();
        if (d != null && i >= 0 && i < d.buttons.size()) {
            pageButton = d.buttons.get(i);
        } else {
            pageButton = null;
        }
        if (pageButton == null) {
            inlineButtonType = null;
        } else {
            inlineButtonType = pageButton.type;
        }
        if (inlineButtonType != null) {
            if (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeUrl) {
                e(context, vsbVar, bn9Var, z);
                return null;
            } else if (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeCopy) {
                d(context, vsbVar, bn9Var, z);
                return null;
            } else {
                if (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeUserProfile) {
                    f(eVar, context, vsbVar, bn9Var, z);
                }
                return null;
            }
        }
        hx5Var.b(2131231752, ue6.M0(2131752183, null), new Runnable() {
            @Override
            public final void run() {
                byte b = r5;
                boolean z2 = z;
                bn9 bn9Var2 = bn9Var;
                vsb vsbVar2 = vsbVar;
                Context context2 = context;
                switch (b) {
                    case 0:
                        rn9.e(context2, vsbVar2, bn9Var2, z2);
                        return;
                    default:
                        rn9.d(context2, vsbVar2, bn9Var2, z2);
                        return;
                }
            }
        }, false);
        hx5Var.b(2131232111, ue6.M0(2131751724, null), new Runnable() {
            @Override
            public final void run() {
                byte b = r5;
                boolean z2 = z;
                bn9 bn9Var2 = bn9Var;
                vsb vsbVar2 = vsbVar;
                Context context2 = context;
                switch (b) {
                    case 0:
                        rn9.e(context2, vsbVar2, bn9Var2, z2);
                        return;
                    default:
                        rn9.d(context2, vsbVar2, bn9Var2, z2);
                        return;
                }
            }
        }, false);
        hx5Var.b(2131231628, ue6.M0(2131745718, null), new ge7(eVar, (Object) context, (Object) vsbVar, (Object) bn9Var, z, (byte) 17), false);
        hx5Var.c0();
        return hx5Var;
    }

    public static void d(Context context, vsb vsbVar, bn9 bn9Var, boolean z) {
        TL_keyboard.PageButton pageButton;
        TL_keyboard.InlineButtonType inlineButtonType;
        String str;
        int i;
        boolean c = bn9Var.c();
        int i2 = bn9Var.b;
        TL_iv.pageBlockButtonRow d = bn9Var.d();
        if (d != null && i2 >= 0 && i2 < d.buttons.size()) {
            pageButton = d.buttons.get(i2);
        } else {
            pageButton = null;
        }
        if (pageButton == null) {
            inlineButtonType = null;
        } else {
            inlineButtonType = pageButton.type;
        }
        if (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeCopy) {
            str = ((TL_keyboard.TL_inlineButtonTypeCopy) inlineButtonType).copy_text;
        } else {
            str = "";
        }
        String str2 = str;
        if (c) {
            i = 2131745721;
        } else {
            i = 2131745725;
        }
        g(context, vsbVar, bn9Var, z, ue6.M0(i, null), ue6.M0(2131745729, null), str2, new mn9(bn9Var, (byte) 2));
    }

    public static void e(Context context, vsb vsbVar, bn9 bn9Var, boolean z) {
        TL_keyboard.PageButton pageButton;
        TL_keyboard.InlineButtonType inlineButtonType;
        String str;
        int i;
        boolean c = bn9Var.c();
        int i2 = bn9Var.b;
        TL_iv.pageBlockButtonRow d = bn9Var.d();
        if (d != null && i2 >= 0 && i2 < d.buttons.size()) {
            pageButton = d.buttons.get(i2);
        } else {
            pageButton = null;
        }
        if (pageButton == null) {
            inlineButtonType = null;
        } else {
            inlineButtonType = pageButton.type;
        }
        if (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeUrl) {
            str = ((TL_keyboard.TL_inlineButtonTypeUrl) inlineButtonType).url;
        } else {
            str = "http://";
        }
        String str2 = str;
        if (c) {
            i = 2131745720;
        } else {
            i = 2131745724;
        }
        g(context, vsbVar, bn9Var, z, ue6.M0(i, null), ue6.M0(2131745727, null), str2, new mn9(bn9Var, (byte) 0));
    }

    public static void f(e eVar, Context context, vsb vsbVar, bn9 bn9Var, boolean z) {
        TL_keyboard.PageButton pageButton;
        String l;
        AlertDialog$Builder alertDialog$Builder;
        int i;
        boolean c = bn9Var.c();
        LinearLayout i2 = jm9.i(context, 1);
        int i3 = 0;
        i2.setPadding(gl.M(24.0f), 0, gl.M(24.0f), 0);
        String M0 = ue6.M0(2131745728, null);
        int i4 = bn9Var.b;
        TL_iv.pageBlockButtonRow d = bn9Var.d();
        if (d != null && i4 >= 0 && i4 < d.buttons.size()) {
            pageButton = d.buttons.get(i4);
        } else {
            pageButton = null;
        }
        if (pageButton == null) {
            l = "";
        } else {
            l = cr9.l(pageButton.text);
        }
        EditTextBoldCursor a = a(context, vsbVar, M0, l);
        i2.addView(a, rxe.o(-1, 64));
        we7 we7Var = new we7(a, eVar, z, bn9Var, (byte) 11);
        if (z) {
            alertDialog$Builder = new AlertDialog$Builder(0, vsbVar, context);
        } else {
            alertDialog$Builder = new AlertDialog$Builder(0, vsbVar, context);
        }
        if (c) {
            i = 2131745719;
        } else {
            i = 2131745723;
        }
        String M02 = ue6.M0(i, null);
        hd hdVar = alertDialog$Builder.a;
        hdVar.S = M02;
        alertDialog$Builder.n(i2);
        alertDialog$Builder.j(ue6.M0(2131747550, null), new zf(c, we7Var, a, bn9Var, (byte) 7));
        if (c) {
            alertDialog$Builder.h(ue6.M0(2131745726, null), new cg9(we7Var, (byte) 6));
            String M03 = ue6.M0(2131751555, null);
            mn9 mn9Var = new mn9(bn9Var, (byte) 1);
            hdVar.q0 = M03;
            hdVar.r0 = mn9Var;
            alertDialog$Builder.g(ue6.M0(2131752562, null), null);
            hdVar.K0 = true;
            i3 = -4;
        } else {
            alertDialog$Builder.g(ue6.M0(2131752562, null), null);
        }
        j(alertDialog$Builder, a, i3, vsbVar);
    }

    public static void g(Context context, vsb vsbVar, bn9 bn9Var, boolean z, String str, String str2, String str3, mn9 mn9Var) {
        TL_keyboard.PageButton pageButton;
        String l;
        AlertDialog$Builder alertDialog$Builder;
        LinearLayout i = jm9.i(context, 1);
        int i2 = 0;
        i.setPadding(gl.M(24.0f), 0, gl.M(24.0f), 0);
        String M0 = ue6.M0(2131745728, null);
        int i3 = bn9Var.b;
        TL_iv.pageBlockButtonRow d = bn9Var.d();
        if (d != null && i3 >= 0 && i3 < d.buttons.size()) {
            pageButton = d.buttons.get(i3);
        } else {
            pageButton = null;
        }
        if (pageButton == null) {
            l = "";
        } else {
            l = cr9.l(pageButton.text);
        }
        EditTextBoldCursor a = a(context, vsbVar, M0, l);
        EditTextBoldCursor a2 = a(context, vsbVar, str2, str3);
        i.addView(a, rxe.o(-1, 64));
        i.addView(a2, rxe.o(-1, 64));
        if (z) {
            alertDialog$Builder = new AlertDialog$Builder(0, vsbVar, context);
        } else {
            alertDialog$Builder = new AlertDialog$Builder(0, vsbVar, context);
        }
        alertDialog$Builder.a.S = str;
        alertDialog$Builder.n(i);
        alertDialog$Builder.j(ue6.M0(2131747550, null), new u88(a, a2, mn9Var, (byte) 7));
        if (bn9Var.c()) {
            alertDialog$Builder.h(ue6.M0(2131751555, null), new mn9(bn9Var, (byte) 3));
            alertDialog$Builder.g(ue6.M0(2131752562, null), null);
        } else {
            alertDialog$Builder.g(ue6.M0(2131752562, null), null);
        }
        if (!TextUtils.isEmpty(a.getText())) {
            a = a2;
        }
        if (bn9Var.c()) {
            i2 = -3;
        }
        j(alertDialog$Builder, a, i2, vsbVar);
    }

    public static void h(dn9 dn9Var, boolean z) {
        TL_keyboard.InlineButtonType inlineButtonType;
        String l;
        int i;
        TL_iv.textButton textbutton;
        sn9 sn9Var = dn9Var.d;
        if (sn9Var != null && (textbutton = sn9Var.a) != null) {
            inlineButtonType = textbutton.type;
        } else {
            inlineButtonType = null;
        }
        boolean z2 = inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeCopy;
        if (z2) {
            l = ((TL_keyboard.TL_inlineButtonTypeCopy) inlineButtonType).copy_text;
        } else {
            l = cr9.l(dn9Var.e);
        }
        String str = l;
        dn9Var.f.q3(false);
        if (z2) {
            i = 2131745721;
        } else {
            i = 2131745725;
        }
        dn9Var.a.I(ue6.M0(i, null), ue6.M0(2131745729, null), str, false, !z, new on9(dn9Var, (byte) 1));
    }

    public static void i(dn9 dn9Var, boolean z) {
        TL_keyboard.InlineButtonType inlineButtonType;
        String str;
        int i;
        TL_iv.textButton textbutton;
        sn9 sn9Var = dn9Var.d;
        if (sn9Var != null && (textbutton = sn9Var.a) != null) {
            inlineButtonType = textbutton.type;
        } else {
            inlineButtonType = null;
        }
        boolean z2 = inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeUrl;
        if (z2) {
            str = ((TL_keyboard.TL_inlineButtonTypeUrl) inlineButtonType).url;
        } else {
            str = "http://";
        }
        String str2 = str;
        dn9Var.f.q3(false);
        if (z2) {
            i = 2131745720;
        } else {
            i = 2131745724;
        }
        dn9Var.a.I(ue6.M0(i, null), ue6.M0(2131745727, null), str2, true, !z, new on9(dn9Var, (byte) 0));
    }

    public static void j(AlertDialog$Builder alertDialog$Builder, EditTextBoldCursor editTextBoldCursor, int i, vsb vsbVar) {
        hd hdVar = alertDialog$Builder.a;
        hdVar.setOnShowListener(new cg4(editTextBoldCursor, (byte) 1));
        hdVar.q(250L);
        if (i != 0 && (hdVar.c(i) instanceof TextView)) {
            xtb.X((TextView) hdVar.c(i), zsb.q7, vsbVar);
        }
    }

    public static void k(e eVar, boolean z, qn9 qn9Var) {
        if (eVar == 0) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putBoolean("onlySelect", true);
        bundle.putBoolean("checkCanWrite", false);
        bundle.putInt("dialogsType", 4);
        yk3 yk3Var = new yk3(bundle);
        yk3Var.E2 = new cg9(qn9Var, (byte) 5);
        if (z) {
            ?? obj = new Object();
            obj.a = true;
            eVar.showAsSheet(yk3Var, obj);
            return;
        }
        eVar.presentFragment(yk3Var);
    }
}

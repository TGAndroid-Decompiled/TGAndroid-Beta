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
public abstract class bn9 {
    public static EditTextBoldCursor a(Context context, wue wueVar, String str, String str2) {
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        editTextBoldCursor.setTextSize(1, 18.0f);
        bwe.X(editTextBoldCursor, ave.d5, wueVar);
        editTextBoldCursor.setHintText(str);
        bwe.l(editTextBoldCursor, 34, ave.B6, wueVar);
        bwe.l(editTextBoldCursor, 35, ave.F6, wueVar);
        editTextBoldCursor.setSingleLine(true);
        editTextBoldCursor.setFocusable(true);
        editTextBoldCursor.setTransformHintToHeaderOnFocus(false);
        editTextBoldCursor.setTransformHintToHeader(true);
        if (str2 == null) {
            str2 = "";
        }
        editTextBoldCursor.setText(str2);
        bwe.F(editTextBoldCursor, ave.e6, ave.f6, ave.j7, wueVar);
        editTextBoldCursor.setImeOptions(5);
        editTextBoldCursor.setBackgroundDrawable(null);
        editTextBoldCursor.setPadding(0, 0, 0, 0);
        bwe.C(editTextBoldCursor, ave.fg, wueVar);
        bwe.l(editTextBoldCursor, 36, ave.gg, wueVar);
        return editTextBoldCursor;
    }

    public static wx5 b(wx5 wx5Var, e eVar, final nm9 nm9Var, final boolean z) {
        TL_keyboard.InlineButtonType inlineButtonType;
        TL_iv.textButton textbutton;
        cn9 cn9Var = nm9Var.d;
        if (cn9Var != null && (textbutton = cn9Var.a) != null) {
            inlineButtonType = textbutton.type;
        } else {
            inlineButtonType = null;
        }
        if (inlineButtonType != null) {
            if (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeUrl) {
                i(nm9Var, z);
                return null;
            } else if (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeCopy) {
                h(nm9Var, z);
                return null;
            } else {
                if (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeUserProfile) {
                    nm9Var.f.t3(true);
                    k(eVar, z, new ym9(nm9Var, (byte) 2));
                }
                return null;
            }
        }
        wx5Var.b(2131231758, rf6.M0(2131752150, null), new Runnable() {
            @Override
            public final void run() {
                byte b = r3;
                boolean z2 = z;
                nm9 nm9Var2 = nm9Var;
                switch (b) {
                    case 0:
                        bn9.i(nm9Var2, z2);
                        return;
                    default:
                        bn9.h(nm9Var2, z2);
                        return;
                }
            }
        }, false);
        wx5Var.b(2131232118, rf6.M0(2131751690, null), new Runnable() {
            @Override
            public final void run() {
                byte b = r3;
                boolean z2 = z;
                nm9 nm9Var2 = nm9Var;
                switch (b) {
                    case 0:
                        bn9.i(nm9Var2, z2);
                        return;
                    default:
                        bn9.h(nm9Var2, z2);
                        return;
                }
            }
        }, false);
        wx5Var.b(2131231631, rf6.M0(2131745527, null), new pv6(eVar, nm9Var, z, (byte) 20), false);
        wx5Var.c0();
        return wx5Var;
    }

    public static wx5 c(wx5 wx5Var, e eVar, final Context context, final wue wueVar, final lm9 lm9Var, final boolean z) {
        TL_keyboard.PageButton pageButton;
        TL_keyboard.InlineButtonType inlineButtonType;
        int i = lm9Var.b;
        hkc d = lm9Var.d();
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
                e(context, wueVar, lm9Var, z);
                return null;
            } else if (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeCopy) {
                d(context, wueVar, lm9Var, z);
                return null;
            } else {
                if (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeUserProfile) {
                    f(eVar, context, wueVar, lm9Var, z);
                }
                return null;
            }
        }
        wx5Var.b(2131231758, rf6.M0(2131752150, null), new Runnable() {
            @Override
            public final void run() {
                byte b = r5;
                boolean z2 = z;
                lm9 lm9Var2 = lm9Var;
                wue wueVar2 = wueVar;
                Context context2 = context;
                switch (b) {
                    case 0:
                        bn9.e(context2, wueVar2, lm9Var2, z2);
                        return;
                    default:
                        bn9.d(context2, wueVar2, lm9Var2, z2);
                        return;
                }
            }
        }, false);
        wx5Var.b(2131232118, rf6.M0(2131751690, null), new Runnable() {
            @Override
            public final void run() {
                byte b = r5;
                boolean z2 = z;
                lm9 lm9Var2 = lm9Var;
                wue wueVar2 = wueVar;
                Context context2 = context;
                switch (b) {
                    case 0:
                        bn9.e(context2, wueVar2, lm9Var2, z2);
                        return;
                    default:
                        bn9.d(context2, wueVar2, lm9Var2, z2);
                        return;
                }
            }
        }, false);
        wx5Var.b(2131231631, rf6.M0(2131745527, null), new sd7(eVar, (Object) context, (Object) wueVar, (Object) lm9Var, z, (byte) 17), false);
        wx5Var.c0();
        return wx5Var;
    }

    public static void d(Context context, wue wueVar, lm9 lm9Var, boolean z) {
        TL_keyboard.PageButton pageButton;
        TL_keyboard.InlineButtonType inlineButtonType;
        String str;
        int i;
        boolean c = lm9Var.c();
        int i2 = lm9Var.b;
        hkc d = lm9Var.d();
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
            i = 2131745530;
        } else {
            i = 2131745534;
        }
        g(context, wueVar, lm9Var, z, rf6.M0(i, null), rf6.M0(2131745538, null), str2, new wm9(lm9Var, (byte) 2));
    }

    public static void e(Context context, wue wueVar, lm9 lm9Var, boolean z) {
        TL_keyboard.PageButton pageButton;
        TL_keyboard.InlineButtonType inlineButtonType;
        String str;
        int i;
        boolean c = lm9Var.c();
        int i2 = lm9Var.b;
        hkc d = lm9Var.d();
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
            i = 2131745529;
        } else {
            i = 2131745533;
        }
        g(context, wueVar, lm9Var, z, rf6.M0(i, null), rf6.M0(2131745536, null), str2, new wm9(lm9Var, (byte) 0));
    }

    public static void f(e eVar, Context context, wue wueVar, lm9 lm9Var, boolean z) {
        TL_keyboard.PageButton pageButton;
        String l;
        AlertDialog$Builder alertDialog$Builder;
        int i;
        boolean c = lm9Var.c();
        LinearLayout j = dd8.j(context, 1);
        int i2 = 0;
        j.setPadding(pm.M(24.0f), 0, pm.M(24.0f), 0);
        String M0 = rf6.M0(2131745537, null);
        int i3 = lm9Var.b;
        hkc d = lm9Var.d();
        if (d != null && i3 >= 0 && i3 < d.buttons.size()) {
            pageButton = d.buttons.get(i3);
        } else {
            pageButton = null;
        }
        if (pageButton == null) {
            l = "";
        } else {
            l = eq9.l(pageButton.text);
        }
        EditTextBoldCursor a = a(context, wueVar, M0, l);
        j.addView(a, g2i.o(-1, 64));
        jf7 jf7Var = new jf7(a, eVar, z, lm9Var, (byte) 12);
        if (z) {
            alertDialog$Builder = new AlertDialog$Builder(0, wueVar, context);
        } else {
            alertDialog$Builder = new AlertDialog$Builder(0, wueVar, context);
        }
        if (c) {
            i = 2131745528;
        } else {
            i = 2131745532;
        }
        String M02 = rf6.M0(i, null);
        bf bfVar = alertDialog$Builder.a;
        bfVar.V = M02;
        alertDialog$Builder.n(j);
        alertDialog$Builder.j(rf6.M0(2131747363, null), new th(c, jf7Var, a, lm9Var, (byte) 7));
        if (c) {
            alertDialog$Builder.h(rf6.M0(2131745535, null), new s09(jf7Var, (byte) 15));
            String M03 = rf6.M0(2131751521, null);
            wm9 wm9Var = new wm9(lm9Var, (byte) 1);
            bfVar.t0 = M03;
            bfVar.u0 = wm9Var;
            alertDialog$Builder.g(rf6.M0(2131752532, null), null);
            bfVar.K0 = true;
            i2 = -4;
        } else {
            alertDialog$Builder.g(rf6.M0(2131752532, null), null);
        }
        j(alertDialog$Builder, a, i2, wueVar);
    }

    public static void g(Context context, wue wueVar, lm9 lm9Var, boolean z, String str, String str2, String str3, wm9 wm9Var) {
        TL_keyboard.PageButton pageButton;
        String l;
        AlertDialog$Builder alertDialog$Builder;
        LinearLayout j = dd8.j(context, 1);
        int i = 0;
        j.setPadding(pm.M(24.0f), 0, pm.M(24.0f), 0);
        String M0 = rf6.M0(2131745537, null);
        int i2 = lm9Var.b;
        hkc d = lm9Var.d();
        if (d != null && i2 >= 0 && i2 < d.buttons.size()) {
            pageButton = d.buttons.get(i2);
        } else {
            pageButton = null;
        }
        if (pageButton == null) {
            l = "";
        } else {
            l = eq9.l(pageButton.text);
        }
        EditTextBoldCursor a = a(context, wueVar, M0, l);
        EditTextBoldCursor a2 = a(context, wueVar, str2, str3);
        j.addView(a, g2i.o(-1, 64));
        j.addView(a2, g2i.o(-1, 64));
        if (z) {
            alertDialog$Builder = new AlertDialog$Builder(0, wueVar, context);
        } else {
            alertDialog$Builder = new AlertDialog$Builder(0, wueVar, context);
        }
        alertDialog$Builder.a.V = str;
        alertDialog$Builder.n(j);
        alertDialog$Builder.j(rf6.M0(2131747363, null), new da8(a, a2, wm9Var, (byte) 7));
        if (lm9Var.c()) {
            alertDialog$Builder.h(rf6.M0(2131751521, null), new wm9(lm9Var, (byte) 3));
            alertDialog$Builder.g(rf6.M0(2131752532, null), null);
        } else {
            alertDialog$Builder.g(rf6.M0(2131752532, null), null);
        }
        if (!TextUtils.isEmpty(a.getText())) {
            a = a2;
        }
        if (lm9Var.c()) {
            i = -3;
        }
        j(alertDialog$Builder, a, i, wueVar);
    }

    public static void h(nm9 nm9Var, boolean z) {
        TL_keyboard.InlineButtonType inlineButtonType;
        String l;
        int i;
        TL_iv.textButton textbutton;
        cn9 cn9Var = nm9Var.d;
        if (cn9Var != null && (textbutton = cn9Var.a) != null) {
            inlineButtonType = textbutton.type;
        } else {
            inlineButtonType = null;
        }
        boolean z2 = inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeCopy;
        if (z2) {
            l = ((TL_keyboard.TL_inlineButtonTypeCopy) inlineButtonType).copy_text;
        } else {
            l = eq9.l(nm9Var.e);
        }
        String str = l;
        nm9Var.f.t3(false);
        if (z2) {
            i = 2131745530;
        } else {
            i = 2131745534;
        }
        nm9Var.a.J(rf6.M0(i, null), rf6.M0(2131745538, null), str, false, !z, new ym9(nm9Var, (byte) 1));
    }

    public static void i(nm9 nm9Var, boolean z) {
        TL_keyboard.InlineButtonType inlineButtonType;
        String str;
        int i;
        TL_iv.textButton textbutton;
        cn9 cn9Var = nm9Var.d;
        if (cn9Var != null && (textbutton = cn9Var.a) != null) {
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
        nm9Var.f.t3(false);
        if (z2) {
            i = 2131745529;
        } else {
            i = 2131745533;
        }
        nm9Var.a.J(rf6.M0(i, null), rf6.M0(2131745536, null), str2, true, !z, new ym9(nm9Var, (byte) 0));
    }

    public static void j(AlertDialog$Builder alertDialog$Builder, EditTextBoldCursor editTextBoldCursor, int i, wue wueVar) {
        bf bfVar = alertDialog$Builder.a;
        bfVar.setOnShowListener(new vg4(editTextBoldCursor, (byte) 1));
        bfVar.r(250L);
        if (i != 0 && (bfVar.d(i) instanceof TextView)) {
            bwe.X((TextView) bfVar.d(i), ave.k7, wueVar);
        }
    }

    public static void k(e eVar, boolean z, an9 an9Var) {
        if (eVar == 0) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putBoolean("onlySelect", true);
        bundle.putBoolean("checkCanWrite", false);
        bundle.putInt("dialogsType", 4);
        jl3 jl3Var = new jl3(bundle);
        jl3Var.H2 = new s09(an9Var, (byte) 14);
        if (z) {
            ?? obj = new Object();
            obj.a = true;
            eVar.showAsSheet(jl3Var, obj);
            return;
        }
        eVar.presentFragment(jl3Var);
    }
}

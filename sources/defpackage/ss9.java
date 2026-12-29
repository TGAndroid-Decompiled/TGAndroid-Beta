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
public abstract class ss9 {
    public static EditTextBoldCursor a(Context context, ule uleVar, String str, String str2) {
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        editTextBoldCursor.setTextSize(1, 18.0f);
        ane.X(editTextBoldCursor, yle.d5, uleVar);
        editTextBoldCursor.setHintText(str);
        ane.l(editTextBoldCursor, 34, yle.B6, uleVar);
        ane.l(editTextBoldCursor, 35, yle.F6, uleVar);
        editTextBoldCursor.setSingleLine(true);
        editTextBoldCursor.setFocusable(true);
        editTextBoldCursor.setTransformHintToHeaderOnFocus(false);
        editTextBoldCursor.setTransformHintToHeader(true);
        if (str2 == null) {
            str2 = "";
        }
        editTextBoldCursor.setText(str2);
        ane.F(editTextBoldCursor, yle.e6, yle.f6, yle.j7, uleVar);
        editTextBoldCursor.setImeOptions(5);
        editTextBoldCursor.setBackgroundDrawable(null);
        editTextBoldCursor.setPadding(0, 0, 0, 0);
        ane.C(editTextBoldCursor, yle.fg, uleVar);
        ane.l(editTextBoldCursor, 36, yle.gg, uleVar);
        return editTextBoldCursor;
    }

    public static h16 b(h16 h16Var, e eVar, final es9 es9Var, final boolean z) {
        TL_keyboard.InlineButtonType inlineButtonType;
        TL_iv.textButton textbutton;
        ts9 ts9Var = es9Var.d;
        if (ts9Var != null && (textbutton = ts9Var.a) != null) {
            inlineButtonType = textbutton.type;
        } else {
            inlineButtonType = null;
        }
        if (inlineButtonType != null) {
            if (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeUrl) {
                i(es9Var, z);
                return null;
            } else if (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeCopy) {
                h(es9Var, z);
                return null;
            } else {
                if (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeUserProfile) {
                    es9Var.f.t3(true);
                    k(eVar, z, new ps9(es9Var, (byte) 2));
                }
                return null;
            }
        }
        h16Var.b(2131231758, fj6.M0(2131752150, null), new Runnable() {
            @Override
            public final void run() {
                byte b = r3;
                boolean z2 = z;
                es9 es9Var2 = es9Var;
                switch (b) {
                    case 0:
                        ss9.i(es9Var2, z2);
                        return;
                    default:
                        ss9.h(es9Var2, z2);
                        return;
                }
            }
        }, false);
        h16Var.b(2131232118, fj6.M0(2131751690, null), new Runnable() {
            @Override
            public final void run() {
                byte b = r3;
                boolean z2 = z;
                es9 es9Var2 = es9Var;
                switch (b) {
                    case 0:
                        ss9.i(es9Var2, z2);
                        return;
                    default:
                        ss9.h(es9Var2, z2);
                        return;
                }
            }
        }, false);
        h16Var.b(2131231631, fj6.M0(2131745527, null), new kz6(eVar, es9Var, z, (byte) 20), false);
        h16Var.c0();
        return h16Var;
    }

    public static h16 c(h16 h16Var, e eVar, final Context context, final ule uleVar, final cs9 cs9Var, final boolean z) {
        TL_keyboard.PageButton pageButton;
        TL_keyboard.InlineButtonType inlineButtonType;
        int i = cs9Var.b;
        TL_iv.pageBlockButtonRow d = cs9Var.d();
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
                e(context, uleVar, cs9Var, z);
                return null;
            } else if (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeCopy) {
                d(context, uleVar, cs9Var, z);
                return null;
            } else {
                if (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeUserProfile) {
                    f(eVar, context, uleVar, cs9Var, z);
                }
                return null;
            }
        }
        h16Var.b(2131231758, fj6.M0(2131752150, null), new Runnable() {
            @Override
            public final void run() {
                byte b = r5;
                boolean z2 = z;
                cs9 cs9Var2 = cs9Var;
                ule uleVar2 = uleVar;
                Context context2 = context;
                switch (b) {
                    case 0:
                        ss9.e(context2, uleVar2, cs9Var2, z2);
                        return;
                    default:
                        ss9.d(context2, uleVar2, cs9Var2, z2);
                        return;
                }
            }
        }, false);
        h16Var.b(2131232118, fj6.M0(2131751690, null), new Runnable() {
            @Override
            public final void run() {
                byte b = r5;
                boolean z2 = z;
                cs9 cs9Var2 = cs9Var;
                ule uleVar2 = uleVar;
                Context context2 = context;
                switch (b) {
                    case 0:
                        ss9.e(context2, uleVar2, cs9Var2, z2);
                        return;
                    default:
                        ss9.d(context2, uleVar2, cs9Var2, z2);
                        return;
                }
            }
        }, false);
        h16Var.b(2131231631, fj6.M0(2131745527, null), new li7(eVar, (Object) context, (Object) uleVar, (Object) cs9Var, z, (byte) 17), false);
        h16Var.c0();
        return h16Var;
    }

    public static void d(Context context, ule uleVar, cs9 cs9Var, boolean z) {
        TL_keyboard.PageButton pageButton;
        TL_keyboard.InlineButtonType inlineButtonType;
        String str;
        int i;
        boolean c = cs9Var.c();
        int i2 = cs9Var.b;
        TL_iv.pageBlockButtonRow d = cs9Var.d();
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
        g(context, uleVar, cs9Var, z, fj6.M0(i, null), fj6.M0(2131745538, null), str2, new ns9(cs9Var, (byte) 2));
    }

    public static void e(Context context, ule uleVar, cs9 cs9Var, boolean z) {
        TL_keyboard.PageButton pageButton;
        TL_keyboard.InlineButtonType inlineButtonType;
        String str;
        int i;
        boolean c = cs9Var.c();
        int i2 = cs9Var.b;
        TL_iv.pageBlockButtonRow d = cs9Var.d();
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
        g(context, uleVar, cs9Var, z, fj6.M0(i, null), fj6.M0(2131745536, null), str2, new ns9(cs9Var, (byte) 0));
    }

    public static void f(e eVar, Context context, ule uleVar, cs9 cs9Var, boolean z) {
        TL_keyboard.PageButton pageButton;
        String l;
        AlertDialog$Builder alertDialog$Builder;
        int i;
        boolean c = cs9Var.c();
        LinearLayout j = y69.j(context, 1);
        int i2 = 0;
        j.setPadding(nm.M(24.0f), 0, nm.M(24.0f), 0);
        String M0 = fj6.M0(2131745537, null);
        int i3 = cs9Var.b;
        TL_iv.pageBlockButtonRow d = cs9Var.d();
        if (d != null && i3 >= 0 && i3 < d.buttons.size()) {
            pageButton = d.buttons.get(i3);
        } else {
            pageButton = null;
        }
        if (pageButton == null) {
            l = "";
        } else {
            l = dw9.l(pageButton.text);
        }
        EditTextBoldCursor a = a(context, uleVar, M0, l);
        j.addView(a, euh.o(-1, 64));
        pj7 pj7Var = new pj7(a, eVar, z, cs9Var, (byte) 12);
        if (z) {
            alertDialog$Builder = new AlertDialog$Builder(0, uleVar, context);
        } else {
            alertDialog$Builder = new AlertDialog$Builder(0, uleVar, context);
        }
        if (c) {
            i = 2131745528;
        } else {
            i = 2131745532;
        }
        String M02 = fj6.M0(i, null);
        ze zeVar = alertDialog$Builder.a;
        zeVar.V = M02;
        alertDialog$Builder.n(j);
        alertDialog$Builder.j(fj6.M0(2131747363, null), new rh(c, pj7Var, a, cs9Var, (byte) 7));
        if (c) {
            alertDialog$Builder.h(fj6.M0(2131745535, null), new o79(pj7Var, (byte) 13));
            String M03 = fj6.M0(2131751521, null);
            ns9 ns9Var = new ns9(cs9Var, (byte) 1);
            zeVar.t0 = M03;
            zeVar.u0 = ns9Var;
            alertDialog$Builder.g(fj6.M0(2131752532, null), null);
            zeVar.K0 = true;
            i2 = -4;
        } else {
            alertDialog$Builder.g(fj6.M0(2131752532, null), null);
        }
        j(alertDialog$Builder, a, i2, uleVar);
    }

    public static void g(Context context, ule uleVar, cs9 cs9Var, boolean z, String str, String str2, String str3, ns9 ns9Var) {
        TL_keyboard.PageButton pageButton;
        String l;
        AlertDialog$Builder alertDialog$Builder;
        LinearLayout j = y69.j(context, 1);
        int i = 0;
        j.setPadding(nm.M(24.0f), 0, nm.M(24.0f), 0);
        String M0 = fj6.M0(2131745537, null);
        int i2 = cs9Var.b;
        TL_iv.pageBlockButtonRow d = cs9Var.d();
        if (d != null && i2 >= 0 && i2 < d.buttons.size()) {
            pageButton = d.buttons.get(i2);
        } else {
            pageButton = null;
        }
        if (pageButton == null) {
            l = "";
        } else {
            l = dw9.l(pageButton.text);
        }
        EditTextBoldCursor a = a(context, uleVar, M0, l);
        EditTextBoldCursor a2 = a(context, uleVar, str2, str3);
        j.addView(a, euh.o(-1, 64));
        j.addView(a2, euh.o(-1, 64));
        if (z) {
            alertDialog$Builder = new AlertDialog$Builder(0, uleVar, context);
        } else {
            alertDialog$Builder = new AlertDialog$Builder(0, uleVar, context);
        }
        alertDialog$Builder.a.V = str;
        alertDialog$Builder.n(j);
        alertDialog$Builder.j(fj6.M0(2131747363, null), new ue8(a, a2, ns9Var, (byte) 7));
        if (cs9Var.c()) {
            alertDialog$Builder.h(fj6.M0(2131751521, null), new ns9(cs9Var, (byte) 3));
            alertDialog$Builder.g(fj6.M0(2131752532, null), null);
        } else {
            alertDialog$Builder.g(fj6.M0(2131752532, null), null);
        }
        if (!TextUtils.isEmpty(a.getText())) {
            a = a2;
        }
        if (cs9Var.c()) {
            i = -3;
        }
        j(alertDialog$Builder, a, i, uleVar);
    }

    public static void h(es9 es9Var, boolean z) {
        TL_keyboard.InlineButtonType inlineButtonType;
        String l;
        int i;
        TL_iv.textButton textbutton;
        ts9 ts9Var = es9Var.d;
        if (ts9Var != null && (textbutton = ts9Var.a) != null) {
            inlineButtonType = textbutton.type;
        } else {
            inlineButtonType = null;
        }
        boolean z2 = inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeCopy;
        if (z2) {
            l = ((TL_keyboard.TL_inlineButtonTypeCopy) inlineButtonType).copy_text;
        } else {
            l = dw9.l(es9Var.e);
        }
        String str = l;
        es9Var.f.t3(false);
        if (z2) {
            i = 2131745530;
        } else {
            i = 2131745534;
        }
        es9Var.a.J(fj6.M0(i, null), fj6.M0(2131745538, null), str, false, !z, new ps9(es9Var, (byte) 1));
    }

    public static void i(es9 es9Var, boolean z) {
        TL_keyboard.InlineButtonType inlineButtonType;
        String str;
        int i;
        TL_iv.textButton textbutton;
        ts9 ts9Var = es9Var.d;
        if (ts9Var != null && (textbutton = ts9Var.a) != null) {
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
        es9Var.f.t3(false);
        if (z2) {
            i = 2131745529;
        } else {
            i = 2131745533;
        }
        es9Var.a.J(fj6.M0(i, null), fj6.M0(2131745536, null), str2, true, !z, new ps9(es9Var, (byte) 0));
    }

    public static void j(AlertDialog$Builder alertDialog$Builder, EditTextBoldCursor editTextBoldCursor, int i, ule uleVar) {
        ze zeVar = alertDialog$Builder.a;
        zeVar.setOnShowListener(new aj4(editTextBoldCursor, (byte) 1));
        zeVar.r(250L);
        if (i != 0 && (zeVar.d(i) instanceof TextView)) {
            ane.X((TextView) zeVar.d(i), yle.k7, uleVar);
        }
    }

    public static void k(e eVar, boolean z, rs9 rs9Var) {
        if (eVar == 0) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putBoolean("onlySelect", true);
        bundle.putBoolean("checkCanWrite", false);
        bundle.putInt("dialogsType", 4);
        an3 an3Var = new an3(bundle);
        an3Var.H2 = new o79(rs9Var, (byte) 12);
        if (z) {
            ?? obj = new Object();
            obj.a = true;
            eVar.showAsSheet(an3Var, obj);
            return;
        }
        eVar.presentFragment(an3Var);
    }
}

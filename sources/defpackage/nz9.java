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
public abstract class nz9 {
    public static EditTextBoldCursor a(Context context, z6c z6cVar, String str, String str2) {
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        editTextBoldCursor.setTextSize(1, 18.0f);
        f8c.X(editTextBoldCursor, d7c.d5, z6cVar);
        editTextBoldCursor.setHintText(str);
        f8c.l(editTextBoldCursor, 34, d7c.B6, z6cVar);
        f8c.l(editTextBoldCursor, 35, d7c.F6, z6cVar);
        editTextBoldCursor.setSingleLine(true);
        editTextBoldCursor.setFocusable(true);
        editTextBoldCursor.setTransformHintToHeaderOnFocus(false);
        editTextBoldCursor.setTransformHintToHeader(true);
        if (str2 == null) {
            str2 = "";
        }
        editTextBoldCursor.setText(str2);
        f8c.F(editTextBoldCursor, d7c.e6, d7c.f6, d7c.j7, z6cVar);
        editTextBoldCursor.setImeOptions(5);
        editTextBoldCursor.setBackgroundDrawable(null);
        editTextBoldCursor.setPadding(0, 0, 0, 0);
        f8c.C(editTextBoldCursor, d7c.fg, z6cVar);
        f8c.l(editTextBoldCursor, 36, d7c.gg, z6cVar);
        return editTextBoldCursor;
    }

    public static d76 b(d76 d76Var, e eVar, final zy9 zy9Var, final boolean z) {
        TL_keyboard.InlineButtonType inlineButtonType;
        TL_iv.textButton textbutton;
        oz9 oz9Var = zy9Var.d;
        if (oz9Var != null && (textbutton = oz9Var.a) != null) {
            inlineButtonType = textbutton.type;
        } else {
            inlineButtonType = null;
        }
        if (inlineButtonType != null) {
            if (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeUrl) {
                i(zy9Var, z);
                return null;
            } else if (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeCopy) {
                h(zy9Var, z);
                return null;
            } else {
                if (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeUserProfile) {
                    zy9Var.f.t3(true);
                    k(eVar, z, new kz9(zy9Var, (byte) 2));
                }
                return null;
            }
        }
        d76Var.b(2131231758, uo6.M0(2131752150, null), new Runnable() {
            @Override
            public final void run() {
                byte b = r3;
                boolean z2 = z;
                zy9 zy9Var2 = zy9Var;
                switch (b) {
                    case 0:
                        nz9.i(zy9Var2, z2);
                        return;
                    default:
                        nz9.h(zy9Var2, z2);
                        return;
                }
            }
        }, false);
        d76Var.b(2131232118, uo6.M0(2131751690, null), new Runnable() {
            @Override
            public final void run() {
                byte b = r3;
                boolean z2 = z;
                zy9 zy9Var2 = zy9Var;
                switch (b) {
                    case 0:
                        nz9.i(zy9Var2, z2);
                        return;
                    default:
                        nz9.h(zy9Var2, z2);
                        return;
                }
            }
        }, false);
        d76Var.b(2131231631, uo6.M0(2131745560, null), new r47(eVar, zy9Var, z, (byte) 20), false);
        d76Var.c0();
        return d76Var;
    }

    public static d76 c(d76 d76Var, e eVar, final Context context, final z6c z6cVar, final xy9 xy9Var, final boolean z) {
        TL_keyboard.PageButton pageButton;
        TL_keyboard.InlineButtonType inlineButtonType;
        int i = xy9Var.b;
        TL_iv.pageBlockButtonRow d = xy9Var.d();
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
                e(context, z6cVar, xy9Var, z);
                return null;
            } else if (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeCopy) {
                d(context, z6cVar, xy9Var, z);
                return null;
            } else {
                if (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeUserProfile) {
                    f(eVar, context, z6cVar, xy9Var, z);
                }
                return null;
            }
        }
        d76Var.b(2131231758, uo6.M0(2131752150, null), new Runnable() {
            @Override
            public final void run() {
                byte b = r5;
                boolean z2 = z;
                xy9 xy9Var2 = xy9Var;
                z6c z6cVar2 = z6cVar;
                Context context2 = context;
                switch (b) {
                    case 0:
                        nz9.e(context2, z6cVar2, xy9Var2, z2);
                        return;
                    default:
                        nz9.d(context2, z6cVar2, xy9Var2, z2);
                        return;
                }
            }
        }, false);
        d76Var.b(2131232118, uo6.M0(2131751690, null), new Runnable() {
            @Override
            public final void run() {
                byte b = r5;
                boolean z2 = z;
                xy9 xy9Var2 = xy9Var;
                z6c z6cVar2 = z6cVar;
                Context context2 = context;
                switch (b) {
                    case 0:
                        nz9.e(context2, z6cVar2, xy9Var2, z2);
                        return;
                    default:
                        nz9.d(context2, z6cVar2, xy9Var2, z2);
                        return;
                }
            }
        }, false);
        d76Var.b(2131231631, uo6.M0(2131745560, null), new bo7(eVar, (Object) context, (Object) z6cVar, (Object) xy9Var, z, (byte) 17), false);
        d76Var.c0();
        return d76Var;
    }

    public static void d(Context context, z6c z6cVar, xy9 xy9Var, boolean z) {
        TL_keyboard.PageButton pageButton;
        TL_keyboard.InlineButtonType inlineButtonType;
        String str;
        int i;
        boolean c = xy9Var.c();
        int i2 = xy9Var.b;
        TL_iv.pageBlockButtonRow d = xy9Var.d();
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
            i = 2131745563;
        } else {
            i = 2131745567;
        }
        g(context, z6cVar, xy9Var, z, uo6.M0(i, null), uo6.M0(2131745571, null), str2, new iz9(xy9Var, (byte) 2));
    }

    public static void e(Context context, z6c z6cVar, xy9 xy9Var, boolean z) {
        TL_keyboard.PageButton pageButton;
        TL_keyboard.InlineButtonType inlineButtonType;
        String str;
        int i;
        boolean c = xy9Var.c();
        int i2 = xy9Var.b;
        TL_iv.pageBlockButtonRow d = xy9Var.d();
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
            i = 2131745562;
        } else {
            i = 2131745566;
        }
        g(context, z6cVar, xy9Var, z, uo6.M0(i, null), uo6.M0(2131745569, null), str2, new iz9(xy9Var, (byte) 0));
    }

    public static void f(e eVar, Context context, z6c z6cVar, xy9 xy9Var, boolean z) {
        TL_keyboard.PageButton pageButton;
        String l;
        AlertDialog$Builder alertDialog$Builder;
        int i;
        boolean c = xy9Var.c();
        LinearLayout j = hd9.j(context, 1);
        int i2 = 0;
        j.setPadding(cn.M(24.0f), 0, cn.M(24.0f), 0);
        String M0 = uo6.M0(2131745570, null);
        int i3 = xy9Var.b;
        TL_iv.pageBlockButtonRow d = xy9Var.d();
        if (d != null && i3 >= 0 && i3 < d.buttons.size()) {
            pageButton = d.buttons.get(i3);
        } else {
            pageButton = null;
        }
        if (pageButton == null) {
            l = "";
        } else {
            l = x2a.l(pageButton.text);
        }
        EditTextBoldCursor a = a(context, z6cVar, M0, l);
        j.addView(a, eff.o(-1, 64));
        fp7 fp7Var = new fp7(a, eVar, z, xy9Var, (byte) 12);
        if (z) {
            alertDialog$Builder = new AlertDialog$Builder(0, z6cVar, context);
        } else {
            alertDialog$Builder = new AlertDialog$Builder(0, z6cVar, context);
        }
        if (c) {
            i = 2131745561;
        } else {
            i = 2131745565;
        }
        String M02 = uo6.M0(i, null);
        ef efVar = alertDialog$Builder.a;
        efVar.V = M02;
        alertDialog$Builder.n(j);
        alertDialog$Builder.j(uo6.M0(2131747396, null), new vh(c, fp7Var, a, xy9Var, (byte) 7));
        if (c) {
            alertDialog$Builder.h(uo6.M0(2131745568, null), new zj9(fp7Var, (byte) 9));
            String M03 = uo6.M0(2131751521, null);
            iz9 iz9Var = new iz9(xy9Var, (byte) 1);
            efVar.t0 = M03;
            efVar.u0 = iz9Var;
            alertDialog$Builder.g(uo6.M0(2131752532, null), null);
            efVar.K0 = true;
            i2 = -4;
        } else {
            alertDialog$Builder.g(uo6.M0(2131752532, null), null);
        }
        j(alertDialog$Builder, a, i2, z6cVar);
    }

    public static void g(Context context, z6c z6cVar, xy9 xy9Var, boolean z, String str, String str2, String str3, iz9 iz9Var) {
        TL_keyboard.PageButton pageButton;
        String l;
        AlertDialog$Builder alertDialog$Builder;
        LinearLayout j = hd9.j(context, 1);
        int i = 0;
        j.setPadding(cn.M(24.0f), 0, cn.M(24.0f), 0);
        String M0 = uo6.M0(2131745570, null);
        int i2 = xy9Var.b;
        TL_iv.pageBlockButtonRow d = xy9Var.d();
        if (d != null && i2 >= 0 && i2 < d.buttons.size()) {
            pageButton = d.buttons.get(i2);
        } else {
            pageButton = null;
        }
        if (pageButton == null) {
            l = "";
        } else {
            l = x2a.l(pageButton.text);
        }
        EditTextBoldCursor a = a(context, z6cVar, M0, l);
        EditTextBoldCursor a2 = a(context, z6cVar, str2, str3);
        j.addView(a, eff.o(-1, 64));
        j.addView(a2, eff.o(-1, 64));
        if (z) {
            alertDialog$Builder = new AlertDialog$Builder(0, z6cVar, context);
        } else {
            alertDialog$Builder = new AlertDialog$Builder(0, z6cVar, context);
        }
        alertDialog$Builder.a.V = str;
        alertDialog$Builder.n(j);
        alertDialog$Builder.j(uo6.M0(2131747396, null), new jk8(a, a2, iz9Var, (byte) 7));
        if (xy9Var.c()) {
            alertDialog$Builder.h(uo6.M0(2131751521, null), new iz9(xy9Var, (byte) 3));
            alertDialog$Builder.g(uo6.M0(2131752532, null), null);
        } else {
            alertDialog$Builder.g(uo6.M0(2131752532, null), null);
        }
        if (!TextUtils.isEmpty(a.getText())) {
            a = a2;
        }
        if (xy9Var.c()) {
            i = -3;
        }
        j(alertDialog$Builder, a, i, z6cVar);
    }

    public static void h(zy9 zy9Var, boolean z) {
        TL_keyboard.InlineButtonType inlineButtonType;
        String l;
        int i;
        TL_iv.textButton textbutton;
        oz9 oz9Var = zy9Var.d;
        if (oz9Var != null && (textbutton = oz9Var.a) != null) {
            inlineButtonType = textbutton.type;
        } else {
            inlineButtonType = null;
        }
        boolean z2 = inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeCopy;
        if (z2) {
            l = ((TL_keyboard.TL_inlineButtonTypeCopy) inlineButtonType).copy_text;
        } else {
            l = x2a.l(zy9Var.e);
        }
        String str = l;
        zy9Var.f.t3(false);
        if (z2) {
            i = 2131745563;
        } else {
            i = 2131745567;
        }
        zy9Var.a.J(uo6.M0(i, null), uo6.M0(2131745571, null), str, false, !z, new kz9(zy9Var, (byte) 1));
    }

    public static void i(zy9 zy9Var, boolean z) {
        TL_keyboard.InlineButtonType inlineButtonType;
        String str;
        int i;
        TL_iv.textButton textbutton;
        oz9 oz9Var = zy9Var.d;
        if (oz9Var != null && (textbutton = oz9Var.a) != null) {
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
        zy9Var.f.t3(false);
        if (z2) {
            i = 2131745562;
        } else {
            i = 2131745566;
        }
        zy9Var.a.J(uo6.M0(i, null), uo6.M0(2131745569, null), str2, true, !z, new kz9(zy9Var, (byte) 0));
    }

    public static void j(AlertDialog$Builder alertDialog$Builder, EditTextBoldCursor editTextBoldCursor, int i, z6c z6cVar) {
        ef efVar = alertDialog$Builder.a;
        efVar.setOnShowListener(new wm4(editTextBoldCursor, (byte) 1));
        efVar.r(250L);
        if (i != 0 && (efVar.d(i) instanceof TextView)) {
            f8c.X((TextView) efVar.d(i), d7c.k7, z6cVar);
        }
    }

    public static void k(e eVar, boolean z, mz9 mz9Var) {
        if (eVar == 0) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putBoolean("onlySelect", true);
        bundle.putBoolean("checkCanWrite", false);
        bundle.putInt("dialogsType", 4);
        eq3 eq3Var = new eq3(bundle);
        eq3Var.H2 = new zj9(mz9Var, (byte) 8);
        if (z) {
            ?? obj = new Object();
            obj.a = true;
            eVar.showAsSheet(eq3Var, obj);
            return;
        }
        eVar.presentFragment(eq3Var);
    }
}

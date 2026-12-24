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
public abstract class o0a {
    public static EditTextBoldCursor a(Context context, h8c h8cVar, String str, String str2) {
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        editTextBoldCursor.setTextSize(1, 18.0f);
        n9c.X(editTextBoldCursor, l8c.d5, h8cVar);
        editTextBoldCursor.setHintText(str);
        n9c.l(editTextBoldCursor, 34, l8c.B6, h8cVar);
        n9c.l(editTextBoldCursor, 35, l8c.F6, h8cVar);
        editTextBoldCursor.setSingleLine(true);
        editTextBoldCursor.setFocusable(true);
        editTextBoldCursor.setTransformHintToHeaderOnFocus(false);
        editTextBoldCursor.setTransformHintToHeader(true);
        if (str2 == null) {
            str2 = "";
        }
        editTextBoldCursor.setText(str2);
        n9c.F(editTextBoldCursor, l8c.e6, l8c.f6, l8c.j7, h8cVar);
        editTextBoldCursor.setImeOptions(5);
        editTextBoldCursor.setBackgroundDrawable(null);
        editTextBoldCursor.setPadding(0, 0, 0, 0);
        n9c.C(editTextBoldCursor, l8c.fg, h8cVar);
        n9c.l(editTextBoldCursor, 36, l8c.gg, h8cVar);
        return editTextBoldCursor;
    }

    public static g76 b(g76 g76Var, e eVar, final a0a a0aVar, final boolean z) {
        TL_keyboard.InlineButtonType inlineButtonType;
        TL_iv.textButton textbutton;
        p0a p0aVar = a0aVar.d;
        if (p0aVar != null && (textbutton = p0aVar.a) != null) {
            inlineButtonType = textbutton.type;
        } else {
            inlineButtonType = null;
        }
        if (inlineButtonType != null) {
            if (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeUrl) {
                i(a0aVar, z);
                return null;
            } else if (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeCopy) {
                h(a0aVar, z);
                return null;
            } else {
                if (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeUserProfile) {
                    a0aVar.f.s3(true);
                    k(eVar, z, new l0a(a0aVar, (byte) 2));
                }
                return null;
            }
        }
        g76Var.b(2131231758, xo6.M0(2131752150, null), new Runnable() {
            @Override
            public final void run() {
                byte b = r3;
                boolean z2 = z;
                a0a a0aVar2 = a0aVar;
                switch (b) {
                    case 0:
                        o0a.i(a0aVar2, z2);
                        return;
                    default:
                        o0a.h(a0aVar2, z2);
                        return;
                }
            }
        }, false);
        g76Var.b(2131232118, xo6.M0(2131751690, null), new Runnable() {
            @Override
            public final void run() {
                byte b = r3;
                boolean z2 = z;
                a0a a0aVar2 = a0aVar;
                switch (b) {
                    case 0:
                        o0a.i(a0aVar2, z2);
                        return;
                    default:
                        o0a.h(a0aVar2, z2);
                        return;
                }
            }
        }, false);
        g76Var.b(2131231631, xo6.M0(2131745557, null), new f57(eVar, a0aVar, z, (byte) 20), false);
        g76Var.c0();
        return g76Var;
    }

    public static g76 c(g76 g76Var, e eVar, final Context context, final h8c h8cVar, final yz9 yz9Var, final boolean z) {
        TL_keyboard.PageButton pageButton;
        TL_keyboard.InlineButtonType inlineButtonType;
        int i = yz9Var.b;
        TL_iv.pageBlockButtonRow d = yz9Var.d();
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
                e(context, h8cVar, yz9Var, z);
                return null;
            } else if (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeCopy) {
                d(context, h8cVar, yz9Var, z);
                return null;
            } else {
                if (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeUserProfile) {
                    f(eVar, context, h8cVar, yz9Var, z);
                }
                return null;
            }
        }
        g76Var.b(2131231758, xo6.M0(2131752150, null), new Runnable() {
            @Override
            public final void run() {
                byte b = r5;
                boolean z2 = z;
                yz9 yz9Var2 = yz9Var;
                h8c h8cVar2 = h8cVar;
                Context context2 = context;
                switch (b) {
                    case 0:
                        o0a.e(context2, h8cVar2, yz9Var2, z2);
                        return;
                    default:
                        o0a.d(context2, h8cVar2, yz9Var2, z2);
                        return;
                }
            }
        }, false);
        g76Var.b(2131232118, xo6.M0(2131751690, null), new Runnable() {
            @Override
            public final void run() {
                byte b = r5;
                boolean z2 = z;
                yz9 yz9Var2 = yz9Var;
                h8c h8cVar2 = h8cVar;
                Context context2 = context;
                switch (b) {
                    case 0:
                        o0a.e(context2, h8cVar2, yz9Var2, z2);
                        return;
                    default:
                        o0a.d(context2, h8cVar2, yz9Var2, z2);
                        return;
                }
            }
        }, false);
        g76Var.b(2131231631, xo6.M0(2131745557, null), new oo7(eVar, (Object) context, (Object) h8cVar, (Object) yz9Var, z, (byte) 17), false);
        g76Var.c0();
        return g76Var;
    }

    public static void d(Context context, h8c h8cVar, yz9 yz9Var, boolean z) {
        TL_keyboard.PageButton pageButton;
        TL_keyboard.InlineButtonType inlineButtonType;
        String str;
        int i;
        boolean c = yz9Var.c();
        int i2 = yz9Var.b;
        TL_iv.pageBlockButtonRow d = yz9Var.d();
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
            i = 2131745560;
        } else {
            i = 2131745564;
        }
        g(context, h8cVar, yz9Var, z, xo6.M0(i, null), xo6.M0(2131745568, null), str2, new j0a(yz9Var, (byte) 2));
    }

    public static void e(Context context, h8c h8cVar, yz9 yz9Var, boolean z) {
        TL_keyboard.PageButton pageButton;
        TL_keyboard.InlineButtonType inlineButtonType;
        String str;
        int i;
        boolean c = yz9Var.c();
        int i2 = yz9Var.b;
        TL_iv.pageBlockButtonRow d = yz9Var.d();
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
            i = 2131745559;
        } else {
            i = 2131745563;
        }
        g(context, h8cVar, yz9Var, z, xo6.M0(i, null), xo6.M0(2131745566, null), str2, new j0a(yz9Var, (byte) 0));
    }

    public static void f(e eVar, Context context, h8c h8cVar, yz9 yz9Var, boolean z) {
        TL_keyboard.PageButton pageButton;
        String l;
        AlertDialog$Builder alertDialog$Builder;
        int i;
        boolean c = yz9Var.c();
        LinearLayout j = dg9.j(context, 1);
        int i2 = 0;
        j.setPadding(cn.M(24.0f), 0, cn.M(24.0f), 0);
        String M0 = xo6.M0(2131745567, null);
        int i3 = yz9Var.b;
        TL_iv.pageBlockButtonRow d = yz9Var.d();
        if (d != null && i3 >= 0 && i3 < d.buttons.size()) {
            pageButton = d.buttons.get(i3);
        } else {
            pageButton = null;
        }
        if (pageButton == null) {
            l = "";
        } else {
            l = y3a.l(pageButton.text);
        }
        EditTextBoldCursor a = a(context, h8cVar, M0, l);
        j.addView(a, mgf.o(-1, 64));
        sp7 sp7Var = new sp7(a, eVar, z, yz9Var, (byte) 12);
        if (z) {
            alertDialog$Builder = new AlertDialog$Builder(0, h8cVar, context);
        } else {
            alertDialog$Builder = new AlertDialog$Builder(0, h8cVar, context);
        }
        if (c) {
            i = 2131745558;
        } else {
            i = 2131745562;
        }
        String M02 = xo6.M0(i, null);
        ef efVar = alertDialog$Builder.a;
        efVar.V = M02;
        alertDialog$Builder.n(j);
        alertDialog$Builder.j(xo6.M0(2131747393, null), new vh(c, sp7Var, a, yz9Var, (byte) 7));
        if (c) {
            alertDialog$Builder.h(xo6.M0(2131745565, null), new jk9(sp7Var, (byte) 10));
            String M03 = xo6.M0(2131751521, null);
            j0a j0aVar = new j0a(yz9Var, (byte) 1);
            efVar.t0 = M03;
            efVar.u0 = j0aVar;
            alertDialog$Builder.g(xo6.M0(2131752532, null), null);
            efVar.K0 = true;
            i2 = -4;
        } else {
            alertDialog$Builder.g(xo6.M0(2131752532, null), null);
        }
        j(alertDialog$Builder, a, i2, h8cVar);
    }

    public static void g(Context context, h8c h8cVar, yz9 yz9Var, boolean z, String str, String str2, String str3, j0a j0aVar) {
        TL_keyboard.PageButton pageButton;
        String l;
        AlertDialog$Builder alertDialog$Builder;
        LinearLayout j = dg9.j(context, 1);
        int i = 0;
        j.setPadding(cn.M(24.0f), 0, cn.M(24.0f), 0);
        String M0 = xo6.M0(2131745567, null);
        int i2 = yz9Var.b;
        TL_iv.pageBlockButtonRow d = yz9Var.d();
        if (d != null && i2 >= 0 && i2 < d.buttons.size()) {
            pageButton = d.buttons.get(i2);
        } else {
            pageButton = null;
        }
        if (pageButton == null) {
            l = "";
        } else {
            l = y3a.l(pageButton.text);
        }
        EditTextBoldCursor a = a(context, h8cVar, M0, l);
        EditTextBoldCursor a2 = a(context, h8cVar, str2, str3);
        j.addView(a, mgf.o(-1, 64));
        j.addView(a2, mgf.o(-1, 64));
        if (z) {
            alertDialog$Builder = new AlertDialog$Builder(0, h8cVar, context);
        } else {
            alertDialog$Builder = new AlertDialog$Builder(0, h8cVar, context);
        }
        alertDialog$Builder.a.V = str;
        alertDialog$Builder.n(j);
        alertDialog$Builder.j(xo6.M0(2131747393, null), new kl8(a, a2, j0aVar, (byte) 7));
        if (yz9Var.c()) {
            alertDialog$Builder.h(xo6.M0(2131751521, null), new j0a(yz9Var, (byte) 3));
            alertDialog$Builder.g(xo6.M0(2131752532, null), null);
        } else {
            alertDialog$Builder.g(xo6.M0(2131752532, null), null);
        }
        if (!TextUtils.isEmpty(a.getText())) {
            a = a2;
        }
        if (yz9Var.c()) {
            i = -3;
        }
        j(alertDialog$Builder, a, i, h8cVar);
    }

    public static void h(a0a a0aVar, boolean z) {
        TL_keyboard.InlineButtonType inlineButtonType;
        String l;
        int i;
        TL_iv.textButton textbutton;
        p0a p0aVar = a0aVar.d;
        if (p0aVar != null && (textbutton = p0aVar.a) != null) {
            inlineButtonType = textbutton.type;
        } else {
            inlineButtonType = null;
        }
        boolean z2 = inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeCopy;
        if (z2) {
            l = ((TL_keyboard.TL_inlineButtonTypeCopy) inlineButtonType).copy_text;
        } else {
            l = y3a.l(a0aVar.e);
        }
        String str = l;
        a0aVar.f.s3(false);
        if (z2) {
            i = 2131745560;
        } else {
            i = 2131745564;
        }
        a0aVar.a.J(xo6.M0(i, null), xo6.M0(2131745568, null), str, false, !z, new l0a(a0aVar, (byte) 1));
    }

    public static void i(a0a a0aVar, boolean z) {
        TL_keyboard.InlineButtonType inlineButtonType;
        String str;
        int i;
        TL_iv.textButton textbutton;
        p0a p0aVar = a0aVar.d;
        if (p0aVar != null && (textbutton = p0aVar.a) != null) {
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
        a0aVar.f.s3(false);
        if (z2) {
            i = 2131745559;
        } else {
            i = 2131745563;
        }
        a0aVar.a.J(xo6.M0(i, null), xo6.M0(2131745566, null), str2, true, !z, new l0a(a0aVar, (byte) 0));
    }

    public static void j(AlertDialog$Builder alertDialog$Builder, EditTextBoldCursor editTextBoldCursor, int i, h8c h8cVar) {
        ef efVar = alertDialog$Builder.a;
        efVar.setOnShowListener(new ym4(editTextBoldCursor, (byte) 1));
        efVar.r(250L);
        if (i != 0 && (efVar.d(i) instanceof TextView)) {
            n9c.X((TextView) efVar.d(i), l8c.k7, h8cVar);
        }
    }

    public static void k(e eVar, boolean z, n0a n0aVar) {
        if (eVar == 0) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putBoolean("onlySelect", true);
        bundle.putBoolean("checkCanWrite", false);
        bundle.putInt("dialogsType", 4);
        gq3 gq3Var = new gq3(bundle);
        gq3Var.H2 = new jk9(n0aVar, (byte) 9);
        if (z) {
            ?? obj = new Object();
            obj.a = true;
            eVar.showAsSheet(gq3Var, obj);
            return;
        }
        eVar.presentFragment(gq3Var);
    }
}

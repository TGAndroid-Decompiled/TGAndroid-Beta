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
public abstract class bq9 {
    public static EditTextBoldCursor a(Context context, nvb nvbVar, String str, String str2) {
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        editTextBoldCursor.setTextSize(1, 18.0f);
        qwb.X(editTextBoldCursor, svb.j5, nvbVar);
        editTextBoldCursor.setHintText(str);
        qwb.l(editTextBoldCursor, 34, svb.H6, nvbVar);
        qwb.l(editTextBoldCursor, 35, svb.L6, nvbVar);
        editTextBoldCursor.setSingleLine(true);
        editTextBoldCursor.setFocusable(true);
        editTextBoldCursor.setTransformHintToHeaderOnFocus(false);
        editTextBoldCursor.setTransformHintToHeader(true);
        if (str2 == null) {
            str2 = "";
        }
        editTextBoldCursor.setText(str2);
        qwb.F(editTextBoldCursor, svb.k6, svb.l6, svb.p7, nvbVar);
        editTextBoldCursor.setImeOptions(5);
        editTextBoldCursor.setBackgroundDrawable(null);
        editTextBoldCursor.setPadding(0, 0, 0, 0);
        qwb.C(editTextBoldCursor, svb.lg, nvbVar);
        qwb.l(editTextBoldCursor, 36, svb.mg, nvbVar);
        return editTextBoldCursor;
    }

    public static sy5 b(sy5 sy5Var, e eVar, final np9 np9Var, final boolean z) {
        TL_keyboard.InlineButtonType inlineButtonType;
        TL_iv.textButton textbutton;
        cq9 cq9Var = np9Var.d;
        if (cq9Var != null && (textbutton = cq9Var.a) != null) {
            inlineButtonType = textbutton.type;
        } else {
            inlineButtonType = null;
        }
        if (inlineButtonType != null) {
            if (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeUrl) {
                i(np9Var, z);
                return null;
            } else if (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeCopy) {
                h(np9Var, z);
                return null;
            } else {
                if (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeUserProfile) {
                    np9Var.f.r3(true);
                    k(eVar, z, new yp9(np9Var, (byte) 2));
                }
                return null;
            }
        }
        sy5Var.b(2131231752, fg6.M0(2131752184, null), new Runnable() {
            @Override
            public final void run() {
                byte b = r3;
                boolean z2 = z;
                np9 np9Var2 = np9Var;
                switch (b) {
                    case 0:
                        bq9.i(np9Var2, z2);
                        return;
                    default:
                        bq9.h(np9Var2, z2);
                        return;
                }
            }
        }, false);
        sy5Var.b(2131232111, fg6.M0(2131751725, null), new Runnable() {
            @Override
            public final void run() {
                byte b = r3;
                boolean z2 = z;
                np9 np9Var2 = np9Var;
                switch (b) {
                    case 0:
                        bq9.i(np9Var2, z2);
                        return;
                    default:
                        bq9.h(np9Var2, z2);
                        return;
                }
            }
        }, false);
        sy5Var.b(2131231628, fg6.M0(2131745671, null), new jw6(eVar, np9Var, z, (byte) 19), false);
        sy5Var.c0();
        return sy5Var;
    }

    public static sy5 c(sy5 sy5Var, e eVar, final Context context, final nvb nvbVar, final lp9 lp9Var, final boolean z) {
        TL_keyboard.PageButton pageButton;
        TL_keyboard.InlineButtonType inlineButtonType;
        int i = lp9Var.b;
        TL_iv.pageBlockButtonRow d = lp9Var.d();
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
                e(context, nvbVar, lp9Var, z);
                return null;
            } else if (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeCopy) {
                d(context, nvbVar, lp9Var, z);
                return null;
            } else {
                if (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeUserProfile) {
                    f(eVar, context, nvbVar, lp9Var, z);
                }
                return null;
            }
        }
        sy5Var.b(2131231752, fg6.M0(2131752184, null), new Runnable() {
            @Override
            public final void run() {
                byte b = r5;
                boolean z2 = z;
                lp9 lp9Var2 = lp9Var;
                nvb nvbVar2 = nvbVar;
                Context context2 = context;
                switch (b) {
                    case 0:
                        bq9.e(context2, nvbVar2, lp9Var2, z2);
                        return;
                    default:
                        bq9.d(context2, nvbVar2, lp9Var2, z2);
                        return;
                }
            }
        }, false);
        sy5Var.b(2131232111, fg6.M0(2131751725, null), new Runnable() {
            @Override
            public final void run() {
                byte b = r5;
                boolean z2 = z;
                lp9 lp9Var2 = lp9Var;
                nvb nvbVar2 = nvbVar;
                Context context2 = context;
                switch (b) {
                    case 0:
                        bq9.e(context2, nvbVar2, lp9Var2, z2);
                        return;
                    default:
                        bq9.d(context2, nvbVar2, lp9Var2, z2);
                        return;
                }
            }
        }, false);
        sy5Var.b(2131231628, fg6.M0(2131745671, null), new pf7(eVar, (Object) context, (Object) nvbVar, (Object) lp9Var, z, (byte) 17), false);
        sy5Var.c0();
        return sy5Var;
    }

    public static void d(Context context, nvb nvbVar, lp9 lp9Var, boolean z) {
        TL_keyboard.PageButton pageButton;
        TL_keyboard.InlineButtonType inlineButtonType;
        String str;
        int i;
        boolean c = lp9Var.c();
        int i2 = lp9Var.b;
        TL_iv.pageBlockButtonRow d = lp9Var.d();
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
            i = 2131745674;
        } else {
            i = 2131745678;
        }
        g(context, nvbVar, lp9Var, z, fg6.M0(i, null), fg6.M0(2131745682, null), str2, new wp9(lp9Var, (byte) 2));
    }

    public static void e(Context context, nvb nvbVar, lp9 lp9Var, boolean z) {
        TL_keyboard.PageButton pageButton;
        TL_keyboard.InlineButtonType inlineButtonType;
        String str;
        int i;
        boolean c = lp9Var.c();
        int i2 = lp9Var.b;
        TL_iv.pageBlockButtonRow d = lp9Var.d();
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
            i = 2131745673;
        } else {
            i = 2131745677;
        }
        g(context, nvbVar, lp9Var, z, fg6.M0(i, null), fg6.M0(2131745680, null), str2, new wp9(lp9Var, (byte) 0));
    }

    public static void f(e eVar, Context context, nvb nvbVar, lp9 lp9Var, boolean z) {
        TL_keyboard.PageButton pageButton;
        String l;
        AlertDialog$Builder alertDialog$Builder;
        int i;
        boolean c = lp9Var.c();
        LinearLayout j = to9.j(context, 1);
        int i2 = 0;
        j.setPadding(ul.M(24.0f), 0, ul.M(24.0f), 0);
        String M0 = fg6.M0(2131745681, null);
        int i3 = lp9Var.b;
        TL_iv.pageBlockButtonRow d = lp9Var.d();
        if (d != null && i3 >= 0 && i3 < d.buttons.size()) {
            pageButton = d.buttons.get(i3);
        } else {
            pageButton = null;
        }
        if (pageButton == null) {
            l = "";
        } else {
            l = mt9.l(pageButton.text);
        }
        EditTextBoldCursor a = a(context, nvbVar, M0, l);
        j.addView(a, n0f.o(-1, 64));
        hg7 hg7Var = new hg7(a, eVar, z, lp9Var, (byte) 13);
        if (z) {
            alertDialog$Builder = new AlertDialog$Builder(0, nvbVar, context);
        } else {
            alertDialog$Builder = new AlertDialog$Builder(0, nvbVar, context);
        }
        if (c) {
            i = 2131745672;
        } else {
            i = 2131745676;
        }
        String M02 = fg6.M0(i, null);
        wd wdVar = alertDialog$Builder.a;
        wdVar.S = M02;
        alertDialog$Builder.n(j);
        alertDialog$Builder.j(fg6.M0(2131747506, null), new og(c, hg7Var, a, lp9Var, (byte) 7));
        if (c) {
            alertDialog$Builder.h(fg6.M0(2131745679, null), new am9(hg7Var, (byte) 5));
            String M03 = fg6.M0(2131751556, null);
            wp9 wp9Var = new wp9(lp9Var, (byte) 1);
            wdVar.q0 = M03;
            wdVar.r0 = wp9Var;
            alertDialog$Builder.g(fg6.M0(2131752563, null), null);
            wdVar.H0 = true;
            i2 = -4;
        } else {
            alertDialog$Builder.g(fg6.M0(2131752563, null), null);
        }
        j(alertDialog$Builder, a, i2, nvbVar);
    }

    public static void g(Context context, nvb nvbVar, lp9 lp9Var, boolean z, String str, String str2, String str3, wp9 wp9Var) {
        TL_keyboard.PageButton pageButton;
        String l;
        AlertDialog$Builder alertDialog$Builder;
        LinearLayout j = to9.j(context, 1);
        int i = 0;
        j.setPadding(ul.M(24.0f), 0, ul.M(24.0f), 0);
        String M0 = fg6.M0(2131745681, null);
        int i2 = lp9Var.b;
        TL_iv.pageBlockButtonRow d = lp9Var.d();
        if (d != null && i2 >= 0 && i2 < d.buttons.size()) {
            pageButton = d.buttons.get(i2);
        } else {
            pageButton = null;
        }
        if (pageButton == null) {
            l = "";
        } else {
            l = mt9.l(pageButton.text);
        }
        EditTextBoldCursor a = a(context, nvbVar, M0, l);
        EditTextBoldCursor a2 = a(context, nvbVar, str2, str3);
        j.addView(a, n0f.o(-1, 64));
        j.addView(a2, n0f.o(-1, 64));
        if (z) {
            alertDialog$Builder = new AlertDialog$Builder(0, nvbVar, context);
        } else {
            alertDialog$Builder = new AlertDialog$Builder(0, nvbVar, context);
        }
        alertDialog$Builder.a.S = str;
        alertDialog$Builder.n(j);
        alertDialog$Builder.j(fg6.M0(2131747506, null), new db8(a, a2, wp9Var, (byte) 7));
        if (lp9Var.c()) {
            alertDialog$Builder.h(fg6.M0(2131751556, null), new wp9(lp9Var, (byte) 3));
            alertDialog$Builder.g(fg6.M0(2131752563, null), null);
        } else {
            alertDialog$Builder.g(fg6.M0(2131752563, null), null);
        }
        if (!TextUtils.isEmpty(a.getText())) {
            a = a2;
        }
        if (lp9Var.c()) {
            i = -3;
        }
        j(alertDialog$Builder, a, i, nvbVar);
    }

    public static void h(np9 np9Var, boolean z) {
        TL_keyboard.InlineButtonType inlineButtonType;
        String l;
        int i;
        TL_iv.textButton textbutton;
        cq9 cq9Var = np9Var.d;
        if (cq9Var != null && (textbutton = cq9Var.a) != null) {
            inlineButtonType = textbutton.type;
        } else {
            inlineButtonType = null;
        }
        boolean z2 = inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeCopy;
        if (z2) {
            l = ((TL_keyboard.TL_inlineButtonTypeCopy) inlineButtonType).copy_text;
        } else {
            l = mt9.l(np9Var.e);
        }
        String str = l;
        np9Var.f.r3(false);
        if (z2) {
            i = 2131745674;
        } else {
            i = 2131745678;
        }
        np9Var.a.J(fg6.M0(i, null), fg6.M0(2131745682, null), str, false, !z, new yp9(np9Var, (byte) 1));
    }

    public static void i(np9 np9Var, boolean z) {
        TL_keyboard.InlineButtonType inlineButtonType;
        String str;
        int i;
        TL_iv.textButton textbutton;
        cq9 cq9Var = np9Var.d;
        if (cq9Var != null && (textbutton = cq9Var.a) != null) {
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
        np9Var.f.r3(false);
        if (z2) {
            i = 2131745673;
        } else {
            i = 2131745677;
        }
        np9Var.a.J(fg6.M0(i, null), fg6.M0(2131745680, null), str2, true, !z, new yp9(np9Var, (byte) 0));
    }

    public static void j(AlertDialog$Builder alertDialog$Builder, EditTextBoldCursor editTextBoldCursor, int i, nvb nvbVar) {
        wd wdVar = alertDialog$Builder.a;
        wdVar.setOnShowListener(new mh4(editTextBoldCursor, (byte) 1));
        wdVar.t(250L);
        if (i != 0 && (wdVar.f(i) instanceof TextView)) {
            qwb.X((TextView) wdVar.f(i), svb.q7, nvbVar);
        }
    }

    public static void k(e eVar, boolean z, aq9 aq9Var) {
        if (eVar == 0) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putBoolean("onlySelect", true);
        bundle.putBoolean("checkCanWrite", false);
        bundle.putInt("dialogsType", 4);
        xl3 xl3Var = new xl3(bundle);
        xl3Var.E2 = new am9(aq9Var, (byte) 4);
        if (z) {
            ?? obj = new Object();
            obj.a = true;
            eVar.showAsSheet(xl3Var, obj);
            return;
        }
        eVar.presentFragment(xl3Var);
    }
}

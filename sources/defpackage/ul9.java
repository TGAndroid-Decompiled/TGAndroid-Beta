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
public abstract class ul9 {
    public static EditTextBoldCursor a(Context context, wqb wqbVar, String str, String str2) {
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        editTextBoldCursor.setTextSize(1, 18.0f);
        asb.X(editTextBoldCursor, brb.j5, wqbVar);
        editTextBoldCursor.setHintText(str);
        asb.l(editTextBoldCursor, 34, brb.H6, wqbVar);
        asb.l(editTextBoldCursor, 35, brb.L6, wqbVar);
        editTextBoldCursor.setSingleLine(true);
        editTextBoldCursor.setFocusable(true);
        editTextBoldCursor.setTransformHintToHeaderOnFocus(false);
        editTextBoldCursor.setTransformHintToHeader(true);
        if (str2 == null) {
            str2 = "";
        }
        editTextBoldCursor.setText(str2);
        asb.F(editTextBoldCursor, brb.k6, brb.l6, brb.p7, wqbVar);
        editTextBoldCursor.setImeOptions(5);
        editTextBoldCursor.setBackgroundDrawable(null);
        editTextBoldCursor.setPadding(0, 0, 0, 0);
        asb.C(editTextBoldCursor, brb.lg, wqbVar);
        asb.l(editTextBoldCursor, 36, brb.mg, wqbVar);
        return editTextBoldCursor;
    }

    public static bw5 b(bw5 bw5Var, e eVar, final gl9 gl9Var, final boolean z) {
        TL_keyboard.InlineButtonType inlineButtonType;
        TL_iv.textButton textbutton;
        vl9 vl9Var = gl9Var.d;
        if (vl9Var != null && (textbutton = vl9Var.a) != null) {
            inlineButtonType = textbutton.type;
        } else {
            inlineButtonType = null;
        }
        if (inlineButtonType != null) {
            if (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeUrl) {
                i(gl9Var, z);
                return null;
            } else if (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeCopy) {
                h(gl9Var, z);
                return null;
            } else {
                if (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeUserProfile) {
                    gl9Var.f.m3(true);
                    k(eVar, z, new rl9(gl9Var, (byte) 2));
                }
                return null;
            }
        }
        bw5Var.b(2131231750, nd6.M0(2131752159, null), new Runnable() {
            @Override
            public final void run() {
                byte b = r3;
                boolean z2 = z;
                gl9 gl9Var2 = gl9Var;
                switch (b) {
                    case 0:
                        ul9.i(gl9Var2, z2);
                        return;
                    default:
                        ul9.h(gl9Var2, z2);
                        return;
                }
            }
        }, false);
        bw5Var.b(2131232109, nd6.M0(2131751700, null), new Runnable() {
            @Override
            public final void run() {
                byte b = r3;
                boolean z2 = z;
                gl9 gl9Var2 = gl9Var;
                switch (b) {
                    case 0:
                        ul9.i(gl9Var2, z2);
                        return;
                    default:
                        ul9.h(gl9Var2, z2);
                        return;
                }
            }
        }, false);
        bw5Var.b(2131231626, nd6.M0(2131745694, null), new tt6(eVar, gl9Var, z, (byte) 18), false);
        bw5Var.a0();
        return bw5Var;
    }

    public static bw5 c(bw5 bw5Var, e eVar, final Context context, final wqb wqbVar, final el9 el9Var, final boolean z) {
        TL_keyboard.PageButton pageButton;
        TL_keyboard.InlineButtonType inlineButtonType;
        int i = el9Var.b;
        TL_iv.pageBlockButtonRow d = el9Var.d();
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
                e(context, wqbVar, el9Var, z);
                return null;
            } else if (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeCopy) {
                d(context, wqbVar, el9Var, z);
                return null;
            } else {
                if (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeUserProfile) {
                    f(eVar, context, wqbVar, el9Var, z);
                }
                return null;
            }
        }
        bw5Var.b(2131231750, nd6.M0(2131752159, null), new Runnable() {
            @Override
            public final void run() {
                byte b = r5;
                boolean z2 = z;
                el9 el9Var2 = el9Var;
                wqb wqbVar2 = wqbVar;
                Context context2 = context;
                switch (b) {
                    case 0:
                        ul9.e(context2, wqbVar2, el9Var2, z2);
                        return;
                    default:
                        ul9.d(context2, wqbVar2, el9Var2, z2);
                        return;
                }
            }
        }, false);
        bw5Var.b(2131232109, nd6.M0(2131751700, null), new Runnable() {
            @Override
            public final void run() {
                byte b = r5;
                boolean z2 = z;
                el9 el9Var2 = el9Var;
                wqb wqbVar2 = wqbVar;
                Context context2 = context;
                switch (b) {
                    case 0:
                        ul9.e(context2, wqbVar2, el9Var2, z2);
                        return;
                    default:
                        ul9.d(context2, wqbVar2, el9Var2, z2);
                        return;
                }
            }
        }, false);
        bw5Var.b(2131231626, nd6.M0(2131745694, null), new zc7(eVar, (Object) context, (Object) wqbVar, (Object) el9Var, z, (byte) 17), false);
        bw5Var.a0();
        return bw5Var;
    }

    public static void d(Context context, wqb wqbVar, el9 el9Var, boolean z) {
        TL_keyboard.PageButton pageButton;
        TL_keyboard.InlineButtonType inlineButtonType;
        String str;
        int i;
        boolean c = el9Var.c();
        int i2 = el9Var.b;
        TL_iv.pageBlockButtonRow d = el9Var.d();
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
            i = 2131745697;
        } else {
            i = 2131745701;
        }
        g(context, wqbVar, el9Var, z, nd6.M0(i, null), nd6.M0(2131745705, null), str2, new pl9(el9Var, (byte) 2));
    }

    public static void e(Context context, wqb wqbVar, el9 el9Var, boolean z) {
        TL_keyboard.PageButton pageButton;
        TL_keyboard.InlineButtonType inlineButtonType;
        String str;
        int i;
        boolean c = el9Var.c();
        int i2 = el9Var.b;
        TL_iv.pageBlockButtonRow d = el9Var.d();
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
            i = 2131745696;
        } else {
            i = 2131745700;
        }
        g(context, wqbVar, el9Var, z, nd6.M0(i, null), nd6.M0(2131745703, null), str2, new pl9(el9Var, (byte) 0));
    }

    public static void f(e eVar, Context context, wqb wqbVar, el9 el9Var, boolean z) {
        TL_keyboard.PageButton pageButton;
        String l;
        AlertDialog$Builder alertDialog$Builder;
        int i;
        boolean c = el9Var.c();
        LinearLayout j = mk9.j(context, 1);
        int i2 = 0;
        j.setPadding(hm.L(24.0f), 0, hm.L(24.0f), 0);
        String M0 = nd6.M0(2131745704, null);
        int i3 = el9Var.b;
        TL_iv.pageBlockButtonRow d = el9Var.d();
        if (d != null && i3 >= 0 && i3 < d.buttons.size()) {
            pageButton = d.buttons.get(i3);
        } else {
            pageButton = null;
        }
        if (pageButton == null) {
            l = "";
        } else {
            l = ep9.l(pageButton.text);
        }
        EditTextBoldCursor a = a(context, wqbVar, M0, l);
        j.addView(a, dve.o(-1, 64));
        pd7 pd7Var = new pd7(a, eVar, z, el9Var, (byte) 10);
        if (z) {
            alertDialog$Builder = new AlertDialog$Builder(0, wqbVar, context);
        } else {
            alertDialog$Builder = new AlertDialog$Builder(0, wqbVar, context);
        }
        if (c) {
            i = 2131745695;
        } else {
            i = 2131745699;
        }
        String M02 = nd6.M0(i, null);
        ie ieVar = alertDialog$Builder.a;
        ieVar.S = M02;
        alertDialog$Builder.n(j);
        alertDialog$Builder.j(nd6.M0(2131747526, null), new ah(c, pd7Var, a, el9Var, (byte) 7));
        if (c) {
            alertDialog$Builder.h(nd6.M0(2131745702, null), new y89(pd7Var, (byte) 8));
            String M03 = nd6.M0(2131751531, null);
            pl9 pl9Var = new pl9(el9Var, (byte) 1);
            ieVar.q0 = M03;
            ieVar.r0 = pl9Var;
            alertDialog$Builder.g(nd6.M0(2131752538, null), null);
            ieVar.K0 = true;
            i2 = -4;
        } else {
            alertDialog$Builder.g(nd6.M0(2131752538, null), null);
        }
        j(alertDialog$Builder, a, i2, wqbVar);
    }

    public static void g(Context context, wqb wqbVar, el9 el9Var, boolean z, String str, String str2, String str3, pl9 pl9Var) {
        TL_keyboard.PageButton pageButton;
        String l;
        AlertDialog$Builder alertDialog$Builder;
        LinearLayout j = mk9.j(context, 1);
        int i = 0;
        j.setPadding(hm.L(24.0f), 0, hm.L(24.0f), 0);
        String M0 = nd6.M0(2131745704, null);
        int i2 = el9Var.b;
        TL_iv.pageBlockButtonRow d = el9Var.d();
        if (d != null && i2 >= 0 && i2 < d.buttons.size()) {
            pageButton = d.buttons.get(i2);
        } else {
            pageButton = null;
        }
        if (pageButton == null) {
            l = "";
        } else {
            l = ep9.l(pageButton.text);
        }
        EditTextBoldCursor a = a(context, wqbVar, M0, l);
        EditTextBoldCursor a2 = a(context, wqbVar, str2, str3);
        j.addView(a, dve.o(-1, 64));
        j.addView(a2, dve.o(-1, 64));
        if (z) {
            alertDialog$Builder = new AlertDialog$Builder(0, wqbVar, context);
        } else {
            alertDialog$Builder = new AlertDialog$Builder(0, wqbVar, context);
        }
        alertDialog$Builder.a.S = str;
        alertDialog$Builder.n(j);
        alertDialog$Builder.j(nd6.M0(2131747526, null), new w68(a, a2, pl9Var, (byte) 7));
        if (el9Var.c()) {
            alertDialog$Builder.h(nd6.M0(2131751531, null), new pl9(el9Var, (byte) 3));
            alertDialog$Builder.g(nd6.M0(2131752538, null), null);
        } else {
            alertDialog$Builder.g(nd6.M0(2131752538, null), null);
        }
        if (!TextUtils.isEmpty(a.getText())) {
            a = a2;
        }
        if (el9Var.c()) {
            i = -3;
        }
        j(alertDialog$Builder, a, i, wqbVar);
    }

    public static void h(gl9 gl9Var, boolean z) {
        TL_keyboard.InlineButtonType inlineButtonType;
        String l;
        int i;
        TL_iv.textButton textbutton;
        vl9 vl9Var = gl9Var.d;
        if (vl9Var != null && (textbutton = vl9Var.a) != null) {
            inlineButtonType = textbutton.type;
        } else {
            inlineButtonType = null;
        }
        boolean z2 = inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeCopy;
        if (z2) {
            l = ((TL_keyboard.TL_inlineButtonTypeCopy) inlineButtonType).copy_text;
        } else {
            l = ep9.l(gl9Var.e);
        }
        String str = l;
        gl9Var.f.m3(false);
        if (z2) {
            i = 2131745697;
        } else {
            i = 2131745701;
        }
        gl9Var.a.I(nd6.M0(i, null), nd6.M0(2131745705, null), str, false, !z, new rl9(gl9Var, (byte) 1));
    }

    public static void i(gl9 gl9Var, boolean z) {
        TL_keyboard.InlineButtonType inlineButtonType;
        String str;
        int i;
        TL_iv.textButton textbutton;
        vl9 vl9Var = gl9Var.d;
        if (vl9Var != null && (textbutton = vl9Var.a) != null) {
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
        gl9Var.f.m3(false);
        if (z2) {
            i = 2131745696;
        } else {
            i = 2131745700;
        }
        gl9Var.a.I(nd6.M0(i, null), nd6.M0(2131745703, null), str2, true, !z, new rl9(gl9Var, (byte) 0));
    }

    public static void j(AlertDialog$Builder alertDialog$Builder, EditTextBoldCursor editTextBoldCursor, int i, wqb wqbVar) {
        ie ieVar = alertDialog$Builder.a;
        ieVar.setOnShowListener(new if4(editTextBoldCursor, (byte) 1));
        ieVar.q(250L);
        if (i != 0 && (ieVar.c(i) instanceof TextView)) {
            asb.X((TextView) ieVar.c(i), brb.q7, wqbVar);
        }
    }

    public static void k(e eVar, boolean z, tl9 tl9Var) {
        if (eVar == 0) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putBoolean("onlySelect", true);
        bundle.putBoolean("checkCanWrite", false);
        bundle.putInt("dialogsType", 4);
        bl3 bl3Var = new bl3(bundle);
        bl3Var.E2 = new y89(tl9Var, (byte) 7);
        if (z) {
            ?? obj = new Object();
            obj.a = true;
            eVar.showAsSheet(bl3Var, obj);
            return;
        }
        eVar.presentFragment(bl3Var);
    }
}

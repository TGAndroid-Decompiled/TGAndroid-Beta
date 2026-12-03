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
public abstract class ko9 {
    public static EditTextBoldCursor a(Context context, rtb rtbVar, String str, String str2) {
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        editTextBoldCursor.setTextSize(1, 18.0f);
        uub.X(editTextBoldCursor, wtb.j5, rtbVar);
        editTextBoldCursor.setHintText(str);
        uub.l(editTextBoldCursor, 34, wtb.H6, rtbVar);
        uub.l(editTextBoldCursor, 35, wtb.L6, rtbVar);
        editTextBoldCursor.setSingleLine(true);
        editTextBoldCursor.setFocusable(true);
        editTextBoldCursor.setTransformHintToHeaderOnFocus(false);
        editTextBoldCursor.setTransformHintToHeader(true);
        if (str2 == null) {
            str2 = "";
        }
        editTextBoldCursor.setText(str2);
        uub.F(editTextBoldCursor, wtb.k6, wtb.l6, wtb.p7, rtbVar);
        editTextBoldCursor.setImeOptions(5);
        editTextBoldCursor.setBackgroundDrawable(null);
        editTextBoldCursor.setPadding(0, 0, 0, 0);
        uub.C(editTextBoldCursor, wtb.lg, rtbVar);
        uub.l(editTextBoldCursor, 36, wtb.mg, rtbVar);
        return editTextBoldCursor;
    }

    public static by5 b(by5 by5Var, e eVar, final wn9 wn9Var, final boolean z) {
        TL_keyboard.InlineButtonType inlineButtonType;
        TL_iv.textButton textbutton;
        lo9 lo9Var = wn9Var.d;
        if (lo9Var != null && (textbutton = lo9Var.a) != null) {
            inlineButtonType = textbutton.type;
        } else {
            inlineButtonType = null;
        }
        if (inlineButtonType != null) {
            if (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeUrl) {
                i(wn9Var, z);
                return null;
            } else if (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeCopy) {
                h(wn9Var, z);
                return null;
            } else {
                if (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeUserProfile) {
                    wn9Var.f.r3(true);
                    k(eVar, z, new ho9(wn9Var, (byte) 2));
                }
                return null;
            }
        }
        by5Var.b(2131231752, of6.M0(2131752183, null), new Runnable() {
            @Override
            public final void run() {
                byte b = r3;
                boolean z2 = z;
                wn9 wn9Var2 = wn9Var;
                switch (b) {
                    case 0:
                        ko9.i(wn9Var2, z2);
                        return;
                    default:
                        ko9.h(wn9Var2, z2);
                        return;
                }
            }
        }, false);
        by5Var.b(2131232111, of6.M0(2131751724, null), new Runnable() {
            @Override
            public final void run() {
                byte b = r3;
                boolean z2 = z;
                wn9 wn9Var2 = wn9Var;
                switch (b) {
                    case 0:
                        ko9.i(wn9Var2, z2);
                        return;
                    default:
                        ko9.h(wn9Var2, z2);
                        return;
                }
            }
        }, false);
        by5Var.b(2131231628, of6.M0(2131745713, null), new rv6(eVar, wn9Var, z, (byte) 18), false);
        by5Var.c0();
        return by5Var;
    }

    public static by5 c(by5 by5Var, e eVar, final Context context, final rtb rtbVar, final un9 un9Var, final boolean z) {
        TL_keyboard.PageButton pageButton;
        TL_keyboard.InlineButtonType inlineButtonType;
        int i = un9Var.b;
        TL_iv.pageBlockButtonRow d = un9Var.d();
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
                e(context, rtbVar, un9Var, z);
                return null;
            } else if (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeCopy) {
                d(context, rtbVar, un9Var, z);
                return null;
            } else {
                if (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeUserProfile) {
                    f(eVar, context, rtbVar, un9Var, z);
                }
                return null;
            }
        }
        by5Var.b(2131231752, of6.M0(2131752183, null), new Runnable() {
            @Override
            public final void run() {
                byte b = r5;
                boolean z2 = z;
                un9 un9Var2 = un9Var;
                rtb rtbVar2 = rtbVar;
                Context context2 = context;
                switch (b) {
                    case 0:
                        ko9.e(context2, rtbVar2, un9Var2, z2);
                        return;
                    default:
                        ko9.d(context2, rtbVar2, un9Var2, z2);
                        return;
                }
            }
        }, false);
        by5Var.b(2131232111, of6.M0(2131751724, null), new Runnable() {
            @Override
            public final void run() {
                byte b = r5;
                boolean z2 = z;
                un9 un9Var2 = un9Var;
                rtb rtbVar2 = rtbVar;
                Context context2 = context;
                switch (b) {
                    case 0:
                        ko9.e(context2, rtbVar2, un9Var2, z2);
                        return;
                    default:
                        ko9.d(context2, rtbVar2, un9Var2, z2);
                        return;
                }
            }
        }, false);
        by5Var.b(2131231628, of6.M0(2131745713, null), new ye7(eVar, (Object) context, (Object) rtbVar, (Object) un9Var, z, (byte) 17), false);
        by5Var.c0();
        return by5Var;
    }

    public static void d(Context context, rtb rtbVar, un9 un9Var, boolean z) {
        TL_keyboard.PageButton pageButton;
        TL_keyboard.InlineButtonType inlineButtonType;
        String str;
        int i;
        boolean c = un9Var.c();
        int i2 = un9Var.b;
        TL_iv.pageBlockButtonRow d = un9Var.d();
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
            i = 2131745716;
        } else {
            i = 2131745720;
        }
        g(context, rtbVar, un9Var, z, of6.M0(i, null), of6.M0(2131745724, null), str2, new fo9(un9Var, (byte) 2));
    }

    public static void e(Context context, rtb rtbVar, un9 un9Var, boolean z) {
        TL_keyboard.PageButton pageButton;
        TL_keyboard.InlineButtonType inlineButtonType;
        String str;
        int i;
        boolean c = un9Var.c();
        int i2 = un9Var.b;
        TL_iv.pageBlockButtonRow d = un9Var.d();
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
            i = 2131745715;
        } else {
            i = 2131745719;
        }
        g(context, rtbVar, un9Var, z, of6.M0(i, null), of6.M0(2131745722, null), str2, new fo9(un9Var, (byte) 0));
    }

    public static void f(e eVar, Context context, rtb rtbVar, un9 un9Var, boolean z) {
        TL_keyboard.PageButton pageButton;
        String l;
        AlertDialog$Builder alertDialog$Builder;
        int i;
        boolean c = un9Var.c();
        LinearLayout j = cn9.j(context, 1);
        int i2 = 0;
        j.setPadding(ol.M(24.0f), 0, ol.M(24.0f), 0);
        String M0 = of6.M0(2131745723, null);
        int i3 = un9Var.b;
        TL_iv.pageBlockButtonRow d = un9Var.d();
        if (d != null && i3 >= 0 && i3 < d.buttons.size()) {
            pageButton = d.buttons.get(i3);
        } else {
            pageButton = null;
        }
        if (pageButton == null) {
            l = "";
        } else {
            l = vr9.l(pageButton.text);
        }
        EditTextBoldCursor a = a(context, rtbVar, M0, l);
        j.addView(a, sye.o(-1, 64));
        pf7 pf7Var = new pf7(a, eVar, z, un9Var, (byte) 11);
        if (z) {
            alertDialog$Builder = new AlertDialog$Builder(0, rtbVar, context);
        } else {
            alertDialog$Builder = new AlertDialog$Builder(0, rtbVar, context);
        }
        if (c) {
            i = 2131745714;
        } else {
            i = 2131745718;
        }
        String M02 = of6.M0(i, null);
        pd pdVar = alertDialog$Builder.a;
        pdVar.S = M02;
        alertDialog$Builder.n(j);
        alertDialog$Builder.j(of6.M0(2131747545, null), new hg(c, pf7Var, a, un9Var, (byte) 7));
        if (c) {
            alertDialog$Builder.h(of6.M0(2131745721, null), new ik9(pf7Var, (byte) 5));
            String M03 = of6.M0(2131751555, null);
            fo9 fo9Var = new fo9(un9Var, (byte) 1);
            pdVar.q0 = M03;
            pdVar.r0 = fo9Var;
            alertDialog$Builder.g(of6.M0(2131752562, null), null);
            pdVar.K0 = true;
            i2 = -4;
        } else {
            alertDialog$Builder.g(of6.M0(2131752562, null), null);
        }
        j(alertDialog$Builder, a, i2, rtbVar);
    }

    public static void g(Context context, rtb rtbVar, un9 un9Var, boolean z, String str, String str2, String str3, fo9 fo9Var) {
        TL_keyboard.PageButton pageButton;
        String l;
        AlertDialog$Builder alertDialog$Builder;
        LinearLayout j = cn9.j(context, 1);
        int i = 0;
        j.setPadding(ol.M(24.0f), 0, ol.M(24.0f), 0);
        String M0 = of6.M0(2131745723, null);
        int i2 = un9Var.b;
        TL_iv.pageBlockButtonRow d = un9Var.d();
        if (d != null && i2 >= 0 && i2 < d.buttons.size()) {
            pageButton = d.buttons.get(i2);
        } else {
            pageButton = null;
        }
        if (pageButton == null) {
            l = "";
        } else {
            l = vr9.l(pageButton.text);
        }
        EditTextBoldCursor a = a(context, rtbVar, M0, l);
        EditTextBoldCursor a2 = a(context, rtbVar, str2, str3);
        j.addView(a, sye.o(-1, 64));
        j.addView(a2, sye.o(-1, 64));
        if (z) {
            alertDialog$Builder = new AlertDialog$Builder(0, rtbVar, context);
        } else {
            alertDialog$Builder = new AlertDialog$Builder(0, rtbVar, context);
        }
        alertDialog$Builder.a.S = str;
        alertDialog$Builder.n(j);
        alertDialog$Builder.j(of6.M0(2131747545, null), new n98(a, a2, fo9Var, (byte) 7));
        if (un9Var.c()) {
            alertDialog$Builder.h(of6.M0(2131751555, null), new fo9(un9Var, (byte) 3));
            alertDialog$Builder.g(of6.M0(2131752562, null), null);
        } else {
            alertDialog$Builder.g(of6.M0(2131752562, null), null);
        }
        if (!TextUtils.isEmpty(a.getText())) {
            a = a2;
        }
        if (un9Var.c()) {
            i = -3;
        }
        j(alertDialog$Builder, a, i, rtbVar);
    }

    public static void h(wn9 wn9Var, boolean z) {
        TL_keyboard.InlineButtonType inlineButtonType;
        String l;
        int i;
        TL_iv.textButton textbutton;
        lo9 lo9Var = wn9Var.d;
        if (lo9Var != null && (textbutton = lo9Var.a) != null) {
            inlineButtonType = textbutton.type;
        } else {
            inlineButtonType = null;
        }
        boolean z2 = inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeCopy;
        if (z2) {
            l = ((TL_keyboard.TL_inlineButtonTypeCopy) inlineButtonType).copy_text;
        } else {
            l = vr9.l(wn9Var.e);
        }
        String str = l;
        wn9Var.f.r3(false);
        if (z2) {
            i = 2131745716;
        } else {
            i = 2131745720;
        }
        wn9Var.a.J(of6.M0(i, null), of6.M0(2131745724, null), str, false, !z, new ho9(wn9Var, (byte) 1));
    }

    public static void i(wn9 wn9Var, boolean z) {
        TL_keyboard.InlineButtonType inlineButtonType;
        String str;
        int i;
        TL_iv.textButton textbutton;
        lo9 lo9Var = wn9Var.d;
        if (lo9Var != null && (textbutton = lo9Var.a) != null) {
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
        wn9Var.f.r3(false);
        if (z2) {
            i = 2131745715;
        } else {
            i = 2131745719;
        }
        wn9Var.a.J(of6.M0(i, null), of6.M0(2131745722, null), str2, true, !z, new ho9(wn9Var, (byte) 0));
    }

    public static void j(AlertDialog$Builder alertDialog$Builder, EditTextBoldCursor editTextBoldCursor, int i, rtb rtbVar) {
        pd pdVar = alertDialog$Builder.a;
        pdVar.setOnShowListener(new xg4(editTextBoldCursor, (byte) 1));
        pdVar.q(250L);
        if (i != 0 && (pdVar.c(i) instanceof TextView)) {
            uub.X((TextView) pdVar.c(i), wtb.q7, rtbVar);
        }
    }

    public static void k(e eVar, boolean z, jo9 jo9Var) {
        if (eVar == 0) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putBoolean("onlySelect", true);
        bundle.putBoolean("checkCanWrite", false);
        bundle.putInt("dialogsType", 4);
        rl3 rl3Var = new rl3(bundle);
        rl3Var.E2 = new ik9(jo9Var, (byte) 4);
        if (z) {
            ?? obj = new Object();
            obj.a = true;
            eVar.showAsSheet(rl3Var, obj);
            return;
        }
        eVar.presentFragment(rl3Var);
    }
}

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
public abstract class kl9 {
    public static EditTextBoldCursor a(Context context, kqb kqbVar, String str, String str2) {
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        editTextBoldCursor.setTextSize(1, 18.0f);
        nrb.X(editTextBoldCursor, pqb.j5, kqbVar);
        editTextBoldCursor.setHintText(str);
        nrb.l(editTextBoldCursor, 34, pqb.H6, kqbVar);
        nrb.l(editTextBoldCursor, 35, pqb.L6, kqbVar);
        editTextBoldCursor.setSingleLine(true);
        editTextBoldCursor.setFocusable(true);
        editTextBoldCursor.setTransformHintToHeaderOnFocus(false);
        editTextBoldCursor.setTransformHintToHeader(true);
        if (str2 == null) {
            str2 = "";
        }
        editTextBoldCursor.setText(str2);
        nrb.F(editTextBoldCursor, pqb.k6, pqb.l6, pqb.p7, kqbVar);
        editTextBoldCursor.setImeOptions(5);
        editTextBoldCursor.setBackgroundDrawable(null);
        editTextBoldCursor.setPadding(0, 0, 0, 0);
        nrb.C(editTextBoldCursor, pqb.lg, kqbVar);
        nrb.l(editTextBoldCursor, 36, pqb.mg, kqbVar);
        return editTextBoldCursor;
    }

    public static gv5 b(gv5 gv5Var, e eVar, final wk9 wk9Var, final boolean z) {
        TL_keyboard.InlineButtonType inlineButtonType;
        TL_iv.textButton textbutton;
        ll9 ll9Var = wk9Var.d;
        if (ll9Var != null && (textbutton = ll9Var.a) != null) {
            inlineButtonType = textbutton.type;
        } else {
            inlineButtonType = null;
        }
        if (inlineButtonType != null) {
            if (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeUrl) {
                i(wk9Var, z);
                return null;
            } else if (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeCopy) {
                h(wk9Var, z);
                return null;
            } else {
                if (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeUserProfile) {
                    wk9Var.f.n3(true);
                    k(eVar, z, new hl9(wk9Var, (byte) 2));
                }
                return null;
            }
        }
        gv5Var.b(2131231752, sc6.M0(2131752183, null), new Runnable() {
            @Override
            public final void run() {
                byte b = r3;
                boolean z2 = z;
                wk9 wk9Var2 = wk9Var;
                switch (b) {
                    case 0:
                        kl9.i(wk9Var2, z2);
                        return;
                    default:
                        kl9.h(wk9Var2, z2);
                        return;
                }
            }
        }, false);
        gv5Var.b(2131232111, sc6.M0(2131751724, null), new Runnable() {
            @Override
            public final void run() {
                byte b = r3;
                boolean z2 = z;
                wk9 wk9Var2 = wk9Var;
                switch (b) {
                    case 0:
                        kl9.i(wk9Var2, z2);
                        return;
                    default:
                        kl9.h(wk9Var2, z2);
                        return;
                }
            }
        }, false);
        gv5Var.b(2131231628, sc6.M0(2131745718, null), new zs6(eVar, wk9Var, z, (byte) 18), false);
        gv5Var.c0();
        return gv5Var;
    }

    public static gv5 c(gv5 gv5Var, e eVar, final Context context, final kqb kqbVar, final uk9 uk9Var, final boolean z) {
        TL_keyboard.PageButton pageButton;
        TL_keyboard.InlineButtonType inlineButtonType;
        int i = uk9Var.b;
        TL_iv.pageBlockButtonRow d = uk9Var.d();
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
                e(context, kqbVar, uk9Var, z);
                return null;
            } else if (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeCopy) {
                d(context, kqbVar, uk9Var, z);
                return null;
            } else {
                if (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeUserProfile) {
                    f(eVar, context, kqbVar, uk9Var, z);
                }
                return null;
            }
        }
        gv5Var.b(2131231752, sc6.M0(2131752183, null), new Runnable() {
            @Override
            public final void run() {
                byte b = r5;
                boolean z2 = z;
                uk9 uk9Var2 = uk9Var;
                kqb kqbVar2 = kqbVar;
                Context context2 = context;
                switch (b) {
                    case 0:
                        kl9.e(context2, kqbVar2, uk9Var2, z2);
                        return;
                    default:
                        kl9.d(context2, kqbVar2, uk9Var2, z2);
                        return;
                }
            }
        }, false);
        gv5Var.b(2131232111, sc6.M0(2131751724, null), new Runnable() {
            @Override
            public final void run() {
                byte b = r5;
                boolean z2 = z;
                uk9 uk9Var2 = uk9Var;
                kqb kqbVar2 = kqbVar;
                Context context2 = context;
                switch (b) {
                    case 0:
                        kl9.e(context2, kqbVar2, uk9Var2, z2);
                        return;
                    default:
                        kl9.d(context2, kqbVar2, uk9Var2, z2);
                        return;
                }
            }
        }, false);
        gv5Var.b(2131231628, sc6.M0(2131745718, null), new dc7(eVar, (Object) context, (Object) kqbVar, (Object) uk9Var, z, (byte) 17), false);
        gv5Var.c0();
        return gv5Var;
    }

    public static void d(Context context, kqb kqbVar, uk9 uk9Var, boolean z) {
        TL_keyboard.PageButton pageButton;
        TL_keyboard.InlineButtonType inlineButtonType;
        String str;
        int i;
        boolean c = uk9Var.c();
        int i2 = uk9Var.b;
        TL_iv.pageBlockButtonRow d = uk9Var.d();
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
        g(context, kqbVar, uk9Var, z, sc6.M0(i, null), sc6.M0(2131745729, null), str2, new fl9(uk9Var, (byte) 2));
    }

    public static void e(Context context, kqb kqbVar, uk9 uk9Var, boolean z) {
        TL_keyboard.PageButton pageButton;
        TL_keyboard.InlineButtonType inlineButtonType;
        String str;
        int i;
        boolean c = uk9Var.c();
        int i2 = uk9Var.b;
        TL_iv.pageBlockButtonRow d = uk9Var.d();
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
        g(context, kqbVar, uk9Var, z, sc6.M0(i, null), sc6.M0(2131745727, null), str2, new fl9(uk9Var, (byte) 0));
    }

    public static void f(e eVar, Context context, kqb kqbVar, uk9 uk9Var, boolean z) {
        TL_keyboard.PageButton pageButton;
        String l;
        AlertDialog$Builder alertDialog$Builder;
        int i;
        boolean c = uk9Var.c();
        LinearLayout j = ck9.j(context, 1);
        int i2 = 0;
        j.setPadding(gl.M(24.0f), 0, gl.M(24.0f), 0);
        String M0 = sc6.M0(2131745728, null);
        int i3 = uk9Var.b;
        TL_iv.pageBlockButtonRow d = uk9Var.d();
        if (d != null && i3 >= 0 && i3 < d.buttons.size()) {
            pageButton = d.buttons.get(i3);
        } else {
            pageButton = null;
        }
        if (pageButton == null) {
            l = "";
        } else {
            l = uo9.l(pageButton.text);
        }
        EditTextBoldCursor a = a(context, kqbVar, M0, l);
        j.addView(a, que.o(-1, 64));
        tc7 tc7Var = new tc7(a, eVar, z, uk9Var, (byte) 11);
        if (z) {
            alertDialog$Builder = new AlertDialog$Builder(0, kqbVar, context);
        } else {
            alertDialog$Builder = new AlertDialog$Builder(0, kqbVar, context);
        }
        if (c) {
            i = 2131745719;
        } else {
            i = 2131745723;
        }
        String M02 = sc6.M0(i, null);
        hd hdVar = alertDialog$Builder.a;
        hdVar.S = M02;
        alertDialog$Builder.n(j);
        alertDialog$Builder.j(sc6.M0(2131747550, null), new zf(c, tc7Var, a, uk9Var, (byte) 7));
        if (c) {
            alertDialog$Builder.h(sc6.M0(2131745726, null), new ud9(tc7Var, (byte) 6));
            String M03 = sc6.M0(2131751555, null);
            fl9 fl9Var = new fl9(uk9Var, (byte) 1);
            hdVar.q0 = M03;
            hdVar.r0 = fl9Var;
            alertDialog$Builder.g(sc6.M0(2131752562, null), null);
            hdVar.K0 = true;
            i2 = -4;
        } else {
            alertDialog$Builder.g(sc6.M0(2131752562, null), null);
        }
        j(alertDialog$Builder, a, i2, kqbVar);
    }

    public static void g(Context context, kqb kqbVar, uk9 uk9Var, boolean z, String str, String str2, String str3, fl9 fl9Var) {
        TL_keyboard.PageButton pageButton;
        String l;
        AlertDialog$Builder alertDialog$Builder;
        LinearLayout j = ck9.j(context, 1);
        int i = 0;
        j.setPadding(gl.M(24.0f), 0, gl.M(24.0f), 0);
        String M0 = sc6.M0(2131745728, null);
        int i2 = uk9Var.b;
        TL_iv.pageBlockButtonRow d = uk9Var.d();
        if (d != null && i2 >= 0 && i2 < d.buttons.size()) {
            pageButton = d.buttons.get(i2);
        } else {
            pageButton = null;
        }
        if (pageButton == null) {
            l = "";
        } else {
            l = uo9.l(pageButton.text);
        }
        EditTextBoldCursor a = a(context, kqbVar, M0, l);
        EditTextBoldCursor a2 = a(context, kqbVar, str2, str3);
        j.addView(a, que.o(-1, 64));
        j.addView(a2, que.o(-1, 64));
        if (z) {
            alertDialog$Builder = new AlertDialog$Builder(0, kqbVar, context);
        } else {
            alertDialog$Builder = new AlertDialog$Builder(0, kqbVar, context);
        }
        alertDialog$Builder.a.S = str;
        alertDialog$Builder.n(j);
        alertDialog$Builder.j(sc6.M0(2131747550, null), new n68(a, a2, fl9Var, (byte) 7));
        if (uk9Var.c()) {
            alertDialog$Builder.h(sc6.M0(2131751555, null), new fl9(uk9Var, (byte) 3));
            alertDialog$Builder.g(sc6.M0(2131752562, null), null);
        } else {
            alertDialog$Builder.g(sc6.M0(2131752562, null), null);
        }
        if (!TextUtils.isEmpty(a.getText())) {
            a = a2;
        }
        if (uk9Var.c()) {
            i = -3;
        }
        j(alertDialog$Builder, a, i, kqbVar);
    }

    public static void h(wk9 wk9Var, boolean z) {
        TL_keyboard.InlineButtonType inlineButtonType;
        String l;
        int i;
        TL_iv.textButton textbutton;
        ll9 ll9Var = wk9Var.d;
        if (ll9Var != null && (textbutton = ll9Var.a) != null) {
            inlineButtonType = textbutton.type;
        } else {
            inlineButtonType = null;
        }
        boolean z2 = inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeCopy;
        if (z2) {
            l = ((TL_keyboard.TL_inlineButtonTypeCopy) inlineButtonType).copy_text;
        } else {
            l = uo9.l(wk9Var.e);
        }
        String str = l;
        wk9Var.f.n3(false);
        if (z2) {
            i = 2131745721;
        } else {
            i = 2131745725;
        }
        wk9Var.a.I(sc6.M0(i, null), sc6.M0(2131745729, null), str, false, !z, new hl9(wk9Var, (byte) 1));
    }

    public static void i(wk9 wk9Var, boolean z) {
        TL_keyboard.InlineButtonType inlineButtonType;
        String str;
        int i;
        TL_iv.textButton textbutton;
        ll9 ll9Var = wk9Var.d;
        if (ll9Var != null && (textbutton = ll9Var.a) != null) {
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
        wk9Var.f.n3(false);
        if (z2) {
            i = 2131745720;
        } else {
            i = 2131745724;
        }
        wk9Var.a.I(sc6.M0(i, null), sc6.M0(2131745727, null), str2, true, !z, new hl9(wk9Var, (byte) 0));
    }

    public static void j(AlertDialog$Builder alertDialog$Builder, EditTextBoldCursor editTextBoldCursor, int i, kqb kqbVar) {
        hd hdVar = alertDialog$Builder.a;
        hdVar.setOnShowListener(new bf4(editTextBoldCursor, (byte) 1));
        hdVar.q(250L);
        if (i != 0 && (hdVar.c(i) instanceof TextView)) {
            nrb.X((TextView) hdVar.c(i), pqb.q7, kqbVar);
        }
    }

    public static void k(e eVar, boolean z, jl9 jl9Var) {
        if (eVar == 0) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putBoolean("onlySelect", true);
        bundle.putBoolean("checkCanWrite", false);
        bundle.putInt("dialogsType", 4);
        dk3 dk3Var = new dk3(bundle);
        dk3Var.E2 = new ud9(jl9Var, (byte) 5);
        if (z) {
            ?? obj = new Object();
            obj.a = true;
            eVar.showAsSheet(dk3Var, obj);
            return;
        }
        eVar.presentFragment(dk3Var);
    }
}

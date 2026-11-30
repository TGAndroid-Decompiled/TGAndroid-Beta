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
public abstract class rm9 {
    public static EditTextBoldCursor a(Context context, trb trbVar, String str, String str2) {
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        editTextBoldCursor.setTextSize(1, 18.0f);
        vsb.X(editTextBoldCursor, xrb.j5, trbVar);
        editTextBoldCursor.setHintText(str);
        vsb.l(editTextBoldCursor, 34, xrb.H6, trbVar);
        vsb.l(editTextBoldCursor, 35, xrb.L6, trbVar);
        editTextBoldCursor.setSingleLine(true);
        editTextBoldCursor.setFocusable(true);
        editTextBoldCursor.setTransformHintToHeaderOnFocus(false);
        editTextBoldCursor.setTransformHintToHeader(true);
        if (str2 == null) {
            str2 = "";
        }
        editTextBoldCursor.setText(str2);
        vsb.F(editTextBoldCursor, xrb.k6, xrb.l6, xrb.p7, trbVar);
        editTextBoldCursor.setImeOptions(5);
        editTextBoldCursor.setBackgroundDrawable(null);
        editTextBoldCursor.setPadding(0, 0, 0, 0);
        vsb.C(editTextBoldCursor, xrb.lg, trbVar);
        vsb.l(editTextBoldCursor, 36, xrb.mg, trbVar);
        return editTextBoldCursor;
    }

    public static jw5 b(jw5 jw5Var, e eVar, final dm9 dm9Var, final boolean z) {
        TL_keyboard.InlineButtonType inlineButtonType;
        TL_iv.textButton textbutton;
        sm9 sm9Var = dm9Var.d;
        if (sm9Var != null && (textbutton = sm9Var.a) != null) {
            inlineButtonType = textbutton.type;
        } else {
            inlineButtonType = null;
        }
        if (inlineButtonType != null) {
            if (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeUrl) {
                i(dm9Var, z);
                return null;
            } else if (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeCopy) {
                h(dm9Var, z);
                return null;
            } else {
                if (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeUserProfile) {
                    dm9Var.f.n3(true);
                    k(eVar, z, new om9(dm9Var, (byte) 2));
                }
                return null;
            }
        }
        jw5Var.b(2131231752, xd6.M0(2131752183, null), new Runnable() {
            @Override
            public final void run() {
                byte b = r3;
                boolean z2 = z;
                dm9 dm9Var2 = dm9Var;
                switch (b) {
                    case 0:
                        rm9.i(dm9Var2, z2);
                        return;
                    default:
                        rm9.h(dm9Var2, z2);
                        return;
                }
            }
        }, false);
        jw5Var.b(2131232111, xd6.M0(2131751724, null), new Runnable() {
            @Override
            public final void run() {
                byte b = r3;
                boolean z2 = z;
                dm9 dm9Var2 = dm9Var;
                switch (b) {
                    case 0:
                        rm9.i(dm9Var2, z2);
                        return;
                    default:
                        rm9.h(dm9Var2, z2);
                        return;
                }
            }
        }, false);
        jw5Var.b(2131231628, xd6.M0(2131745718, null), new bu6(eVar, dm9Var, z, (byte) 18), false);
        jw5Var.c0();
        return jw5Var;
    }

    public static jw5 c(jw5 jw5Var, e eVar, final Context context, final trb trbVar, final bm9 bm9Var, final boolean z) {
        TL_keyboard.PageButton pageButton;
        TL_keyboard.InlineButtonType inlineButtonType;
        int i = bm9Var.b;
        TL_iv.pageBlockButtonRow d = bm9Var.d();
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
                e(context, trbVar, bm9Var, z);
                return null;
            } else if (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeCopy) {
                d(context, trbVar, bm9Var, z);
                return null;
            } else {
                if (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeUserProfile) {
                    f(eVar, context, trbVar, bm9Var, z);
                }
                return null;
            }
        }
        jw5Var.b(2131231752, xd6.M0(2131752183, null), new Runnable() {
            @Override
            public final void run() {
                byte b = r5;
                boolean z2 = z;
                bm9 bm9Var2 = bm9Var;
                trb trbVar2 = trbVar;
                Context context2 = context;
                switch (b) {
                    case 0:
                        rm9.e(context2, trbVar2, bm9Var2, z2);
                        return;
                    default:
                        rm9.d(context2, trbVar2, bm9Var2, z2);
                        return;
                }
            }
        }, false);
        jw5Var.b(2131232111, xd6.M0(2131751724, null), new Runnable() {
            @Override
            public final void run() {
                byte b = r5;
                boolean z2 = z;
                bm9 bm9Var2 = bm9Var;
                trb trbVar2 = trbVar;
                Context context2 = context;
                switch (b) {
                    case 0:
                        rm9.e(context2, trbVar2, bm9Var2, z2);
                        return;
                    default:
                        rm9.d(context2, trbVar2, bm9Var2, z2);
                        return;
                }
            }
        }, false);
        jw5Var.b(2131231628, xd6.M0(2131745718, null), new fd7(eVar, (Object) context, (Object) trbVar, (Object) bm9Var, z, (byte) 17), false);
        jw5Var.c0();
        return jw5Var;
    }

    public static void d(Context context, trb trbVar, bm9 bm9Var, boolean z) {
        TL_keyboard.PageButton pageButton;
        TL_keyboard.InlineButtonType inlineButtonType;
        String str;
        int i;
        boolean c = bm9Var.c();
        int i2 = bm9Var.b;
        TL_iv.pageBlockButtonRow d = bm9Var.d();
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
        g(context, trbVar, bm9Var, z, xd6.M0(i, null), xd6.M0(2131745729, null), str2, new mm9(bm9Var, (byte) 2));
    }

    public static void e(Context context, trb trbVar, bm9 bm9Var, boolean z) {
        TL_keyboard.PageButton pageButton;
        TL_keyboard.InlineButtonType inlineButtonType;
        String str;
        int i;
        boolean c = bm9Var.c();
        int i2 = bm9Var.b;
        TL_iv.pageBlockButtonRow d = bm9Var.d();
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
        g(context, trbVar, bm9Var, z, xd6.M0(i, null), xd6.M0(2131745727, null), str2, new mm9(bm9Var, (byte) 0));
    }

    public static void f(e eVar, Context context, trb trbVar, bm9 bm9Var, boolean z) {
        TL_keyboard.PageButton pageButton;
        String l;
        AlertDialog$Builder alertDialog$Builder;
        int i;
        boolean c = bm9Var.c();
        LinearLayout i2 = jl9.i(context, 1);
        int i3 = 0;
        i2.setPadding(hl.M(24.0f), 0, hl.M(24.0f), 0);
        String M0 = xd6.M0(2131745728, null);
        int i4 = bm9Var.b;
        TL_iv.pageBlockButtonRow d = bm9Var.d();
        if (d != null && i4 >= 0 && i4 < d.buttons.size()) {
            pageButton = d.buttons.get(i4);
        } else {
            pageButton = null;
        }
        if (pageButton == null) {
            l = "";
        } else {
            l = cq9.l(pageButton.text);
        }
        EditTextBoldCursor a = a(context, trbVar, M0, l);
        i2.addView(a, rwe.o(-1, 64));
        vd7 vd7Var = new vd7(a, eVar, z, bm9Var, (byte) 11);
        if (z) {
            alertDialog$Builder = new AlertDialog$Builder(0, trbVar, context);
        } else {
            alertDialog$Builder = new AlertDialog$Builder(0, trbVar, context);
        }
        if (c) {
            i = 2131745719;
        } else {
            i = 2131745723;
        }
        String M02 = xd6.M0(i, null);
        id idVar = alertDialog$Builder.a;
        idVar.S = M02;
        alertDialog$Builder.n(i2);
        alertDialog$Builder.j(xd6.M0(2131747550, null), new ag(c, vd7Var, a, bm9Var, (byte) 7));
        if (c) {
            alertDialog$Builder.h(xd6.M0(2131745726, null), new pi9(vd7Var, (byte) 5));
            String M03 = xd6.M0(2131751555, null);
            mm9 mm9Var = new mm9(bm9Var, (byte) 1);
            idVar.q0 = M03;
            idVar.r0 = mm9Var;
            alertDialog$Builder.g(xd6.M0(2131752562, null), null);
            idVar.K0 = true;
            i3 = -4;
        } else {
            alertDialog$Builder.g(xd6.M0(2131752562, null), null);
        }
        j(alertDialog$Builder, a, i3, trbVar);
    }

    public static void g(Context context, trb trbVar, bm9 bm9Var, boolean z, String str, String str2, String str3, mm9 mm9Var) {
        TL_keyboard.PageButton pageButton;
        String l;
        AlertDialog$Builder alertDialog$Builder;
        LinearLayout i = jl9.i(context, 1);
        int i2 = 0;
        i.setPadding(hl.M(24.0f), 0, hl.M(24.0f), 0);
        String M0 = xd6.M0(2131745728, null);
        int i3 = bm9Var.b;
        TL_iv.pageBlockButtonRow d = bm9Var.d();
        if (d != null && i3 >= 0 && i3 < d.buttons.size()) {
            pageButton = d.buttons.get(i3);
        } else {
            pageButton = null;
        }
        if (pageButton == null) {
            l = "";
        } else {
            l = cq9.l(pageButton.text);
        }
        EditTextBoldCursor a = a(context, trbVar, M0, l);
        EditTextBoldCursor a2 = a(context, trbVar, str2, str3);
        i.addView(a, rwe.o(-1, 64));
        i.addView(a2, rwe.o(-1, 64));
        if (z) {
            alertDialog$Builder = new AlertDialog$Builder(0, trbVar, context);
        } else {
            alertDialog$Builder = new AlertDialog$Builder(0, trbVar, context);
        }
        alertDialog$Builder.a.S = str;
        alertDialog$Builder.n(i);
        alertDialog$Builder.j(xd6.M0(2131747550, null), new u78(a, a2, mm9Var, (byte) 7));
        if (bm9Var.c()) {
            alertDialog$Builder.h(xd6.M0(2131751555, null), new mm9(bm9Var, (byte) 3));
            alertDialog$Builder.g(xd6.M0(2131752562, null), null);
        } else {
            alertDialog$Builder.g(xd6.M0(2131752562, null), null);
        }
        if (!TextUtils.isEmpty(a.getText())) {
            a = a2;
        }
        if (bm9Var.c()) {
            i2 = -3;
        }
        j(alertDialog$Builder, a, i2, trbVar);
    }

    public static void h(dm9 dm9Var, boolean z) {
        TL_keyboard.InlineButtonType inlineButtonType;
        String l;
        int i;
        TL_iv.textButton textbutton;
        sm9 sm9Var = dm9Var.d;
        if (sm9Var != null && (textbutton = sm9Var.a) != null) {
            inlineButtonType = textbutton.type;
        } else {
            inlineButtonType = null;
        }
        boolean z2 = inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeCopy;
        if (z2) {
            l = ((TL_keyboard.TL_inlineButtonTypeCopy) inlineButtonType).copy_text;
        } else {
            l = cq9.l(dm9Var.e);
        }
        String str = l;
        dm9Var.f.n3(false);
        if (z2) {
            i = 2131745721;
        } else {
            i = 2131745725;
        }
        dm9Var.a.I(xd6.M0(i, null), xd6.M0(2131745729, null), str, false, !z, new om9(dm9Var, (byte) 1));
    }

    public static void i(dm9 dm9Var, boolean z) {
        TL_keyboard.InlineButtonType inlineButtonType;
        String str;
        int i;
        TL_iv.textButton textbutton;
        sm9 sm9Var = dm9Var.d;
        if (sm9Var != null && (textbutton = sm9Var.a) != null) {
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
        dm9Var.f.n3(false);
        if (z2) {
            i = 2131745720;
        } else {
            i = 2131745724;
        }
        dm9Var.a.I(xd6.M0(i, null), xd6.M0(2131745727, null), str2, true, !z, new om9(dm9Var, (byte) 0));
    }

    public static void j(AlertDialog$Builder alertDialog$Builder, EditTextBoldCursor editTextBoldCursor, int i, trb trbVar) {
        id idVar = alertDialog$Builder.a;
        idVar.setOnShowListener(new hf4(editTextBoldCursor, (byte) 1));
        idVar.q(250L);
        if (i != 0 && (idVar.c(i) instanceof TextView)) {
            vsb.X((TextView) idVar.c(i), xrb.q7, trbVar);
        }
    }

    public static void k(e eVar, boolean z, qm9 qm9Var) {
        if (eVar == 0) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putBoolean("onlySelect", true);
        bundle.putBoolean("checkCanWrite", false);
        bundle.putInt("dialogsType", 4);
        gk3 gk3Var = new gk3(bundle);
        gk3Var.E2 = new pi9(qm9Var, (byte) 4);
        if (z) {
            ?? obj = new Object();
            obj.a = true;
            eVar.showAsSheet(gk3Var, obj);
            return;
        }
        eVar.presentFragment(gk3Var);
    }
}

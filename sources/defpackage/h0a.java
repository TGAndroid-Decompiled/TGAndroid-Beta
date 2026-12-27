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
public abstract class h0a {
    public static EditTextBoldCursor a(Context context, krd krdVar, String str, String str2) {
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        editTextBoldCursor.setTextSize(1, 18.0f);
        qsd.X(editTextBoldCursor, ord.d5, krdVar);
        editTextBoldCursor.setHintText(str);
        qsd.l(editTextBoldCursor, 34, ord.B6, krdVar);
        qsd.l(editTextBoldCursor, 35, ord.F6, krdVar);
        editTextBoldCursor.setSingleLine(true);
        editTextBoldCursor.setFocusable(true);
        editTextBoldCursor.setTransformHintToHeaderOnFocus(false);
        editTextBoldCursor.setTransformHintToHeader(true);
        if (str2 == null) {
            str2 = "";
        }
        editTextBoldCursor.setText(str2);
        qsd.F(editTextBoldCursor, ord.e6, ord.f6, ord.j7, krdVar);
        editTextBoldCursor.setImeOptions(5);
        editTextBoldCursor.setBackgroundDrawable(null);
        editTextBoldCursor.setPadding(0, 0, 0, 0);
        qsd.C(editTextBoldCursor, ord.fg, krdVar);
        qsd.l(editTextBoldCursor, 36, ord.gg, krdVar);
        return editTextBoldCursor;
    }

    public static y66 b(y66 y66Var, e eVar, final tz9 tz9Var, final boolean z) {
        TL_keyboard.InlineButtonType inlineButtonType;
        TL_iv.textButton textbutton;
        i0a i0aVar = tz9Var.d;
        if (i0aVar != null && (textbutton = i0aVar.a) != null) {
            inlineButtonType = textbutton.type;
        } else {
            inlineButtonType = null;
        }
        if (inlineButtonType != null) {
            if (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeUrl) {
                i(tz9Var, z);
                return null;
            } else if (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeCopy) {
                h(tz9Var, z);
                return null;
            } else {
                if (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeUserProfile) {
                    tz9Var.f.t3(true);
                    k(eVar, z, new e0a(tz9Var, (byte) 2));
                }
                return null;
            }
        }
        y66Var.b(2131231758, qo6.M0(2131752150, null), new Runnable() {
            @Override
            public final void run() {
                byte b = r3;
                boolean z2 = z;
                tz9 tz9Var2 = tz9Var;
                switch (b) {
                    case 0:
                        h0a.i(tz9Var2, z2);
                        return;
                    default:
                        h0a.h(tz9Var2, z2);
                        return;
                }
            }
        }, false);
        y66Var.b(2131232118, qo6.M0(2131751690, null), new Runnable() {
            @Override
            public final void run() {
                byte b = r3;
                boolean z2 = z;
                tz9 tz9Var2 = tz9Var;
                switch (b) {
                    case 0:
                        h0a.i(tz9Var2, z2);
                        return;
                    default:
                        h0a.h(tz9Var2, z2);
                        return;
                }
            }
        }, false);
        y66Var.b(2131231631, qo6.M0(2131745560, null), new y47(eVar, tz9Var, z, (byte) 20), false);
        y66Var.c0();
        return y66Var;
    }

    public static y66 c(y66 y66Var, e eVar, final Context context, final krd krdVar, final rz9 rz9Var, final boolean z) {
        TL_keyboard.PageButton pageButton;
        TL_keyboard.InlineButtonType inlineButtonType;
        int i = rz9Var.b;
        TL_iv.pageBlockButtonRow d = rz9Var.d();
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
                e(context, krdVar, rz9Var, z);
                return null;
            } else if (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeCopy) {
                d(context, krdVar, rz9Var, z);
                return null;
            } else {
                if (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeUserProfile) {
                    f(eVar, context, krdVar, rz9Var, z);
                }
                return null;
            }
        }
        y66Var.b(2131231758, qo6.M0(2131752150, null), new Runnable() {
            @Override
            public final void run() {
                byte b = r5;
                boolean z2 = z;
                rz9 rz9Var2 = rz9Var;
                krd krdVar2 = krdVar;
                Context context2 = context;
                switch (b) {
                    case 0:
                        h0a.e(context2, krdVar2, rz9Var2, z2);
                        return;
                    default:
                        h0a.d(context2, krdVar2, rz9Var2, z2);
                        return;
                }
            }
        }, false);
        y66Var.b(2131232118, qo6.M0(2131751690, null), new Runnable() {
            @Override
            public final void run() {
                byte b = r5;
                boolean z2 = z;
                rz9 rz9Var2 = rz9Var;
                krd krdVar2 = krdVar;
                Context context2 = context;
                switch (b) {
                    case 0:
                        h0a.e(context2, krdVar2, rz9Var2, z2);
                        return;
                    default:
                        h0a.d(context2, krdVar2, rz9Var2, z2);
                        return;
                }
            }
        }, false);
        y66Var.b(2131231631, qo6.M0(2131745560, null), new io7(eVar, (Object) context, (Object) krdVar, (Object) rz9Var, z, (byte) 17), false);
        y66Var.c0();
        return y66Var;
    }

    public static void d(Context context, krd krdVar, rz9 rz9Var, boolean z) {
        TL_keyboard.PageButton pageButton;
        TL_keyboard.InlineButtonType inlineButtonType;
        String str;
        int i;
        boolean c = rz9Var.c();
        int i2 = rz9Var.b;
        TL_iv.pageBlockButtonRow d = rz9Var.d();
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
        g(context, krdVar, rz9Var, z, qo6.M0(i, null), qo6.M0(2131745571, null), str2, new c0a(rz9Var, (byte) 2));
    }

    public static void e(Context context, krd krdVar, rz9 rz9Var, boolean z) {
        TL_keyboard.PageButton pageButton;
        TL_keyboard.InlineButtonType inlineButtonType;
        String str;
        int i;
        boolean c = rz9Var.c();
        int i2 = rz9Var.b;
        TL_iv.pageBlockButtonRow d = rz9Var.d();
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
        g(context, krdVar, rz9Var, z, qo6.M0(i, null), qo6.M0(2131745569, null), str2, new c0a(rz9Var, (byte) 0));
    }

    public static void f(e eVar, Context context, krd krdVar, rz9 rz9Var, boolean z) {
        TL_keyboard.PageButton pageButton;
        String l;
        AlertDialog$Builder alertDialog$Builder;
        int i;
        boolean c = rz9Var.c();
        LinearLayout j = de9.j(context, 1);
        int i2 = 0;
        j.setPadding(an.M(24.0f), 0, an.M(24.0f), 0);
        String M0 = qo6.M0(2131745570, null);
        int i3 = rz9Var.b;
        TL_iv.pageBlockButtonRow d = rz9Var.d();
        if (d != null && i3 >= 0 && i3 < d.buttons.size()) {
            pageButton = d.buttons.get(i3);
        } else {
            pageButton = null;
        }
        if (pageButton == null) {
            l = "";
        } else {
            l = r3a.l(pageButton.text);
        }
        EditTextBoldCursor a = a(context, krdVar, M0, l);
        j.addView(a, tzg.o(-1, 64));
        np7 np7Var = new np7(a, eVar, z, rz9Var, (byte) 12);
        if (z) {
            alertDialog$Builder = new AlertDialog$Builder(0, krdVar, context);
        } else {
            alertDialog$Builder = new AlertDialog$Builder(0, krdVar, context);
        }
        if (c) {
            i = 2131745561;
        } else {
            i = 2131745565;
        }
        String M02 = qo6.M0(i, null);
        df dfVar = alertDialog$Builder.a;
        dfVar.V = M02;
        alertDialog$Builder.n(j);
        alertDialog$Builder.j(qo6.M0(2131747396, null), new uh(c, np7Var, a, rz9Var, (byte) 7));
        if (c) {
            alertDialog$Builder.h(qo6.M0(2131745568, null), new ui9(np7Var, (byte) 11));
            String M03 = qo6.M0(2131751521, null);
            c0a c0aVar = new c0a(rz9Var, (byte) 1);
            dfVar.t0 = M03;
            dfVar.u0 = c0aVar;
            alertDialog$Builder.g(qo6.M0(2131752532, null), null);
            dfVar.K0 = true;
            i2 = -4;
        } else {
            alertDialog$Builder.g(qo6.M0(2131752532, null), null);
        }
        j(alertDialog$Builder, a, i2, krdVar);
    }

    public static void g(Context context, krd krdVar, rz9 rz9Var, boolean z, String str, String str2, String str3, c0a c0aVar) {
        TL_keyboard.PageButton pageButton;
        String l;
        AlertDialog$Builder alertDialog$Builder;
        LinearLayout j = de9.j(context, 1);
        int i = 0;
        j.setPadding(an.M(24.0f), 0, an.M(24.0f), 0);
        String M0 = qo6.M0(2131745570, null);
        int i2 = rz9Var.b;
        TL_iv.pageBlockButtonRow d = rz9Var.d();
        if (d != null && i2 >= 0 && i2 < d.buttons.size()) {
            pageButton = d.buttons.get(i2);
        } else {
            pageButton = null;
        }
        if (pageButton == null) {
            l = "";
        } else {
            l = r3a.l(pageButton.text);
        }
        EditTextBoldCursor a = a(context, krdVar, M0, l);
        EditTextBoldCursor a2 = a(context, krdVar, str2, str3);
        j.addView(a, tzg.o(-1, 64));
        j.addView(a2, tzg.o(-1, 64));
        if (z) {
            alertDialog$Builder = new AlertDialog$Builder(0, krdVar, context);
        } else {
            alertDialog$Builder = new AlertDialog$Builder(0, krdVar, context);
        }
        alertDialog$Builder.a.V = str;
        alertDialog$Builder.n(j);
        alertDialog$Builder.j(qo6.M0(2131747396, null), new fl8(a, a2, c0aVar, (byte) 7));
        if (rz9Var.c()) {
            alertDialog$Builder.h(qo6.M0(2131751521, null), new c0a(rz9Var, (byte) 3));
            alertDialog$Builder.g(qo6.M0(2131752532, null), null);
        } else {
            alertDialog$Builder.g(qo6.M0(2131752532, null), null);
        }
        if (!TextUtils.isEmpty(a.getText())) {
            a = a2;
        }
        if (rz9Var.c()) {
            i = -3;
        }
        j(alertDialog$Builder, a, i, krdVar);
    }

    public static void h(tz9 tz9Var, boolean z) {
        TL_keyboard.InlineButtonType inlineButtonType;
        String l;
        int i;
        TL_iv.textButton textbutton;
        i0a i0aVar = tz9Var.d;
        if (i0aVar != null && (textbutton = i0aVar.a) != null) {
            inlineButtonType = textbutton.type;
        } else {
            inlineButtonType = null;
        }
        boolean z2 = inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeCopy;
        if (z2) {
            l = ((TL_keyboard.TL_inlineButtonTypeCopy) inlineButtonType).copy_text;
        } else {
            l = r3a.l(tz9Var.e);
        }
        String str = l;
        tz9Var.f.t3(false);
        if (z2) {
            i = 2131745563;
        } else {
            i = 2131745567;
        }
        tz9Var.a.J(qo6.M0(i, null), qo6.M0(2131745571, null), str, false, !z, new e0a(tz9Var, (byte) 1));
    }

    public static void i(tz9 tz9Var, boolean z) {
        TL_keyboard.InlineButtonType inlineButtonType;
        String str;
        int i;
        TL_iv.textButton textbutton;
        i0a i0aVar = tz9Var.d;
        if (i0aVar != null && (textbutton = i0aVar.a) != null) {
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
        tz9Var.f.t3(false);
        if (z2) {
            i = 2131745562;
        } else {
            i = 2131745566;
        }
        tz9Var.a.J(qo6.M0(i, null), qo6.M0(2131745569, null), str2, true, !z, new e0a(tz9Var, (byte) 0));
    }

    public static void j(AlertDialog$Builder alertDialog$Builder, EditTextBoldCursor editTextBoldCursor, int i, krd krdVar) {
        df dfVar = alertDialog$Builder.a;
        dfVar.setOnShowListener(new rm4(editTextBoldCursor, (byte) 1));
        dfVar.r(250L);
        if (i != 0 && (dfVar.d(i) instanceof TextView)) {
            qsd.X((TextView) dfVar.d(i), ord.k7, krdVar);
        }
    }

    public static void k(e eVar, boolean z, g0a g0aVar) {
        if (eVar == 0) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putBoolean("onlySelect", true);
        bundle.putBoolean("checkCanWrite", false);
        bundle.putInt("dialogsType", 4);
        zp3 zp3Var = new zp3(bundle);
        zp3Var.H2 = new ui9(g0aVar, (byte) 10);
        if (z) {
            ?? obj = new Object();
            obj.a = true;
            eVar.showAsSheet(zp3Var, obj);
            return;
        }
        eVar.presentFragment(zp3Var);
    }
}

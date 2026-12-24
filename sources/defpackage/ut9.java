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
public abstract class ut9 {
    public static EditTextBoldCursor a(Context context, k0c k0cVar, String str, String str2) {
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        editTextBoldCursor.setTextSize(1, 18.0f);
        r1c.X(editTextBoldCursor, p0c.d5, k0cVar);
        editTextBoldCursor.setHintText(str);
        r1c.l(editTextBoldCursor, 34, p0c.B6, k0cVar);
        r1c.l(editTextBoldCursor, 35, p0c.F6, k0cVar);
        editTextBoldCursor.setSingleLine(true);
        editTextBoldCursor.setFocusable(true);
        editTextBoldCursor.setTransformHintToHeaderOnFocus(false);
        editTextBoldCursor.setTransformHintToHeader(true);
        if (str2 == null) {
            str2 = "";
        }
        editTextBoldCursor.setText(str2);
        r1c.F(editTextBoldCursor, p0c.e6, p0c.f6, p0c.j7, k0cVar);
        editTextBoldCursor.setImeOptions(5);
        editTextBoldCursor.setBackgroundDrawable(null);
        editTextBoldCursor.setPadding(0, 0, 0, 0);
        r1c.C(editTextBoldCursor, p0c.fg, k0cVar);
        r1c.l(editTextBoldCursor, 36, p0c.gg, k0cVar);
        return editTextBoldCursor;
    }

    public static g16 b(g16 g16Var, e eVar, final gt9 gt9Var, final boolean z) {
        TL_keyboard.InlineButtonType inlineButtonType;
        TL_iv.textButton textbutton;
        vt9 vt9Var = gt9Var.d;
        if (vt9Var != null && (textbutton = vt9Var.a) != null) {
            inlineButtonType = textbutton.type;
        } else {
            inlineButtonType = null;
        }
        if (inlineButtonType != null) {
            if (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeUrl) {
                i(gt9Var, z);
                return null;
            } else if (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeCopy) {
                h(gt9Var, z);
                return null;
            } else {
                if (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeUserProfile) {
                    gt9Var.f.s3(true);
                    k(eVar, z, new rt9(gt9Var, (byte) 2));
                }
                return null;
            }
        }
        g16Var.b(2131231757, wi6.M0(2131752182, null), new Runnable() {
            @Override
            public final void run() {
                byte b = r3;
                boolean z2 = z;
                gt9 gt9Var2 = gt9Var;
                switch (b) {
                    case 0:
                        ut9.i(gt9Var2, z2);
                        return;
                    default:
                        ut9.h(gt9Var2, z2);
                        return;
                }
            }
        }, false);
        g16Var.b(2131232117, wi6.M0(2131751723, null), new Runnable() {
            @Override
            public final void run() {
                byte b = r3;
                boolean z2 = z;
                gt9 gt9Var2 = gt9Var;
                switch (b) {
                    case 0:
                        ut9.i(gt9Var2, z2);
                        return;
                    default:
                        ut9.h(gt9Var2, z2);
                        return;
                }
            }
        }, false);
        g16Var.b(2131231630, wi6.M0(2131745588, null), new kz6(eVar, gt9Var, z, (byte) 19), false);
        g16Var.c0();
        return g16Var;
    }

    public static g16 c(g16 g16Var, e eVar, final Context context, final k0c k0cVar, final et9 et9Var, final boolean z) {
        TL_keyboard.PageButton pageButton;
        TL_keyboard.InlineButtonType inlineButtonType;
        int i = et9Var.b;
        TL_iv.pageBlockButtonRow d = et9Var.d();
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
                e(context, k0cVar, et9Var, z);
                return null;
            } else if (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeCopy) {
                d(context, k0cVar, et9Var, z);
                return null;
            } else {
                if (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeUserProfile) {
                    f(eVar, context, k0cVar, et9Var, z);
                }
                return null;
            }
        }
        g16Var.b(2131231757, wi6.M0(2131752182, null), new Runnable() {
            @Override
            public final void run() {
                byte b = r5;
                boolean z2 = z;
                et9 et9Var2 = et9Var;
                k0c k0cVar2 = k0cVar;
                Context context2 = context;
                switch (b) {
                    case 0:
                        ut9.e(context2, k0cVar2, et9Var2, z2);
                        return;
                    default:
                        ut9.d(context2, k0cVar2, et9Var2, z2);
                        return;
                }
            }
        }, false);
        g16Var.b(2131232117, wi6.M0(2131751723, null), new Runnable() {
            @Override
            public final void run() {
                byte b = r5;
                boolean z2 = z;
                et9 et9Var2 = et9Var;
                k0c k0cVar2 = k0cVar;
                Context context2 = context;
                switch (b) {
                    case 0:
                        ut9.e(context2, k0cVar2, et9Var2, z2);
                        return;
                    default:
                        ut9.d(context2, k0cVar2, et9Var2, z2);
                        return;
                }
            }
        }, false);
        g16Var.b(2131231630, wi6.M0(2131745588, null), new oi7(eVar, (Object) context, (Object) k0cVar, (Object) et9Var, z, (byte) 17), false);
        g16Var.c0();
        return g16Var;
    }

    public static void d(Context context, k0c k0cVar, et9 et9Var, boolean z) {
        TL_keyboard.PageButton pageButton;
        TL_keyboard.InlineButtonType inlineButtonType;
        String str;
        int i;
        boolean c = et9Var.c();
        int i2 = et9Var.b;
        TL_iv.pageBlockButtonRow d = et9Var.d();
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
            i = 2131745591;
        } else {
            i = 2131745595;
        }
        g(context, k0cVar, et9Var, z, wi6.M0(i, null), wi6.M0(2131745599, null), str2, new pt9(et9Var, (byte) 2));
    }

    public static void e(Context context, k0c k0cVar, et9 et9Var, boolean z) {
        TL_keyboard.PageButton pageButton;
        TL_keyboard.InlineButtonType inlineButtonType;
        String str;
        int i;
        boolean c = et9Var.c();
        int i2 = et9Var.b;
        TL_iv.pageBlockButtonRow d = et9Var.d();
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
            i = 2131745590;
        } else {
            i = 2131745594;
        }
        g(context, k0cVar, et9Var, z, wi6.M0(i, null), wi6.M0(2131745597, null), str2, new pt9(et9Var, (byte) 0));
    }

    public static void f(e eVar, Context context, k0c k0cVar, et9 et9Var, boolean z) {
        TL_keyboard.PageButton pageButton;
        String l;
        AlertDialog$Builder alertDialog$Builder;
        int i;
        boolean c = et9Var.c();
        LinearLayout i2 = nu9.i(context, 1);
        int i3 = 0;
        i2.setPadding(bm.M(24.0f), 0, bm.M(24.0f), 0);
        String M0 = wi6.M0(2131745598, null);
        int i4 = et9Var.b;
        TL_iv.pageBlockButtonRow d = et9Var.d();
        if (d != null && i4 >= 0 && i4 < d.buttons.size()) {
            pageButton = d.buttons.get(i4);
        } else {
            pageButton = null;
        }
        if (pageButton == null) {
            l = "";
        } else {
            l = fx9.l(pageButton.text);
        }
        EditTextBoldCursor a = a(context, k0cVar, M0, l);
        i2.addView(a, n6f.o(-1, 64));
        sj7 sj7Var = new sj7(a, eVar, z, et9Var, (byte) 12);
        if (z) {
            alertDialog$Builder = new AlertDialog$Builder(0, k0cVar, context);
        } else {
            alertDialog$Builder = new AlertDialog$Builder(0, k0cVar, context);
        }
        if (c) {
            i = 2131745589;
        } else {
            i = 2131745593;
        }
        String M02 = wi6.M0(i, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M02;
        alertDialog$Builder.n(i2);
        alertDialog$Builder.j(wi6.M0(2131747424, null), new ug(c, sj7Var, a, et9Var, (byte) 7));
        if (c) {
            alertDialog$Builder.h(wi6.M0(2131745596, null), new gh9(sj7Var, (byte) 8));
            String M03 = wi6.M0(2131751554, null);
            pt9 pt9Var = new pt9(et9Var, (byte) 1);
            deVar.q0 = M03;
            deVar.r0 = pt9Var;
            alertDialog$Builder.g(wi6.M0(2131752564, null), null);
            deVar.H0 = true;
            i3 = -4;
        } else {
            alertDialog$Builder.g(wi6.M0(2131752564, null), null);
        }
        j(alertDialog$Builder, a, i3, k0cVar);
    }

    public static void g(Context context, k0c k0cVar, et9 et9Var, boolean z, String str, String str2, String str3, pt9 pt9Var) {
        TL_keyboard.PageButton pageButton;
        String l;
        AlertDialog$Builder alertDialog$Builder;
        LinearLayout i = nu9.i(context, 1);
        int i2 = 0;
        i.setPadding(bm.M(24.0f), 0, bm.M(24.0f), 0);
        String M0 = wi6.M0(2131745598, null);
        int i3 = et9Var.b;
        TL_iv.pageBlockButtonRow d = et9Var.d();
        if (d != null && i3 >= 0 && i3 < d.buttons.size()) {
            pageButton = d.buttons.get(i3);
        } else {
            pageButton = null;
        }
        if (pageButton == null) {
            l = "";
        } else {
            l = fx9.l(pageButton.text);
        }
        EditTextBoldCursor a = a(context, k0cVar, M0, l);
        EditTextBoldCursor a2 = a(context, k0cVar, str2, str3);
        i.addView(a, n6f.o(-1, 64));
        i.addView(a2, n6f.o(-1, 64));
        if (z) {
            alertDialog$Builder = new AlertDialog$Builder(0, k0cVar, context);
        } else {
            alertDialog$Builder = new AlertDialog$Builder(0, k0cVar, context);
        }
        alertDialog$Builder.a.S = str;
        alertDialog$Builder.n(i);
        alertDialog$Builder.j(wi6.M0(2131747424, null), new ve8(a, a2, pt9Var, (byte) 7));
        if (et9Var.c()) {
            alertDialog$Builder.h(wi6.M0(2131751554, null), new pt9(et9Var, (byte) 3));
            alertDialog$Builder.g(wi6.M0(2131752564, null), null);
        } else {
            alertDialog$Builder.g(wi6.M0(2131752564, null), null);
        }
        if (!TextUtils.isEmpty(a.getText())) {
            a = a2;
        }
        if (et9Var.c()) {
            i2 = -3;
        }
        j(alertDialog$Builder, a, i2, k0cVar);
    }

    public static void h(gt9 gt9Var, boolean z) {
        TL_keyboard.InlineButtonType inlineButtonType;
        String l;
        int i;
        TL_iv.textButton textbutton;
        vt9 vt9Var = gt9Var.d;
        if (vt9Var != null && (textbutton = vt9Var.a) != null) {
            inlineButtonType = textbutton.type;
        } else {
            inlineButtonType = null;
        }
        boolean z2 = inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeCopy;
        if (z2) {
            l = ((TL_keyboard.TL_inlineButtonTypeCopy) inlineButtonType).copy_text;
        } else {
            l = fx9.l(gt9Var.e);
        }
        String str = l;
        gt9Var.f.s3(false);
        if (z2) {
            i = 2131745591;
        } else {
            i = 2131745595;
        }
        gt9Var.a.J(wi6.M0(i, null), wi6.M0(2131745599, null), str, false, !z, new rt9(gt9Var, (byte) 1));
    }

    public static void i(gt9 gt9Var, boolean z) {
        TL_keyboard.InlineButtonType inlineButtonType;
        String str;
        int i;
        TL_iv.textButton textbutton;
        vt9 vt9Var = gt9Var.d;
        if (vt9Var != null && (textbutton = vt9Var.a) != null) {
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
        gt9Var.f.s3(false);
        if (z2) {
            i = 2131745590;
        } else {
            i = 2131745594;
        }
        gt9Var.a.J(wi6.M0(i, null), wi6.M0(2131745597, null), str2, true, !z, new rt9(gt9Var, (byte) 0));
    }

    public static void j(AlertDialog$Builder alertDialog$Builder, EditTextBoldCursor editTextBoldCursor, int i, k0c k0cVar) {
        de deVar = alertDialog$Builder.a;
        deVar.setOnShowListener(new ci4(editTextBoldCursor, (byte) 1));
        deVar.r(250L);
        if (i != 0 && (deVar.d(i) instanceof TextView)) {
            r1c.X((TextView) deVar.d(i), p0c.k7, k0cVar);
        }
    }

    public static void k(e eVar, boolean z, tt9 tt9Var) {
        if (eVar == 0) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putBoolean("onlySelect", true);
        bundle.putBoolean("checkCanWrite", false);
        bundle.putInt("dialogsType", 4);
        om3 om3Var = new om3(bundle);
        om3Var.E2 = new gh9(tt9Var, (byte) 7);
        if (z) {
            ?? obj = new Object();
            obj.a = true;
            eVar.showAsSheet(om3Var, obj);
            return;
        }
        eVar.presentFragment(om3Var);
    }
}

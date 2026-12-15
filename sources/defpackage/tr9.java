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
public abstract class tr9 {
    public static EditTextBoldCursor a(Context context, rxb rxbVar, String str, String str2) {
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        editTextBoldCursor.setTextSize(1, 18.0f);
        xyb.X(editTextBoldCursor, vxb.d5, rxbVar);
        editTextBoldCursor.setHintText(str);
        xyb.l(editTextBoldCursor, 34, vxb.B6, rxbVar);
        xyb.l(editTextBoldCursor, 35, vxb.F6, rxbVar);
        editTextBoldCursor.setSingleLine(true);
        editTextBoldCursor.setFocusable(true);
        editTextBoldCursor.setTransformHintToHeaderOnFocus(false);
        editTextBoldCursor.setTransformHintToHeader(true);
        if (str2 == null) {
            str2 = "";
        }
        editTextBoldCursor.setText(str2);
        xyb.F(editTextBoldCursor, vxb.e6, vxb.f6, vxb.j7, rxbVar);
        editTextBoldCursor.setImeOptions(5);
        editTextBoldCursor.setBackgroundDrawable(null);
        editTextBoldCursor.setPadding(0, 0, 0, 0);
        xyb.C(editTextBoldCursor, vxb.fg, rxbVar);
        xyb.l(editTextBoldCursor, 36, vxb.gg, rxbVar);
        return editTextBoldCursor;
    }

    public static q06 b(q06 q06Var, e eVar, final fr9 fr9Var, final boolean z) {
        TL_keyboard.InlineButtonType inlineButtonType;
        TL_iv.textButton textbutton;
        ur9 ur9Var = fr9Var.d;
        if (ur9Var != null && (textbutton = ur9Var.a) != null) {
            inlineButtonType = textbutton.type;
        } else {
            inlineButtonType = null;
        }
        if (inlineButtonType != null) {
            if (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeUrl) {
                i(fr9Var, z);
                return null;
            } else if (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeCopy) {
                h(fr9Var, z);
                return null;
            } else {
                if (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeUserProfile) {
                    fr9Var.f.r3(true);
                    k(eVar, z, new qr9(fr9Var, (byte) 2));
                }
                return null;
            }
        }
        q06Var.b(2131231753, fi6.M0(2131752185, null), new Runnable() {
            @Override
            public final void run() {
                byte b = r3;
                boolean z2 = z;
                fr9 fr9Var2 = fr9Var;
                switch (b) {
                    case 0:
                        tr9.i(fr9Var2, z2);
                        return;
                    default:
                        tr9.h(fr9Var2, z2);
                        return;
                }
            }
        }, false);
        q06Var.b(2131232113, fi6.M0(2131751726, null), new Runnable() {
            @Override
            public final void run() {
                byte b = r3;
                boolean z2 = z;
                fr9 fr9Var2 = fr9Var;
                switch (b) {
                    case 0:
                        tr9.i(fr9Var2, z2);
                        return;
                    default:
                        tr9.h(fr9Var2, z2);
                        return;
                }
            }
        }, false);
        q06Var.b(2131231628, fi6.M0(2131745638, null), new ey6(eVar, fr9Var, z, (byte) 19), false);
        q06Var.c0();
        return q06Var;
    }

    public static q06 c(q06 q06Var, e eVar, final Context context, final rxb rxbVar, final dr9 dr9Var, final boolean z) {
        TL_keyboard.PageButton pageButton;
        TL_keyboard.InlineButtonType inlineButtonType;
        int i = dr9Var.b;
        TL_iv.pageBlockButtonRow d = dr9Var.d();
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
                e(context, rxbVar, dr9Var, z);
                return null;
            } else if (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeCopy) {
                d(context, rxbVar, dr9Var, z);
                return null;
            } else {
                if (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeUserProfile) {
                    f(eVar, context, rxbVar, dr9Var, z);
                }
                return null;
            }
        }
        q06Var.b(2131231753, fi6.M0(2131752185, null), new Runnable() {
            @Override
            public final void run() {
                byte b = r5;
                boolean z2 = z;
                dr9 dr9Var2 = dr9Var;
                rxb rxbVar2 = rxbVar;
                Context context2 = context;
                switch (b) {
                    case 0:
                        tr9.e(context2, rxbVar2, dr9Var2, z2);
                        return;
                    default:
                        tr9.d(context2, rxbVar2, dr9Var2, z2);
                        return;
                }
            }
        }, false);
        q06Var.b(2131232113, fi6.M0(2131751726, null), new Runnable() {
            @Override
            public final void run() {
                byte b = r5;
                boolean z2 = z;
                dr9 dr9Var2 = dr9Var;
                rxb rxbVar2 = rxbVar;
                Context context2 = context;
                switch (b) {
                    case 0:
                        tr9.e(context2, rxbVar2, dr9Var2, z2);
                        return;
                    default:
                        tr9.d(context2, rxbVar2, dr9Var2, z2);
                        return;
                }
            }
        }, false);
        q06Var.b(2131231628, fi6.M0(2131745638, null), new fh7(eVar, (Object) context, (Object) rxbVar, (Object) dr9Var, z, (byte) 17), false);
        q06Var.c0();
        return q06Var;
    }

    public static void d(Context context, rxb rxbVar, dr9 dr9Var, boolean z) {
        TL_keyboard.PageButton pageButton;
        TL_keyboard.InlineButtonType inlineButtonType;
        String str;
        int i;
        boolean c = dr9Var.c();
        int i2 = dr9Var.b;
        TL_iv.pageBlockButtonRow d = dr9Var.d();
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
            i = 2131745641;
        } else {
            i = 2131745645;
        }
        g(context, rxbVar, dr9Var, z, fi6.M0(i, null), fi6.M0(2131745649, null), str2, new or9(dr9Var, (byte) 2));
    }

    public static void e(Context context, rxb rxbVar, dr9 dr9Var, boolean z) {
        TL_keyboard.PageButton pageButton;
        TL_keyboard.InlineButtonType inlineButtonType;
        String str;
        int i;
        boolean c = dr9Var.c();
        int i2 = dr9Var.b;
        TL_iv.pageBlockButtonRow d = dr9Var.d();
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
            i = 2131745640;
        } else {
            i = 2131745644;
        }
        g(context, rxbVar, dr9Var, z, fi6.M0(i, null), fi6.M0(2131745647, null), str2, new or9(dr9Var, (byte) 0));
    }

    public static void f(e eVar, Context context, rxb rxbVar, dr9 dr9Var, boolean z) {
        TL_keyboard.PageButton pageButton;
        String l;
        AlertDialog$Builder alertDialog$Builder;
        int i;
        boolean c = dr9Var.c();
        LinearLayout i2 = ms9.i(context, 1);
        int i3 = 0;
        i2.setPadding(bm.M(24.0f), 0, bm.M(24.0f), 0);
        String M0 = fi6.M0(2131745648, null);
        int i4 = dr9Var.b;
        TL_iv.pageBlockButtonRow d = dr9Var.d();
        if (d != null && i4 >= 0 && i4 < d.buttons.size()) {
            pageButton = d.buttons.get(i4);
        } else {
            pageButton = null;
        }
        if (pageButton == null) {
            l = "";
        } else {
            l = ev9.l(pageButton.text);
        }
        EditTextBoldCursor a = a(context, rxbVar, M0, l);
        i2.addView(a, x2f.o(-1, 64));
        ki7 ki7Var = new ki7(a, eVar, z, dr9Var, (byte) 12);
        if (z) {
            alertDialog$Builder = new AlertDialog$Builder(0, rxbVar, context);
        } else {
            alertDialog$Builder = new AlertDialog$Builder(0, rxbVar, context);
        }
        if (c) {
            i = 2131745639;
        } else {
            i = 2131745643;
        }
        String M02 = fi6.M0(i, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M02;
        alertDialog$Builder.n(i2);
        alertDialog$Builder.j(fi6.M0(2131747473, null), new ug(c, ki7Var, a, dr9Var, (byte) 7));
        if (c) {
            alertDialog$Builder.h(fi6.M0(2131745646, null), new qn9(ki7Var, (byte) 5));
            String M03 = fi6.M0(2131751557, null);
            or9 or9Var = new or9(dr9Var, (byte) 1);
            deVar.q0 = M03;
            deVar.r0 = or9Var;
            alertDialog$Builder.g(fi6.M0(2131752564, null), null);
            deVar.H0 = true;
            i3 = -4;
        } else {
            alertDialog$Builder.g(fi6.M0(2131752564, null), null);
        }
        j(alertDialog$Builder, a, i3, rxbVar);
    }

    public static void g(Context context, rxb rxbVar, dr9 dr9Var, boolean z, String str, String str2, String str3, or9 or9Var) {
        TL_keyboard.PageButton pageButton;
        String l;
        AlertDialog$Builder alertDialog$Builder;
        LinearLayout i = ms9.i(context, 1);
        int i2 = 0;
        i.setPadding(bm.M(24.0f), 0, bm.M(24.0f), 0);
        String M0 = fi6.M0(2131745648, null);
        int i3 = dr9Var.b;
        TL_iv.pageBlockButtonRow d = dr9Var.d();
        if (d != null && i3 >= 0 && i3 < d.buttons.size()) {
            pageButton = d.buttons.get(i3);
        } else {
            pageButton = null;
        }
        if (pageButton == null) {
            l = "";
        } else {
            l = ev9.l(pageButton.text);
        }
        EditTextBoldCursor a = a(context, rxbVar, M0, l);
        EditTextBoldCursor a2 = a(context, rxbVar, str2, str3);
        i.addView(a, x2f.o(-1, 64));
        i.addView(a2, x2f.o(-1, 64));
        if (z) {
            alertDialog$Builder = new AlertDialog$Builder(0, rxbVar, context);
        } else {
            alertDialog$Builder = new AlertDialog$Builder(0, rxbVar, context);
        }
        alertDialog$Builder.a.S = str;
        alertDialog$Builder.n(i);
        alertDialog$Builder.j(fi6.M0(2131747473, null), new bd8(a, a2, or9Var, (byte) 7));
        if (dr9Var.c()) {
            alertDialog$Builder.h(fi6.M0(2131751557, null), new or9(dr9Var, (byte) 3));
            alertDialog$Builder.g(fi6.M0(2131752564, null), null);
        } else {
            alertDialog$Builder.g(fi6.M0(2131752564, null), null);
        }
        if (!TextUtils.isEmpty(a.getText())) {
            a = a2;
        }
        if (dr9Var.c()) {
            i2 = -3;
        }
        j(alertDialog$Builder, a, i2, rxbVar);
    }

    public static void h(fr9 fr9Var, boolean z) {
        TL_keyboard.InlineButtonType inlineButtonType;
        String l;
        int i;
        TL_iv.textButton textbutton;
        ur9 ur9Var = fr9Var.d;
        if (ur9Var != null && (textbutton = ur9Var.a) != null) {
            inlineButtonType = textbutton.type;
        } else {
            inlineButtonType = null;
        }
        boolean z2 = inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeCopy;
        if (z2) {
            l = ((TL_keyboard.TL_inlineButtonTypeCopy) inlineButtonType).copy_text;
        } else {
            l = ev9.l(fr9Var.e);
        }
        String str = l;
        fr9Var.f.r3(false);
        if (z2) {
            i = 2131745641;
        } else {
            i = 2131745645;
        }
        fr9Var.a.J(fi6.M0(i, null), fi6.M0(2131745649, null), str, false, !z, new qr9(fr9Var, (byte) 1));
    }

    public static void i(fr9 fr9Var, boolean z) {
        TL_keyboard.InlineButtonType inlineButtonType;
        String str;
        int i;
        TL_iv.textButton textbutton;
        ur9 ur9Var = fr9Var.d;
        if (ur9Var != null && (textbutton = ur9Var.a) != null) {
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
        fr9Var.f.r3(false);
        if (z2) {
            i = 2131745640;
        } else {
            i = 2131745644;
        }
        fr9Var.a.J(fi6.M0(i, null), fi6.M0(2131745647, null), str2, true, !z, new qr9(fr9Var, (byte) 0));
    }

    public static void j(AlertDialog$Builder alertDialog$Builder, EditTextBoldCursor editTextBoldCursor, int i, rxb rxbVar) {
        de deVar = alertDialog$Builder.a;
        deVar.setOnShowListener(new ci4(editTextBoldCursor, (byte) 1));
        deVar.r(250L);
        if (i != 0 && (deVar.d(i) instanceof TextView)) {
            xyb.X((TextView) deVar.d(i), vxb.k7, rxbVar);
        }
    }

    public static void k(e eVar, boolean z, sr9 sr9Var) {
        if (eVar == 0) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putBoolean("onlySelect", true);
        bundle.putBoolean("checkCanWrite", false);
        bundle.putInt("dialogsType", 4);
        nm3 nm3Var = new nm3(bundle);
        nm3Var.E2 = new qn9(sr9Var, (byte) 4);
        if (z) {
            ?? obj = new Object();
            obj.a = true;
            eVar.showAsSheet(nm3Var, obj);
            return;
        }
        eVar.presentFragment(nm3Var);
    }
}

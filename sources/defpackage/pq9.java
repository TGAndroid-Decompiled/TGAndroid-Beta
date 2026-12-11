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
public abstract class pq9 {
    public static EditTextBoldCursor a(Context context, ewb ewbVar, String str, String str2) {
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        editTextBoldCursor.setTextSize(1, 18.0f);
        hxb.X(editTextBoldCursor, jwb.j5, ewbVar);
        editTextBoldCursor.setHintText(str);
        hxb.l(editTextBoldCursor, 34, jwb.H6, ewbVar);
        hxb.l(editTextBoldCursor, 35, jwb.L6, ewbVar);
        editTextBoldCursor.setSingleLine(true);
        editTextBoldCursor.setFocusable(true);
        editTextBoldCursor.setTransformHintToHeaderOnFocus(false);
        editTextBoldCursor.setTransformHintToHeader(true);
        if (str2 == null) {
            str2 = "";
        }
        editTextBoldCursor.setText(str2);
        hxb.F(editTextBoldCursor, jwb.k6, jwb.l6, jwb.p7, ewbVar);
        editTextBoldCursor.setImeOptions(5);
        editTextBoldCursor.setBackgroundDrawable(null);
        editTextBoldCursor.setPadding(0, 0, 0, 0);
        hxb.C(editTextBoldCursor, jwb.lg, ewbVar);
        hxb.l(editTextBoldCursor, 36, jwb.mg, ewbVar);
        return editTextBoldCursor;
    }

    public static uz5 b(uz5 uz5Var, e eVar, final bq9 bq9Var, final boolean z) {
        TL_keyboard.InlineButtonType inlineButtonType;
        TL_iv.textButton textbutton;
        qq9 qq9Var = bq9Var.d;
        if (qq9Var != null && (textbutton = qq9Var.a) != null) {
            inlineButtonType = textbutton.type;
        } else {
            inlineButtonType = null;
        }
        if (inlineButtonType != null) {
            if (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeUrl) {
                i(bq9Var, z);
                return null;
            } else if (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeCopy) {
                h(bq9Var, z);
                return null;
            } else {
                if (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeUserProfile) {
                    bq9Var.f.r3(true);
                    k(eVar, z, new mq9(bq9Var, (byte) 2));
                }
                return null;
            }
        }
        uz5Var.b(2131231753, jh6.M0(2131752185, null), new Runnable() {
            @Override
            public final void run() {
                byte b = r3;
                boolean z2 = z;
                bq9 bq9Var2 = bq9Var;
                switch (b) {
                    case 0:
                        pq9.i(bq9Var2, z2);
                        return;
                    default:
                        pq9.h(bq9Var2, z2);
                        return;
                }
            }
        }, false);
        uz5Var.b(2131232113, jh6.M0(2131751726, null), new Runnable() {
            @Override
            public final void run() {
                byte b = r3;
                boolean z2 = z;
                bq9 bq9Var2 = bq9Var;
                switch (b) {
                    case 0:
                        pq9.i(bq9Var2, z2);
                        return;
                    default:
                        pq9.h(bq9Var2, z2);
                        return;
                }
            }
        }, false);
        uz5Var.b(2131231628, jh6.M0(2131745654, null), new jx6(eVar, bq9Var, z, (byte) 19), false);
        uz5Var.c0();
        return uz5Var;
    }

    public static uz5 c(uz5 uz5Var, e eVar, final Context context, final ewb ewbVar, final zp9 zp9Var, final boolean z) {
        TL_keyboard.PageButton pageButton;
        TL_keyboard.InlineButtonType inlineButtonType;
        int i = zp9Var.b;
        TL_iv.pageBlockButtonRow d = zp9Var.d();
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
                e(context, ewbVar, zp9Var, z);
                return null;
            } else if (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeCopy) {
                d(context, ewbVar, zp9Var, z);
                return null;
            } else {
                if (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeUserProfile) {
                    f(eVar, context, ewbVar, zp9Var, z);
                }
                return null;
            }
        }
        uz5Var.b(2131231753, jh6.M0(2131752185, null), new Runnable() {
            @Override
            public final void run() {
                byte b = r5;
                boolean z2 = z;
                zp9 zp9Var2 = zp9Var;
                ewb ewbVar2 = ewbVar;
                Context context2 = context;
                switch (b) {
                    case 0:
                        pq9.e(context2, ewbVar2, zp9Var2, z2);
                        return;
                    default:
                        pq9.d(context2, ewbVar2, zp9Var2, z2);
                        return;
                }
            }
        }, false);
        uz5Var.b(2131232113, jh6.M0(2131751726, null), new Runnable() {
            @Override
            public final void run() {
                byte b = r5;
                boolean z2 = z;
                zp9 zp9Var2 = zp9Var;
                ewb ewbVar2 = ewbVar;
                Context context2 = context;
                switch (b) {
                    case 0:
                        pq9.e(context2, ewbVar2, zp9Var2, z2);
                        return;
                    default:
                        pq9.d(context2, ewbVar2, zp9Var2, z2);
                        return;
                }
            }
        }, false);
        uz5Var.b(2131231628, jh6.M0(2131745654, null), new ig7(eVar, (Object) context, (Object) ewbVar, (Object) zp9Var, z, (byte) 17), false);
        uz5Var.c0();
        return uz5Var;
    }

    public static void d(Context context, ewb ewbVar, zp9 zp9Var, boolean z) {
        TL_keyboard.PageButton pageButton;
        TL_keyboard.InlineButtonType inlineButtonType;
        String str;
        int i;
        boolean c = zp9Var.c();
        int i2 = zp9Var.b;
        TL_iv.pageBlockButtonRow d = zp9Var.d();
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
            i = 2131745657;
        } else {
            i = 2131745661;
        }
        g(context, ewbVar, zp9Var, z, jh6.M0(i, null), jh6.M0(2131745665, null), str2, new kq9(zp9Var, (byte) 2));
    }

    public static void e(Context context, ewb ewbVar, zp9 zp9Var, boolean z) {
        TL_keyboard.PageButton pageButton;
        TL_keyboard.InlineButtonType inlineButtonType;
        String str;
        int i;
        boolean c = zp9Var.c();
        int i2 = zp9Var.b;
        TL_iv.pageBlockButtonRow d = zp9Var.d();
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
            i = 2131745656;
        } else {
            i = 2131745660;
        }
        g(context, ewbVar, zp9Var, z, jh6.M0(i, null), jh6.M0(2131745663, null), str2, new kq9(zp9Var, (byte) 0));
    }

    public static void f(e eVar, Context context, ewb ewbVar, zp9 zp9Var, boolean z) {
        TL_keyboard.PageButton pageButton;
        String l;
        AlertDialog$Builder alertDialog$Builder;
        int i;
        boolean c = zp9Var.c();
        LinearLayout j = gp9.j(context, 1);
        int i2 = 0;
        j.setPadding(am.M(24.0f), 0, am.M(24.0f), 0);
        String M0 = jh6.M0(2131745664, null);
        int i3 = zp9Var.b;
        TL_iv.pageBlockButtonRow d = zp9Var.d();
        if (d != null && i3 >= 0 && i3 < d.buttons.size()) {
            pageButton = d.buttons.get(i3);
        } else {
            pageButton = null;
        }
        if (pageButton == null) {
            l = "";
        } else {
            l = zt9.l(pageButton.text);
        }
        EditTextBoldCursor a = a(context, ewbVar, M0, l);
        j.addView(a, b1f.o(-1, 64));
        nh7 nh7Var = new nh7(a, eVar, z, zp9Var, (byte) 12);
        if (z) {
            alertDialog$Builder = new AlertDialog$Builder(0, ewbVar, context);
        } else {
            alertDialog$Builder = new AlertDialog$Builder(0, ewbVar, context);
        }
        if (c) {
            i = 2131745655;
        } else {
            i = 2131745659;
        }
        String M02 = jh6.M0(i, null);
        ce ceVar = alertDialog$Builder.a;
        ceVar.S = M02;
        alertDialog$Builder.n(j);
        alertDialog$Builder.j(jh6.M0(2131747489, null), new tg(c, nh7Var, a, zp9Var, (byte) 7));
        if (c) {
            alertDialog$Builder.h(jh6.M0(2131745662, null), new hj9(nh7Var, (byte) 6));
            String M03 = jh6.M0(2131751557, null);
            kq9 kq9Var = new kq9(zp9Var, (byte) 1);
            ceVar.q0 = M03;
            ceVar.r0 = kq9Var;
            alertDialog$Builder.g(jh6.M0(2131752564, null), null);
            ceVar.H0 = true;
            i2 = -4;
        } else {
            alertDialog$Builder.g(jh6.M0(2131752564, null), null);
        }
        j(alertDialog$Builder, a, i2, ewbVar);
    }

    public static void g(Context context, ewb ewbVar, zp9 zp9Var, boolean z, String str, String str2, String str3, kq9 kq9Var) {
        TL_keyboard.PageButton pageButton;
        String l;
        AlertDialog$Builder alertDialog$Builder;
        LinearLayout j = gp9.j(context, 1);
        int i = 0;
        j.setPadding(am.M(24.0f), 0, am.M(24.0f), 0);
        String M0 = jh6.M0(2131745664, null);
        int i2 = zp9Var.b;
        TL_iv.pageBlockButtonRow d = zp9Var.d();
        if (d != null && i2 >= 0 && i2 < d.buttons.size()) {
            pageButton = d.buttons.get(i2);
        } else {
            pageButton = null;
        }
        if (pageButton == null) {
            l = "";
        } else {
            l = zt9.l(pageButton.text);
        }
        EditTextBoldCursor a = a(context, ewbVar, M0, l);
        EditTextBoldCursor a2 = a(context, ewbVar, str2, str3);
        j.addView(a, b1f.o(-1, 64));
        j.addView(a2, b1f.o(-1, 64));
        if (z) {
            alertDialog$Builder = new AlertDialog$Builder(0, ewbVar, context);
        } else {
            alertDialog$Builder = new AlertDialog$Builder(0, ewbVar, context);
        }
        alertDialog$Builder.a.S = str;
        alertDialog$Builder.n(j);
        alertDialog$Builder.j(jh6.M0(2131747489, null), new zb8(a, a2, kq9Var, (byte) 7));
        if (zp9Var.c()) {
            alertDialog$Builder.h(jh6.M0(2131751557, null), new kq9(zp9Var, (byte) 3));
            alertDialog$Builder.g(jh6.M0(2131752564, null), null);
        } else {
            alertDialog$Builder.g(jh6.M0(2131752564, null), null);
        }
        if (!TextUtils.isEmpty(a.getText())) {
            a = a2;
        }
        if (zp9Var.c()) {
            i = -3;
        }
        j(alertDialog$Builder, a, i, ewbVar);
    }

    public static void h(bq9 bq9Var, boolean z) {
        TL_keyboard.InlineButtonType inlineButtonType;
        String l;
        int i;
        TL_iv.textButton textbutton;
        qq9 qq9Var = bq9Var.d;
        if (qq9Var != null && (textbutton = qq9Var.a) != null) {
            inlineButtonType = textbutton.type;
        } else {
            inlineButtonType = null;
        }
        boolean z2 = inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeCopy;
        if (z2) {
            l = ((TL_keyboard.TL_inlineButtonTypeCopy) inlineButtonType).copy_text;
        } else {
            l = zt9.l(bq9Var.e);
        }
        String str = l;
        bq9Var.f.r3(false);
        if (z2) {
            i = 2131745657;
        } else {
            i = 2131745661;
        }
        bq9Var.a.J(jh6.M0(i, null), jh6.M0(2131745665, null), str, false, !z, new mq9(bq9Var, (byte) 1));
    }

    public static void i(bq9 bq9Var, boolean z) {
        TL_keyboard.InlineButtonType inlineButtonType;
        String str;
        int i;
        TL_iv.textButton textbutton;
        qq9 qq9Var = bq9Var.d;
        if (qq9Var != null && (textbutton = qq9Var.a) != null) {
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
        bq9Var.f.r3(false);
        if (z2) {
            i = 2131745656;
        } else {
            i = 2131745660;
        }
        bq9Var.a.J(jh6.M0(i, null), jh6.M0(2131745663, null), str2, true, !z, new mq9(bq9Var, (byte) 0));
    }

    public static void j(AlertDialog$Builder alertDialog$Builder, EditTextBoldCursor editTextBoldCursor, int i, ewb ewbVar) {
        ce ceVar = alertDialog$Builder.a;
        ceVar.setOnShowListener(new ph4(editTextBoldCursor, (byte) 1));
        ceVar.r(250L);
        if (i != 0 && (ceVar.d(i) instanceof TextView)) {
            hxb.X((TextView) ceVar.d(i), jwb.q7, ewbVar);
        }
    }

    public static void k(e eVar, boolean z, oq9 oq9Var) {
        if (eVar == 0) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putBoolean("onlySelect", true);
        bundle.putBoolean("checkCanWrite", false);
        bundle.putInt("dialogsType", 4);
        am3 am3Var = new am3(bundle);
        am3Var.E2 = new hj9(oq9Var, (byte) 5);
        if (z) {
            ?? obj = new Object();
            obj.a = true;
            eVar.showAsSheet(am3Var, obj);
            return;
        }
        eVar.presentFragment(am3Var);
    }
}

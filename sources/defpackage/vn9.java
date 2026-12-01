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
public abstract class vn9 {
    public static EditTextBoldCursor a(Context context, atb atbVar, String str, String str2) {
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        editTextBoldCursor.setTextSize(1, 18.0f);
        cub.X(editTextBoldCursor, etb.j5, atbVar);
        editTextBoldCursor.setHintText(str);
        cub.l(editTextBoldCursor, 34, etb.H6, atbVar);
        cub.l(editTextBoldCursor, 35, etb.L6, atbVar);
        editTextBoldCursor.setSingleLine(true);
        editTextBoldCursor.setFocusable(true);
        editTextBoldCursor.setTransformHintToHeaderOnFocus(false);
        editTextBoldCursor.setTransformHintToHeader(true);
        if (str2 == null) {
            str2 = "";
        }
        editTextBoldCursor.setText(str2);
        cub.F(editTextBoldCursor, etb.k6, etb.l6, etb.p7, atbVar);
        editTextBoldCursor.setImeOptions(5);
        editTextBoldCursor.setBackgroundDrawable(null);
        editTextBoldCursor.setPadding(0, 0, 0, 0);
        cub.C(editTextBoldCursor, etb.lg, atbVar);
        cub.l(editTextBoldCursor, 36, etb.mg, atbVar);
        return editTextBoldCursor;
    }

    public static hx5 b(hx5 hx5Var, e eVar, final hn9 hn9Var, final boolean z) {
        TL_keyboard.InlineButtonType inlineButtonType;
        TL_iv.textButton textbutton;
        wn9 wn9Var = hn9Var.d;
        if (wn9Var != null && (textbutton = wn9Var.a) != null) {
            inlineButtonType = textbutton.type;
        } else {
            inlineButtonType = null;
        }
        if (inlineButtonType != null) {
            if (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeUrl) {
                i(hn9Var, z);
                return null;
            } else if (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeCopy) {
                h(hn9Var, z);
                return null;
            } else {
                if (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeUserProfile) {
                    hn9Var.f.q3(true);
                    k(eVar, z, new sn9(hn9Var, (byte) 2));
                }
                return null;
            }
        }
        hx5Var.b(2131231752, ue6.M0(2131752183, null), new Runnable() {
            @Override
            public final void run() {
                byte b = r3;
                boolean z2 = z;
                hn9 hn9Var2 = hn9Var;
                switch (b) {
                    case 0:
                        vn9.i(hn9Var2, z2);
                        return;
                    default:
                        vn9.h(hn9Var2, z2);
                        return;
                }
            }
        }, false);
        hx5Var.b(2131232111, ue6.M0(2131751724, null), new Runnable() {
            @Override
            public final void run() {
                byte b = r3;
                boolean z2 = z;
                hn9 hn9Var2 = hn9Var;
                switch (b) {
                    case 0:
                        vn9.i(hn9Var2, z2);
                        return;
                    default:
                        vn9.h(hn9Var2, z2);
                        return;
                }
            }
        }, false);
        hx5Var.b(2131231628, ue6.M0(2131745716, null), new yu6(eVar, hn9Var, z, (byte) 18), false);
        hx5Var.c0();
        return hx5Var;
    }

    public static hx5 c(hx5 hx5Var, e eVar, final Context context, final atb atbVar, final fn9 fn9Var, final boolean z) {
        TL_keyboard.PageButton pageButton;
        TL_keyboard.InlineButtonType inlineButtonType;
        int i = fn9Var.b;
        TL_iv.pageBlockButtonRow d = fn9Var.d();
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
                e(context, atbVar, fn9Var, z);
                return null;
            } else if (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeCopy) {
                d(context, atbVar, fn9Var, z);
                return null;
            } else {
                if (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeUserProfile) {
                    f(eVar, context, atbVar, fn9Var, z);
                }
                return null;
            }
        }
        hx5Var.b(2131231752, ue6.M0(2131752183, null), new Runnable() {
            @Override
            public final void run() {
                byte b = r5;
                boolean z2 = z;
                fn9 fn9Var2 = fn9Var;
                atb atbVar2 = atbVar;
                Context context2 = context;
                switch (b) {
                    case 0:
                        vn9.e(context2, atbVar2, fn9Var2, z2);
                        return;
                    default:
                        vn9.d(context2, atbVar2, fn9Var2, z2);
                        return;
                }
            }
        }, false);
        hx5Var.b(2131232111, ue6.M0(2131751724, null), new Runnable() {
            @Override
            public final void run() {
                byte b = r5;
                boolean z2 = z;
                fn9 fn9Var2 = fn9Var;
                atb atbVar2 = atbVar;
                Context context2 = context;
                switch (b) {
                    case 0:
                        vn9.e(context2, atbVar2, fn9Var2, z2);
                        return;
                    default:
                        vn9.d(context2, atbVar2, fn9Var2, z2);
                        return;
                }
            }
        }, false);
        hx5Var.b(2131231628, ue6.M0(2131745716, null), new ge7(eVar, (Object) context, (Object) atbVar, (Object) fn9Var, z, (byte) 17), false);
        hx5Var.c0();
        return hx5Var;
    }

    public static void d(Context context, atb atbVar, fn9 fn9Var, boolean z) {
        TL_keyboard.PageButton pageButton;
        TL_keyboard.InlineButtonType inlineButtonType;
        String str;
        int i;
        boolean c = fn9Var.c();
        int i2 = fn9Var.b;
        TL_iv.pageBlockButtonRow d = fn9Var.d();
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
            i = 2131745719;
        } else {
            i = 2131745723;
        }
        g(context, atbVar, fn9Var, z, ue6.M0(i, null), ue6.M0(2131745727, null), str2, new qn9(fn9Var, (byte) 2));
    }

    public static void e(Context context, atb atbVar, fn9 fn9Var, boolean z) {
        TL_keyboard.PageButton pageButton;
        TL_keyboard.InlineButtonType inlineButtonType;
        String str;
        int i;
        boolean c = fn9Var.c();
        int i2 = fn9Var.b;
        TL_iv.pageBlockButtonRow d = fn9Var.d();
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
            i = 2131745718;
        } else {
            i = 2131745722;
        }
        g(context, atbVar, fn9Var, z, ue6.M0(i, null), ue6.M0(2131745725, null), str2, new qn9(fn9Var, (byte) 0));
    }

    public static void f(e eVar, Context context, atb atbVar, fn9 fn9Var, boolean z) {
        TL_keyboard.PageButton pageButton;
        String l;
        AlertDialog$Builder alertDialog$Builder;
        int i;
        boolean c = fn9Var.c();
        LinearLayout i2 = nm9.i(context, 1);
        int i3 = 0;
        i2.setPadding(gl.M(24.0f), 0, gl.M(24.0f), 0);
        String M0 = ue6.M0(2131745726, null);
        int i4 = fn9Var.b;
        TL_iv.pageBlockButtonRow d = fn9Var.d();
        if (d != null && i4 >= 0 && i4 < d.buttons.size()) {
            pageButton = d.buttons.get(i4);
        } else {
            pageButton = null;
        }
        if (pageButton == null) {
            l = "";
        } else {
            l = gr9.l(pageButton.text);
        }
        EditTextBoldCursor a = a(context, atbVar, M0, l);
        i2.addView(a, vxe.o(-1, 64));
        we7 we7Var = new we7(a, eVar, z, fn9Var, (byte) 11);
        if (z) {
            alertDialog$Builder = new AlertDialog$Builder(0, atbVar, context);
        } else {
            alertDialog$Builder = new AlertDialog$Builder(0, atbVar, context);
        }
        if (c) {
            i = 2131745717;
        } else {
            i = 2131745721;
        }
        String M02 = ue6.M0(i, null);
        hd hdVar = alertDialog$Builder.a;
        hdVar.S = M02;
        alertDialog$Builder.n(i2);
        alertDialog$Builder.j(ue6.M0(2131747548, null), new zf(c, we7Var, a, fn9Var, (byte) 7));
        if (c) {
            alertDialog$Builder.h(ue6.M0(2131745724, null), new tj9(we7Var, (byte) 5));
            String M03 = ue6.M0(2131751555, null);
            qn9 qn9Var = new qn9(fn9Var, (byte) 1);
            hdVar.q0 = M03;
            hdVar.r0 = qn9Var;
            alertDialog$Builder.g(ue6.M0(2131752562, null), null);
            hdVar.K0 = true;
            i3 = -4;
        } else {
            alertDialog$Builder.g(ue6.M0(2131752562, null), null);
        }
        j(alertDialog$Builder, a, i3, atbVar);
    }

    public static void g(Context context, atb atbVar, fn9 fn9Var, boolean z, String str, String str2, String str3, qn9 qn9Var) {
        TL_keyboard.PageButton pageButton;
        String l;
        AlertDialog$Builder alertDialog$Builder;
        LinearLayout i = nm9.i(context, 1);
        int i2 = 0;
        i.setPadding(gl.M(24.0f), 0, gl.M(24.0f), 0);
        String M0 = ue6.M0(2131745726, null);
        int i3 = fn9Var.b;
        TL_iv.pageBlockButtonRow d = fn9Var.d();
        if (d != null && i3 >= 0 && i3 < d.buttons.size()) {
            pageButton = d.buttons.get(i3);
        } else {
            pageButton = null;
        }
        if (pageButton == null) {
            l = "";
        } else {
            l = gr9.l(pageButton.text);
        }
        EditTextBoldCursor a = a(context, atbVar, M0, l);
        EditTextBoldCursor a2 = a(context, atbVar, str2, str3);
        i.addView(a, vxe.o(-1, 64));
        i.addView(a2, vxe.o(-1, 64));
        if (z) {
            alertDialog$Builder = new AlertDialog$Builder(0, atbVar, context);
        } else {
            alertDialog$Builder = new AlertDialog$Builder(0, atbVar, context);
        }
        alertDialog$Builder.a.S = str;
        alertDialog$Builder.n(i);
        alertDialog$Builder.j(ue6.M0(2131747548, null), new y88(a, a2, qn9Var, (byte) 7));
        if (fn9Var.c()) {
            alertDialog$Builder.h(ue6.M0(2131751555, null), new qn9(fn9Var, (byte) 3));
            alertDialog$Builder.g(ue6.M0(2131752562, null), null);
        } else {
            alertDialog$Builder.g(ue6.M0(2131752562, null), null);
        }
        if (!TextUtils.isEmpty(a.getText())) {
            a = a2;
        }
        if (fn9Var.c()) {
            i2 = -3;
        }
        j(alertDialog$Builder, a, i2, atbVar);
    }

    public static void h(hn9 hn9Var, boolean z) {
        TL_keyboard.InlineButtonType inlineButtonType;
        String l;
        int i;
        TL_iv.textButton textbutton;
        wn9 wn9Var = hn9Var.d;
        if (wn9Var != null && (textbutton = wn9Var.a) != null) {
            inlineButtonType = textbutton.type;
        } else {
            inlineButtonType = null;
        }
        boolean z2 = inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeCopy;
        if (z2) {
            l = ((TL_keyboard.TL_inlineButtonTypeCopy) inlineButtonType).copy_text;
        } else {
            l = gr9.l(hn9Var.e);
        }
        String str = l;
        hn9Var.f.q3(false);
        if (z2) {
            i = 2131745719;
        } else {
            i = 2131745723;
        }
        hn9Var.a.I(ue6.M0(i, null), ue6.M0(2131745727, null), str, false, !z, new sn9(hn9Var, (byte) 1));
    }

    public static void i(hn9 hn9Var, boolean z) {
        TL_keyboard.InlineButtonType inlineButtonType;
        String str;
        int i;
        TL_iv.textButton textbutton;
        wn9 wn9Var = hn9Var.d;
        if (wn9Var != null && (textbutton = wn9Var.a) != null) {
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
        hn9Var.f.q3(false);
        if (z2) {
            i = 2131745718;
        } else {
            i = 2131745722;
        }
        hn9Var.a.I(ue6.M0(i, null), ue6.M0(2131745725, null), str2, true, !z, new sn9(hn9Var, (byte) 0));
    }

    public static void j(AlertDialog$Builder alertDialog$Builder, EditTextBoldCursor editTextBoldCursor, int i, atb atbVar) {
        hd hdVar = alertDialog$Builder.a;
        hdVar.setOnShowListener(new cg4(editTextBoldCursor, (byte) 1));
        hdVar.q(250L);
        if (i != 0 && (hdVar.c(i) instanceof TextView)) {
            cub.X((TextView) hdVar.c(i), etb.q7, atbVar);
        }
    }

    public static void k(e eVar, boolean z, un9 un9Var) {
        if (eVar == 0) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putBoolean("onlySelect", true);
        bundle.putBoolean("checkCanWrite", false);
        bundle.putInt("dialogsType", 4);
        yk3 yk3Var = new yk3(bundle);
        yk3Var.E2 = new tj9(un9Var, (byte) 4);
        if (z) {
            ?? obj = new Object();
            obj.a = true;
            eVar.showAsSheet(yk3Var, obj);
            return;
        }
        eVar.presentFragment(yk3Var);
    }
}

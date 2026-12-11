package defpackage;

import android.content.Context;
import android.text.InputFilter;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.NumberTextView;
public abstract class fdb {
    public static void a(TLRPC.TL_messages_stickerSet tL_messages_stickerSet, e eVar, ewb ewbVar) {
        int i = djc.t0;
        Context context = eVar.getContext();
        kz3 kz3Var = new kz3(ewbVar, context, true, false);
        kz3Var.u1 = new vf(i, context, tL_messages_stickerSet);
        if (eVar.visibleDialog != null) {
            kz3Var.show();
        } else {
            eVar.showDialog(kz3Var);
        }
    }

    public static void b(TLRPC.StickerSet stickerSet, ewb ewbVar, Context context, Runnable runnable) {
        if (stickerSet != null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ewbVar, context);
            String M0 = jh6.M0(2131744435, null);
            ce ceVar = alertDialog$Builder.a;
            ceVar.S = M0;
            ceVar.U = jh6.M0(2131744436, null);
            alertDialog$Builder.j(jh6.M0(2131751557, null), new n4a(runnable, stickerSet, (byte) 7));
            alertDialog$Builder.g(jh6.M0(2131752564, null), null);
            ceVar.show();
            TextView textView = (TextView) ceVar.d(-1);
            if (textView != null) {
                hxb.X(textView, jwb.q7, ewbVar);
            }
        }
    }

    public static void c(TLRPC.StickerSet stickerSet, ewb ewbVar, Context context, qkc qkcVar) {
        boolean z;
        int i;
        float f;
        int i2;
        int i3;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ewbVar, context);
        if (stickerSet != null) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            i = 2131751181;
        } else {
            i = 2131747989;
        }
        String M0 = jh6.M0(i, null);
        ce ceVar = alertDialog$Builder.a;
        ceVar.S = M0;
        ceVar.U = jh6.M0(2131744440, null);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setPadding(am.M(24.0f), 0, am.M(20.0f), 0);
        ?? editTextBoldCursor = new EditTextBoldCursor(context);
        int i4 = jwb.j5;
        hxb.X(editTextBoldCursor, i4, ewbVar);
        editTextBoldCursor.setInputType(16385);
        editTextBoldCursor.setTextSize(1, 16.0f);
        hxb.X(editTextBoldCursor, i4, ewbVar);
        hxb.l(editTextBoldCursor, 36, jwb.mg, ewbVar);
        hxb.l(editTextBoldCursor, 35, jwb.L6, ewbVar);
        editTextBoldCursor.setSingleLine(true);
        editTextBoldCursor.setFocusable(true);
        editTextBoldCursor.setFilters(new InputFilter[]{new InputFilter.LengthFilter(50), new l52(editTextBoldCursor, (byte) 2)});
        hxb.F(editTextBoldCursor, jwb.k6, jwb.l6, jwb.p7, ewbVar);
        editTextBoldCursor.setImeOptions(6);
        editTextBoldCursor.setBackground(null);
        editTextBoldCursor.requestFocus();
        float f2 = 0.0f;
        if (jh6.a0) {
            f = 28.0f;
        } else {
            f = 0.0f;
        }
        int M = am.M(f);
        if (!jh6.a0) {
            f2 = 28.0f;
        }
        editTextBoldCursor.setPadding(M, 0, am.M(f2), 0);
        frameLayout.addView(editTextBoldCursor);
        NumberTextView numberTextView = new NumberTextView(context);
        numberTextView.setCenterAlign(true);
        numberTextView.setTextSize(15);
        numberTextView.a(50, false);
        numberTextView.setTextColor(jwb.x0(null, jwb.B6, false));
        numberTextView.setImportantForAccessibility(2);
        if (jh6.a0) {
            i2 = 3;
        } else {
            i2 = 5;
        }
        frameLayout.addView(numberTextView, b1f.d(26, 20.0f, i2 | 16, 0.0f, 2.0f, 4.0f, 0.0f));
        editTextBoldCursor.addTextChangedListener(new edb(numberTextView, editTextBoldCursor));
        if (z) {
            editTextBoldCursor.setText(stickerSet.title);
            editTextBoldCursor.setSelection(stickerSet.title.length());
        }
        alertDialog$Builder.n(frameLayout);
        ceVar.H = (byte) 4;
        if (z) {
            i3 = 2131751313;
        } else {
            i3 = 2131751712;
        }
        alertDialog$Builder.j(jh6.M0(i3, null), new tg(editTextBoldCursor, qkcVar, context, z));
        alertDialog$Builder.g(jh6.M0(2131752564, null), new una(editTextBoldCursor, (byte) 18));
        ce o = alertDialog$Builder.o();
        o.k0 = false;
        editTextBoldCursor.setOnEditorActionListener(new iy9(o, (byte) 1));
    }
}

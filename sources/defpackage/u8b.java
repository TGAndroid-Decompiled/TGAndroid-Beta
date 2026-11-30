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
public abstract class u8b {
    public static void a(TLRPC.TL_messages_stickerSet tL_messages_stickerSet, e eVar, trb trbVar) {
        int i = wec.t0;
        Context context = eVar.getContext();
        lx3 lx3Var = new lx3(trbVar, context, true, false);
        lx3Var.y1 = new bf(i, context, tL_messages_stickerSet);
        if (eVar.visibleDialog != null) {
            lx3Var.show();
        } else {
            eVar.showDialog(lx3Var);
        }
    }

    public static void b(TLRPC.StickerSet stickerSet, trb trbVar, Context context, Runnable runnable) {
        if (stickerSet != null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, trbVar, context);
            String M0 = xd6.M0(2131744508, null);
            id idVar = alertDialog$Builder.a;
            idVar.S = M0;
            idVar.U = xd6.M0(2131744509, null);
            alertDialog$Builder.j(xd6.M0(2131751555, null), new r0a(runnable, stickerSet, (byte) 6));
            alertDialog$Builder.g(xd6.M0(2131752562, null), null);
            idVar.show();
            TextView textView = (TextView) idVar.c(-1);
            if (textView != null) {
                vsb.X(textView, xrb.q7, trbVar);
            }
        }
    }

    public static void c(TLRPC.StickerSet stickerSet, trb trbVar, Context context, ggc ggcVar) {
        boolean z;
        int i;
        float f;
        int i2;
        int i3;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, trbVar, context);
        if (stickerSet != null) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            i = 2131751179;
        } else {
            i = 2131748008;
        }
        String M0 = xd6.M0(i, null);
        id idVar = alertDialog$Builder.a;
        idVar.S = M0;
        idVar.U = xd6.M0(2131744513, null);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setPadding(hl.M(24.0f), 0, hl.M(20.0f), 0);
        ?? editTextBoldCursor = new EditTextBoldCursor(context);
        int i4 = xrb.j5;
        vsb.X(editTextBoldCursor, i4, trbVar);
        editTextBoldCursor.setInputType(16385);
        editTextBoldCursor.setTextSize(1, 16.0f);
        vsb.X(editTextBoldCursor, i4, trbVar);
        vsb.l(editTextBoldCursor, 36, xrb.mg, trbVar);
        vsb.l(editTextBoldCursor, 35, xrb.L6, trbVar);
        editTextBoldCursor.setSingleLine(true);
        editTextBoldCursor.setFocusable(true);
        editTextBoldCursor.setFilters(new InputFilter[]{new InputFilter.LengthFilter(50), new c42(editTextBoldCursor, (byte) 2)});
        vsb.F(editTextBoldCursor, xrb.k6, xrb.l6, xrb.p7, trbVar);
        editTextBoldCursor.setImeOptions(6);
        editTextBoldCursor.setBackground(null);
        editTextBoldCursor.requestFocus();
        float f2 = 0.0f;
        if (xd6.a0) {
            f = 28.0f;
        } else {
            f = 0.0f;
        }
        int M = hl.M(f);
        if (!xd6.a0) {
            f2 = 28.0f;
        }
        editTextBoldCursor.setPadding(M, 0, hl.M(f2), 0);
        frameLayout.addView(editTextBoldCursor);
        NumberTextView numberTextView = new NumberTextView(context);
        numberTextView.setCenterAlign(true);
        numberTextView.setTextSize(15);
        numberTextView.a(50, false);
        numberTextView.setTextColor(xrb.w0(null, xrb.B6, false));
        numberTextView.setImportantForAccessibility(2);
        if (xd6.a0) {
            i2 = 3;
        } else {
            i2 = 5;
        }
        frameLayout.addView(numberTextView, rwe.d(26, 20.0f, i2 | 16, 0.0f, 2.0f, 4.0f, 0.0f));
        editTextBoldCursor.addTextChangedListener(new t8b(numberTextView, editTextBoldCursor));
        if (z) {
            editTextBoldCursor.setText(stickerSet.title);
            editTextBoldCursor.setSelection(stickerSet.title.length());
        }
        alertDialog$Builder.n(frameLayout);
        idVar.H = (byte) 4;
        if (z) {
            i3 = 2131751311;
        } else {
            i3 = 2131751710;
        }
        alertDialog$Builder.j(xd6.M0(i3, null), new ag(editTextBoldCursor, ggcVar, context, z));
        alertDialog$Builder.g(xd6.M0(2131752562, null), new bna(editTextBoldCursor, (byte) 16));
        id o = alertDialog$Builder.o();
        o.k0 = false;
        editTextBoldCursor.setOnEditorActionListener(new ju9(o, (byte) 1));
    }
}

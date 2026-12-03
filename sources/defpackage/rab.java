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
public abstract class rab {
    public static void a(TLRPC.TL_messages_stickerSet tL_messages_stickerSet, e eVar, rtb rtbVar) {
        int i = xgc.t0;
        Context context = eVar.getContext();
        cz3 cz3Var = new cz3(rtbVar, context, true, false);
        cz3Var.u1 = new jf(i, context, tL_messages_stickerSet);
        if (eVar.visibleDialog != null) {
            cz3Var.show();
        } else {
            eVar.showDialog(cz3Var);
        }
    }

    public static void b(TLRPC.StickerSet stickerSet, rtb rtbVar, Context context, Runnable runnable) {
        if (stickerSet != null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, rtbVar, context);
            String M0 = of6.M0(2131744502, null);
            pd pdVar = alertDialog$Builder.a;
            pdVar.S = M0;
            pdVar.U = of6.M0(2131744503, null);
            alertDialog$Builder.j(of6.M0(2131751555, null), new j2a(runnable, stickerSet, (byte) 6));
            alertDialog$Builder.g(of6.M0(2131752562, null), null);
            pdVar.show();
            TextView textView = (TextView) pdVar.c(-1);
            if (textView != null) {
                uub.X(textView, wtb.q7, rtbVar);
            }
        }
    }

    public static void c(TLRPC.StickerSet stickerSet, rtb rtbVar, Context context, iic iicVar) {
        boolean z;
        int i;
        float f;
        int i2;
        int i3;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, rtbVar, context);
        if (stickerSet != null) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            i = 2131751179;
        } else {
            i = 2131748005;
        }
        String M0 = of6.M0(i, null);
        pd pdVar = alertDialog$Builder.a;
        pdVar.S = M0;
        pdVar.U = of6.M0(2131744507, null);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setPadding(ol.M(24.0f), 0, ol.M(20.0f), 0);
        ?? editTextBoldCursor = new EditTextBoldCursor(context);
        int i4 = wtb.j5;
        uub.X(editTextBoldCursor, i4, rtbVar);
        editTextBoldCursor.setInputType(16385);
        editTextBoldCursor.setTextSize(1, 16.0f);
        uub.X(editTextBoldCursor, i4, rtbVar);
        uub.l(editTextBoldCursor, 36, wtb.mg, rtbVar);
        uub.l(editTextBoldCursor, 35, wtb.L6, rtbVar);
        editTextBoldCursor.setSingleLine(true);
        editTextBoldCursor.setFocusable(true);
        editTextBoldCursor.setFilters(new InputFilter[]{new InputFilter.LengthFilter(50), new g52(editTextBoldCursor, (byte) 2)});
        uub.F(editTextBoldCursor, wtb.k6, wtb.l6, wtb.p7, rtbVar);
        editTextBoldCursor.setImeOptions(6);
        editTextBoldCursor.setBackground(null);
        editTextBoldCursor.requestFocus();
        float f2 = 0.0f;
        if (of6.a0) {
            f = 28.0f;
        } else {
            f = 0.0f;
        }
        int M = ol.M(f);
        if (!of6.a0) {
            f2 = 28.0f;
        }
        editTextBoldCursor.setPadding(M, 0, ol.M(f2), 0);
        frameLayout.addView(editTextBoldCursor);
        NumberTextView numberTextView = new NumberTextView(context);
        numberTextView.setCenterAlign(true);
        numberTextView.setTextSize(15);
        numberTextView.a(50, false);
        numberTextView.setTextColor(wtb.w0(null, wtb.B6, false));
        numberTextView.setImportantForAccessibility(2);
        if (of6.a0) {
            i2 = 3;
        } else {
            i2 = 5;
        }
        frameLayout.addView(numberTextView, sye.d(26, 20.0f, i2 | 16, 0.0f, 2.0f, 4.0f, 0.0f));
        editTextBoldCursor.addTextChangedListener(new qab(numberTextView, editTextBoldCursor));
        if (z) {
            editTextBoldCursor.setText(stickerSet.title);
            editTextBoldCursor.setSelection(stickerSet.title.length());
        }
        alertDialog$Builder.n(frameLayout);
        pdVar.H = (byte) 4;
        if (z) {
            i3 = 2131751311;
        } else {
            i3 = 2131751710;
        }
        alertDialog$Builder.j(of6.M0(i3, null), new hg(editTextBoldCursor, iicVar, context, z));
        alertDialog$Builder.g(of6.M0(2131752562, null), new woa(editTextBoldCursor, (byte) 16));
        pd o = alertDialog$Builder.o();
        o.k0 = false;
        editTextBoldCursor.setOnEditorActionListener(new bw9(o, (byte) 1));
    }
}

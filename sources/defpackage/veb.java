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
public abstract class veb {
    public static void a(TLRPC.TL_messages_stickerSet tL_messages_stickerSet, e eVar, yxb yxbVar) {
        int i = dlc.t0;
        Context context = eVar.getContext();
        a04 a04Var = new a04(yxbVar, context, true, false);
        a04Var.u1 = new wf(i, context, tL_messages_stickerSet);
        if (eVar.visibleDialog != null) {
            a04Var.show();
        } else {
            eVar.showDialog(a04Var);
        }
    }

    public static void b(TLRPC.StickerSet stickerSet, yxb yxbVar, Context context, Runnable runnable) {
        if (stickerSet != null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, yxbVar, context);
            String M0 = hi6.M0(2131744419, null);
            de deVar = alertDialog$Builder.a;
            deVar.S = M0;
            deVar.U = hi6.M0(2131744420, null);
            alertDialog$Builder.j(hi6.M0(2131751557, null), new x0a(runnable, stickerSet, (byte) 8));
            alertDialog$Builder.g(hi6.M0(2131752564, null), null);
            deVar.show();
            TextView textView = (TextView) deVar.d(-1);
            if (textView != null) {
                ezb.X(textView, cyb.k7, yxbVar);
            }
        }
    }

    public static void c(TLRPC.StickerSet stickerSet, yxb yxbVar, Context context, qmc qmcVar) {
        boolean z;
        int i;
        float f;
        int i2;
        int i3;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, yxbVar, context);
        if (stickerSet != null) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            i = 2131751181;
        } else {
            i = 2131747973;
        }
        String M0 = hi6.M0(i, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        deVar.U = hi6.M0(2131744424, null);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setPadding(bm.M(24.0f), 0, bm.M(20.0f), 0);
        ?? editTextBoldCursor = new EditTextBoldCursor(context);
        int i4 = cyb.d5;
        ezb.X(editTextBoldCursor, i4, yxbVar);
        editTextBoldCursor.setInputType(16385);
        editTextBoldCursor.setTextSize(1, 16.0f);
        ezb.X(editTextBoldCursor, i4, yxbVar);
        ezb.l(editTextBoldCursor, 36, cyb.gg, yxbVar);
        ezb.l(editTextBoldCursor, 35, cyb.F6, yxbVar);
        editTextBoldCursor.setSingleLine(true);
        editTextBoldCursor.setFocusable(true);
        editTextBoldCursor.setFilters(new InputFilter[]{new InputFilter.LengthFilter(50), new l52(editTextBoldCursor, (byte) 2)});
        ezb.F(editTextBoldCursor, cyb.e6, cyb.f6, cyb.j7, yxbVar);
        editTextBoldCursor.setImeOptions(6);
        editTextBoldCursor.setBackground(null);
        editTextBoldCursor.requestFocus();
        float f2 = 0.0f;
        if (hi6.a0) {
            f = 28.0f;
        } else {
            f = 0.0f;
        }
        int M = bm.M(f);
        if (!hi6.a0) {
            f2 = 28.0f;
        }
        editTextBoldCursor.setPadding(M, 0, bm.M(f2), 0);
        frameLayout.addView(editTextBoldCursor);
        NumberTextView numberTextView = new NumberTextView(context);
        numberTextView.setCenterAlign(true);
        numberTextView.setTextSize(15);
        numberTextView.a(50, false);
        numberTextView.setTextColor(cyb.v0(null, cyb.v6, false));
        numberTextView.setImportantForAccessibility(2);
        if (hi6.a0) {
            i2 = 3;
        } else {
            i2 = 5;
        }
        frameLayout.addView(numberTextView, h3f.d(26, 20.0f, i2 | 16, 0.0f, 2.0f, 4.0f, 0.0f));
        editTextBoldCursor.addTextChangedListener(new ueb(numberTextView, editTextBoldCursor));
        if (z) {
            editTextBoldCursor.setText(stickerSet.title);
            editTextBoldCursor.setSelection(stickerSet.title.length());
        }
        alertDialog$Builder.n(frameLayout);
        deVar.H = (byte) 4;
        if (z) {
            i3 = 2131751313;
        } else {
            i3 = 2131751712;
        }
        alertDialog$Builder.j(hi6.M0(i3, null), new ug(editTextBoldCursor, qmcVar, context, z));
        alertDialog$Builder.g(hi6.M0(2131752564, null), new mpa(editTextBoldCursor, (byte) 17));
        de o = alertDialog$Builder.o();
        o.k0 = false;
        editTextBoldCursor.setOnEditorActionListener(new qz9(o, (byte) 1));
    }
}

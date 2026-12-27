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
public abstract class gob {
    public static void a(TLRPC.TL_messages_stickerSet tL_messages_stickerSet, e eVar, krd krdVar) {
        int i = mfe.w0;
        Context context = eVar.getContext();
        y34 y34Var = new y34(krdVar, context, true, false);
        y34Var.x1 = new wg(i, context, tL_messages_stickerSet);
        if (eVar.visibleDialog != null) {
            y34Var.show();
        } else {
            eVar.showDialog(y34Var);
        }
    }

    public static void b(TLRPC.StickerSet stickerSet, krd krdVar, Context context, Runnable runnable) {
        if (stickerSet != null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, krdVar, context);
            String M0 = qo6.M0(2131744312, null);
            df dfVar = alertDialog$Builder.a;
            dfVar.V = M0;
            dfVar.X = qo6.M0(2131744313, null);
            alertDialog$Builder.j(qo6.M0(2131751521, null), new m6a(runnable, stickerSet, (byte) 10));
            alertDialog$Builder.g(qo6.M0(2131752532, null), null);
            dfVar.show();
            TextView textView = (TextView) dfVar.d(-1);
            if (textView != null) {
                qsd.X(textView, ord.k7, krdVar);
            }
        }
    }

    public static void c(TLRPC.StickerSet stickerSet, krd krdVar, Context context, jhe jheVar) {
        boolean z;
        int i;
        float f;
        int i2;
        int i3;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, krdVar, context);
        if (stickerSet != null) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            i = 2131751145;
        } else {
            i = 2131747896;
        }
        String M0 = qo6.M0(i, null);
        df dfVar = alertDialog$Builder.a;
        dfVar.V = M0;
        dfVar.X = qo6.M0(2131744317, null);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setPadding(an.M(24.0f), 0, an.M(20.0f), 0);
        ?? editTextBoldCursor = new EditTextBoldCursor(context);
        int i4 = ord.d5;
        qsd.X(editTextBoldCursor, i4, krdVar);
        editTextBoldCursor.setInputType(16385);
        editTextBoldCursor.setTextSize(1, 16.0f);
        qsd.X(editTextBoldCursor, i4, krdVar);
        qsd.l(editTextBoldCursor, 36, ord.gg, krdVar);
        qsd.l(editTextBoldCursor, 35, ord.F6, krdVar);
        editTextBoldCursor.setSingleLine(true);
        editTextBoldCursor.setFocusable(true);
        editTextBoldCursor.setFilters(new InputFilter[]{new InputFilter.LengthFilter(50), new d72(editTextBoldCursor, (byte) 2)});
        qsd.F(editTextBoldCursor, ord.e6, ord.f6, ord.j7, krdVar);
        editTextBoldCursor.setImeOptions(6);
        editTextBoldCursor.setBackground(null);
        editTextBoldCursor.requestFocus();
        float f2 = 0.0f;
        if (qo6.a0) {
            f = 28.0f;
        } else {
            f = 0.0f;
        }
        int M = an.M(f);
        if (!qo6.a0) {
            f2 = 28.0f;
        }
        editTextBoldCursor.setPadding(M, 0, an.M(f2), 0);
        frameLayout.addView(editTextBoldCursor);
        NumberTextView numberTextView = new NumberTextView(context);
        numberTextView.setCenterAlign(true);
        numberTextView.setTextSize(15);
        numberTextView.a(50, false);
        numberTextView.setTextColor(ord.v0(null, ord.v6, false));
        numberTextView.setImportantForAccessibility(2);
        if (qo6.a0) {
            i2 = 3;
        } else {
            i2 = 5;
        }
        frameLayout.addView(numberTextView, tzg.d(26, 20.0f, i2 | 16, 0.0f, 2.0f, 4.0f, 0.0f));
        editTextBoldCursor.addTextChangedListener(new fob(numberTextView, editTextBoldCursor));
        if (z) {
            editTextBoldCursor.setText(stickerSet.title);
            editTextBoldCursor.setSelection(stickerSet.title.length());
        }
        alertDialog$Builder.n(frameLayout);
        dfVar.K = (byte) 4;
        if (z) {
            i3 = 2131751277;
        } else {
            i3 = 2131751676;
        }
        alertDialog$Builder.j(qo6.M0(i3, null), new uh(editTextBoldCursor, jheVar, context, z));
        alertDialog$Builder.g(qo6.M0(2131752532, null), new qha(editTextBoldCursor, (byte) 24));
        df o = alertDialog$Builder.o();
        o.n0 = false;
        editTextBoldCursor.setOnEditorActionListener(new m8a(o, (byte) 1));
    }
}

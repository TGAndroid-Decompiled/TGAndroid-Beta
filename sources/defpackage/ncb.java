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
public abstract class ncb {
    public static void a(TLRPC.TL_messages_stickerSet tL_messages_stickerSet, e eVar, nvb nvbVar) {
        int i = uic.t0;
        Context context = eVar.getContext();
        iz3 iz3Var = new iz3(nvbVar, context, true, false);
        iz3Var.u1 = new qf(i, context, tL_messages_stickerSet);
        if (eVar.visibleDialog != null) {
            iz3Var.show();
        } else {
            eVar.showDialog(iz3Var);
        }
    }

    public static void b(TLRPC.StickerSet stickerSet, nvb nvbVar, Context context, Runnable runnable) {
        if (stickerSet != null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, nvbVar, context);
            String M0 = fg6.M0(2131744458, null);
            wd wdVar = alertDialog$Builder.a;
            wdVar.S = M0;
            wdVar.U = fg6.M0(2131744459, null);
            alertDialog$Builder.j(fg6.M0(2131751556, null), new b7a(runnable, stickerSet));
            alertDialog$Builder.g(fg6.M0(2131752563, null), null);
            wdVar.show();
            TextView textView = (TextView) wdVar.f(-1);
            if (textView != null) {
                qwb.X(textView, svb.q7, nvbVar);
            }
        }
    }

    public static void c(TLRPC.StickerSet stickerSet, nvb nvbVar, Context context, fkc fkcVar) {
        boolean z;
        int i;
        float f;
        int i2;
        int i3;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, nvbVar, context);
        if (stickerSet != null) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            i = 2131751180;
        } else {
            i = 2131748006;
        }
        String M0 = fg6.M0(i, null);
        wd wdVar = alertDialog$Builder.a;
        wdVar.S = M0;
        wdVar.U = fg6.M0(2131744463, null);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setPadding(ul.M(24.0f), 0, ul.M(20.0f), 0);
        ?? editTextBoldCursor = new EditTextBoldCursor(context);
        int i4 = svb.j5;
        qwb.X(editTextBoldCursor, i4, nvbVar);
        editTextBoldCursor.setInputType(16385);
        editTextBoldCursor.setTextSize(1, 16.0f);
        qwb.X(editTextBoldCursor, i4, nvbVar);
        qwb.l(editTextBoldCursor, 36, svb.mg, nvbVar);
        qwb.l(editTextBoldCursor, 35, svb.L6, nvbVar);
        editTextBoldCursor.setSingleLine(true);
        editTextBoldCursor.setFocusable(true);
        editTextBoldCursor.setFilters(new InputFilter[]{new InputFilter.LengthFilter(50), new l52(editTextBoldCursor, (byte) 2)});
        qwb.F(editTextBoldCursor, svb.k6, svb.l6, svb.p7, nvbVar);
        editTextBoldCursor.setImeOptions(6);
        editTextBoldCursor.setBackground(null);
        editTextBoldCursor.requestFocus();
        float f2 = 0.0f;
        if (fg6.a0) {
            f = 28.0f;
        } else {
            f = 0.0f;
        }
        int M = ul.M(f);
        if (!fg6.a0) {
            f2 = 28.0f;
        }
        editTextBoldCursor.setPadding(M, 0, ul.M(f2), 0);
        frameLayout.addView(editTextBoldCursor);
        NumberTextView numberTextView = new NumberTextView(context);
        numberTextView.setCenterAlign(true);
        numberTextView.setTextSize(15);
        numberTextView.a(50, false);
        numberTextView.setTextColor(svb.x0(null, svb.B6, false));
        numberTextView.setImportantForAccessibility(2);
        if (fg6.a0) {
            i2 = 3;
        } else {
            i2 = 5;
        }
        frameLayout.addView(numberTextView, n0f.d(26, 20.0f, i2 | 16, 0.0f, 2.0f, 4.0f, 0.0f));
        editTextBoldCursor.addTextChangedListener(new mcb(numberTextView, editTextBoldCursor));
        if (z) {
            editTextBoldCursor.setText(stickerSet.title);
            editTextBoldCursor.setSelection(stickerSet.title.length());
        }
        alertDialog$Builder.n(frameLayout);
        wdVar.H = (byte) 4;
        if (z) {
            i3 = 2131751312;
        } else {
            i3 = 2131751711;
        }
        alertDialog$Builder.j(fg6.M0(i3, null), new og(editTextBoldCursor, fkcVar, context, z));
        alertDialog$Builder.g(fg6.M0(2131752563, null), new rqa(editTextBoldCursor, (byte) 16));
        wd o = alertDialog$Builder.o();
        o.k0 = false;
        editTextBoldCursor.setOnEditorActionListener(new vx9(o, (byte) 1));
    }
}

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
public abstract class kdb {
    public static void a(TLRPC.TL_messages_stickerSet tL_messages_stickerSet, e eVar, iwb iwbVar) {
        int i = njc.t0;
        Context context = eVar.getContext();
        mz3 mz3Var = new mz3(iwbVar, context, true, false);
        mz3Var.u1 = new wf(i, context, tL_messages_stickerSet);
        if (eVar.visibleDialog != null) {
            mz3Var.show();
        } else {
            eVar.showDialog(mz3Var);
        }
    }

    public static void b(TLRPC.StickerSet stickerSet, iwb iwbVar, Context context, Runnable runnable) {
        if (stickerSet != null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, iwbVar, context);
            String M0 = kh6.M0(2131744449, null);
            de deVar = alertDialog$Builder.a;
            deVar.S = M0;
            deVar.U = kh6.M0(2131744450, null);
            alertDialog$Builder.j(kh6.M0(2131751556, null), new v7a(runnable, stickerSet));
            alertDialog$Builder.g(kh6.M0(2131752563, null), null);
            deVar.show();
            TextView textView = (TextView) deVar.d(-1);
            if (textView != null) {
                lxb.X(textView, nwb.q7, iwbVar);
            }
        }
    }

    public static void c(TLRPC.StickerSet stickerSet, iwb iwbVar, Context context, zkc zkcVar) {
        boolean z;
        int i;
        float f;
        int i2;
        int i3;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, iwbVar, context);
        if (stickerSet != null) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            i = 2131751180;
        } else {
            i = 2131747997;
        }
        String M0 = kh6.M0(i, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        deVar.U = kh6.M0(2131744454, null);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setPadding(bm.M(24.0f), 0, bm.M(20.0f), 0);
        ?? editTextBoldCursor = new EditTextBoldCursor(context);
        int i4 = nwb.j5;
        lxb.X(editTextBoldCursor, i4, iwbVar);
        editTextBoldCursor.setInputType(16385);
        editTextBoldCursor.setTextSize(1, 16.0f);
        lxb.X(editTextBoldCursor, i4, iwbVar);
        lxb.l(editTextBoldCursor, 36, nwb.mg, iwbVar);
        lxb.l(editTextBoldCursor, 35, nwb.L6, iwbVar);
        editTextBoldCursor.setSingleLine(true);
        editTextBoldCursor.setFocusable(true);
        editTextBoldCursor.setFilters(new InputFilter[]{new InputFilter.LengthFilter(50), new p52(editTextBoldCursor, (byte) 2)});
        lxb.F(editTextBoldCursor, nwb.k6, nwb.l6, nwb.p7, iwbVar);
        editTextBoldCursor.setImeOptions(6);
        editTextBoldCursor.setBackground(null);
        editTextBoldCursor.requestFocus();
        float f2 = 0.0f;
        if (kh6.a0) {
            f = 28.0f;
        } else {
            f = 0.0f;
        }
        int M = bm.M(f);
        if (!kh6.a0) {
            f2 = 28.0f;
        }
        editTextBoldCursor.setPadding(M, 0, bm.M(f2), 0);
        frameLayout.addView(editTextBoldCursor);
        NumberTextView numberTextView = new NumberTextView(context);
        numberTextView.setCenterAlign(true);
        numberTextView.setTextSize(15);
        numberTextView.a(50, false);
        numberTextView.setTextColor(nwb.x0(null, nwb.B6, false));
        numberTextView.setImportantForAccessibility(2);
        if (kh6.a0) {
            i2 = 3;
        } else {
            i2 = 5;
        }
        frameLayout.addView(numberTextView, k1f.d(26, 20.0f, i2 | 16, 0.0f, 2.0f, 4.0f, 0.0f));
        editTextBoldCursor.addTextChangedListener(new jdb(numberTextView, editTextBoldCursor));
        if (z) {
            editTextBoldCursor.setText(stickerSet.title);
            editTextBoldCursor.setSelection(stickerSet.title.length());
        }
        alertDialog$Builder.n(frameLayout);
        deVar.H = (byte) 4;
        if (z) {
            i3 = 2131751312;
        } else {
            i3 = 2131751711;
        }
        alertDialog$Builder.j(kh6.M0(i3, null), new ug(editTextBoldCursor, zkcVar, context, z));
        alertDialog$Builder.g(kh6.M0(2131752563, null), new hoa(editTextBoldCursor, (byte) 17));
        de o = alertDialog$Builder.o();
        o.k0 = false;
        editTextBoldCursor.setOnEditorActionListener(new ry9(o, (byte) 1));
    }
}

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
public abstract class reb {
    public static void a(TLRPC.TL_messages_stickerSet tL_messages_stickerSet, e eVar, rxb rxbVar) {
        int i = wkc.t0;
        Context context = eVar.getContext();
        yz3 yz3Var = new yz3(rxbVar, context, true, false);
        yz3Var.u1 = new wf(i, context, tL_messages_stickerSet);
        if (eVar.visibleDialog != null) {
            yz3Var.show();
        } else {
            eVar.showDialog(yz3Var);
        }
    }

    public static void b(TLRPC.StickerSet stickerSet, rxb rxbVar, Context context, Runnable runnable) {
        if (stickerSet != null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, rxbVar, context);
            String M0 = fi6.M0(2131744419, null);
            de deVar = alertDialog$Builder.a;
            deVar.S = M0;
            deVar.U = fi6.M0(2131744420, null);
            alertDialog$Builder.j(fi6.M0(2131751557, null), new u0a(runnable, stickerSet, (byte) 8));
            alertDialog$Builder.g(fi6.M0(2131752564, null), null);
            deVar.show();
            TextView textView = (TextView) deVar.d(-1);
            if (textView != null) {
                xyb.X(textView, vxb.k7, rxbVar);
            }
        }
    }

    public static void c(TLRPC.StickerSet stickerSet, rxb rxbVar, Context context, jmc jmcVar) {
        boolean z;
        int i;
        float f;
        int i2;
        int i3;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, rxbVar, context);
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
        String M0 = fi6.M0(i, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        deVar.U = fi6.M0(2131744424, null);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setPadding(bm.M(24.0f), 0, bm.M(20.0f), 0);
        ?? editTextBoldCursor = new EditTextBoldCursor(context);
        int i4 = vxb.d5;
        xyb.X(editTextBoldCursor, i4, rxbVar);
        editTextBoldCursor.setInputType(16385);
        editTextBoldCursor.setTextSize(1, 16.0f);
        xyb.X(editTextBoldCursor, i4, rxbVar);
        xyb.l(editTextBoldCursor, 36, vxb.gg, rxbVar);
        xyb.l(editTextBoldCursor, 35, vxb.F6, rxbVar);
        editTextBoldCursor.setSingleLine(true);
        editTextBoldCursor.setFocusable(true);
        editTextBoldCursor.setFilters(new InputFilter[]{new InputFilter.LengthFilter(50), new l52(editTextBoldCursor, (byte) 2)});
        xyb.F(editTextBoldCursor, vxb.e6, vxb.f6, vxb.j7, rxbVar);
        editTextBoldCursor.setImeOptions(6);
        editTextBoldCursor.setBackground(null);
        editTextBoldCursor.requestFocus();
        float f2 = 0.0f;
        if (fi6.a0) {
            f = 28.0f;
        } else {
            f = 0.0f;
        }
        int M = bm.M(f);
        if (!fi6.a0) {
            f2 = 28.0f;
        }
        editTextBoldCursor.setPadding(M, 0, bm.M(f2), 0);
        frameLayout.addView(editTextBoldCursor);
        NumberTextView numberTextView = new NumberTextView(context);
        numberTextView.setCenterAlign(true);
        numberTextView.setTextSize(15);
        numberTextView.a(50, false);
        numberTextView.setTextColor(vxb.v0(null, vxb.v6, false));
        numberTextView.setImportantForAccessibility(2);
        if (fi6.a0) {
            i2 = 3;
        } else {
            i2 = 5;
        }
        frameLayout.addView(numberTextView, x2f.d(26, 20.0f, i2 | 16, 0.0f, 2.0f, 4.0f, 0.0f));
        editTextBoldCursor.addTextChangedListener(new qeb(numberTextView, editTextBoldCursor));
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
        alertDialog$Builder.j(fi6.M0(i3, null), new ug(editTextBoldCursor, jmcVar, context, z));
        alertDialog$Builder.g(fi6.M0(2131752564, null), new jpa(editTextBoldCursor, (byte) 17));
        de o = alertDialog$Builder.o();
        o.k0 = false;
        editTextBoldCursor.setOnEditorActionListener(new nz9(o, (byte) 1));
    }
}

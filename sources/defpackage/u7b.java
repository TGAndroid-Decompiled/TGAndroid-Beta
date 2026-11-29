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
public abstract class u7b {
    public static void a(TLRPC.TL_messages_stickerSet tL_messages_stickerSet, e eVar, wqb wqbVar) {
        int i = aec.t0;
        Context context = eVar.getContext();
        fy3 fy3Var = new fy3(wqbVar, context, true, false);
        fy3Var.y1 = new cg(i, context, tL_messages_stickerSet);
        if (eVar.visibleDialog != null) {
            fy3Var.show();
        } else {
            eVar.showDialog(fy3Var);
        }
    }

    public static void b(TLRPC.StickerSet stickerSet, wqb wqbVar, Context context, Runnable runnable) {
        if (stickerSet != null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wqbVar, context);
            String M0 = nd6.M0(2131744484, null);
            ie ieVar = alertDialog$Builder.a;
            ieVar.S = M0;
            ieVar.U = nd6.M0(2131744485, null);
            alertDialog$Builder.j(nd6.M0(2131751531, null), new sz9(runnable, stickerSet, (byte) 6));
            alertDialog$Builder.g(nd6.M0(2131752538, null), null);
            ieVar.show();
            TextView textView = (TextView) ieVar.c(-1);
            if (textView != null) {
                asb.X(textView, brb.q7, wqbVar);
            }
        }
    }

    public static void c(TLRPC.StickerSet stickerSet, wqb wqbVar, Context context, kfc kfcVar) {
        boolean z;
        int i;
        float f;
        int i2;
        int i3;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wqbVar, context);
        if (stickerSet != null) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            i = 2131751155;
        } else {
            i = 2131747984;
        }
        String M0 = nd6.M0(i, null);
        ie ieVar = alertDialog$Builder.a;
        ieVar.S = M0;
        ieVar.U = nd6.M0(2131744489, null);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setPadding(hm.L(24.0f), 0, hm.L(20.0f), 0);
        ?? editTextBoldCursor = new EditTextBoldCursor(context);
        int i4 = brb.j5;
        asb.X(editTextBoldCursor, i4, wqbVar);
        editTextBoldCursor.setInputType(16385);
        editTextBoldCursor.setTextSize(1, 16.0f);
        asb.X(editTextBoldCursor, i4, wqbVar);
        asb.l(editTextBoldCursor, 36, brb.mg, wqbVar);
        asb.l(editTextBoldCursor, 35, brb.L6, wqbVar);
        editTextBoldCursor.setSingleLine(true);
        editTextBoldCursor.setFocusable(true);
        editTextBoldCursor.setFilters(new InputFilter[]{new InputFilter.LengthFilter(50), new y42(editTextBoldCursor, (byte) 2)});
        asb.F(editTextBoldCursor, brb.k6, brb.l6, brb.p7, wqbVar);
        editTextBoldCursor.setImeOptions(6);
        editTextBoldCursor.setBackground(null);
        editTextBoldCursor.requestFocus();
        float f2 = 0.0f;
        if (nd6.a0) {
            f = 28.0f;
        } else {
            f = 0.0f;
        }
        int L = hm.L(f);
        if (!nd6.a0) {
            f2 = 28.0f;
        }
        editTextBoldCursor.setPadding(L, 0, hm.L(f2), 0);
        frameLayout.addView(editTextBoldCursor);
        NumberTextView numberTextView = new NumberTextView(context);
        numberTextView.setCenterAlign(true);
        numberTextView.setTextSize(15);
        numberTextView.a(50, false);
        numberTextView.setTextColor(brb.w0(null, brb.B6, false));
        numberTextView.setImportantForAccessibility(2);
        if (nd6.a0) {
            i2 = 3;
        } else {
            i2 = 5;
        }
        frameLayout.addView(numberTextView, dve.d(26, 20.0f, i2 | 16, 0.0f, 2.0f, 4.0f, 0.0f));
        editTextBoldCursor.addTextChangedListener(new t7b(numberTextView, editTextBoldCursor));
        if (z) {
            editTextBoldCursor.setText(stickerSet.title);
            editTextBoldCursor.setSelection(stickerSet.title.length());
        }
        alertDialog$Builder.n(frameLayout);
        ieVar.H = (byte) 4;
        if (z) {
            i3 = 2131751287;
        } else {
            i3 = 2131751686;
        }
        alertDialog$Builder.j(nd6.M0(i3, null), new ah(editTextBoldCursor, kfcVar, context, z));
        alertDialog$Builder.g(nd6.M0(2131752538, null), new eha(editTextBoldCursor, (byte) 19));
        ie o = alertDialog$Builder.o();
        o.k0 = false;
        editTextBoldCursor.setOnEditorActionListener(new kt9(o, (byte) 1));
    }
}

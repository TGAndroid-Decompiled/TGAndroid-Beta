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
public abstract class n7b {
    public static void a(TLRPC.TL_messages_stickerSet tL_messages_stickerSet, e eVar, kqb kqbVar) {
        int i = pdc.t0;
        Context context = eVar.getContext();
        ix3 ix3Var = new ix3(kqbVar, context, true, false);
        ix3Var.y1 = new af(i, context, tL_messages_stickerSet);
        if (eVar.visibleDialog != null) {
            ix3Var.show();
        } else {
            eVar.showDialog(ix3Var);
        }
    }

    public static void b(TLRPC.StickerSet stickerSet, kqb kqbVar, Context context, Runnable runnable) {
        if (stickerSet != null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, kqbVar, context);
            String M0 = sc6.M0(2131744508, null);
            hd hdVar = alertDialog$Builder.a;
            hdVar.S = M0;
            hdVar.U = sc6.M0(2131744509, null);
            alertDialog$Builder.j(sc6.M0(2131751555, null), new kz9(runnable, stickerSet, (byte) 6));
            alertDialog$Builder.g(sc6.M0(2131752562, null), null);
            hdVar.show();
            TextView textView = (TextView) hdVar.c(-1);
            if (textView != null) {
                nrb.X(textView, pqb.q7, kqbVar);
            }
        }
    }

    public static void c(TLRPC.StickerSet stickerSet, kqb kqbVar, Context context, zec zecVar) {
        boolean z;
        int i;
        float f;
        int i2;
        int i3;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, kqbVar, context);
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
        String M0 = sc6.M0(i, null);
        hd hdVar = alertDialog$Builder.a;
        hdVar.S = M0;
        hdVar.U = sc6.M0(2131744513, null);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setPadding(gl.M(24.0f), 0, gl.M(20.0f), 0);
        ?? editTextBoldCursor = new EditTextBoldCursor(context);
        int i4 = pqb.j5;
        nrb.X(editTextBoldCursor, i4, kqbVar);
        editTextBoldCursor.setInputType(16385);
        editTextBoldCursor.setTextSize(1, 16.0f);
        nrb.X(editTextBoldCursor, i4, kqbVar);
        nrb.l(editTextBoldCursor, 36, pqb.mg, kqbVar);
        nrb.l(editTextBoldCursor, 35, pqb.L6, kqbVar);
        editTextBoldCursor.setSingleLine(true);
        editTextBoldCursor.setFocusable(true);
        editTextBoldCursor.setFilters(new InputFilter[]{new InputFilter.LengthFilter(50), new c42(editTextBoldCursor, (byte) 2)});
        nrb.F(editTextBoldCursor, pqb.k6, pqb.l6, pqb.p7, kqbVar);
        editTextBoldCursor.setImeOptions(6);
        editTextBoldCursor.setBackground(null);
        editTextBoldCursor.requestFocus();
        float f2 = 0.0f;
        if (sc6.a0) {
            f = 28.0f;
        } else {
            f = 0.0f;
        }
        int M = gl.M(f);
        if (!sc6.a0) {
            f2 = 28.0f;
        }
        editTextBoldCursor.setPadding(M, 0, gl.M(f2), 0);
        frameLayout.addView(editTextBoldCursor);
        NumberTextView numberTextView = new NumberTextView(context);
        numberTextView.setCenterAlign(true);
        numberTextView.setTextSize(15);
        numberTextView.a(50, false);
        numberTextView.setTextColor(pqb.w0(null, pqb.B6, false));
        numberTextView.setImportantForAccessibility(2);
        if (sc6.a0) {
            i2 = 3;
        } else {
            i2 = 5;
        }
        frameLayout.addView(numberTextView, que.d(26, 20.0f, i2 | 16, 0.0f, 2.0f, 4.0f, 0.0f));
        editTextBoldCursor.addTextChangedListener(new m7b(numberTextView, editTextBoldCursor));
        if (z) {
            editTextBoldCursor.setText(stickerSet.title);
            editTextBoldCursor.setSelection(stickerSet.title.length());
        }
        alertDialog$Builder.n(frameLayout);
        hdVar.H = (byte) 4;
        if (z) {
            i3 = 2131751311;
        } else {
            i3 = 2131751710;
        }
        alertDialog$Builder.j(sc6.M0(i3, null), new zf(editTextBoldCursor, zecVar, context, z));
        alertDialog$Builder.g(sc6.M0(2131752562, null), new qia(editTextBoldCursor, (byte) 17));
        hd o = alertDialog$Builder.o();
        o.k0 = false;
        editTextBoldCursor.setOnEditorActionListener(new ct9(o, (byte) 1));
    }
}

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
public abstract class sab {
    public static void a(TLRPC.TL_messages_stickerSet tL_messages_stickerSet, e eVar, stb stbVar) {
        int i = ygc.t0;
        Context context = eVar.getContext();
        dz3 dz3Var = new dz3(stbVar, context, true, false);
        dz3Var.u1 = new kf(i, context, tL_messages_stickerSet);
        if (eVar.visibleDialog != null) {
            dz3Var.show();
        } else {
            eVar.showDialog(dz3Var);
        }
    }

    public static void b(TLRPC.StickerSet stickerSet, stb stbVar, Context context, Runnable runnable) {
        if (stickerSet != null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, stbVar, context);
            String M0 = qf6.M0(2131744499, null);
            qd qdVar = alertDialog$Builder.a;
            qdVar.S = M0;
            qdVar.U = qf6.M0(2131744500, null);
            alertDialog$Builder.j(qf6.M0(2131751555, null), new k2a(runnable, stickerSet, (byte) 6));
            alertDialog$Builder.g(qf6.M0(2131752562, null), null);
            qdVar.show();
            TextView textView = (TextView) qdVar.c(-1);
            if (textView != null) {
                uub.X(textView, wtb.q7, stbVar);
            }
        }
    }

    public static void c(TLRPC.StickerSet stickerSet, stb stbVar, Context context, jic jicVar) {
        boolean z;
        int i;
        float f;
        int i2;
        int i3;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, stbVar, context);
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
        String M0 = qf6.M0(i, null);
        qd qdVar = alertDialog$Builder.a;
        qdVar.S = M0;
        qdVar.U = qf6.M0(2131744504, null);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setPadding(pl.M(24.0f), 0, pl.M(20.0f), 0);
        ?? editTextBoldCursor = new EditTextBoldCursor(context);
        int i4 = wtb.j5;
        uub.X(editTextBoldCursor, i4, stbVar);
        editTextBoldCursor.setInputType(16385);
        editTextBoldCursor.setTextSize(1, 16.0f);
        uub.X(editTextBoldCursor, i4, stbVar);
        uub.l(editTextBoldCursor, 36, wtb.mg, stbVar);
        uub.l(editTextBoldCursor, 35, wtb.L6, stbVar);
        editTextBoldCursor.setSingleLine(true);
        editTextBoldCursor.setFocusable(true);
        editTextBoldCursor.setFilters(new InputFilter[]{new InputFilter.LengthFilter(50), new h52(editTextBoldCursor, (byte) 2)});
        uub.F(editTextBoldCursor, wtb.k6, wtb.l6, wtb.p7, stbVar);
        editTextBoldCursor.setImeOptions(6);
        editTextBoldCursor.setBackground(null);
        editTextBoldCursor.requestFocus();
        float f2 = 0.0f;
        if (qf6.a0) {
            f = 28.0f;
        } else {
            f = 0.0f;
        }
        int M = pl.M(f);
        if (!qf6.a0) {
            f2 = 28.0f;
        }
        editTextBoldCursor.setPadding(M, 0, pl.M(f2), 0);
        frameLayout.addView(editTextBoldCursor);
        NumberTextView numberTextView = new NumberTextView(context);
        numberTextView.setCenterAlign(true);
        numberTextView.setTextSize(15);
        numberTextView.a(50, false);
        numberTextView.setTextColor(wtb.w0(null, wtb.B6, false));
        numberTextView.setImportantForAccessibility(2);
        if (qf6.a0) {
            i2 = 3;
        } else {
            i2 = 5;
        }
        frameLayout.addView(numberTextView, sye.d(26, 20.0f, i2 | 16, 0.0f, 2.0f, 4.0f, 0.0f));
        editTextBoldCursor.addTextChangedListener(new rab(numberTextView, editTextBoldCursor));
        if (z) {
            editTextBoldCursor.setText(stickerSet.title);
            editTextBoldCursor.setSelection(stickerSet.title.length());
        }
        alertDialog$Builder.n(frameLayout);
        qdVar.H = (byte) 4;
        if (z) {
            i3 = 2131751311;
        } else {
            i3 = 2131751710;
        }
        alertDialog$Builder.j(qf6.M0(i3, null), new ig(editTextBoldCursor, jicVar, context, z));
        alertDialog$Builder.g(qf6.M0(2131752562, null), new xoa(editTextBoldCursor, (byte) 16));
        qd o = alertDialog$Builder.o();
        o.k0 = false;
        editTextBoldCursor.setOnEditorActionListener(new cw9(o, (byte) 1));
    }
}

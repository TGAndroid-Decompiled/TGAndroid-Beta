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
public abstract class ecb {
    public static void a(TLRPC.TL_messages_stickerSet tL_messages_stickerSet, e eVar, hvb hvbVar) {
        int i = nic.t0;
        Context context = eVar.getContext();
        ez3 ez3Var = new ez3(hvbVar, context, true, false);
        ez3Var.u1 = new kf(i, context, tL_messages_stickerSet);
        if (eVar.visibleDialog != null) {
            ez3Var.show();
        } else {
            eVar.showDialog(ez3Var);
        }
    }

    public static void b(TLRPC.StickerSet stickerSet, hvb hvbVar, Context context, Runnable runnable) {
        if (stickerSet != null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, hvbVar, context);
            String M0 = ag6.M0(2131744457, null);
            qd qdVar = alertDialog$Builder.a;
            qdVar.S = M0;
            qdVar.U = ag6.M0(2131744458, null);
            alertDialog$Builder.j(ag6.M0(2131751555, null), new q3a(runnable, stickerSet, (byte) 6));
            alertDialog$Builder.g(ag6.M0(2131752562, null), null);
            qdVar.show();
            TextView textView = (TextView) qdVar.c(-1);
            if (textView != null) {
                jwb.X(textView, lvb.q7, hvbVar);
            }
        }
    }

    public static void c(TLRPC.StickerSet stickerSet, hvb hvbVar, Context context, yjc yjcVar) {
        boolean z;
        int i;
        float f;
        int i2;
        int i3;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, hvbVar, context);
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
        String M0 = ag6.M0(i, null);
        qd qdVar = alertDialog$Builder.a;
        qdVar.S = M0;
        qdVar.U = ag6.M0(2131744462, null);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setPadding(pl.M(24.0f), 0, pl.M(20.0f), 0);
        ?? editTextBoldCursor = new EditTextBoldCursor(context);
        int i4 = lvb.j5;
        jwb.X(editTextBoldCursor, i4, hvbVar);
        editTextBoldCursor.setInputType(16385);
        editTextBoldCursor.setTextSize(1, 16.0f);
        jwb.X(editTextBoldCursor, i4, hvbVar);
        jwb.l(editTextBoldCursor, 36, lvb.mg, hvbVar);
        jwb.l(editTextBoldCursor, 35, lvb.L6, hvbVar);
        editTextBoldCursor.setSingleLine(true);
        editTextBoldCursor.setFocusable(true);
        editTextBoldCursor.setFilters(new InputFilter[]{new InputFilter.LengthFilter(50), new g52(editTextBoldCursor, (byte) 2)});
        jwb.F(editTextBoldCursor, lvb.k6, lvb.l6, lvb.p7, hvbVar);
        editTextBoldCursor.setImeOptions(6);
        editTextBoldCursor.setBackground(null);
        editTextBoldCursor.requestFocus();
        float f2 = 0.0f;
        if (ag6.a0) {
            f = 28.0f;
        } else {
            f = 0.0f;
        }
        int M = pl.M(f);
        if (!ag6.a0) {
            f2 = 28.0f;
        }
        editTextBoldCursor.setPadding(M, 0, pl.M(f2), 0);
        frameLayout.addView(editTextBoldCursor);
        NumberTextView numberTextView = new NumberTextView(context);
        numberTextView.setCenterAlign(true);
        numberTextView.setTextSize(15);
        numberTextView.a(50, false);
        numberTextView.setTextColor(lvb.w0(null, lvb.B6, false));
        numberTextView.setImportantForAccessibility(2);
        if (ag6.a0) {
            i2 = 3;
        } else {
            i2 = 5;
        }
        frameLayout.addView(numberTextView, j0f.d(26, 20.0f, i2 | 16, 0.0f, 2.0f, 4.0f, 0.0f));
        editTextBoldCursor.addTextChangedListener(new dcb(numberTextView, editTextBoldCursor));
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
        alertDialog$Builder.j(ag6.M0(i3, null), new ig(editTextBoldCursor, yjcVar, context, z));
        alertDialog$Builder.g(ag6.M0(2131752562, null), new eqa(editTextBoldCursor, (byte) 16));
        qd o = alertDialog$Builder.o();
        o.k0 = false;
        editTextBoldCursor.setOnEditorActionListener(new kx9(o, (byte) 1));
    }
}

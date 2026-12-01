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
public abstract class v9b {
    public static void a(TLRPC.TL_messages_stickerSet tL_messages_stickerSet, e eVar, vsb vsbVar) {
        int i = yfc.t0;
        Context context = eVar.getContext();
        iy3 iy3Var = new iy3(vsbVar, context, true, false);
        iy3Var.u1 = new af(i, context, tL_messages_stickerSet);
        if (eVar.visibleDialog != null) {
            iy3Var.show();
        } else {
            eVar.showDialog(iy3Var);
        }
    }

    public static void b(TLRPC.StickerSet stickerSet, vsb vsbVar, Context context, Runnable runnable) {
        if (stickerSet != null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, vsbVar, context);
            String M0 = ue6.M0(2131744508, null);
            hd hdVar = alertDialog$Builder.a;
            hdVar.S = M0;
            hdVar.U = ue6.M0(2131744509, null);
            alertDialog$Builder.j(ue6.M0(2131751555, null), new q1a(runnable, stickerSet, (byte) 6));
            alertDialog$Builder.g(ue6.M0(2131752562, null), null);
            hdVar.show();
            TextView textView = (TextView) hdVar.c(-1);
            if (textView != null) {
                xtb.X(textView, zsb.q7, vsbVar);
            }
        }
    }

    public static void c(TLRPC.StickerSet stickerSet, vsb vsbVar, Context context, ihc ihcVar) {
        boolean z;
        int i;
        float f;
        int i2;
        int i3;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, vsbVar, context);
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
        String M0 = ue6.M0(i, null);
        hd hdVar = alertDialog$Builder.a;
        hdVar.S = M0;
        hdVar.U = ue6.M0(2131744513, null);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setPadding(gl.M(24.0f), 0, gl.M(20.0f), 0);
        ?? editTextBoldCursor = new EditTextBoldCursor(context);
        int i4 = zsb.j5;
        xtb.X(editTextBoldCursor, i4, vsbVar);
        editTextBoldCursor.setInputType(16385);
        editTextBoldCursor.setTextSize(1, 16.0f);
        xtb.X(editTextBoldCursor, i4, vsbVar);
        xtb.l(editTextBoldCursor, 36, zsb.mg, vsbVar);
        xtb.l(editTextBoldCursor, 35, zsb.L6, vsbVar);
        editTextBoldCursor.setSingleLine(true);
        editTextBoldCursor.setFocusable(true);
        editTextBoldCursor.setFilters(new InputFilter[]{new InputFilter.LengthFilter(50), new t42(editTextBoldCursor, (byte) 2)});
        xtb.F(editTextBoldCursor, zsb.k6, zsb.l6, zsb.p7, vsbVar);
        editTextBoldCursor.setImeOptions(6);
        editTextBoldCursor.setBackground(null);
        editTextBoldCursor.requestFocus();
        float f2 = 0.0f;
        if (ue6.a0) {
            f = 28.0f;
        } else {
            f = 0.0f;
        }
        int M = gl.M(f);
        if (!ue6.a0) {
            f2 = 28.0f;
        }
        editTextBoldCursor.setPadding(M, 0, gl.M(f2), 0);
        frameLayout.addView(editTextBoldCursor);
        NumberTextView numberTextView = new NumberTextView(context);
        numberTextView.setCenterAlign(true);
        numberTextView.setTextSize(15);
        numberTextView.a(50, false);
        numberTextView.setTextColor(zsb.w0(null, zsb.B6, false));
        numberTextView.setImportantForAccessibility(2);
        if (ue6.a0) {
            i2 = 3;
        } else {
            i2 = 5;
        }
        frameLayout.addView(numberTextView, rxe.d(26, 20.0f, i2 | 16, 0.0f, 2.0f, 4.0f, 0.0f));
        editTextBoldCursor.addTextChangedListener(new u9b(numberTextView, editTextBoldCursor));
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
        alertDialog$Builder.j(ue6.M0(i3, null), new zf(editTextBoldCursor, ihcVar, context, z));
        alertDialog$Builder.g(ue6.M0(2131752562, null), new zka(editTextBoldCursor, (byte) 17));
        hd o = alertDialog$Builder.o();
        o.k0 = false;
        editTextBoldCursor.setOnEditorActionListener(new iv9(o, (byte) 1));
    }
}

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
public abstract class qeb {
    public static void a(TLRPC.TL_messages_stickerSet tL_messages_stickerSet, e eVar, ule uleVar) {
        int i = t9f.w0;
        Context context = eVar.getContext();
        w04 w04Var = new w04(uleVar, context, true, false);
        w04Var.x1 = new tg(i, context, tL_messages_stickerSet);
        if (eVar.visibleDialog != null) {
            w04Var.show();
        } else {
            eVar.showDialog(w04Var);
        }
    }

    public static void b(TLRPC.StickerSet stickerSet, ule uleVar, Context context, Runnable runnable) {
        if (stickerSet != null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, uleVar, context);
            String M0 = fj6.M0(2131744279, null);
            ze zeVar = alertDialog$Builder.a;
            zeVar.V = M0;
            zeVar.X = fj6.M0(2131744280, null);
            alertDialog$Builder.j(fj6.M0(2131751521, null), new hv9(runnable, stickerSet, (byte) 11));
            alertDialog$Builder.g(fj6.M0(2131752532, null), null);
            zeVar.show();
            TextView textView = (TextView) zeVar.d(-1);
            if (textView != null) {
                ane.X(textView, yle.k7, uleVar);
            }
        }
    }

    public static void c(TLRPC.StickerSet stickerSet, ule uleVar, Context context, nbf nbfVar) {
        boolean z;
        int i;
        float f;
        int i2;
        int i3;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, uleVar, context);
        if (stickerSet != null) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            i = 2131751145;
        } else {
            i = 2131747863;
        }
        String M0 = fj6.M0(i, null);
        ze zeVar = alertDialog$Builder.a;
        zeVar.V = M0;
        zeVar.X = fj6.M0(2131744284, null);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setPadding(nm.M(24.0f), 0, nm.M(20.0f), 0);
        ?? editTextBoldCursor = new EditTextBoldCursor(context);
        int i4 = yle.d5;
        ane.X(editTextBoldCursor, i4, uleVar);
        editTextBoldCursor.setInputType(16385);
        editTextBoldCursor.setTextSize(1, 16.0f);
        ane.X(editTextBoldCursor, i4, uleVar);
        ane.l(editTextBoldCursor, 36, yle.gg, uleVar);
        ane.l(editTextBoldCursor, 35, yle.F6, uleVar);
        editTextBoldCursor.setSingleLine(true);
        editTextBoldCursor.setFocusable(true);
        editTextBoldCursor.setFilters(new InputFilter[]{new InputFilter.LengthFilter(50), new f52(editTextBoldCursor, (byte) 2)});
        ane.F(editTextBoldCursor, yle.e6, yle.f6, yle.j7, uleVar);
        editTextBoldCursor.setImeOptions(6);
        editTextBoldCursor.setBackground(null);
        editTextBoldCursor.requestFocus();
        float f2 = 0.0f;
        if (fj6.a0) {
            f = 28.0f;
        } else {
            f = 0.0f;
        }
        int M = nm.M(f);
        if (!fj6.a0) {
            f2 = 28.0f;
        }
        editTextBoldCursor.setPadding(M, 0, nm.M(f2), 0);
        frameLayout.addView(editTextBoldCursor);
        NumberTextView numberTextView = new NumberTextView(context);
        numberTextView.setCenterAlign(true);
        numberTextView.setTextSize(15);
        numberTextView.a(50, false);
        numberTextView.setTextColor(yle.v0(null, yle.v6, false));
        numberTextView.setImportantForAccessibility(2);
        if (fj6.a0) {
            i2 = 3;
        } else {
            i2 = 5;
        }
        frameLayout.addView(numberTextView, euh.d(26, 20.0f, i2 | 16, 0.0f, 2.0f, 4.0f, 0.0f));
        editTextBoldCursor.addTextChangedListener(new peb(numberTextView, editTextBoldCursor));
        if (z) {
            editTextBoldCursor.setText(stickerSet.title);
            editTextBoldCursor.setSelection(stickerSet.title.length());
        }
        alertDialog$Builder.n(frameLayout);
        zeVar.K = (byte) 4;
        if (z) {
            i3 = 2131751277;
        } else {
            i3 = 2131751676;
        }
        alertDialog$Builder.j(fj6.M0(i3, null), new rh(editTextBoldCursor, nbfVar, context, z));
        alertDialog$Builder.g(fj6.M0(2131752532, null), new w6a(editTextBoldCursor, (byte) 25));
        ze o = alertDialog$Builder.o();
        o.n0 = false;
        editTextBoldCursor.setOnEditorActionListener(new u0a(o, (byte) 1));
    }
}

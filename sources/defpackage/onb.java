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
public abstract class onb {
    public static void a(TLRPC.TL_messages_stickerSet tL_messages_stickerSet, e eVar, z6c z6cVar) {
        int i = yuc.w0;
        Context context = eVar.getContext();
        b44 b44Var = new b44(z6cVar, context, true, false);
        b44Var.x1 = new xg(i, context, tL_messages_stickerSet);
        if (eVar.visibleDialog != null) {
            b44Var.show();
        } else {
            eVar.showDialog(b44Var);
        }
    }

    public static void b(TLRPC.StickerSet stickerSet, z6c z6cVar, Context context, Runnable runnable) {
        if (stickerSet != null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, z6cVar, context);
            String M0 = uo6.M0(2131744312, null);
            ef efVar = alertDialog$Builder.a;
            efVar.V = M0;
            efVar.X = uo6.M0(2131744313, null);
            alertDialog$Builder.j(uo6.M0(2131751521, null), new l8a(runnable, stickerSet, (byte) 9));
            alertDialog$Builder.g(uo6.M0(2131752532, null), null);
            efVar.show();
            TextView textView = (TextView) efVar.d(-1);
            if (textView != null) {
                f8c.X(textView, d7c.k7, z6cVar);
            }
        }
    }

    public static void c(TLRPC.StickerSet stickerSet, z6c z6cVar, Context context, vwc vwcVar) {
        boolean z;
        int i;
        float f;
        int i2;
        int i3;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, z6cVar, context);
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
        String M0 = uo6.M0(i, null);
        ef efVar = alertDialog$Builder.a;
        efVar.V = M0;
        efVar.X = uo6.M0(2131744317, null);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setPadding(cn.M(24.0f), 0, cn.M(20.0f), 0);
        ?? editTextBoldCursor = new EditTextBoldCursor(context);
        int i4 = d7c.d5;
        f8c.X(editTextBoldCursor, i4, z6cVar);
        editTextBoldCursor.setInputType(16385);
        editTextBoldCursor.setTextSize(1, 16.0f);
        f8c.X(editTextBoldCursor, i4, z6cVar);
        f8c.l(editTextBoldCursor, 36, d7c.gg, z6cVar);
        f8c.l(editTextBoldCursor, 35, d7c.F6, z6cVar);
        editTextBoldCursor.setSingleLine(true);
        editTextBoldCursor.setFocusable(true);
        editTextBoldCursor.setFilters(new InputFilter[]{new InputFilter.LengthFilter(50), new i72(editTextBoldCursor, (byte) 2)});
        f8c.F(editTextBoldCursor, d7c.e6, d7c.f6, d7c.j7, z6cVar);
        editTextBoldCursor.setImeOptions(6);
        editTextBoldCursor.setBackground(null);
        editTextBoldCursor.requestFocus();
        float f2 = 0.0f;
        if (uo6.a0) {
            f = 28.0f;
        } else {
            f = 0.0f;
        }
        int M = cn.M(f);
        if (!uo6.a0) {
            f2 = 28.0f;
        }
        editTextBoldCursor.setPadding(M, 0, cn.M(f2), 0);
        frameLayout.addView(editTextBoldCursor);
        NumberTextView numberTextView = new NumberTextView(context);
        numberTextView.setCenterAlign(true);
        numberTextView.setTextSize(15);
        numberTextView.a(50, false);
        numberTextView.setTextColor(d7c.v0(null, d7c.v6, false));
        numberTextView.setImportantForAccessibility(2);
        if (uo6.a0) {
            i2 = 3;
        } else {
            i2 = 5;
        }
        frameLayout.addView(numberTextView, eff.d(26, 20.0f, i2 | 16, 0.0f, 2.0f, 4.0f, 0.0f));
        editTextBoldCursor.addTextChangedListener(new nnb(numberTextView, editTextBoldCursor));
        if (z) {
            editTextBoldCursor.setText(stickerSet.title);
            editTextBoldCursor.setSelection(stickerSet.title.length());
        }
        alertDialog$Builder.n(frameLayout);
        efVar.K = (byte) 4;
        if (z) {
            i3 = 2131751277;
        } else {
            i3 = 2131751676;
        }
        alertDialog$Builder.j(uo6.M0(i3, null), new vh(editTextBoldCursor, vwcVar, context, z));
        alertDialog$Builder.g(uo6.M0(2131752532, null), new cka(editTextBoldCursor, (byte) 22));
        ef o = alertDialog$Builder.o();
        o.n0 = false;
        editTextBoldCursor.setOnEditorActionListener(new t7a(o, (byte) 1));
    }
}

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
public abstract class nob {
    public static void a(TLRPC.TL_messages_stickerSet tL_messages_stickerSet, e eVar, h8c h8cVar) {
        int i = hwc.w0;
        Context context = eVar.getContext();
        d44 d44Var = new d44(h8cVar, context, true, false);
        d44Var.x1 = new xg(i, context, tL_messages_stickerSet);
        if (eVar.visibleDialog != null) {
            d44Var.show();
        } else {
            eVar.showDialog(d44Var);
        }
    }

    public static void b(TLRPC.StickerSet stickerSet, h8c h8cVar, Context context, Runnable runnable) {
        if (stickerSet != null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, h8cVar, context);
            String M0 = xo6.M0(2131744309, null);
            ef efVar = alertDialog$Builder.a;
            efVar.V = M0;
            efVar.X = xo6.M0(2131744310, null);
            alertDialog$Builder.j(xo6.M0(2131751521, null), new l9a(runnable, stickerSet, (byte) 9));
            alertDialog$Builder.g(xo6.M0(2131752532, null), null);
            efVar.show();
            TextView textView = (TextView) efVar.d(-1);
            if (textView != null) {
                n9c.X(textView, l8c.k7, h8cVar);
            }
        }
    }

    public static void c(TLRPC.StickerSet stickerSet, h8c h8cVar, Context context, dyc dycVar) {
        boolean z;
        int i;
        float f;
        int i2;
        int i3;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, h8cVar, context);
        if (stickerSet != null) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            i = 2131751145;
        } else {
            i = 2131747893;
        }
        String M0 = xo6.M0(i, null);
        ef efVar = alertDialog$Builder.a;
        efVar.V = M0;
        efVar.X = xo6.M0(2131744314, null);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setPadding(cn.M(24.0f), 0, cn.M(20.0f), 0);
        ?? editTextBoldCursor = new EditTextBoldCursor(context);
        int i4 = l8c.d5;
        n9c.X(editTextBoldCursor, i4, h8cVar);
        editTextBoldCursor.setInputType(16385);
        editTextBoldCursor.setTextSize(1, 16.0f);
        n9c.X(editTextBoldCursor, i4, h8cVar);
        n9c.l(editTextBoldCursor, 36, l8c.gg, h8cVar);
        n9c.l(editTextBoldCursor, 35, l8c.F6, h8cVar);
        editTextBoldCursor.setSingleLine(true);
        editTextBoldCursor.setFocusable(true);
        editTextBoldCursor.setFilters(new InputFilter[]{new InputFilter.LengthFilter(50), new k72(editTextBoldCursor, (byte) 2)});
        n9c.F(editTextBoldCursor, l8c.e6, l8c.f6, l8c.j7, h8cVar);
        editTextBoldCursor.setImeOptions(6);
        editTextBoldCursor.setBackground(null);
        editTextBoldCursor.requestFocus();
        float f2 = 0.0f;
        if (xo6.a0) {
            f = 28.0f;
        } else {
            f = 0.0f;
        }
        int M = cn.M(f);
        if (!xo6.a0) {
            f2 = 28.0f;
        }
        editTextBoldCursor.setPadding(M, 0, cn.M(f2), 0);
        frameLayout.addView(editTextBoldCursor);
        NumberTextView numberTextView = new NumberTextView(context);
        numberTextView.setCenterAlign(true);
        numberTextView.setTextSize(15);
        numberTextView.a(50, false);
        numberTextView.setTextColor(l8c.v0(null, l8c.v6, false));
        numberTextView.setImportantForAccessibility(2);
        if (xo6.a0) {
            i2 = 3;
        } else {
            i2 = 5;
        }
        frameLayout.addView(numberTextView, mgf.d(26, 20.0f, i2 | 16, 0.0f, 2.0f, 4.0f, 0.0f));
        editTextBoldCursor.addTextChangedListener(new mob(numberTextView, editTextBoldCursor));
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
        alertDialog$Builder.j(xo6.M0(i3, null), new vh(editTextBoldCursor, dycVar, context, z));
        alertDialog$Builder.g(xo6.M0(2131752532, null), new wka(editTextBoldCursor, (byte) 23));
        ef o = alertDialog$Builder.o();
        o.n0 = false;
        editTextBoldCursor.setOnEditorActionListener(new t8a(o, (byte) 1));
    }
}

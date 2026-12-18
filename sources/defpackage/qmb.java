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
public abstract class qmb {
    public static void a(TLRPC.TL_messages_stickerSet tL_messages_stickerSet, e eVar, f6c f6cVar) {
        int i = ztc.w0;
        Context context = eVar.getContext();
        v24 v24Var = new v24(f6cVar, context, true, false);
        v24Var.x1 = new xf(i, context, tL_messages_stickerSet);
        if (eVar.visibleDialog != null) {
            v24Var.show();
        } else {
            eVar.showDialog(v24Var);
        }
    }

    public static void b(TLRPC.StickerSet stickerSet, f6c f6cVar, Context context, Runnable runnable) {
        if (stickerSet != null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, f6cVar, context);
            String M0 = on6.M0(2131744383, null);
            ee eeVar = alertDialog$Builder.a;
            eeVar.V = M0;
            eeVar.X = on6.M0(2131744384, null);
            alertDialog$Builder.j(on6.M0(2131751557, null), new g8a(runnable, stickerSet, (byte) 9));
            alertDialog$Builder.g(on6.M0(2131752564, null), null);
            eeVar.show();
            TextView textView = (TextView) eeVar.d(-1);
            if (textView != null) {
                m7c.X(textView, j6c.k7, f6cVar);
            }
        }
    }

    public static void c(TLRPC.StickerSet stickerSet, f6c f6cVar, Context context, rvc rvcVar) {
        boolean z;
        int i;
        float f;
        int i2;
        int i3;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, f6cVar, context);
        if (stickerSet != null) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            i = 2131751181;
        } else {
            i = 2131747937;
        }
        String M0 = on6.M0(i, null);
        ee eeVar = alertDialog$Builder.a;
        eeVar.V = M0;
        eeVar.X = on6.M0(2131744388, null);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setPadding(cm.M(24.0f), 0, cm.M(20.0f), 0);
        ?? editTextBoldCursor = new EditTextBoldCursor(context);
        int i4 = j6c.d5;
        m7c.X(editTextBoldCursor, i4, f6cVar);
        editTextBoldCursor.setInputType(16385);
        editTextBoldCursor.setTextSize(1, 16.0f);
        m7c.X(editTextBoldCursor, i4, f6cVar);
        m7c.l(editTextBoldCursor, 36, j6c.gg, f6cVar);
        m7c.l(editTextBoldCursor, 35, j6c.F6, f6cVar);
        editTextBoldCursor.setSingleLine(true);
        editTextBoldCursor.setFocusable(true);
        editTextBoldCursor.setFilters(new InputFilter[]{new InputFilter.LengthFilter(50), new n62(editTextBoldCursor, (byte) 2)});
        m7c.F(editTextBoldCursor, j6c.e6, j6c.f6, j6c.j7, f6cVar);
        editTextBoldCursor.setImeOptions(6);
        editTextBoldCursor.setBackground(null);
        editTextBoldCursor.requestFocus();
        float f2 = 0.0f;
        if (on6.a0) {
            f = 28.0f;
        } else {
            f = 0.0f;
        }
        int M = cm.M(f);
        if (!on6.a0) {
            f2 = 28.0f;
        }
        editTextBoldCursor.setPadding(M, 0, cm.M(f2), 0);
        frameLayout.addView(editTextBoldCursor);
        NumberTextView numberTextView = new NumberTextView(context);
        numberTextView.setCenterAlign(true);
        numberTextView.setTextSize(15);
        numberTextView.a(50, false);
        numberTextView.setTextColor(j6c.v0(null, j6c.v6, false));
        numberTextView.setImportantForAccessibility(2);
        if (on6.a0) {
            i2 = 3;
        } else {
            i2 = 5;
        }
        frameLayout.addView(numberTextView, zdf.d(26, 20.0f, i2 | 16, 0.0f, 2.0f, 4.0f, 0.0f));
        editTextBoldCursor.addTextChangedListener(new pmb(numberTextView, editTextBoldCursor));
        if (z) {
            editTextBoldCursor.setText(stickerSet.title);
            editTextBoldCursor.setSelection(stickerSet.title.length());
        }
        alertDialog$Builder.n(frameLayout);
        eeVar.K = (byte) 4;
        if (z) {
            i3 = 2131751313;
        } else {
            i3 = 2131751712;
        }
        alertDialog$Builder.j(on6.M0(i3, null), new vg(editTextBoldCursor, rvcVar, context, z));
        alertDialog$Builder.g(on6.M0(2131752564, null), new uva(editTextBoldCursor, (byte) 19));
        ee o = alertDialog$Builder.o();
        o.n0 = false;
        editTextBoldCursor.setOnEditorActionListener(new f7a(o, (byte) 1));
    }
}

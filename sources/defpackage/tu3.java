package defpackage;

import android.text.SpannableString;
import android.view.KeyEvent;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
public final class tu3 implements b24 {
    public final vu3 a;

    public tu3(vu3 vu3Var) {
        this.a = vu3Var;
    }

    @Override
    public final boolean A() {
        return false;
    }

    @Override
    public final long a() {
        return 0L;
    }

    @Override
    public final boolean b() {
        return false;
    }

    @Override
    public final boolean c() {
        return false;
    }

    @Override
    public final int f() {
        return 0;
    }

    @Override
    public final boolean h() {
        return false;
    }

    @Override
    public final void j(int i) {
        boolean z;
        vu3 vu3Var = this.a;
        if (vu3Var.b()) {
            if (i != 0) {
                z = true;
            } else {
                z = false;
            }
            vu3Var.y = z;
            vu3Var.y();
            rqa rqaVar = vu3Var.f;
            if (rqaVar != null) {
                rqaVar.R();
            }
        }
    }

    @Override
    public final boolean k() {
        return false;
    }

    @Override
    public final boolean l() {
        qu3 qu3Var = this.a.a;
        if (qu3Var.length() == 0) {
            return false;
        }
        qu3Var.dispatchKeyEvent(new KeyEvent(0, 67));
        return true;
    }

    @Override
    public final void m(String str) {
        qu3 qu3Var = this.a.a;
        int selectionEnd = qu3Var.getSelectionEnd();
        if (selectionEnd < 0) {
            selectionEnd = 0;
        }
        try {
            CharSequence m = bw3.m(str, qu3Var.getPaint().getFontMetricsInt(), false, null, 0);
            qu3Var.setText(qu3Var.getText().insert(selectionEnd, m));
            int length = selectionEnd + m.length();
            qu3Var.setSelection(length, length);
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }

    @Override
    public final void n() {
        vu3 vu3Var = this.a;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, vu3Var.N, vu3Var.getContext());
        String M0 = xd6.M0(2131752025, null);
        id idVar = alertDialog$Builder.a;
        idVar.S = M0;
        idVar.U = xd6.M0(2131752026, null);
        alertDialog$Builder.j(xd6.M0(2131752056, null), new hu2(this, (byte) 29));
        alertDialog$Builder.g(xd6.M0(2131752562, null), null);
        e eVar = vu3Var.h;
        if (eVar != null) {
            eVar.showDialog(idVar);
        } else {
            alertDialog$Builder.o();
        }
    }

    @Override
    public final float o() {
        return 0.0f;
    }

    @Override
    public final void p() {
        e eVar = this.a.h;
        if (eVar == null) {
            new io8((e) new qu0(this, (byte) 2), 11, false).show();
        } else {
            eVar.showDialog(new io8(eVar, 11, false));
        }
    }

    @Override
    public final void w(long j, TLRPC.Document document, String str, boolean z) {
        hm hmVar;
        vu3 vu3Var = this.a;
        qu3 qu3Var = vu3Var.a;
        int selectionEnd = qu3Var.getSelectionEnd();
        if (selectionEnd < 0) {
            selectionEnd = 0;
        }
        try {
            SpannableString spannableString = new SpannableString(str);
            if (document != null) {
                hmVar = new hm(document, qu3Var.getPaint().getFontMetricsInt());
            } else {
                hmVar = new hm(j, qu3Var.getPaint().getFontMetricsInt());
            }
            hmVar.cacheType = vu3Var.d.c;
            spannableString.setSpan(hmVar, 0, spannableString.length(), 33);
            qu3Var.setText(qu3Var.getText().insert(selectionEnd, spannableString));
            int length = selectionEnd + spannableString.length();
            qu3Var.setSelection(length, length);
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }

    @Override
    public final boolean z() {
        return this.a.y;
    }

    @Override
    public final void g(aac aacVar) {
    }

    @Override
    public final void i(TLRPC.StickerSetCovered stickerSetCovered) {
    }

    @Override
    public final void q(TLRPC.StickerSetCovered stickerSetCovered) {
    }

    @Override
    public final void r(int i) {
    }

    @Override
    public final void s(ArrayList arrayList) {
    }

    @Override
    public final void t() {
    }

    @Override
    public final void v() {
    }

    @Override
    public final void y(long j) {
    }

    @Override
    public final void e(Object obj, Object obj2) {
    }

    @Override
    public final void d(TLRPC.StickerSet stickerSet, TLRPC.InputStickerSet inputStickerSet, boolean z) {
    }

    @Override
    public final void u(View view, Object obj, String str, Object obj2, boolean z, int i, int i2) {
    }

    @Override
    public final void x(View view, TLRPC.Document document, String str, Object obj, w67 w67Var, boolean z, int i) {
    }
}

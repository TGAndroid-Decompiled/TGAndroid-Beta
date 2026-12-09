package defpackage;

import android.text.SpannableString;
import android.view.KeyEvent;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
public final class uw3 implements b44 {
    public final xw3 a;

    public uw3(xw3 xw3Var) {
        this.a = xw3Var;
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
        xw3 xw3Var = this.a;
        if (xw3Var.b()) {
            if (i != 0) {
                z = true;
            } else {
                z = false;
            }
            xw3Var.y = z;
            xw3Var.C();
            hva hvaVar = xw3Var.f;
            if (hvaVar != null) {
                hvaVar.K();
            }
        }
    }

    @Override
    public final boolean k() {
        return false;
    }

    @Override
    public final boolean l() {
        rw3 rw3Var = this.a.a;
        if (rw3Var.length() == 0) {
            return false;
        }
        rw3Var.dispatchKeyEvent(new KeyEvent(0, 67));
        return true;
    }

    @Override
    public final void m(String str) {
        rw3 rw3Var = this.a.a;
        int selectionEnd = rw3Var.getSelectionEnd();
        if (selectionEnd < 0) {
            selectionEnd = 0;
        }
        try {
            CharSequence m = dy3.m(str, rw3Var.getPaint().getFontMetricsInt(), false, null, 0);
            rw3Var.setText(rw3Var.getText().insert(selectionEnd, m));
            int length = selectionEnd + m.length();
            rw3Var.setSelection(length, length);
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }

    @Override
    public final void n() {
        xw3 xw3Var = this.a;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, xw3Var.M, xw3Var.getContext());
        String M0 = kh6.M0(2131752026, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        deVar.U = kh6.M0(2131752027, null);
        alertDialog$Builder.j(kh6.M0(2131752057, null), new nw3(this, (byte) 1));
        alertDialog$Builder.g(kh6.M0(2131752563, null), null);
        e eVar = xw3Var.h;
        if (eVar != null) {
            eVar.showDialog(deVar);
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
            new ys8((e) new zv0(this, (byte) 2), 11, false).show();
        } else {
            eVar.showDialog(new ys8(eVar, 11, false));
        }
    }

    @Override
    public final void w(long j, TLRPC.Document document, String str, boolean z) {
        bn bnVar;
        xw3 xw3Var = this.a;
        rw3 rw3Var = xw3Var.a;
        int selectionEnd = rw3Var.getSelectionEnd();
        if (selectionEnd < 0) {
            selectionEnd = 0;
        }
        try {
            SpannableString spannableString = new SpannableString(str);
            if (document != null) {
                bnVar = new bn(document, rw3Var.getPaint().getFontMetricsInt());
            } else {
                bnVar = new bn(j, rw3Var.getPaint().getFontMetricsInt());
            }
            bnVar.cacheType = xw3Var.d.c;
            spannableString.setSpan(bnVar, 0, spannableString.length(), 33);
            rw3Var.setText(rw3Var.getText().insert(selectionEnd, spannableString));
            int length = selectionEnd + spannableString.length();
            rw3Var.setSelection(length, length);
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }

    @Override
    public final boolean z() {
        return this.a.y;
    }

    @Override
    public final void g(pec pecVar) {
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
    public final void x(View view, TLRPC.Document document, String str, Object obj, la7 la7Var, boolean z, int i) {
    }
}

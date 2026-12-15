package defpackage;

import android.text.SpannableString;
import android.view.KeyEvent;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
public final class ix3 implements p44 {
    public final lx3 a;

    public ix3(lx3 lx3Var) {
        this.a = lx3Var;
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
        lx3 lx3Var = this.a;
        if (lx3Var.b()) {
            if (i != 0) {
                z = true;
            } else {
                z = false;
            }
            lx3Var.y = z;
            lx3Var.C();
            mwa mwaVar = lx3Var.f;
            if (mwaVar != null) {
                mwaVar.K();
            }
        }
    }

    @Override
    public final boolean k() {
        return false;
    }

    @Override
    public final boolean l() {
        ex3 ex3Var = this.a.a;
        if (ex3Var.length() == 0) {
            return false;
        }
        ex3Var.dispatchKeyEvent(new KeyEvent(0, 67));
        return true;
    }

    @Override
    public final void m(String str) {
        ex3 ex3Var = this.a.a;
        int selectionEnd = ex3Var.getSelectionEnd();
        if (selectionEnd < 0) {
            selectionEnd = 0;
        }
        try {
            CharSequence m = qy3.m(str, ex3Var.getPaint().getFontMetricsInt(), false, null, 0);
            ex3Var.setText(ex3Var.getText().insert(selectionEnd, m));
            int length = selectionEnd + m.length();
            ex3Var.setSelection(length, length);
        } catch (Exception e) {
            bg4.g(e, true);
        }
    }

    @Override
    public final void n() {
        lx3 lx3Var = this.a;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, lx3Var.M, lx3Var.getContext());
        String M0 = hi6.M0(2131752027, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        deVar.U = hi6.M0(2131752028, null);
        alertDialog$Builder.j(hi6.M0(2131752058, null), new gx3(this, (byte) 0));
        alertDialog$Builder.g(hi6.M0(2131752564, null), null);
        e eVar = lx3Var.h;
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
            new rt8((e) new zv0(this, (byte) 2), 11, false).show();
        } else {
            eVar.showDialog(new rt8(eVar, 11, false));
        }
    }

    @Override
    public final void w(long j, TLRPC.Document document, String str, boolean z) {
        bn bnVar;
        lx3 lx3Var = this.a;
        ex3 ex3Var = lx3Var.a;
        int selectionEnd = ex3Var.getSelectionEnd();
        if (selectionEnd < 0) {
            selectionEnd = 0;
        }
        try {
            SpannableString spannableString = new SpannableString(str);
            if (document != null) {
                bnVar = new bn(document, ex3Var.getPaint().getFontMetricsInt());
            } else {
                bnVar = new bn(j, ex3Var.getPaint().getFontMetricsInt());
            }
            bnVar.cacheType = lx3Var.d.c;
            spannableString.setSpan(bnVar, 0, spannableString.length(), 33);
            ex3Var.setText(ex3Var.getText().insert(selectionEnd, spannableString));
            int length = selectionEnd + spannableString.length();
            ex3Var.setSelection(length, length);
        } catch (Exception e) {
            bg4.g(e, true);
        }
    }

    @Override
    public final boolean z() {
        return this.a.y;
    }

    @Override
    public final void g(kgc kgcVar) {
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
    public final void x(View view, TLRPC.Document document, String str, Object obj, wa7 wa7Var, boolean z, int i) {
    }
}

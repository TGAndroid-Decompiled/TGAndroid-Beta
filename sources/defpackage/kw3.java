package defpackage;

import android.text.SpannableString;
import android.view.KeyEvent;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
public final class kw3 implements s34 {
    public final nw3 a;

    public kw3(nw3 nw3Var) {
        this.a = nw3Var;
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
        nw3 nw3Var = this.a;
        if (nw3Var.b()) {
            if (i != 0) {
                z = true;
            } else {
                z = false;
            }
            nw3Var.y = z;
            nw3Var.C();
            psa psaVar = nw3Var.f;
            if (psaVar != null) {
                psaVar.S();
            }
        }
    }

    @Override
    public final boolean k() {
        return false;
    }

    @Override
    public final boolean l() {
        gw3 gw3Var = this.a.a;
        if (gw3Var.length() == 0) {
            return false;
        }
        gw3Var.dispatchKeyEvent(new KeyEvent(0, 67));
        return true;
    }

    @Override
    public final void m(String str) {
        gw3 gw3Var = this.a.a;
        int selectionEnd = gw3Var.getSelectionEnd();
        if (selectionEnd < 0) {
            selectionEnd = 0;
        }
        try {
            CharSequence m = sx3.m(str, gw3Var.getPaint().getFontMetricsInt(), false, null, 0);
            gw3Var.setText(gw3Var.getText().insert(selectionEnd, m));
            int length = selectionEnd + m.length();
            gw3Var.setSelection(length, length);
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    @Override
    public final void n() {
        nw3 nw3Var = this.a;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, nw3Var.M, nw3Var.getContext());
        String M0 = pf6.M0(2131752025, null);
        pd pdVar = alertDialog$Builder.a;
        pdVar.S = M0;
        pdVar.U = pf6.M0(2131752026, null);
        alertDialog$Builder.j(pf6.M0(2131752056, null), new iw3(this, (byte) 0));
        alertDialog$Builder.g(pf6.M0(2131752562, null), null);
        e eVar = nw3Var.h;
        if (eVar != null) {
            eVar.showDialog(pdVar);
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
            new dq8((e) new ov0(this, (byte) 2), 11, false).show();
        } else {
            eVar.showDialog(new dq8(eVar, 11, false));
        }
    }

    @Override
    public final void w(long j, TLRPC.Document document, String str, boolean z) {
        om omVar;
        nw3 nw3Var = this.a;
        gw3 gw3Var = nw3Var.a;
        int selectionEnd = gw3Var.getSelectionEnd();
        if (selectionEnd < 0) {
            selectionEnd = 0;
        }
        try {
            SpannableString spannableString = new SpannableString(str);
            if (document != null) {
                omVar = new om(document, gw3Var.getPaint().getFontMetricsInt());
            } else {
                omVar = new om(j, gw3Var.getPaint().getFontMetricsInt());
            }
            omVar.cacheType = nw3Var.d.c;
            spannableString.setSpan(omVar, 0, spannableString.length(), 33);
            gw3Var.setText(gw3Var.getText().insert(selectionEnd, spannableString));
            int length = selectionEnd + spannableString.length();
            gw3Var.setSelection(length, length);
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    @Override
    public final boolean z() {
        return this.a.y;
    }

    @Override
    public final void g(bcc bccVar) {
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
    public final void x(View view, TLRPC.Document document, String str, Object obj, p87 p87Var, boolean z, int i) {
    }
}

package defpackage;

import android.text.SpannableString;
import android.view.KeyEvent;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
public final class kx3 implements o44 {
    public final nx3 a;

    public kx3(nx3 nx3Var) {
        this.a = nx3Var;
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
        nx3 nx3Var = this.a;
        if (nx3Var.b()) {
            if (i != 0) {
                z = true;
            } else {
                z = false;
            }
            nx3Var.y = z;
            nx3Var.C();
            oya oyaVar = nx3Var.f;
            if (oyaVar != null) {
                oyaVar.K();
            }
        }
    }

    @Override
    public final boolean k() {
        return false;
    }

    @Override
    public final boolean l() {
        hx3 hx3Var = this.a.a;
        if (hx3Var.length() == 0) {
            return false;
        }
        hx3Var.dispatchKeyEvent(new KeyEvent(0, 67));
        return true;
    }

    @Override
    public final void m(String str) {
        hx3 hx3Var = this.a.a;
        int selectionEnd = hx3Var.getSelectionEnd();
        if (selectionEnd < 0) {
            selectionEnd = 0;
        }
        try {
            CharSequence m = sy3.m(str, hx3Var.getPaint().getFontMetricsInt(), false, null, 0);
            hx3Var.setText(hx3Var.getText().insert(selectionEnd, m));
            int length = selectionEnd + m.length();
            hx3Var.setSelection(length, length);
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override
    public final void n() {
        nx3 nx3Var = this.a;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, nx3Var.M, nx3Var.getContext());
        String M0 = wi6.M0(2131752024, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        deVar.U = wi6.M0(2131752025, null);
        alertDialog$Builder.j(wi6.M0(2131752055, null), new dx3(this, (byte) 1));
        alertDialog$Builder.g(wi6.M0(2131752564, null), null);
        e eVar = nx3Var.h;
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
            new lv8((e) new vv0(this, (byte) 2), 11, false).show();
        } else {
            eVar.showDialog(new lv8(eVar, 11, false));
        }
    }

    @Override
    public final void w(long j, TLRPC.Document document, String str, boolean z) {
        bn bnVar;
        nx3 nx3Var = this.a;
        hx3 hx3Var = nx3Var.a;
        int selectionEnd = hx3Var.getSelectionEnd();
        if (selectionEnd < 0) {
            selectionEnd = 0;
        }
        try {
            SpannableString spannableString = new SpannableString(str);
            if (document != null) {
                bnVar = new bn(document, hx3Var.getPaint().getFontMetricsInt());
            } else {
                bnVar = new bn(j, hx3Var.getPaint().getFontMetricsInt());
            }
            bnVar.cacheType = nx3Var.d.c;
            spannableString.setSpan(bnVar, 0, spannableString.length(), 33);
            hx3Var.setText(hx3Var.getText().insert(selectionEnd, spannableString));
            int length = selectionEnd + spannableString.length();
            hx3Var.setSelection(length, length);
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override
    public final boolean z() {
        return this.a.y;
    }

    @Override
    public final void t() {
    }

    @Override
    public final void v() {
    }

    @Override
    public final void g(djc djcVar) {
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
    public final void x(View view, TLRPC.Document document, String str, Object obj, bc7 bc7Var, boolean z, int i) {
    }
}

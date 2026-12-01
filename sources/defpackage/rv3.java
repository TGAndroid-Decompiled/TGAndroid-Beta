package defpackage;

import android.text.SpannableString;
import android.view.KeyEvent;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
public final class rv3 implements y24 {
    public final uv3 a;

    public rv3(uv3 uv3Var) {
        this.a = uv3Var;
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
        uv3 uv3Var = this.a;
        if (uv3Var.b()) {
            if (i != 0) {
                z = true;
            } else {
                z = false;
            }
            uv3Var.y = z;
            uv3Var.C();
            vra vraVar = uv3Var.f;
            if (vraVar != null) {
                vraVar.R();
            }
        }
    }

    @Override
    public final boolean k() {
        return false;
    }

    @Override
    public final boolean l() {
        nv3 nv3Var = this.a.a;
        if (nv3Var.length() == 0) {
            return false;
        }
        nv3Var.dispatchKeyEvent(new KeyEvent(0, 67));
        return true;
    }

    @Override
    public final void m(String str) {
        nv3 nv3Var = this.a.a;
        int selectionEnd = nv3Var.getSelectionEnd();
        if (selectionEnd < 0) {
            selectionEnd = 0;
        }
        try {
            CharSequence m = zw3.m(str, nv3Var.getPaint().getFontMetricsInt(), false, null, 0);
            nv3Var.setText(nv3Var.getText().insert(selectionEnd, m));
            int length = selectionEnd + m.length();
            nv3Var.setSelection(length, length);
        } catch (Exception e) {
            ae4.g(e, true);
        }
    }

    @Override
    public final void n() {
        uv3 uv3Var = this.a;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, uv3Var.M, uv3Var.getContext());
        String M0 = ve6.M0(2131752025, null);
        hd hdVar = alertDialog$Builder.a;
        hdVar.S = M0;
        hdVar.U = ve6.M0(2131752026, null);
        alertDialog$Builder.j(ve6.M0(2131752056, null), new pv3(this, (byte) 0));
        alertDialog$Builder.g(ve6.M0(2131752562, null), null);
        e eVar = uv3Var.h;
        if (eVar != null) {
            eVar.showDialog(hdVar);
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
            new np8((e) new cv0(this, (byte) 2), 11, false).show();
        } else {
            eVar.showDialog(new np8(eVar, 11, false));
        }
    }

    @Override
    public final void w(long j, TLRPC.Document document, String str, boolean z) {
        gm gmVar;
        uv3 uv3Var = this.a;
        nv3 nv3Var = uv3Var.a;
        int selectionEnd = nv3Var.getSelectionEnd();
        if (selectionEnd < 0) {
            selectionEnd = 0;
        }
        try {
            SpannableString spannableString = new SpannableString(str);
            if (document != null) {
                gmVar = new gm(document, nv3Var.getPaint().getFontMetricsInt());
            } else {
                gmVar = new gm(j, nv3Var.getPaint().getFontMetricsInt());
            }
            gmVar.cacheType = uv3Var.d.c;
            spannableString.setSpan(gmVar, 0, spannableString.length(), 33);
            nv3Var.setText(nv3Var.getText().insert(selectionEnd, spannableString));
            int length = selectionEnd + spannableString.length();
            nv3Var.setSelection(length, length);
        } catch (Exception e) {
            ae4.g(e, true);
        }
    }

    @Override
    public final boolean z() {
        return this.a.y;
    }

    @Override
    public final void g(fbc fbcVar) {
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
    public final void x(View view, TLRPC.Document document, String str, Object obj, w77 w77Var, boolean z, int i) {
    }
}

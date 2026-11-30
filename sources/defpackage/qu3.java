package defpackage;

import android.text.SpannableString;
import android.view.KeyEvent;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
public final class qu3 implements y14 {
    public final su3 a;

    public qu3(su3 su3Var) {
        this.a = su3Var;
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
        su3 su3Var = this.a;
        if (su3Var.b()) {
            if (i != 0) {
                z = true;
            } else {
                z = false;
            }
            su3Var.y = z;
            su3Var.y();
            jpa jpaVar = su3Var.f;
            if (jpaVar != null) {
                jpaVar.R();
            }
        }
    }

    @Override
    public final boolean k() {
        return false;
    }

    @Override
    public final boolean l() {
        mu3 mu3Var = this.a.a;
        if (mu3Var.length() == 0) {
            return false;
        }
        mu3Var.dispatchKeyEvent(new KeyEvent(0, 67));
        return true;
    }

    @Override
    public final void m(String str) {
        mu3 mu3Var = this.a.a;
        int selectionEnd = mu3Var.getSelectionEnd();
        if (selectionEnd < 0) {
            selectionEnd = 0;
        }
        try {
            CharSequence m = yv3.m(str, mu3Var.getPaint().getFontMetricsInt(), false, null, 0);
            mu3Var.setText(mu3Var.getText().insert(selectionEnd, m));
            int length = selectionEnd + m.length();
            mu3Var.setSelection(length, length);
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }

    @Override
    public final void n() {
        su3 su3Var = this.a;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, su3Var.N, su3Var.getContext());
        String M0 = sc6.M0(2131752025, null);
        hd hdVar = alertDialog$Builder.a;
        hdVar.S = M0;
        hdVar.U = sc6.M0(2131752026, null);
        alertDialog$Builder.j(sc6.M0(2131752056, null), new ou3(this, (byte) 0));
        alertDialog$Builder.g(sc6.M0(2131752562, null), null);
        e eVar = su3Var.h;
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
            new an8((e) new qu0(this, (byte) 2), 11, false).show();
        } else {
            eVar.showDialog(new an8(eVar, 11, false));
        }
    }

    @Override
    public final void w(long j, TLRPC.Document document, String str, boolean z) {
        gm gmVar;
        su3 su3Var = this.a;
        mu3 mu3Var = su3Var.a;
        int selectionEnd = mu3Var.getSelectionEnd();
        if (selectionEnd < 0) {
            selectionEnd = 0;
        }
        try {
            SpannableString spannableString = new SpannableString(str);
            if (document != null) {
                gmVar = new gm(document, mu3Var.getPaint().getFontMetricsInt());
            } else {
                gmVar = new gm(j, mu3Var.getPaint().getFontMetricsInt());
            }
            gmVar.cacheType = su3Var.d.c;
            spannableString.setSpan(gmVar, 0, spannableString.length(), 33);
            mu3Var.setText(mu3Var.getText().insert(selectionEnd, spannableString));
            int length = selectionEnd + spannableString.length();
            mu3Var.setSelection(length, length);
        } catch (Exception e) {
            yc4.g(e, true);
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
    public final void g(t8c t8cVar) {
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
    public final void x(View view, TLRPC.Document document, String str, Object obj, u57 u57Var, boolean z, int i) {
    }
}

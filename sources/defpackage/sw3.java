package defpackage;

import android.text.SpannableString;
import android.view.KeyEvent;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
public final class sw3 implements z34 {
    public final vw3 a;

    public sw3(vw3 vw3Var) {
        this.a = vw3Var;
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
        vw3 vw3Var = this.a;
        if (vw3Var.b()) {
            if (i != 0) {
                z = true;
            } else {
                z = false;
            }
            vw3Var.y = z;
            vw3Var.C();
            bva bvaVar = vw3Var.f;
            if (bvaVar != null) {
                bvaVar.K();
            }
        }
    }

    @Override
    public final boolean k() {
        return false;
    }

    @Override
    public final boolean l() {
        pw3 pw3Var = this.a.a;
        if (pw3Var.length() == 0) {
            return false;
        }
        pw3Var.dispatchKeyEvent(new KeyEvent(0, 67));
        return true;
    }

    @Override
    public final void m(String str) {
        pw3 pw3Var = this.a.a;
        int selectionEnd = pw3Var.getSelectionEnd();
        if (selectionEnd < 0) {
            selectionEnd = 0;
        }
        try {
            CharSequence m = ay3.m(str, pw3Var.getPaint().getFontMetricsInt(), false, null, 0);
            pw3Var.setText(pw3Var.getText().insert(selectionEnd, m));
            int length = selectionEnd + m.length();
            pw3Var.setSelection(length, length);
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    @Override
    public final void n() {
        vw3 vw3Var = this.a;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, vw3Var.M, vw3Var.getContext());
        String M0 = jh6.M0(2131752027, null);
        ce ceVar = alertDialog$Builder.a;
        ceVar.S = M0;
        ceVar.U = jh6.M0(2131752028, null);
        alertDialog$Builder.j(jh6.M0(2131752058, null), new lw3(this, (byte) 1));
        alertDialog$Builder.g(jh6.M0(2131752564, null), null);
        e eVar = vw3Var.h;
        if (eVar != null) {
            eVar.showDialog(ceVar);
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
            new os8((e) new zv0(this, (byte) 2), 11, false).show();
        } else {
            eVar.showDialog(new os8(eVar, 11, false));
        }
    }

    @Override
    public final void w(long j, TLRPC.Document document, String str, boolean z) {
        an anVar;
        vw3 vw3Var = this.a;
        pw3 pw3Var = vw3Var.a;
        int selectionEnd = pw3Var.getSelectionEnd();
        if (selectionEnd < 0) {
            selectionEnd = 0;
        }
        try {
            SpannableString spannableString = new SpannableString(str);
            if (document != null) {
                anVar = new an(document, pw3Var.getPaint().getFontMetricsInt());
            } else {
                anVar = new an(j, pw3Var.getPaint().getFontMetricsInt());
            }
            anVar.cacheType = vw3Var.d.c;
            spannableString.setSpan(anVar, 0, spannableString.length(), 33);
            pw3Var.setText(pw3Var.getText().insert(selectionEnd, spannableString));
            int length = selectionEnd + spannableString.length();
            pw3Var.setSelection(length, length);
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    @Override
    public final boolean z() {
        return this.a.y;
    }

    @Override
    public final void g(kec kecVar) {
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
    public final void x(View view, TLRPC.Document document, String str, Object obj, y97 y97Var, boolean z, int i) {
    }
}

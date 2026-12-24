package defpackage;

import android.app.Activity;
import android.view.KeyEvent;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import java.io.File;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.StickersActivity;
public final class u12 implements q84 {
    public final ChatActivityEnterView a;

    public u12(ChatActivityEnterView chatActivityEnterView) {
        this.a = chatActivityEnterView;
    }

    @Override
    public final boolean A() {
        return this.a.r4;
    }

    public final void B(View view, Object obj, String str, Object obj2, boolean z, int i, int i2, a27 a27Var, boolean z2) {
        h22 h22Var;
        ChatActivityEnterView chatActivityEnterView = this.a;
        h22 h22Var2 = chatActivityEnterView.J0;
        yx1 yx1Var = chatActivityEnterView.H3;
        nx1 nx1Var = chatActivityEnterView.N3;
        if (nx1Var != null && yx1Var != null && nx1Var.f) {
            yx1Var.Fc();
        } else if (d() && i == 0) {
            el.I(chatActivityEnterView.G3, yx1Var.a(), new r12(this, view, obj, str, obj2, a27Var, z2), chatActivityEnterView.N4);
        } else if (chatActivityEnterView.K0 > 0 && !d()) {
            a22 a22Var = chatActivityEnterView.R3;
            if (a22Var != null) {
                if (view != null) {
                    h22Var = view;
                } else {
                    h22Var = h22Var2;
                }
                a22Var.N0(h22Var, ((p5b) h22Var2.c).getText(), true);
            }
        } else {
            el.X(chatActivityEnterView.U, chatActivityEnterView.I3, 1, new oy1(this, obj, a27Var, z, i, i2, z2, str, obj2));
        }
    }

    @Override
    public final long a() {
        return this.a.I3;
    }

    @Override
    public final boolean b() {
        yx1 yx1Var = this.a.H3;
        if (yx1Var != null && yx1Var.S4()) {
            return true;
        }
        return false;
    }

    @Override
    public final void c(TLRPC.StickerSet stickerSet, TLRPC.InputStickerSet inputStickerSet, boolean z) {
        ChatActivityEnterView chatActivityEnterView = this.a;
        t12 t12Var = chatActivityEnterView.S3;
        if (t12Var != null && !t12Var.L) {
            t12Var.m1.b(stickerSet, inputStickerSet);
            return;
        }
        e eVar = chatActivityEnterView.H3;
        if (eVar == null) {
            eVar = LaunchActivity.R();
        }
        e eVar2 = eVar;
        if (eVar2 != null && chatActivityEnterView.G3 != null) {
            if (stickerSet != null) {
                inputStickerSet = new TLRPC.TL_inputStickerSetID();
                inputStickerSet.access_hash = stickerSet.access_hash;
                inputStickerSet.id = stickerSet.id;
            }
            iob iobVar = new iob(chatActivityEnterView.G3, eVar2, inputStickerSet, null, chatActivityEnterView, chatActivityEnterView.N4);
            eVar2.showDialog(iobVar);
            if (z) {
                iobVar.D0();
            }
        }
    }

    @Override
    public final boolean d() {
        yx1 yx1Var = this.a.H3;
        if (yx1Var != null && yx1Var.b8()) {
            return true;
        }
        return false;
    }

    @Override
    public final void e(Object obj, Object obj2) {
        File file;
        ChatActivityEnterView chatActivityEnterView = this.a;
        yx1 yx1Var = chatActivityEnterView.H3;
        if (yx1Var != null) {
            PhotoViewer.r0().U1(null, yx1Var, yx1Var.Ma);
            if (obj instanceof TLRPC.Document) {
                ok4.I(chatActivityEnterView.U);
                file = ok4.L((TLRPC.Document) obj);
            } else {
                file = null;
            }
            if (file != null) {
                File file2 = new File(ok4.B(4), file.getName());
                if (!file.exists()) {
                    if (file2.exists()) {
                        file = file2;
                    } else {
                        return;
                    }
                }
                ArrayList arrayList = new ArrayList();
                a27 a27Var = new a27(0, file.getAbsolutePath(), 0, false, 0, 0);
                a27Var.a = null;
                a27Var.b = true;
                arrayList.add(a27Var);
                PhotoViewer.r0().p1(arrayList, 0, 12, false, new s12(this, obj, obj2, a27Var), chatActivityEnterView.H3);
            }
        }
    }

    @Override
    public final int f() {
        int threadMessageId;
        threadMessageId = this.a.getThreadMessageId();
        return threadMessageId;
    }

    @Override
    public final void g(jrc jrcVar) {
        ChatActivityEnterView chatActivityEnterView = this.a;
        e eVar = chatActivityEnterView.H3;
        if (eVar == null) {
            eVar = LaunchActivity.R();
        }
        e eVar2 = eVar;
        if (eVar2 != null) {
            chatActivityEnterView.S3 = new t12(this, chatActivityEnterView.getContext(), eVar2, jrcVar, chatActivityEnterView.N4);
            a22 a22Var = chatActivityEnterView.R3;
            if (a22Var != null) {
                a22Var.l(true);
            }
            eVar2.showDialog(chatActivityEnterView.S3);
        }
    }

    @Override
    public final boolean h() {
        ChatActivityEnterView chatActivityEnterView = this.a;
        if (chatActivityEnterView.I3 == hwc.h(chatActivityEnterView.U).e()) {
            return true;
        }
        return false;
    }

    @Override
    public final void i(TLRPC.StickerSetCovered stickerSetCovered) {
        ChatActivityEnterView chatActivityEnterView = this.a;
        x57.e0(chatActivityEnterView.U).j2(chatActivityEnterView.G3, stickerSetCovered, 0, chatActivityEnterView.H3, false, false);
    }

    @Override
    public final void j(int i) {
        boolean z;
        float f = ChatActivityEnterView.s9;
        ChatActivityEnterView chatActivityEnterView = this.a;
        chatActivityEnterView.f2(i, true);
        if (i != 0) {
            if (i == 1) {
                z = true;
            } else {
                z = false;
            }
            chatActivityEnterView.g2(true, true, false, z);
        }
        if (chatActivityEnterView.q4 && chatActivityEnterView.J2 == 2) {
            chatActivityEnterView.S();
        }
    }

    @Override
    public final boolean k() {
        return true;
    }

    @Override
    public final boolean l() {
        ChatActivityEnterView chatActivityEnterView = this.a;
        TextView textView = chatActivityEnterView.P8;
        if (textView == null) {
            textView = chatActivityEnterView.I0;
        }
        if (textView == null || textView.length() == 0) {
            return false;
        }
        textView.dispatchKeyEvent(new KeyEvent(0, 67));
        return true;
    }

    @Override
    public final void m(String str) {
        ChatActivityEnterView chatActivityEnterView = this.a;
        EditText editText = chatActivityEnterView.P8;
        if (editText == null) {
            editText = chatActivityEnterView.I0;
        }
        if (editText == null) {
            return;
        }
        int selectionEnd = editText.getSelectionEnd();
        if (selectionEnd < 0) {
            selectionEnd = 0;
        }
        try {
            try {
                chatActivityEnterView.K3 = (byte) 2;
                CharSequence m = u24.m(str, editText.getPaint().getFontMetricsInt(), false, null, 0);
                editText.setText(editText.getText().insert(selectionEnd, m));
                int length = selectionEnd + m.length();
                editText.setSelection(length, length);
            } catch (Exception e) {
                tk4.g(e, true);
            }
        } finally {
            chatActivityEnterView.K3 = (byte) 0;
        }
    }

    @Override
    public final void n() {
        Activity activity;
        ChatActivityEnterView chatActivityEnterView = this.a;
        yx1 yx1Var = chatActivityEnterView.H3;
        if (yx1Var != null && (activity = chatActivityEnterView.G3) != null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, chatActivityEnterView.N4, activity);
            String M0 = xo6.M0(2131751991, null);
            ef efVar = alertDialog$Builder.a;
            efVar.V = M0;
            efVar.X = xo6.M0(2131751992, null);
            alertDialog$Builder.j(xo6.M0(2131752022, null), new af1(this, (byte) 14));
            alertDialog$Builder.g(xo6.M0(2131752532, null), null);
            yx1Var.showDialog(efVar);
        }
    }

    @Override
    public final float o() {
        return this.a.A0;
    }

    @Override
    public final void p() {
        e eVar = this.a.H3;
        if (eVar == null) {
            eVar = LaunchActivity.R();
        }
        eVar.showDialog(new z19(eVar, 11, false));
    }

    @Override
    public final void q(TLRPC.StickerSetCovered stickerSetCovered) {
        ChatActivityEnterView chatActivityEnterView = this.a;
        x57.e0(chatActivityEnterView.U).j2(chatActivityEnterView.G3, stickerSetCovered, 2, chatActivityEnterView.H3, false, false);
    }

    @Override
    public final void r(int i) {
        boolean z;
        ChatActivityEnterView chatActivityEnterView = this.a;
        chatActivityEnterView.R3.w();
        a22 a22Var = chatActivityEnterView.R3;
        if (i == 3) {
            z = true;
        } else {
            z = false;
        }
        a22Var.v1(z);
        chatActivityEnterView.post(chatActivityEnterView.k4);
    }

    @Override
    public final void s(ArrayList arrayList) {
        yx1 yx1Var = this.a.H3;
        if (yx1Var != null) {
            yx1Var.presentFragment(new StickersActivity(5, arrayList));
        }
    }

    @Override
    public final void t() {
        this.a.invalidate();
    }

    @Override
    public final void u(View view, Object obj, String str, Object obj2, boolean z, int i, int i2) {
        B(view, obj, str, obj2, z, i, i2, null, false);
    }

    @Override
    public final void v() {
        yx1 yx1Var = this.a.H3;
        if (yx1Var != null) {
            yx1Var.presentFragment(new StickersActivity(0, null));
        }
    }

    @Override
    public final void w(long j, TLRPC.Document document, String str, boolean z) {
        ChatActivityEnterView chatActivityEnterView = this.a;
        t04 t04Var = chatActivityEnterView.P8;
        if (t04Var == null) {
            t04Var = chatActivityEnterView.I0;
        }
        cn.g3(new rv0(this, t04Var, str, document, j, z));
    }

    @Override
    public final void x(View view, TLRPC.Document document, String str, Object obj, bi7 bi7Var, boolean z, int i) {
        ChatActivityEnterView chatActivityEnterView = this.a;
        h22 h22Var = chatActivityEnterView.J0;
        if (!chatActivityEnterView.o9) {
            t12 t12Var = chatActivityEnterView.S3;
            if (t12Var != null) {
                t12Var.dismiss();
                chatActivityEnterView.S3 = null;
            }
            if (chatActivityEnterView.K0 > 0 && !d()) {
                a22 a22Var = chatActivityEnterView.R3;
                if (a22Var != null) {
                    if (view == null) {
                        view = h22Var;
                    }
                    a22Var.N0(view, ((p5b) h22Var.c).getText(), true);
                    return;
                }
                return;
            }
            if (chatActivityEnterView.r4) {
                if (chatActivityEnterView.J2 != 0) {
                    chatActivityEnterView.f2(0, true);
                    q12 q12Var = chatActivityEnterView.Y0;
                    long j = -1;
                    if (document != null) {
                        int i2 = 0;
                        while (true) {
                            if (i2 >= document.attributes.size()) {
                                break;
                            }
                            TLRPC.DocumentAttribute documentAttribute = document.attributes.get(i2);
                            if (documentAttribute instanceof TLRPC.TL_documentAttributeSticker) {
                                TLRPC.InputStickerSet inputStickerSet = documentAttribute.stickerset;
                                if (!(inputStickerSet instanceof TLRPC.TL_inputStickerSetEmpty)) {
                                    j = inputStickerSet.id;
                                }
                            } else {
                                i2++;
                            }
                        }
                    }
                    q12Var.q(j, true);
                    chatActivityEnterView.Y0.z();
                }
                chatActivityEnterView.g2(false, true, false, true);
            }
            chatActivityEnterView.e(document, str, obj, bi7Var, false, z, i, 0);
            if (km3.B(chatActivityEnterView.I3) && fi7.E3(document, false)) {
                pq7.v1(chatActivityEnterView.V.a).J4(obj, document);
            }
        }
    }

    @Override
    public final void y(long j) {
        ChatActivityEnterView chatActivityEnterView = this.a;
        yx1 yx1Var = chatActivityEnterView.H3;
        if (yx1Var != null) {
            if (cn.S1()) {
                chatActivityEnterView.Q0(false);
            }
            yp5 yp5Var = new yp5(j);
            yp5Var.q0(chatActivityEnterView.V2);
            yx1Var.presentFragment(yp5Var);
        }
    }

    @Override
    public final boolean z() {
        if (this.a.J2 != 0) {
            return true;
        }
        return false;
    }
}

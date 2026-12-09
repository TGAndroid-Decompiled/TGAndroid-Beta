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
public final class b02 implements b44 {
    public final ChatActivityEnterView a;

    public b02(ChatActivityEnterView chatActivityEnterView) {
        this.a = chatActivityEnterView;
    }

    @Override
    public final boolean A() {
        return this.a.o4;
    }

    public final void B(View view, Object obj, String str, Object obj2, boolean z, int i, int i2, hu6 hu6Var, boolean z2) {
        m02 m02Var;
        ChatActivityEnterView chatActivityEnterView = this.a;
        m02 m02Var2 = chatActivityEnterView.G0;
        kw1 kw1Var = chatActivityEnterView.E3;
        zv1 zv1Var = chatActivityEnterView.K3;
        if (zv1Var != null && kw1Var != null && zv1Var.f) {
            kw1Var.vc();
        } else if (c() && i == 0) {
            dk.I(chatActivityEnterView.D3, kw1Var.a(), new yz1(this, view, obj, str, obj2, hu6Var, z2), chatActivityEnterView.K4);
        } else if (chatActivityEnterView.H0 > 0 && !c()) {
            i02 i02Var = chatActivityEnterView.O3;
            if (i02Var != null) {
                if (view != null) {
                    m02Var = view;
                } else {
                    m02Var = m02Var2;
                }
                i02Var.d1(m02Var, ((qua) m02Var2.c).getText(), true);
            }
        } else {
            dk.X(chatActivityEnterView.R, chatActivityEnterView.F3, 1, new zx1(this, obj, hu6Var, z, i, i2, z2, str, obj2));
        }
    }

    @Override
    public final long a() {
        return this.a.F3;
    }

    @Override
    public final boolean b() {
        kw1 kw1Var = this.a.E3;
        if (kw1Var != null && kw1Var.M4()) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean c() {
        kw1 kw1Var = this.a.E3;
        if (kw1Var != null && kw1Var.W7()) {
            return true;
        }
        return false;
    }

    @Override
    public final void d(TLRPC.StickerSet stickerSet, TLRPC.InputStickerSet inputStickerSet, boolean z) {
        ChatActivityEnterView chatActivityEnterView = this.a;
        a02 a02Var = chatActivityEnterView.P3;
        if (a02Var != null && !a02Var.I) {
            a02Var.j1.b(stickerSet, inputStickerSet);
            return;
        }
        e eVar = chatActivityEnterView.E3;
        if (eVar == null) {
            eVar = LaunchActivity.Q();
        }
        e eVar2 = eVar;
        if (eVar2 != null && chatActivityEnterView.D3 != null) {
            if (stickerSet != null) {
                inputStickerSet = new TLRPC.TL_inputStickerSetID();
                inputStickerSet.access_hash = stickerSet.access_hash;
                inputStickerSet.id = stickerSet.id;
            }
            fdb fdbVar = new fdb(chatActivityEnterView.D3, eVar2, inputStickerSet, null, chatActivityEnterView, chatActivityEnterView.K4);
            eVar2.showDialog(fdbVar);
            if (z) {
                fdbVar.C0();
            }
        }
    }

    @Override
    public final void e(Object obj, Object obj2) {
        File file;
        ChatActivityEnterView chatActivityEnterView = this.a;
        kw1 kw1Var = chatActivityEnterView.E3;
        if (kw1Var != null) {
            PhotoViewer.r0().T1(null, kw1Var, kw1Var.Da);
            if (obj instanceof TLRPC.Document) {
                hf4.H(chatActivityEnterView.R);
                file = hf4.K((TLRPC.Document) obj);
            } else {
                file = null;
            }
            if (file != null) {
                File file2 = new File(hf4.A(4), file.getName());
                if (!file.exists()) {
                    if (file2.exists()) {
                        file = file2;
                    } else {
                        return;
                    }
                }
                ArrayList arrayList = new ArrayList();
                hu6 hu6Var = new hu6(0, file.getAbsolutePath(), 0, false, 0, 0);
                hu6Var.a = null;
                hu6Var.b = true;
                arrayList.add(hu6Var);
                PhotoViewer.r0().o1(arrayList, 0, 12, false, new zz1(this, obj, obj2, hu6Var), chatActivityEnterView.E3);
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
    public final void g(pec pecVar) {
        ChatActivityEnterView chatActivityEnterView = this.a;
        e eVar = chatActivityEnterView.E3;
        if (eVar == null) {
            eVar = LaunchActivity.Q();
        }
        e eVar2 = eVar;
        if (eVar2 != null) {
            chatActivityEnterView.P3 = new a02(this, chatActivityEnterView.getContext(), eVar2, pecVar, chatActivityEnterView.K4);
            i02 i02Var = chatActivityEnterView.O3;
            if (i02Var != null) {
                i02Var.o(true);
            }
            eVar2.showDialog(chatActivityEnterView.P3);
        }
    }

    @Override
    public final boolean h() {
        ChatActivityEnterView chatActivityEnterView = this.a;
        if (chatActivityEnterView.F3 == njc.h(chatActivityEnterView.R).e()) {
            return true;
        }
        return false;
    }

    @Override
    public final void i(TLRPC.StickerSetCovered stickerSetCovered) {
        ChatActivityEnterView chatActivityEnterView = this.a;
        dy6.d0(chatActivityEnterView.R).i2(chatActivityEnterView.D3, stickerSetCovered, 0, chatActivityEnterView.E3, false, false);
    }

    @Override
    public final void j(int i) {
        boolean z;
        int i2 = ChatActivityEnterView.W7;
        ChatActivityEnterView chatActivityEnterView = this.a;
        chatActivityEnterView.Y1(i, true);
        if (i != 0) {
            if (i == 1) {
                z = true;
            } else {
                z = false;
            }
            chatActivityEnterView.Z1(true, true, false, z);
        }
        if (chatActivityEnterView.n4 && chatActivityEnterView.G2 == 2) {
            chatActivityEnterView.R();
        }
    }

    @Override
    public final boolean k() {
        return true;
    }

    @Override
    public final boolean l() {
        ChatActivityEnterView chatActivityEnterView = this.a;
        TextView textView = chatActivityEnterView.v7;
        if (textView == null) {
            textView = chatActivityEnterView.F0;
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
        EditText editText = chatActivityEnterView.v7;
        if (editText == null) {
            editText = chatActivityEnterView.F0;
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
                chatActivityEnterView.H3 = (byte) 2;
                CharSequence m = dy3.m(str, editText.getPaint().getFontMetricsInt(), false, null, 0);
                editText.setText(editText.getText().insert(selectionEnd, m));
                int length = selectionEnd + m.length();
                editText.setSelection(length, length);
            } catch (Exception e) {
                mf4.g(e, true);
            }
        } finally {
            chatActivityEnterView.H3 = (byte) 0;
        }
    }

    @Override
    public final void n() {
        Activity activity;
        ChatActivityEnterView chatActivityEnterView = this.a;
        kw1 kw1Var = chatActivityEnterView.E3;
        if (kw1Var != null && (activity = chatActivityEnterView.D3) != null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, chatActivityEnterView.K4, activity);
            String M0 = kh6.M0(2131752026, null);
            de deVar = alertDialog$Builder.a;
            deVar.S = M0;
            deVar.U = kh6.M0(2131752027, null);
            alertDialog$Builder.j(kh6.M0(2131752057, null), new cf1(this, (byte) 13));
            alertDialog$Builder.g(kh6.M0(2131752563, null), null);
            kw1Var.showDialog(deVar);
        }
    }

    @Override
    public final float o() {
        return this.a.x0;
    }

    @Override
    public final void p() {
        e eVar = this.a.E3;
        if (eVar == null) {
            eVar = LaunchActivity.Q();
        }
        eVar.showDialog(new ys8(eVar, 11, false));
    }

    @Override
    public final void q(TLRPC.StickerSetCovered stickerSetCovered) {
        ChatActivityEnterView chatActivityEnterView = this.a;
        dy6.d0(chatActivityEnterView.R).i2(chatActivityEnterView.D3, stickerSetCovered, 2, chatActivityEnterView.E3, false, false);
    }

    @Override
    public final void r(int i) {
        boolean z;
        ChatActivityEnterView chatActivityEnterView = this.a;
        chatActivityEnterView.O3.A();
        i02 i02Var = chatActivityEnterView.O3;
        if (i == 3) {
            z = true;
        } else {
            z = false;
        }
        i02Var.P1(z);
        chatActivityEnterView.post(chatActivityEnterView.h4);
    }

    @Override
    public final void s(ArrayList arrayList) {
        kw1 kw1Var = this.a.E3;
        if (kw1Var != null) {
            kw1Var.presentFragment(new StickersActivity(5, arrayList));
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
        kw1 kw1Var = this.a.E3;
        if (kw1Var != null) {
            kw1Var.presentFragment(new StickersActivity(0, null));
        }
    }

    @Override
    public final void w(long j, TLRPC.Document document, String str, boolean z) {
        ChatActivityEnterView chatActivityEnterView = this.a;
        jw3 jw3Var = chatActivityEnterView.v7;
        if (jw3Var == null) {
            jw3Var = chatActivityEnterView.F0;
        }
        bm.f3(new du0(this, jw3Var, str, document, j, z));
    }

    @Override
    public final void x(View view, TLRPC.Document document, String str, Object obj, la7 la7Var, boolean z, int i) {
        ChatActivityEnterView chatActivityEnterView = this.a;
        m02 m02Var = chatActivityEnterView.G0;
        if (!chatActivityEnterView.S7) {
            a02 a02Var = chatActivityEnterView.P3;
            if (a02Var != null) {
                a02Var.dismiss();
                chatActivityEnterView.P3 = null;
            }
            if (chatActivityEnterView.H0 > 0 && !c()) {
                i02 i02Var = chatActivityEnterView.O3;
                if (i02Var != null) {
                    if (view == null) {
                        view = m02Var;
                    }
                    i02Var.d1(view, ((qua) m02Var.c).getText(), true);
                    return;
                }
                return;
            }
            if (chatActivityEnterView.o4) {
                if (chatActivityEnterView.G2 != 0) {
                    chatActivityEnterView.Y1(0, true);
                    xz1 xz1Var = chatActivityEnterView.V0;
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
                    xz1Var.q(j, true);
                    chatActivityEnterView.V0.z();
                }
                chatActivityEnterView.Z1(false, true, false, true);
            }
            chatActivityEnterView.e(document, str, obj, la7Var, false, z, i, 0);
            if (gi3.B(chatActivityEnterView.F3) && pa7.t3(document, false)) {
                xi7.s1(chatActivityEnterView.S.a).F4(obj, document);
            }
        }
    }

    @Override
    public final void y(long j) {
        ChatActivityEnterView chatActivityEnterView = this.a;
        kw1 kw1Var = chatActivityEnterView.E3;
        if (kw1Var != null) {
            if (bm.R1()) {
                chatActivityEnterView.M0(false);
            }
            aj5 aj5Var = new aj5(j);
            aj5Var.j0(chatActivityEnterView.S2);
            kw1Var.presentFragment(aj5Var);
        }
    }

    @Override
    public final boolean z() {
        if (this.a.G2 != 0) {
            return true;
        }
        return false;
    }
}

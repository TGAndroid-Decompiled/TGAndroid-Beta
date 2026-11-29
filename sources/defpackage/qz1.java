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
public final class qz1 implements u24 {
    public final ChatActivityEnterView a;

    public qz1(ChatActivityEnterView chatActivityEnterView) {
        this.a = chatActivityEnterView;
    }

    @Override
    public final boolean A() {
        return this.a.o4;
    }

    public final void B(View view, Object obj, String str, Object obj2, boolean z, int i, int i2, lq6 lq6Var, boolean z2) {
        b02 b02Var;
        ChatActivityEnterView chatActivityEnterView = this.a;
        b02 b02Var2 = chatActivityEnterView.G0;
        zv1 zv1Var = chatActivityEnterView.E3;
        ov1 ov1Var = chatActivityEnterView.K3;
        if (ov1Var != null && zv1Var != null && ov1Var.f) {
            zv1Var.vc();
        } else if (c() && i == 0) {
            jk.J(chatActivityEnterView.D3, zv1Var.a(), new nz1(this, view, obj, str, obj2, lq6Var, z2), chatActivityEnterView.K4);
        } else if (chatActivityEnterView.H0 > 0 && !c()) {
            xz1 xz1Var = chatActivityEnterView.O3;
            if (xz1Var != null) {
                if (view != null) {
                    b02Var = view;
                } else {
                    b02Var = b02Var2;
                }
                xz1Var.a1(b02Var, ((yoa) b02Var2.c).getText(), true);
            }
        } else {
            jk.X(chatActivityEnterView.R, chatActivityEnterView.F3, 1, new nw1(this, obj, lq6Var, z, i, i2, z2, str, obj2));
        }
    }

    @Override
    public final long a() {
        return this.a.F3;
    }

    @Override
    public final boolean b() {
        zv1 zv1Var = this.a.E3;
        if (zv1Var != null && zv1Var.M4()) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean c() {
        zv1 zv1Var = this.a.E3;
        if (zv1Var != null && zv1Var.X7()) {
            return true;
        }
        return false;
    }

    @Override
    public final void d(TLRPC.StickerSet stickerSet, TLRPC.InputStickerSet inputStickerSet, boolean z) {
        ChatActivityEnterView chatActivityEnterView = this.a;
        pz1 pz1Var = chatActivityEnterView.P3;
        if (pz1Var != null && !pz1Var.J) {
            pz1Var.n1.b(stickerSet, inputStickerSet);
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
            p7b p7bVar = new p7b(chatActivityEnterView.D3, eVar2, inputStickerSet, null, chatActivityEnterView, chatActivityEnterView.K4);
            eVar2.showDialog(p7bVar);
            if (z) {
                p7bVar.I0();
            }
        }
    }

    @Override
    public final void e(Object obj, Object obj2) {
        File file;
        ChatActivityEnterView chatActivityEnterView = this.a;
        zv1 zv1Var = chatActivityEnterView.E3;
        if (zv1Var != null) {
            PhotoViewer.r0().T1(null, zv1Var, zv1Var.Ca);
            if (obj instanceof TLRPC.Document) {
                ad4.G(chatActivityEnterView.R);
                file = ad4.I((TLRPC.Document) obj);
            } else {
                file = null;
            }
            if (file != null) {
                File file2 = new File(ad4.z(4), file.getName());
                if (!file.exists()) {
                    if (file2.exists()) {
                        file = file2;
                    } else {
                        return;
                    }
                }
                ArrayList arrayList = new ArrayList();
                lq6 lq6Var = new lq6(0, file.getAbsolutePath(), 0, false, 0, 0);
                lq6Var.a = null;
                lq6Var.b = true;
                arrayList.add(lq6Var);
                PhotoViewer.r0().o1(arrayList, 0, 12, false, new oz1(this, obj, obj2, lq6Var), chatActivityEnterView.E3);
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
    public final void g(e9c e9cVar) {
        ChatActivityEnterView chatActivityEnterView = this.a;
        e eVar = chatActivityEnterView.E3;
        if (eVar == null) {
            eVar = LaunchActivity.Q();
        }
        e eVar2 = eVar;
        if (eVar2 != null) {
            chatActivityEnterView.P3 = new pz1(this, chatActivityEnterView.getContext(), eVar2, e9cVar, chatActivityEnterView.K4);
            xz1 xz1Var = chatActivityEnterView.O3;
            if (xz1Var != null) {
                xz1Var.p(true);
            }
            eVar2.showDialog(chatActivityEnterView.P3);
        }
    }

    @Override
    public final boolean h() {
        ChatActivityEnterView chatActivityEnterView = this.a;
        if (chatActivityEnterView.F3 == aec.h(chatActivityEnterView.R).e()) {
            return true;
        }
        return false;
    }

    @Override
    public final void i(TLRPC.StickerSetCovered stickerSetCovered) {
        ChatActivityEnterView chatActivityEnterView = this.a;
        iu6.d0(chatActivityEnterView.R).i2(chatActivityEnterView.D3, stickerSetCovered, 0, chatActivityEnterView.E3, false, false);
    }

    @Override
    public final void j(int i) {
        boolean z;
        int i2 = ChatActivityEnterView.f8;
        ChatActivityEnterView chatActivityEnterView = this.a;
        chatActivityEnterView.b2(i, true);
        if (i != 0) {
            if (i == 1) {
                z = true;
            } else {
                z = false;
            }
            chatActivityEnterView.c2(true, true, false, z);
        }
        if (chatActivityEnterView.n4 && chatActivityEnterView.G2 == 2) {
            chatActivityEnterView.Q();
        }
    }

    @Override
    public final boolean k() {
        return true;
    }

    @Override
    public final boolean l() {
        ChatActivityEnterView chatActivityEnterView = this.a;
        TextView textView = chatActivityEnterView.E7;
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
        EditText editText = chatActivityEnterView.E7;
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
                CharSequence m = uw3.m(str, editText.getPaint().getFontMetricsInt(), false, null, 0);
                editText.setText(editText.getText().insert(selectionEnd, m));
                int length = selectionEnd + m.length();
                editText.setSelection(length, length);
            } catch (Exception e) {
                fd4.g(e, true);
            }
        } finally {
            chatActivityEnterView.H3 = (byte) 0;
        }
    }

    @Override
    public final void n() {
        Activity activity;
        ChatActivityEnterView chatActivityEnterView = this.a;
        zv1 zv1Var = chatActivityEnterView.E3;
        if (zv1Var != null && (activity = chatActivityEnterView.D3) != null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, chatActivityEnterView.K4, activity);
            String M0 = nd6.M0(2131752001, null);
            ie ieVar = alertDialog$Builder.a;
            ieVar.S = M0;
            ieVar.U = nd6.M0(2131752002, null);
            alertDialog$Builder.j(nd6.M0(2131752032, null), new yc1(this, (byte) 15));
            alertDialog$Builder.g(nd6.M0(2131752538, null), null);
            zv1Var.showDialog(ieVar);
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
        eVar.showDialog(new jn8(eVar, 11, false));
    }

    @Override
    public final void q(TLRPC.StickerSetCovered stickerSetCovered) {
        ChatActivityEnterView chatActivityEnterView = this.a;
        iu6.d0(chatActivityEnterView.R).i2(chatActivityEnterView.D3, stickerSetCovered, 2, chatActivityEnterView.E3, false, false);
    }

    @Override
    public final void r(int i) {
        boolean z;
        ChatActivityEnterView chatActivityEnterView = this.a;
        chatActivityEnterView.O3.B();
        xz1 xz1Var = chatActivityEnterView.O3;
        if (i == 3) {
            z = true;
        } else {
            z = false;
        }
        xz1Var.E1(z);
        chatActivityEnterView.post(chatActivityEnterView.h4);
    }

    @Override
    public final void s(ArrayList arrayList) {
        zv1 zv1Var = this.a.E3;
        if (zv1Var != null) {
            zv1Var.presentFragment(new StickersActivity(5, arrayList));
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
        zv1 zv1Var = this.a.E3;
        if (zv1Var != null) {
            zv1Var.presentFragment(new StickersActivity(0, null));
        }
    }

    @Override
    public final void w(long j, TLRPC.Document document, String str, boolean z) {
        ChatActivityEnterView chatActivityEnterView = this.a;
        gv3 gv3Var = chatActivityEnterView.E7;
        if (gv3Var == null) {
            gv3Var = chatActivityEnterView.F0;
        }
        hm.c3(new vt0(this, gv3Var, str, document, j, z));
    }

    @Override
    public final void x(View view, TLRPC.Document document, String str, Object obj, o67 o67Var, boolean z, int i) {
        ChatActivityEnterView chatActivityEnterView = this.a;
        b02 b02Var = chatActivityEnterView.G0;
        if (!chatActivityEnterView.b8) {
            pz1 pz1Var = chatActivityEnterView.P3;
            if (pz1Var != null) {
                pz1Var.dismiss();
                chatActivityEnterView.P3 = null;
            }
            if (chatActivityEnterView.H0 > 0 && !c()) {
                xz1 xz1Var = chatActivityEnterView.O3;
                if (xz1Var != null) {
                    if (view == null) {
                        view = b02Var;
                    }
                    xz1Var.a1(view, ((yoa) b02Var.c).getText(), true);
                    return;
                }
                return;
            }
            if (chatActivityEnterView.o4) {
                if (chatActivityEnterView.G2 != 0) {
                    chatActivityEnterView.b2(0, true);
                    mz1 mz1Var = chatActivityEnterView.V0;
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
                    mz1Var.q(j, true);
                    chatActivityEnterView.V0.y();
                }
                chatActivityEnterView.c2(false, true, false, true);
            }
            chatActivityEnterView.e(document, str, obj, o67Var, false, z, i, 0);
            if (fh3.B(chatActivityEnterView.F3) && s67.s3(document, false)) {
                ye7.t1(chatActivityEnterView.S.a).F4(obj, document);
            }
        }
    }

    @Override
    public final void y(long j) {
        ChatActivityEnterView chatActivityEnterView = this.a;
        zv1 zv1Var = chatActivityEnterView.E3;
        if (zv1Var != null) {
            if (hm.O1()) {
                chatActivityEnterView.N0(false);
            }
            gf5 gf5Var = new gf5(j);
            gf5Var.j0(chatActivityEnterView.S2);
            zv1Var.presentFragment(gf5Var);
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

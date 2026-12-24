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
public final class qz1 implements o44 {
    public final ChatActivityEnterView a;

    public qz1(ChatActivityEnterView chatActivityEnterView) {
        this.a = chatActivityEnterView;
    }

    @Override
    public final boolean A() {
        return this.a.o4;
    }

    public final void B(View view, Object obj, String str, Object obj2, boolean z, int i, int i2, xv6 xv6Var, boolean z2) {
        c02 c02Var;
        ChatActivityEnterView chatActivityEnterView = this.a;
        c02 c02Var2 = chatActivityEnterView.G0;
        zv1 zv1Var = chatActivityEnterView.E3;
        ov1 ov1Var = chatActivityEnterView.K3;
        if (ov1Var != null && zv1Var != null && ov1Var.f) {
            zv1Var.wc();
        } else if (c() && i == 0) {
            dk.I(chatActivityEnterView.D3, zv1Var.a(), new nz1(this, view, obj, str, obj2, xv6Var, z2), chatActivityEnterView.K4);
        } else if (chatActivityEnterView.H0 > 0 && !c()) {
            xz1 xz1Var = chatActivityEnterView.O3;
            if (xz1Var != null) {
                if (view != null) {
                    c02Var = view;
                } else {
                    c02Var = c02Var2;
                }
                xz1Var.N0(c02Var, ((xxa) c02Var2.c).getText(), true);
            }
        } else {
            dk.X(chatActivityEnterView.R, chatActivityEnterView.F3, 1, new nw1(this, obj, xv6Var, z, i, i2, z2, str, obj2));
        }
    }

    @Override
    public final long a() {
        return this.a.F3;
    }

    @Override
    public final boolean b() {
        zv1 zv1Var = this.a.E3;
        if (zv1Var != null && zv1Var.L4()) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean c() {
        zv1 zv1Var = this.a.E3;
        if (zv1Var != null && zv1Var.U7()) {
            return true;
        }
        return false;
    }

    @Override
    public final void d(TLRPC.StickerSet stickerSet, TLRPC.InputStickerSet inputStickerSet, boolean z) {
        ChatActivityEnterView chatActivityEnterView = this.a;
        pz1 pz1Var = chatActivityEnterView.P3;
        if (pz1Var != null && !pz1Var.I) {
            pz1Var.j1.b(stickerSet, inputStickerSet);
            return;
        }
        e eVar = chatActivityEnterView.E3;
        if (eVar == null) {
            eVar = LaunchActivity.R();
        }
        e eVar2 = eVar;
        if (eVar2 != null && chatActivityEnterView.D3 != null) {
            if (stickerSet != null) {
                inputStickerSet = new TLRPC.TL_inputStickerSetID();
                inputStickerSet.access_hash = stickerSet.access_hash;
                inputStickerSet.id = stickerSet.id;
            }
            ngb ngbVar = new ngb(chatActivityEnterView.D3, eVar2, inputStickerSet, null, chatActivityEnterView, chatActivityEnterView.K4);
            eVar2.showDialog(ngbVar);
            if (z) {
                ngbVar.D0();
            }
        }
    }

    @Override
    public final void e(Object obj, Object obj2) {
        File file;
        ChatActivityEnterView chatActivityEnterView = this.a;
        zv1 zv1Var = chatActivityEnterView.E3;
        if (zv1Var != null) {
            PhotoViewer.s0().U1(null, zv1Var, zv1Var.Ia);
            if (obj instanceof TLRPC.Document) {
                uf4.I(chatActivityEnterView.R);
                file = uf4.L((TLRPC.Document) obj);
            } else {
                file = null;
            }
            if (file != null) {
                File file2 = new File(uf4.B(4), file.getName());
                if (!file.exists()) {
                    if (file2.exists()) {
                        file = file2;
                    } else {
                        return;
                    }
                }
                ArrayList arrayList = new ArrayList();
                xv6 xv6Var = new xv6(0, file.getAbsolutePath(), 0, false, 0, 0);
                xv6Var.a = null;
                xv6Var.b = true;
                arrayList.add(xv6Var);
                PhotoViewer.s0().p1(arrayList, 0, 12, false, new oz1(this, obj, obj2, xv6Var), chatActivityEnterView.E3);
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
    public final void g(djc djcVar) {
        ChatActivityEnterView chatActivityEnterView = this.a;
        e eVar = chatActivityEnterView.E3;
        if (eVar == null) {
            eVar = LaunchActivity.R();
        }
        e eVar2 = eVar;
        if (eVar2 != null) {
            chatActivityEnterView.P3 = new pz1(this, chatActivityEnterView.getContext(), eVar2, djcVar, chatActivityEnterView.K4);
            xz1 xz1Var = chatActivityEnterView.O3;
            if (xz1Var != null) {
                xz1Var.n(true);
            }
            eVar2.showDialog(chatActivityEnterView.P3);
        }
    }

    @Override
    public final boolean h() {
        ChatActivityEnterView chatActivityEnterView = this.a;
        if (chatActivityEnterView.F3 == znc.h(chatActivityEnterView.R).e()) {
            return true;
        }
        return false;
    }

    @Override
    public final void i(TLRPC.StickerSetCovered stickerSetCovered) {
        ChatActivityEnterView chatActivityEnterView = this.a;
        uz6.e0(chatActivityEnterView.R).j2(chatActivityEnterView.D3, stickerSetCovered, 0, chatActivityEnterView.E3, false, false);
    }

    @Override
    public final void j(int i) {
        boolean z;
        int i2 = ChatActivityEnterView.V7;
        ChatActivityEnterView chatActivityEnterView = this.a;
        chatActivityEnterView.Z1(i, true);
        if (i != 0) {
            if (i == 1) {
                z = true;
            } else {
                z = false;
            }
            chatActivityEnterView.a2(true, true, false, z);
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
        TextView textView = chatActivityEnterView.u7;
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
        EditText editText = chatActivityEnterView.u7;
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
                CharSequence m = sy3.m(str, editText.getPaint().getFontMetricsInt(), false, null, 0);
                editText.setText(editText.getText().insert(selectionEnd, m));
                int length = selectionEnd + m.length();
                editText.setSelection(length, length);
            } catch (Exception e) {
                zf4.g(e, true);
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
            String M0 = wi6.M0(2131752024, null);
            de deVar = alertDialog$Builder.a;
            deVar.S = M0;
            deVar.U = wi6.M0(2131752025, null);
            alertDialog$Builder.j(wi6.M0(2131752055, null), new bf1(this, (byte) 12));
            alertDialog$Builder.g(wi6.M0(2131752564, null), null);
            zv1Var.showDialog(deVar);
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
            eVar = LaunchActivity.R();
        }
        eVar.showDialog(new lv8(eVar, 11, false));
    }

    @Override
    public final void q(TLRPC.StickerSetCovered stickerSetCovered) {
        ChatActivityEnterView chatActivityEnterView = this.a;
        uz6.e0(chatActivityEnterView.R).j2(chatActivityEnterView.D3, stickerSetCovered, 2, chatActivityEnterView.E3, false, false);
    }

    @Override
    public final void r(int i) {
        boolean z;
        ChatActivityEnterView chatActivityEnterView = this.a;
        chatActivityEnterView.O3.y();
        xz1 xz1Var = chatActivityEnterView.O3;
        if (i == 3) {
            z = true;
        } else {
            z = false;
        }
        xz1Var.n1(z);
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
        zw3 zw3Var = chatActivityEnterView.u7;
        if (zw3Var == null) {
            zw3Var = chatActivityEnterView.F0;
        }
        bm.g3(new zt0(this, zw3Var, str, document, j, z));
    }

    @Override
    public final void x(View view, TLRPC.Document document, String str, Object obj, bc7 bc7Var, boolean z, int i) {
        ChatActivityEnterView chatActivityEnterView = this.a;
        c02 c02Var = chatActivityEnterView.G0;
        if (!chatActivityEnterView.R7) {
            pz1 pz1Var = chatActivityEnterView.P3;
            if (pz1Var != null) {
                pz1Var.dismiss();
                chatActivityEnterView.P3 = null;
            }
            if (chatActivityEnterView.H0 > 0 && !c()) {
                xz1 xz1Var = chatActivityEnterView.O3;
                if (xz1Var != null) {
                    if (view == null) {
                        view = c02Var;
                    }
                    xz1Var.N0(view, ((xxa) c02Var.c).getText(), true);
                    return;
                }
                return;
            }
            if (chatActivityEnterView.o4) {
                if (chatActivityEnterView.G2 != 0) {
                    chatActivityEnterView.Z1(0, true);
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
                    chatActivityEnterView.V0.z();
                }
                chatActivityEnterView.a2(false, true, false, true);
            }
            chatActivityEnterView.e(document, str, obj, bc7Var, false, z, i, 0);
            if (qi3.B(chatActivityEnterView.F3) && fc7.C3(document, false)) {
                pk7.u1(chatActivityEnterView.S.a).H4(obj, document);
            }
        }
    }

    @Override
    public final void y(long j) {
        ChatActivityEnterView chatActivityEnterView = this.a;
        zv1 zv1Var = chatActivityEnterView.E3;
        if (zv1Var != null) {
            if (bm.S1()) {
                chatActivityEnterView.N0(false);
            }
            kk5 kk5Var = new kk5(j);
            kk5Var.j0(chatActivityEnterView.S2);
            zv1Var.presentFragment(kk5Var);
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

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
public final class sz1 implements s34 {
    public final ChatActivityEnterView a;

    public sz1(ChatActivityEnterView chatActivityEnterView) {
        this.a = chatActivityEnterView;
    }

    @Override
    public final boolean A() {
        return this.a.o4;
    }

    public final void B(View view, Object obj, String str, Object obj2, boolean z, int i, int i2, ls6 ls6Var, boolean z2) {
        d02 d02Var;
        ChatActivityEnterView chatActivityEnterView = this.a;
        d02 d02Var2 = chatActivityEnterView.G0;
        bw1 bw1Var = chatActivityEnterView.E3;
        qv1 qv1Var = chatActivityEnterView.K3;
        if (qv1Var != null && bw1Var != null && qv1Var.f) {
            bw1Var.uc();
        } else if (c() && i == 0) {
            qj.I(chatActivityEnterView.D3, bw1Var.a(), new pz1(this, view, obj, str, obj2, ls6Var, z2), chatActivityEnterView.K4);
        } else if (chatActivityEnterView.H0 > 0 && !c()) {
            zz1 zz1Var = chatActivityEnterView.O3;
            if (zz1Var != null) {
                if (view != null) {
                    d02Var = view;
                } else {
                    d02Var = d02Var2;
                }
                zz1Var.a1(d02Var, ((ura) d02Var2.c).getText(), true);
            }
        } else {
            qj.X(chatActivityEnterView.R, chatActivityEnterView.F3, 1, new px1(this, obj, ls6Var, z, i, i2, z2, str, obj2));
        }
    }

    @Override
    public final long a() {
        return this.a.F3;
    }

    @Override
    public final boolean b() {
        bw1 bw1Var = this.a.E3;
        if (bw1Var != null && bw1Var.M4()) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean c() {
        bw1 bw1Var = this.a.E3;
        if (bw1Var != null && bw1Var.W7()) {
            return true;
        }
        return false;
    }

    @Override
    public final void d(TLRPC.StickerSet stickerSet, TLRPC.InputStickerSet inputStickerSet, boolean z) {
        ChatActivityEnterView chatActivityEnterView = this.a;
        rz1 rz1Var = chatActivityEnterView.P3;
        if (rz1Var != null && !rz1Var.I) {
            rz1Var.j1.b(stickerSet, inputStickerSet);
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
            nab nabVar = new nab(chatActivityEnterView.D3, eVar2, inputStickerSet, null, chatActivityEnterView, chatActivityEnterView.K4);
            eVar2.showDialog(nabVar);
            if (z) {
                nabVar.C0();
            }
        }
    }

    @Override
    public final void e(Object obj, Object obj2) {
        File file;
        ChatActivityEnterView chatActivityEnterView = this.a;
        bw1 bw1Var = chatActivityEnterView.E3;
        if (bw1Var != null) {
            PhotoViewer.r0().T1(null, bw1Var, bw1Var.Da);
            if (obj instanceof TLRPC.Document) {
                qe4.H(chatActivityEnterView.R);
                file = qe4.J((TLRPC.Document) obj);
            } else {
                file = null;
            }
            if (file != null) {
                File file2 = new File(qe4.A(4), file.getName());
                if (!file.exists()) {
                    if (file2.exists()) {
                        file = file2;
                    } else {
                        return;
                    }
                }
                ArrayList arrayList = new ArrayList();
                ls6 ls6Var = new ls6(0, file.getAbsolutePath(), 0, false, 0, 0);
                ls6Var.a = null;
                ls6Var.b = true;
                arrayList.add(ls6Var);
                PhotoViewer.r0().o1(arrayList, 0, 12, false, new qz1(this, obj, obj2, ls6Var), chatActivityEnterView.E3);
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
    public final void g(bcc bccVar) {
        ChatActivityEnterView chatActivityEnterView = this.a;
        e eVar = chatActivityEnterView.E3;
        if (eVar == null) {
            eVar = LaunchActivity.Q();
        }
        e eVar2 = eVar;
        if (eVar2 != null) {
            chatActivityEnterView.P3 = new rz1(this, chatActivityEnterView.getContext(), eVar2, bccVar, chatActivityEnterView.K4);
            zz1 zz1Var = chatActivityEnterView.O3;
            if (zz1Var != null) {
                zz1Var.o(true);
            }
            eVar2.showDialog(chatActivityEnterView.P3);
        }
    }

    @Override
    public final boolean h() {
        ChatActivityEnterView chatActivityEnterView = this.a;
        if (chatActivityEnterView.F3 == ygc.h(chatActivityEnterView.R).e()) {
            return true;
        }
        return false;
    }

    @Override
    public final void i(TLRPC.StickerSetCovered stickerSetCovered) {
        ChatActivityEnterView chatActivityEnterView = this.a;
        hw6.d0(chatActivityEnterView.R).i2(chatActivityEnterView.D3, stickerSetCovered, 0, chatActivityEnterView.E3, false, false);
    }

    @Override
    public final void j(int i) {
        boolean z;
        int i2 = ChatActivityEnterView.Y7;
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
        TextView textView = chatActivityEnterView.x7;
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
        EditText editText = chatActivityEnterView.x7;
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
                CharSequence m = sx3.m(str, editText.getPaint().getFontMetricsInt(), false, null, 0);
                editText.setText(editText.getText().insert(selectionEnd, m));
                int length = selectionEnd + m.length();
                editText.setSelection(length, length);
            } catch (Exception e) {
                ve4.g(e, true);
            }
        } finally {
            chatActivityEnterView.H3 = (byte) 0;
        }
    }

    @Override
    public final void n() {
        Activity activity;
        ChatActivityEnterView chatActivityEnterView = this.a;
        bw1 bw1Var = chatActivityEnterView.E3;
        if (bw1Var != null && (activity = chatActivityEnterView.D3) != null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, chatActivityEnterView.K4, activity);
            String M0 = pf6.M0(2131752025, null);
            pd pdVar = alertDialog$Builder.a;
            pdVar.S = M0;
            pdVar.U = pf6.M0(2131752026, null);
            alertDialog$Builder.j(pf6.M0(2131752056, null), new re1(this, (byte) 13));
            alertDialog$Builder.g(pf6.M0(2131752562, null), null);
            bw1Var.showDialog(pdVar);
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
        eVar.showDialog(new dq8(eVar, 11, false));
    }

    @Override
    public final void q(TLRPC.StickerSetCovered stickerSetCovered) {
        ChatActivityEnterView chatActivityEnterView = this.a;
        hw6.d0(chatActivityEnterView.R).i2(chatActivityEnterView.D3, stickerSetCovered, 2, chatActivityEnterView.E3, false, false);
    }

    @Override
    public final void r(int i) {
        boolean z;
        ChatActivityEnterView chatActivityEnterView = this.a;
        chatActivityEnterView.O3.B();
        zz1 zz1Var = chatActivityEnterView.O3;
        if (i == 3) {
            z = true;
        } else {
            z = false;
        }
        zz1Var.E1(z);
        chatActivityEnterView.post(chatActivityEnterView.h4);
    }

    @Override
    public final void s(ArrayList arrayList) {
        bw1 bw1Var = this.a.E3;
        if (bw1Var != null) {
            bw1Var.presentFragment(new StickersActivity(5, arrayList));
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
        bw1 bw1Var = this.a.E3;
        if (bw1Var != null) {
            bw1Var.presentFragment(new StickersActivity(0, null));
        }
    }

    @Override
    public final void w(long j, TLRPC.Document document, String str, boolean z) {
        ChatActivityEnterView chatActivityEnterView = this.a;
        zv3 zv3Var = chatActivityEnterView.x7;
        if (zv3Var == null) {
            zv3Var = chatActivityEnterView.F0;
        }
        ol.d3(new st0(this, zv3Var, str, document, j, z));
    }

    @Override
    public final void x(View view, TLRPC.Document document, String str, Object obj, p87 p87Var, boolean z, int i) {
        ChatActivityEnterView chatActivityEnterView = this.a;
        d02 d02Var = chatActivityEnterView.G0;
        if (!chatActivityEnterView.U7) {
            rz1 rz1Var = chatActivityEnterView.P3;
            if (rz1Var != null) {
                rz1Var.dismiss();
                chatActivityEnterView.P3 = null;
            }
            if (chatActivityEnterView.H0 > 0 && !c()) {
                zz1 zz1Var = chatActivityEnterView.O3;
                if (zz1Var != null) {
                    if (view == null) {
                        view = d02Var;
                    }
                    zz1Var.a1(view, ((ura) d02Var.c).getText(), true);
                    return;
                }
                return;
            }
            if (chatActivityEnterView.o4) {
                if (chatActivityEnterView.G2 != 0) {
                    chatActivityEnterView.Z1(0, true);
                    oz1 oz1Var = chatActivityEnterView.V0;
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
                    oz1Var.q(j, true);
                    chatActivityEnterView.V0.y();
                }
                chatActivityEnterView.a2(false, true, false, true);
            }
            chatActivityEnterView.e(document, str, obj, p87Var, false, z, i, 0);
            if (uh3.B(chatActivityEnterView.F3) && t87.s3(document, false)) {
                zg7.s1(chatActivityEnterView.S.a).D4(obj, document);
            }
        }
    }

    @Override
    public final void y(long j) {
        ChatActivityEnterView chatActivityEnterView = this.a;
        bw1 bw1Var = chatActivityEnterView.E3;
        if (bw1Var != null) {
            if (ol.P1()) {
                chatActivityEnterView.N0(false);
            }
            hh5 hh5Var = new hh5(j);
            hh5Var.j0(chatActivityEnterView.S2);
            bw1Var.presentFragment(hh5Var);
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

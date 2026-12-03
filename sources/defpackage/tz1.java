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
public final class tz1 implements t34 {
    public final ChatActivityEnterView a;

    public tz1(ChatActivityEnterView chatActivityEnterView) {
        this.a = chatActivityEnterView;
    }

    @Override
    public final boolean A() {
        return this.a.o4;
    }

    public final void B(View view, Object obj, String str, Object obj2, boolean z, int i, int i2, ms6 ms6Var, boolean z2) {
        e02 e02Var;
        ChatActivityEnterView chatActivityEnterView = this.a;
        e02 e02Var2 = chatActivityEnterView.G0;
        cw1 cw1Var = chatActivityEnterView.E3;
        rv1 rv1Var = chatActivityEnterView.K3;
        if (rv1Var != null && cw1Var != null && rv1Var.f) {
            cw1Var.tc();
        } else if (c() && i == 0) {
            rj.I(chatActivityEnterView.D3, cw1Var.a(), new qz1(this, view, obj, str, obj2, ms6Var, z2), chatActivityEnterView.K4);
        } else if (chatActivityEnterView.H0 > 0 && !c()) {
            a02 a02Var = chatActivityEnterView.O3;
            if (a02Var != null) {
                if (view != null) {
                    e02Var = view;
                } else {
                    e02Var = e02Var2;
                }
                a02Var.a1(e02Var, ((ura) e02Var2.c).getText(), true);
            }
        } else {
            rj.X(chatActivityEnterView.R, chatActivityEnterView.F3, 1, new qx1(this, obj, ms6Var, z, i, i2, z2, str, obj2));
        }
    }

    @Override
    public final long a() {
        return this.a.F3;
    }

    @Override
    public final boolean b() {
        cw1 cw1Var = this.a.E3;
        if (cw1Var != null && cw1Var.M4()) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean c() {
        cw1 cw1Var = this.a.E3;
        if (cw1Var != null && cw1Var.W7()) {
            return true;
        }
        return false;
    }

    @Override
    public final void d(TLRPC.StickerSet stickerSet, TLRPC.InputStickerSet inputStickerSet, boolean z) {
        ChatActivityEnterView chatActivityEnterView = this.a;
        sz1 sz1Var = chatActivityEnterView.P3;
        if (sz1Var != null && !sz1Var.I) {
            sz1Var.j1.b(stickerSet, inputStickerSet);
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
        cw1 cw1Var = chatActivityEnterView.E3;
        if (cw1Var != null) {
            PhotoViewer.r0().T1(null, cw1Var, cw1Var.Da);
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
                ms6 ms6Var = new ms6(0, file.getAbsolutePath(), 0, false, 0, 0);
                ms6Var.a = null;
                ms6Var.b = true;
                arrayList.add(ms6Var);
                PhotoViewer.r0().o1(arrayList, 0, 12, false, new rz1(this, obj, obj2, ms6Var), chatActivityEnterView.E3);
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
            chatActivityEnterView.P3 = new sz1(this, chatActivityEnterView.getContext(), eVar2, bccVar, chatActivityEnterView.K4);
            a02 a02Var = chatActivityEnterView.O3;
            if (a02Var != null) {
                a02Var.o(true);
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
        iw6.d0(chatActivityEnterView.R).i2(chatActivityEnterView.D3, stickerSetCovered, 0, chatActivityEnterView.E3, false, false);
    }

    @Override
    public final void j(int i) {
        boolean z;
        int i2 = ChatActivityEnterView.Y7;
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
                CharSequence m = tx3.m(str, editText.getPaint().getFontMetricsInt(), false, null, 0);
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
        cw1 cw1Var = chatActivityEnterView.E3;
        if (cw1Var != null && (activity = chatActivityEnterView.D3) != null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, chatActivityEnterView.K4, activity);
            String M0 = qf6.M0(2131752025, null);
            qd qdVar = alertDialog$Builder.a;
            qdVar.S = M0;
            qdVar.U = qf6.M0(2131752026, null);
            alertDialog$Builder.j(qf6.M0(2131752056, null), new se1(this, (byte) 13));
            alertDialog$Builder.g(qf6.M0(2131752562, null), null);
            cw1Var.showDialog(qdVar);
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
        iw6.d0(chatActivityEnterView.R).i2(chatActivityEnterView.D3, stickerSetCovered, 2, chatActivityEnterView.E3, false, false);
    }

    @Override
    public final void r(int i) {
        boolean z;
        ChatActivityEnterView chatActivityEnterView = this.a;
        chatActivityEnterView.O3.B();
        a02 a02Var = chatActivityEnterView.O3;
        if (i == 3) {
            z = true;
        } else {
            z = false;
        }
        a02Var.E1(z);
        chatActivityEnterView.post(chatActivityEnterView.h4);
    }

    @Override
    public final void s(ArrayList arrayList) {
        cw1 cw1Var = this.a.E3;
        if (cw1Var != null) {
            cw1Var.presentFragment(new StickersActivity(5, arrayList));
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
        cw1 cw1Var = this.a.E3;
        if (cw1Var != null) {
            cw1Var.presentFragment(new StickersActivity(0, null));
        }
    }

    @Override
    public final void w(long j, TLRPC.Document document, String str, boolean z) {
        ChatActivityEnterView chatActivityEnterView = this.a;
        aw3 aw3Var = chatActivityEnterView.x7;
        if (aw3Var == null) {
            aw3Var = chatActivityEnterView.F0;
        }
        pl.e3(new tt0(this, aw3Var, str, document, j, z));
    }

    @Override
    public final void x(View view, TLRPC.Document document, String str, Object obj, q87 q87Var, boolean z, int i) {
        ChatActivityEnterView chatActivityEnterView = this.a;
        e02 e02Var = chatActivityEnterView.G0;
        if (!chatActivityEnterView.U7) {
            sz1 sz1Var = chatActivityEnterView.P3;
            if (sz1Var != null) {
                sz1Var.dismiss();
                chatActivityEnterView.P3 = null;
            }
            if (chatActivityEnterView.H0 > 0 && !c()) {
                a02 a02Var = chatActivityEnterView.O3;
                if (a02Var != null) {
                    if (view == null) {
                        view = e02Var;
                    }
                    a02Var.a1(view, ((ura) e02Var.c).getText(), true);
                    return;
                }
                return;
            }
            if (chatActivityEnterView.o4) {
                if (chatActivityEnterView.G2 != 0) {
                    chatActivityEnterView.Y1(0, true);
                    pz1 pz1Var = chatActivityEnterView.V0;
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
                    pz1Var.q(j, true);
                    chatActivityEnterView.V0.y();
                }
                chatActivityEnterView.Z1(false, true, false, true);
            }
            chatActivityEnterView.e(document, str, obj, q87Var, false, z, i, 0);
            if (vh3.B(chatActivityEnterView.F3) && u87.t3(document, false)) {
                ah7.s1(chatActivityEnterView.S.a).F4(obj, document);
            }
        }
    }

    @Override
    public final void y(long j) {
        ChatActivityEnterView chatActivityEnterView = this.a;
        cw1 cw1Var = chatActivityEnterView.E3;
        if (cw1Var != null) {
            if (pl.Q1()) {
                chatActivityEnterView.M0(false);
            }
            ih5 ih5Var = new ih5(j);
            ih5Var.j0(chatActivityEnterView.S2);
            cw1Var.presentFragment(ih5Var);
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

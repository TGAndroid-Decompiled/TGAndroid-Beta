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
public final class fz1 implements x24 {
    public final ChatActivityEnterView a;

    public fz1(ChatActivityEnterView chatActivityEnterView) {
        this.a = chatActivityEnterView;
    }

    @Override
    public final boolean A() {
        return this.a.o4;
    }

    public final void B(View view, Object obj, String str, Object obj2, boolean z, int i, int i2, rr6 rr6Var, boolean z2) {
        qz1 qz1Var;
        ChatActivityEnterView chatActivityEnterView = this.a;
        qz1 qz1Var2 = chatActivityEnterView.G0;
        ov1 ov1Var = chatActivityEnterView.E3;
        dv1 dv1Var = chatActivityEnterView.K3;
        if (dv1Var != null && ov1Var != null && dv1Var.f) {
            ov1Var.tc();
        } else if (c() && i == 0) {
            ij.I(chatActivityEnterView.D3, ov1Var.a(), new cz1(this, view, obj, str, obj2, rr6Var, z2), chatActivityEnterView.K4);
        } else if (chatActivityEnterView.H0 > 0 && !c()) {
            mz1 mz1Var = chatActivityEnterView.O3;
            if (mz1Var != null) {
                if (view != null) {
                    qz1Var = view;
                } else {
                    qz1Var = qz1Var2;
                }
                mz1Var.a1(qz1Var, ((era) qz1Var2.c).getText(), true);
            }
        } else {
            ij.X(chatActivityEnterView.R, chatActivityEnterView.F3, 1, new cx1(this, obj, rr6Var, z, i, i2, z2, str, obj2));
        }
    }

    @Override
    public final long a() {
        return this.a.F3;
    }

    @Override
    public final boolean b() {
        ov1 ov1Var = this.a.E3;
        if (ov1Var != null && ov1Var.M4()) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean c() {
        ov1 ov1Var = this.a.E3;
        if (ov1Var != null && ov1Var.W7()) {
            return true;
        }
        return false;
    }

    @Override
    public final void d(TLRPC.StickerSet stickerSet, TLRPC.InputStickerSet inputStickerSet, boolean z) {
        ChatActivityEnterView chatActivityEnterView = this.a;
        ez1 ez1Var = chatActivityEnterView.P3;
        if (ez1Var != null && !ez1Var.I) {
            ez1Var.j1.b(stickerSet, inputStickerSet);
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
            u9b u9bVar = new u9b(chatActivityEnterView.D3, eVar2, inputStickerSet, null, chatActivityEnterView, chatActivityEnterView.K4);
            eVar2.showDialog(u9bVar);
            if (z) {
                u9bVar.C0();
            }
        }
    }

    @Override
    public final void e(Object obj, Object obj2) {
        File file;
        ChatActivityEnterView chatActivityEnterView = this.a;
        ov1 ov1Var = chatActivityEnterView.E3;
        if (ov1Var != null) {
            PhotoViewer.r0().T1(null, ov1Var, ov1Var.Da);
            if (obj instanceof TLRPC.Document) {
                ud4.H(chatActivityEnterView.R);
                file = ud4.J((TLRPC.Document) obj);
            } else {
                file = null;
            }
            if (file != null) {
                File file2 = new File(ud4.A(4), file.getName());
                if (!file.exists()) {
                    if (file2.exists()) {
                        file = file2;
                    } else {
                        return;
                    }
                }
                ArrayList arrayList = new ArrayList();
                rr6 rr6Var = new rr6(0, file.getAbsolutePath(), 0, false, 0, 0);
                rr6Var.a = null;
                rr6Var.b = true;
                arrayList.add(rr6Var);
                PhotoViewer.r0().o1(arrayList, 0, 12, false, new dz1(this, obj, obj2, rr6Var), chatActivityEnterView.E3);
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
    public final void g(ibc ibcVar) {
        ChatActivityEnterView chatActivityEnterView = this.a;
        e eVar = chatActivityEnterView.E3;
        if (eVar == null) {
            eVar = LaunchActivity.Q();
        }
        e eVar2 = eVar;
        if (eVar2 != null) {
            chatActivityEnterView.P3 = new ez1(this, chatActivityEnterView.getContext(), eVar2, ibcVar, chatActivityEnterView.K4);
            mz1 mz1Var = chatActivityEnterView.O3;
            if (mz1Var != null) {
                mz1Var.p(true);
            }
            eVar2.showDialog(chatActivityEnterView.P3);
        }
    }

    @Override
    public final boolean h() {
        ChatActivityEnterView chatActivityEnterView = this.a;
        if (chatActivityEnterView.F3 == dgc.h(chatActivityEnterView.R).e()) {
            return true;
        }
        return false;
    }

    @Override
    public final void i(TLRPC.StickerSetCovered stickerSetCovered) {
        ChatActivityEnterView chatActivityEnterView = this.a;
        nv6.d0(chatActivityEnterView.R).i2(chatActivityEnterView.D3, stickerSetCovered, 0, chatActivityEnterView.E3, false, false);
    }

    @Override
    public final void j(int i) {
        boolean z;
        int i2 = ChatActivityEnterView.X7;
        ChatActivityEnterView chatActivityEnterView = this.a;
        chatActivityEnterView.Z1(i, true);
        if (i != 0) {
            if (i == 1) {
                z = true;
            } else {
                z = false;
            }
            chatActivityEnterView.b2(true, true, false, z);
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
        TextView textView = chatActivityEnterView.w7;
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
        EditText editText = chatActivityEnterView.w7;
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
                CharSequence m = yw3.m(str, editText.getPaint().getFontMetricsInt(), false, null, 0);
                editText.setText(editText.getText().insert(selectionEnd, m));
                int length = selectionEnd + m.length();
                editText.setSelection(length, length);
            } catch (Exception e) {
                zd4.g(e, true);
            }
        } finally {
            chatActivityEnterView.H3 = (byte) 0;
        }
    }

    @Override
    public final void n() {
        Activity activity;
        ChatActivityEnterView chatActivityEnterView = this.a;
        ov1 ov1Var = chatActivityEnterView.E3;
        if (ov1Var != null && (activity = chatActivityEnterView.D3) != null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, chatActivityEnterView.K4, activity);
            String M0 = ue6.M0(2131752025, null);
            hd hdVar = alertDialog$Builder.a;
            hdVar.S = M0;
            hdVar.U = ue6.M0(2131752026, null);
            alertDialog$Builder.j(ue6.M0(2131752056, null), new fe1(this, (byte) 13));
            alertDialog$Builder.g(ue6.M0(2131752562, null), null);
            ov1Var.showDialog(hdVar);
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
        eVar.showDialog(new op8(eVar, 11, false));
    }

    @Override
    public final void q(TLRPC.StickerSetCovered stickerSetCovered) {
        ChatActivityEnterView chatActivityEnterView = this.a;
        nv6.d0(chatActivityEnterView.R).i2(chatActivityEnterView.D3, stickerSetCovered, 2, chatActivityEnterView.E3, false, false);
    }

    @Override
    public final void r(int i) {
        boolean z;
        ChatActivityEnterView chatActivityEnterView = this.a;
        chatActivityEnterView.O3.B();
        mz1 mz1Var = chatActivityEnterView.O3;
        if (i == 3) {
            z = true;
        } else {
            z = false;
        }
        mz1Var.E1(z);
        chatActivityEnterView.post(chatActivityEnterView.h4);
    }

    @Override
    public final void s(ArrayList arrayList) {
        ov1 ov1Var = this.a.E3;
        if (ov1Var != null) {
            ov1Var.presentFragment(new StickersActivity(5, arrayList));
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
        ov1 ov1Var = this.a.E3;
        if (ov1Var != null) {
            ov1Var.presentFragment(new StickersActivity(0, null));
        }
    }

    @Override
    public final void w(long j, TLRPC.Document document, String str, boolean z) {
        ChatActivityEnterView chatActivityEnterView = this.a;
        fv3 fv3Var = chatActivityEnterView.w7;
        if (fv3Var == null) {
            fv3Var = chatActivityEnterView.F0;
        }
        gl.d3(new gt0(this, fv3Var, str, document, j, z));
    }

    @Override
    public final void x(View view, TLRPC.Document document, String str, Object obj, v77 v77Var, boolean z, int i) {
        ChatActivityEnterView chatActivityEnterView = this.a;
        qz1 qz1Var = chatActivityEnterView.G0;
        if (!chatActivityEnterView.T7) {
            ez1 ez1Var = chatActivityEnterView.P3;
            if (ez1Var != null) {
                ez1Var.dismiss();
                chatActivityEnterView.P3 = null;
            }
            if (chatActivityEnterView.H0 > 0 && !c()) {
                mz1 mz1Var = chatActivityEnterView.O3;
                if (mz1Var != null) {
                    if (view == null) {
                        view = qz1Var;
                    }
                    mz1Var.a1(view, ((era) qz1Var.c).getText(), true);
                    return;
                }
                return;
            }
            if (chatActivityEnterView.o4) {
                if (chatActivityEnterView.G2 != 0) {
                    chatActivityEnterView.Z1(0, true);
                    bz1 bz1Var = chatActivityEnterView.V0;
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
                    bz1Var.q(j, true);
                    chatActivityEnterView.V0.z();
                }
                chatActivityEnterView.b2(false, true, false, true);
            }
            chatActivityEnterView.e(document, str, obj, v77Var, false, z, i, 0);
            if (bh3.B(chatActivityEnterView.F3) && z77.s3(document, false)) {
                fg7.s1(chatActivityEnterView.S.a).E4(obj, document);
            }
        }
    }

    @Override
    public final void y(long j) {
        ChatActivityEnterView chatActivityEnterView = this.a;
        ov1 ov1Var = chatActivityEnterView.E3;
        if (ov1Var != null) {
            if (gl.P1()) {
                chatActivityEnterView.N0(false);
            }
            mg5 mg5Var = new mg5(j);
            mg5Var.j0(chatActivityEnterView.S2);
            ov1Var.presentFragment(mg5Var);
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

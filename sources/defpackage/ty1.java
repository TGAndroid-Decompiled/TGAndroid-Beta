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
public final class ty1 implements b24 {
    public final ChatActivityEnterView a;

    public ty1(ChatActivityEnterView chatActivityEnterView) {
        this.a = chatActivityEnterView;
    }

    @Override
    public final boolean A() {
        return this.a.o4;
    }

    public final void B(View view, Object obj, String str, Object obj2, boolean z, int i, int i2, uq6 uq6Var, boolean z2) {
        fz1 fz1Var;
        ChatActivityEnterView chatActivityEnterView = this.a;
        fz1 fz1Var2 = chatActivityEnterView.G0;
        cv1 cv1Var = chatActivityEnterView.E3;
        ru1 ru1Var = chatActivityEnterView.K3;
        if (ru1Var != null && cv1Var != null && ru1Var.f) {
            cv1Var.tc();
        } else if (c() && i == 0) {
            jj.J(chatActivityEnterView.D3, cv1Var.a(), new qy1(this, view, obj, str, obj2, uq6Var, z2), chatActivityEnterView.K4);
        } else if (chatActivityEnterView.H0 > 0 && !c()) {
            az1 az1Var = chatActivityEnterView.O3;
            if (az1Var != null) {
                if (view != null) {
                    fz1Var = view;
                } else {
                    fz1Var = fz1Var2;
                }
                az1Var.b1(fz1Var, ((xpa) fz1Var2.c).getText(), true);
            }
        } else {
            jj.X(chatActivityEnterView.R, chatActivityEnterView.F3, 1, new qw1(this, obj, uq6Var, z, i, i2, z2, str, obj2));
        }
    }

    @Override
    public final long a() {
        return this.a.F3;
    }

    @Override
    public final boolean b() {
        cv1 cv1Var = this.a.E3;
        if (cv1Var != null && cv1Var.L4()) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean c() {
        cv1 cv1Var = this.a.E3;
        if (cv1Var != null && cv1Var.V7()) {
            return true;
        }
        return false;
    }

    @Override
    public final void d(TLRPC.StickerSet stickerSet, TLRPC.InputStickerSet inputStickerSet, boolean z) {
        ChatActivityEnterView chatActivityEnterView = this.a;
        sy1 sy1Var = chatActivityEnterView.P3;
        if (sy1Var != null && !sy1Var.J) {
            sy1Var.n1.b(stickerSet, inputStickerSet);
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
            p8b p8bVar = new p8b(chatActivityEnterView.D3, eVar2, inputStickerSet, null, chatActivityEnterView, chatActivityEnterView.K4);
            eVar2.showDialog(p8bVar);
            if (z) {
                p8bVar.I0();
            }
        }
    }

    @Override
    public final void e(Object obj, Object obj2) {
        File file;
        ChatActivityEnterView chatActivityEnterView = this.a;
        cv1 cv1Var = chatActivityEnterView.E3;
        if (cv1Var != null) {
            PhotoViewer.r0().T1(null, cv1Var, cv1Var.Da);
            if (obj instanceof TLRPC.Document) {
                zc4.H(chatActivityEnterView.R);
                file = zc4.J((TLRPC.Document) obj);
            } else {
                file = null;
            }
            if (file != null) {
                File file2 = new File(zc4.A(4), file.getName());
                if (!file.exists()) {
                    if (file2.exists()) {
                        file = file2;
                    } else {
                        return;
                    }
                }
                ArrayList arrayList = new ArrayList();
                uq6 uq6Var = new uq6(0, file.getAbsolutePath(), 0, false, 0, 0);
                uq6Var.a = null;
                uq6Var.b = true;
                arrayList.add(uq6Var);
                PhotoViewer.r0().o1(arrayList, 0, 12, false, new ry1(this, obj, obj2, uq6Var), chatActivityEnterView.E3);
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
    public final void g(aac aacVar) {
        ChatActivityEnterView chatActivityEnterView = this.a;
        e eVar = chatActivityEnterView.E3;
        if (eVar == null) {
            eVar = LaunchActivity.Q();
        }
        e eVar2 = eVar;
        if (eVar2 != null) {
            chatActivityEnterView.P3 = new sy1(this, chatActivityEnterView.getContext(), eVar2, aacVar, chatActivityEnterView.K4);
            az1 az1Var = chatActivityEnterView.O3;
            if (az1Var != null) {
                az1Var.p(true);
            }
            eVar2.showDialog(chatActivityEnterView.P3);
        }
    }

    @Override
    public final boolean h() {
        ChatActivityEnterView chatActivityEnterView = this.a;
        if (chatActivityEnterView.F3 == wec.h(chatActivityEnterView.R).e()) {
            return true;
        }
        return false;
    }

    @Override
    public final void i(TLRPC.StickerSetCovered stickerSetCovered) {
        ChatActivityEnterView chatActivityEnterView = this.a;
        qu6.d0(chatActivityEnterView.R).i2(chatActivityEnterView.D3, stickerSetCovered, 0, chatActivityEnterView.E3, false, false);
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
            chatActivityEnterView.a2(true, true, false, z);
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
                CharSequence m = bw3.m(str, editText.getPaint().getFontMetricsInt(), false, null, 0);
                editText.setText(editText.getText().insert(selectionEnd, m));
                int length = selectionEnd + m.length();
                editText.setSelection(length, length);
            } catch (Exception e) {
                ed4.g(e, true);
            }
        } finally {
            chatActivityEnterView.H3 = (byte) 0;
        }
    }

    @Override
    public final void n() {
        Activity activity;
        ChatActivityEnterView chatActivityEnterView = this.a;
        cv1 cv1Var = chatActivityEnterView.E3;
        if (cv1Var != null && (activity = chatActivityEnterView.D3) != null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, chatActivityEnterView.K4, activity);
            String M0 = xd6.M0(2131752025, null);
            id idVar = alertDialog$Builder.a;
            idVar.S = M0;
            idVar.U = xd6.M0(2131752026, null);
            alertDialog$Builder.j(xd6.M0(2131752056, null), new ce1(this, (byte) 12));
            alertDialog$Builder.g(xd6.M0(2131752562, null), null);
            cv1Var.showDialog(idVar);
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
        eVar.showDialog(new io8(eVar, 11, false));
    }

    @Override
    public final void q(TLRPC.StickerSetCovered stickerSetCovered) {
        ChatActivityEnterView chatActivityEnterView = this.a;
        qu6.d0(chatActivityEnterView.R).i2(chatActivityEnterView.D3, stickerSetCovered, 2, chatActivityEnterView.E3, false, false);
    }

    @Override
    public final void r(int i) {
        boolean z;
        ChatActivityEnterView chatActivityEnterView = this.a;
        chatActivityEnterView.O3.C();
        az1 az1Var = chatActivityEnterView.O3;
        if (i == 3) {
            z = true;
        } else {
            z = false;
        }
        az1Var.E1(z);
        chatActivityEnterView.post(chatActivityEnterView.h4);
    }

    @Override
    public final void s(ArrayList arrayList) {
        cv1 cv1Var = this.a.E3;
        if (cv1Var != null) {
            cv1Var.presentFragment(new StickersActivity(5, arrayList));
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
        cv1 cv1Var = this.a.E3;
        if (cv1Var != null) {
            cv1Var.presentFragment(new StickersActivity(0, null));
        }
    }

    @Override
    public final void w(long j, TLRPC.Document document, String str, boolean z) {
        ChatActivityEnterView chatActivityEnterView = this.a;
        lu3 lu3Var = chatActivityEnterView.w7;
        if (lu3Var == null) {
            lu3Var = chatActivityEnterView.F0;
        }
        hl.d3(new us0(this, lu3Var, str, document, j, z));
    }

    @Override
    public final void x(View view, TLRPC.Document document, String str, Object obj, w67 w67Var, boolean z, int i) {
        ChatActivityEnterView chatActivityEnterView = this.a;
        fz1 fz1Var = chatActivityEnterView.G0;
        if (!chatActivityEnterView.T7) {
            sy1 sy1Var = chatActivityEnterView.P3;
            if (sy1Var != null) {
                sy1Var.dismiss();
                chatActivityEnterView.P3 = null;
            }
            if (chatActivityEnterView.H0 > 0 && !c()) {
                az1 az1Var = chatActivityEnterView.O3;
                if (az1Var != null) {
                    if (view == null) {
                        view = fz1Var;
                    }
                    az1Var.b1(view, ((xpa) fz1Var.c).getText(), true);
                    return;
                }
                return;
            }
            if (chatActivityEnterView.o4) {
                if (chatActivityEnterView.G2 != 0) {
                    chatActivityEnterView.Z1(0, true);
                    py1 py1Var = chatActivityEnterView.V0;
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
                    py1Var.q(j, true);
                    chatActivityEnterView.V0.y();
                }
                chatActivityEnterView.a2(false, true, false, true);
            }
            chatActivityEnterView.e(document, str, obj, w67Var, false, z, i, 0);
            if (ig3.B(chatActivityEnterView.F3) && a77.s3(document, false)) {
                ef7.s1(chatActivityEnterView.S.a).E4(obj, document);
            }
        }
    }

    @Override
    public final void y(long j) {
        ChatActivityEnterView chatActivityEnterView = this.a;
        cv1 cv1Var = chatActivityEnterView.E3;
        if (cv1Var != null) {
            if (hl.P1()) {
                chatActivityEnterView.N0(false);
            }
            pf5 pf5Var = new pf5(j);
            pf5Var.i0(chatActivityEnterView.S2);
            cv1Var.presentFragment(pf5Var);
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

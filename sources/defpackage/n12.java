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
public final class n12 implements k84 {
    public final ChatActivityEnterView a;

    public n12(ChatActivityEnterView chatActivityEnterView) {
        this.a = chatActivityEnterView;
    }

    @Override
    public final boolean A() {
        return this.a.r4;
    }

    public final void B(View view, Object obj, String str, Object obj2, boolean z, int i, int i2, t17 t17Var, boolean z2) {
        a22 a22Var;
        ChatActivityEnterView chatActivityEnterView = this.a;
        a22 a22Var2 = chatActivityEnterView.J0;
        rx1 rx1Var = chatActivityEnterView.H3;
        gx1 gx1Var = chatActivityEnterView.N3;
        if (gx1Var != null && rx1Var != null && gx1Var.f) {
            rx1Var.Jc();
        } else if (d() && i == 0) {
            dl.I(chatActivityEnterView.G3, rx1Var.a(), new k12(this, view, obj, str, obj2, t17Var, z2), chatActivityEnterView.N4);
        } else if (chatActivityEnterView.K0 > 0 && !d()) {
            t12 t12Var = chatActivityEnterView.R3;
            if (t12Var != null) {
                if (view != null) {
                    a22Var = view;
                } else {
                    a22Var = a22Var2;
                }
                t12Var.J0(a22Var, ((i5b) a22Var2.c).getText(), true);
            }
        } else {
            dl.X(chatActivityEnterView.U, chatActivityEnterView.I3, 1, new hy1(this, obj, t17Var, z, i, i2, z2, str, obj2));
        }
    }

    @Override
    public final long a() {
        return this.a.I3;
    }

    @Override
    public final boolean b() {
        rx1 rx1Var = this.a.H3;
        if (rx1Var != null && rx1Var.T4()) {
            return true;
        }
        return false;
    }

    @Override
    public final void c(TLRPC.StickerSet stickerSet, TLRPC.InputStickerSet inputStickerSet, boolean z) {
        ChatActivityEnterView chatActivityEnterView = this.a;
        m12 m12Var = chatActivityEnterView.S3;
        if (m12Var != null && !m12Var.L) {
            m12Var.m1.b(stickerSet, inputStickerSet);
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
            bob bobVar = new bob(chatActivityEnterView.G3, eVar2, inputStickerSet, null, chatActivityEnterView, chatActivityEnterView.N4);
            eVar2.showDialog(bobVar);
            if (z) {
                bobVar.D0();
            }
        }
    }

    @Override
    public final boolean d() {
        rx1 rx1Var = this.a.H3;
        if (rx1Var != null && rx1Var.f8()) {
            return true;
        }
        return false;
    }

    @Override
    public final void e(Object obj, Object obj2) {
        File file;
        ChatActivityEnterView chatActivityEnterView = this.a;
        rx1 rx1Var = chatActivityEnterView.H3;
        if (rx1Var != null) {
            PhotoViewer.s0().U1(null, rx1Var, rx1Var.Na);
            if (obj instanceof TLRPC.Document) {
                hk4.I(chatActivityEnterView.U);
                file = hk4.L((TLRPC.Document) obj);
            } else {
                file = null;
            }
            if (file != null) {
                File file2 = new File(hk4.B(4), file.getName());
                if (!file.exists()) {
                    if (file2.exists()) {
                        file = file2;
                    } else {
                        return;
                    }
                }
                ArrayList arrayList = new ArrayList();
                t17 t17Var = new t17(0, file.getAbsolutePath(), 0, false, 0, 0);
                t17Var.a = null;
                t17Var.b = true;
                arrayList.add(t17Var);
                PhotoViewer.s0().p1(arrayList, 0, 12, false, new l12(this, obj, obj2, t17Var), chatActivityEnterView.H3);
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
    public final void g(nae naeVar) {
        ChatActivityEnterView chatActivityEnterView = this.a;
        e eVar = chatActivityEnterView.H3;
        if (eVar == null) {
            eVar = LaunchActivity.R();
        }
        e eVar2 = eVar;
        if (eVar2 != null) {
            chatActivityEnterView.S3 = new m12(this, chatActivityEnterView.getContext(), eVar2, naeVar, chatActivityEnterView.N4);
            t12 t12Var = chatActivityEnterView.R3;
            if (t12Var != null) {
                t12Var.k(true);
            }
            eVar2.showDialog(chatActivityEnterView.S3);
        }
    }

    @Override
    public final boolean h() {
        ChatActivityEnterView chatActivityEnterView = this.a;
        if (chatActivityEnterView.I3 == mfe.h(chatActivityEnterView.U).e()) {
            return true;
        }
        return false;
    }

    @Override
    public final void i(TLRPC.StickerSetCovered stickerSetCovered) {
        ChatActivityEnterView chatActivityEnterView = this.a;
        q57.e0(chatActivityEnterView.U).j2(chatActivityEnterView.G3, stickerSetCovered, 0, chatActivityEnterView.H3, false, false);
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
                CharSequence m = p24.m(str, editText.getPaint().getFontMetricsInt(), false, null, 0);
                editText.setText(editText.getText().insert(selectionEnd, m));
                int length = selectionEnd + m.length();
                editText.setSelection(length, length);
            } catch (Exception e) {
                mk4.g(e, true);
            }
        } finally {
            chatActivityEnterView.K3 = (byte) 0;
        }
    }

    @Override
    public final void n() {
        Activity activity;
        ChatActivityEnterView chatActivityEnterView = this.a;
        rx1 rx1Var = chatActivityEnterView.H3;
        if (rx1Var != null && (activity = chatActivityEnterView.G3) != null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, chatActivityEnterView.N4, activity);
            String M0 = qo6.M0(2131751991, null);
            df dfVar = alertDialog$Builder.a;
            dfVar.V = M0;
            dfVar.X = qo6.M0(2131751992, null);
            alertDialog$Builder.j(qo6.M0(2131752022, null), new ue1(this, (byte) 14));
            alertDialog$Builder.g(qo6.M0(2131752532, null), null);
            rx1Var.showDialog(dfVar);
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
        eVar.showDialog(new w19(eVar, 11, false));
    }

    @Override
    public final void q(TLRPC.StickerSetCovered stickerSetCovered) {
        ChatActivityEnterView chatActivityEnterView = this.a;
        q57.e0(chatActivityEnterView.U).j2(chatActivityEnterView.G3, stickerSetCovered, 2, chatActivityEnterView.H3, false, false);
    }

    @Override
    public final void r(int i) {
        boolean z;
        ChatActivityEnterView chatActivityEnterView = this.a;
        chatActivityEnterView.R3.v();
        t12 t12Var = chatActivityEnterView.R3;
        if (i == 3) {
            z = true;
        } else {
            z = false;
        }
        t12Var.o1(z);
        chatActivityEnterView.post(chatActivityEnterView.k4);
    }

    @Override
    public final void s(ArrayList arrayList) {
        rx1 rx1Var = this.a.H3;
        if (rx1Var != null) {
            rx1Var.presentFragment(new StickersActivity(5, arrayList));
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
        rx1 rx1Var = this.a.H3;
        if (rx1Var != null) {
            rx1Var.presentFragment(new StickersActivity(0, null));
        }
    }

    @Override
    public final void w(long j, TLRPC.Document document, String str, boolean z) {
        ChatActivityEnterView chatActivityEnterView = this.a;
        o04 o04Var = chatActivityEnterView.P8;
        if (o04Var == null) {
            o04Var = chatActivityEnterView.I0;
        }
        an.h3(new mv0(this, o04Var, str, document, j, z));
    }

    @Override
    public final void x(View view, TLRPC.Document document, String str, Object obj, rh7 rh7Var, boolean z, int i) {
        ChatActivityEnterView chatActivityEnterView = this.a;
        a22 a22Var = chatActivityEnterView.J0;
        if (!chatActivityEnterView.o9) {
            m12 m12Var = chatActivityEnterView.S3;
            if (m12Var != null) {
                m12Var.dismiss();
                chatActivityEnterView.S3 = null;
            }
            if (chatActivityEnterView.K0 > 0 && !d()) {
                t12 t12Var = chatActivityEnterView.R3;
                if (t12Var != null) {
                    if (view == null) {
                        view = a22Var;
                    }
                    t12Var.J0(view, ((i5b) a22Var.c).getText(), true);
                    return;
                }
                return;
            }
            if (chatActivityEnterView.r4) {
                if (chatActivityEnterView.J2 != 0) {
                    chatActivityEnterView.f2(0, true);
                    j12 j12Var = chatActivityEnterView.Y0;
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
                    j12Var.q(j, true);
                    chatActivityEnterView.Y0.y();
                }
                chatActivityEnterView.g2(false, true, false, true);
            }
            chatActivityEnterView.e(document, str, obj, rh7Var, false, z, i, 0);
            if (dm3.B(chatActivityEnterView.I3) && vh7.E3(document, false)) {
                kq7.w1(chatActivityEnterView.V.a).L4(obj, document);
            }
        }
    }

    @Override
    public final void y(long j) {
        ChatActivityEnterView chatActivityEnterView = this.a;
        rx1 rx1Var = chatActivityEnterView.H3;
        if (rx1Var != null) {
            if (an.S1()) {
                chatActivityEnterView.Q0(false);
            }
            pp5 pp5Var = new pp5(j);
            pp5Var.r0(chatActivityEnterView.V2);
            rx1Var.presentFragment(pp5Var);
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

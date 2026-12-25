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
public final class s12 implements o84 {
    public final ChatActivityEnterView a;

    public s12(ChatActivityEnterView chatActivityEnterView) {
        this.a = chatActivityEnterView;
    }

    @Override
    public final boolean A() {
        return this.a.r4;
    }

    public final void B(View view, Object obj, String str, Object obj2, boolean z, int i, int i2, l17 l17Var, boolean z2) {
        f22 f22Var;
        ChatActivityEnterView chatActivityEnterView = this.a;
        f22 f22Var2 = chatActivityEnterView.J0;
        wx1 wx1Var = chatActivityEnterView.H3;
        lx1 lx1Var = chatActivityEnterView.N3;
        if (lx1Var != null && wx1Var != null && lx1Var.f) {
            wx1Var.Gc();
        } else if (d() && i == 0) {
            el.I(chatActivityEnterView.G3, wx1Var.a(), new p12(this, view, obj, str, obj2, l17Var, z2), chatActivityEnterView.N4);
        } else if (chatActivityEnterView.K0 > 0 && !d()) {
            y12 y12Var = chatActivityEnterView.R3;
            if (y12Var != null) {
                if (view != null) {
                    f22Var = view;
                } else {
                    f22Var = f22Var2;
                }
                y12Var.M0(f22Var, ((q4b) f22Var2.c).getText(), true);
            }
        } else {
            el.X(chatActivityEnterView.U, chatActivityEnterView.I3, 1, new my1(this, obj, l17Var, z, i, i2, z2, str, obj2));
        }
    }

    @Override
    public final long a() {
        return this.a.I3;
    }

    @Override
    public final boolean b() {
        wx1 wx1Var = this.a.H3;
        if (wx1Var != null && wx1Var.S4()) {
            return true;
        }
        return false;
    }

    @Override
    public final void c(TLRPC.StickerSet stickerSet, TLRPC.InputStickerSet inputStickerSet, boolean z) {
        ChatActivityEnterView chatActivityEnterView = this.a;
        r12 r12Var = chatActivityEnterView.S3;
        if (r12Var != null && !r12Var.L) {
            r12Var.m1.b(stickerSet, inputStickerSet);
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
            jnb jnbVar = new jnb(chatActivityEnterView.G3, eVar2, inputStickerSet, null, chatActivityEnterView, chatActivityEnterView.N4);
            eVar2.showDialog(jnbVar);
            if (z) {
                jnbVar.D0();
            }
        }
    }

    @Override
    public final boolean d() {
        wx1 wx1Var = this.a.H3;
        if (wx1Var != null && wx1Var.c8()) {
            return true;
        }
        return false;
    }

    @Override
    public final void e(Object obj, Object obj2) {
        File file;
        ChatActivityEnterView chatActivityEnterView = this.a;
        wx1 wx1Var = chatActivityEnterView.H3;
        if (wx1Var != null) {
            PhotoViewer.r0().U1(null, wx1Var, wx1Var.Ma);
            if (obj instanceof TLRPC.Document) {
                mk4.I(chatActivityEnterView.U);
                file = mk4.L((TLRPC.Document) obj);
            } else {
                file = null;
            }
            if (file != null) {
                File file2 = new File(mk4.B(4), file.getName());
                if (!file.exists()) {
                    if (file2.exists()) {
                        file = file2;
                    } else {
                        return;
                    }
                }
                ArrayList arrayList = new ArrayList();
                l17 l17Var = new l17(0, file.getAbsolutePath(), 0, false, 0, 0);
                l17Var.a = null;
                l17Var.b = true;
                arrayList.add(l17Var);
                PhotoViewer.r0().p1(arrayList, 0, 12, false, new q12(this, obj, obj2, l17Var), chatActivityEnterView.H3);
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
    public final void g(aqc aqcVar) {
        ChatActivityEnterView chatActivityEnterView = this.a;
        e eVar = chatActivityEnterView.H3;
        if (eVar == null) {
            eVar = LaunchActivity.R();
        }
        e eVar2 = eVar;
        if (eVar2 != null) {
            chatActivityEnterView.S3 = new r12(this, chatActivityEnterView.getContext(), eVar2, aqcVar, chatActivityEnterView.N4);
            y12 y12Var = chatActivityEnterView.R3;
            if (y12Var != null) {
                y12Var.l(true);
            }
            eVar2.showDialog(chatActivityEnterView.S3);
        }
    }

    @Override
    public final boolean h() {
        ChatActivityEnterView chatActivityEnterView = this.a;
        if (chatActivityEnterView.I3 == yuc.h(chatActivityEnterView.U).e()) {
            return true;
        }
        return false;
    }

    @Override
    public final void i(TLRPC.StickerSetCovered stickerSetCovered) {
        ChatActivityEnterView chatActivityEnterView = this.a;
        i57.e0(chatActivityEnterView.U).j2(chatActivityEnterView.G3, stickerSetCovered, 0, chatActivityEnterView.H3, false, false);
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
                CharSequence m = s24.m(str, editText.getPaint().getFontMetricsInt(), false, null, 0);
                editText.setText(editText.getText().insert(selectionEnd, m));
                int length = selectionEnd + m.length();
                editText.setSelection(length, length);
            } catch (Exception e) {
                rk4.g(e, true);
            }
        } finally {
            chatActivityEnterView.K3 = (byte) 0;
        }
    }

    @Override
    public final void n() {
        Activity activity;
        ChatActivityEnterView chatActivityEnterView = this.a;
        wx1 wx1Var = chatActivityEnterView.H3;
        if (wx1Var != null && (activity = chatActivityEnterView.G3) != null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, chatActivityEnterView.N4, activity);
            String M0 = uo6.M0(2131751991, null);
            ef efVar = alertDialog$Builder.a;
            efVar.V = M0;
            efVar.X = uo6.M0(2131751992, null);
            alertDialog$Builder.j(uo6.M0(2131752022, null), new ye1(this, (byte) 14));
            alertDialog$Builder.g(uo6.M0(2131752532, null), null);
            wx1Var.showDialog(efVar);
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
        eVar.showDialog(new a19(eVar, 11, false));
    }

    @Override
    public final void q(TLRPC.StickerSetCovered stickerSetCovered) {
        ChatActivityEnterView chatActivityEnterView = this.a;
        i57.e0(chatActivityEnterView.U).j2(chatActivityEnterView.G3, stickerSetCovered, 2, chatActivityEnterView.H3, false, false);
    }

    @Override
    public final void r(int i) {
        boolean z;
        ChatActivityEnterView chatActivityEnterView = this.a;
        chatActivityEnterView.R3.w();
        y12 y12Var = chatActivityEnterView.R3;
        if (i == 3) {
            z = true;
        } else {
            z = false;
        }
        y12Var.u1(z);
        chatActivityEnterView.post(chatActivityEnterView.k4);
    }

    @Override
    public final void s(ArrayList arrayList) {
        wx1 wx1Var = this.a.H3;
        if (wx1Var != null) {
            wx1Var.presentFragment(new StickersActivity(5, arrayList));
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
        wx1 wx1Var = this.a.H3;
        if (wx1Var != null) {
            wx1Var.presentFragment(new StickersActivity(0, null));
        }
    }

    @Override
    public final void w(long j, TLRPC.Document document, String str, boolean z) {
        ChatActivityEnterView chatActivityEnterView = this.a;
        r04 r04Var = chatActivityEnterView.P8;
        if (r04Var == null) {
            r04Var = chatActivityEnterView.I0;
        }
        cn.g3(new qv0(this, r04Var, str, document, j, z));
    }

    @Override
    public final void x(View view, TLRPC.Document document, String str, Object obj, mh7 mh7Var, boolean z, int i) {
        ChatActivityEnterView chatActivityEnterView = this.a;
        f22 f22Var = chatActivityEnterView.J0;
        if (!chatActivityEnterView.o9) {
            r12 r12Var = chatActivityEnterView.S3;
            if (r12Var != null) {
                r12Var.dismiss();
                chatActivityEnterView.S3 = null;
            }
            if (chatActivityEnterView.K0 > 0 && !d()) {
                y12 y12Var = chatActivityEnterView.R3;
                if (y12Var != null) {
                    if (view == null) {
                        view = f22Var;
                    }
                    y12Var.M0(view, ((q4b) f22Var.c).getText(), true);
                    return;
                }
                return;
            }
            if (chatActivityEnterView.r4) {
                if (chatActivityEnterView.J2 != 0) {
                    chatActivityEnterView.f2(0, true);
                    o12 o12Var = chatActivityEnterView.Y0;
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
                    o12Var.q(j, true);
                    chatActivityEnterView.Y0.z();
                }
                chatActivityEnterView.g2(false, true, false, true);
            }
            chatActivityEnterView.e(document, str, obj, mh7Var, false, z, i, 0);
            if (im3.B(chatActivityEnterView.I3) && qh7.E3(document, false)) {
                cq7.w1(chatActivityEnterView.V.a).K4(obj, document);
            }
        }
    }

    @Override
    public final void y(long j) {
        ChatActivityEnterView chatActivityEnterView = this.a;
        wx1 wx1Var = chatActivityEnterView.H3;
        if (wx1Var != null) {
            if (cn.S1()) {
                chatActivityEnterView.Q0(false);
            }
            up5 up5Var = new up5(j);
            up5Var.q0(chatActivityEnterView.V2);
            wx1Var.presentFragment(up5Var);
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

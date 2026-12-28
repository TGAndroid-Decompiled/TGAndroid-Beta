package defpackage;

import android.app.Activity;
import android.view.KeyEvent;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import java.io.File;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.StickersActivity;
public final class sz1 implements v44 {
    public final ChatActivityEnterView a;

    public sz1(ChatActivityEnterView chatActivityEnterView) {
        this.a = chatActivityEnterView;
    }

    @Override
    public final boolean A() {
        return this.a.r4;
    }

    public final void B(View view, Object obj, String str, Object obj2, boolean z, int i, int i2, uu6 uu6Var, boolean z2) {
        f02 f02Var;
        ChatActivityEnterView chatActivityEnterView = this.a;
        f02 f02Var2 = chatActivityEnterView.J0;
        yv1 yv1Var = chatActivityEnterView.H3;
        pv1 pv1Var = chatActivityEnterView.N3;
        if (pv1Var != null && yv1Var != null && pv1Var.f) {
            yv1Var.Jc();
        } else if (e() && i == 0) {
            qk.I(chatActivityEnterView.G3, yv1Var.a(), new pz1(this, view, obj, str, obj2, uu6Var, z2), chatActivityEnterView.N4);
        } else if (chatActivityEnterView.K0 > 0 && !e()) {
            yz1 yz1Var = chatActivityEnterView.R3;
            if (yz1Var != null) {
                if (view != null) {
                    f02Var = view;
                } else {
                    f02Var = f02Var2;
                }
                yz1Var.D0(f02Var, ((hua) f02Var2.c).getText(), true);
            }
        } else {
            qk.X(chatActivityEnterView.U, chatActivityEnterView.I3, 1, new nw1(this, obj, uu6Var, z, i, i2, z2, str, obj2));
        }
    }

    @Override
    public final long a() {
        return this.a.I3;
    }

    @Override
    public final boolean b() {
        yv1 yv1Var = this.a.H3;
        if (yv1Var != null && yv1Var.T4()) {
            return true;
        }
        return false;
    }

    @Override
    public final void c(Object obj, Object obj2) {
        File file;
        ChatActivityEnterView chatActivityEnterView = this.a;
        yv1 yv1Var = chatActivityEnterView.H3;
        if (yv1Var != null) {
            PhotoViewer.s0().U1(null, yv1Var, yv1Var.Na);
            if (obj instanceof TLRPC.Document) {
                og4.I(chatActivityEnterView.U);
                file = og4.L((TLRPC.Document) obj);
            } else {
                file = null;
            }
            if (file != null) {
                File file2 = new File(og4.B(4), file.getName());
                if (!file.exists()) {
                    if (file2.exists()) {
                        file = file2;
                    } else {
                        return;
                    }
                }
                ArrayList arrayList = new ArrayList();
                uu6 uu6Var = new uu6(0, file.getAbsolutePath(), 0, false, 0, 0);
                uu6Var.a = null;
                uu6Var.b = true;
                arrayList.add(uu6Var);
                PhotoViewer.s0().p1(arrayList, 0, 12, false, new qz1(this, obj, obj2, uu6Var), chatActivityEnterView.H3);
            }
        }
    }

    @Override
    public final int d() {
        int threadMessageId;
        threadMessageId = this.a.getThreadMessageId();
        return threadMessageId;
    }

    @Override
    public final boolean e() {
        yv1 yv1Var = this.a.H3;
        if (yv1Var != null && yv1Var.f8()) {
            return true;
        }
        return false;
    }

    @Override
    public final void f(g1f g1fVar) {
        ChatActivityEnterView chatActivityEnterView = this.a;
        e eVar = chatActivityEnterView.H3;
        if (eVar == null) {
            eVar = LaunchActivity.R();
        }
        e eVar2 = eVar;
        if (eVar2 != null) {
            chatActivityEnterView.S3 = new rz1(this, chatActivityEnterView.getContext(), eVar2, g1fVar, chatActivityEnterView.N4);
            yz1 yz1Var = chatActivityEnterView.R3;
            if (yz1Var != null) {
                yz1Var.k(true);
            }
            eVar2.showDialog(chatActivityEnterView.S3);
        }
    }

    @Override
    public final boolean g() {
        ChatActivityEnterView chatActivityEnterView = this.a;
        if (chatActivityEnterView.I3 == b6f.h(chatActivityEnterView.U).e()) {
            return true;
        }
        return false;
    }

    @Override
    public final void h(int i) {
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
    public final boolean i() {
        return true;
    }

    @Override
    public final boolean j() {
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
    public final void k(String str) {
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
                CharSequence m = nz3.m(str, editText.getPaint().getFontMetricsInt(), false, null, 0);
                editText.setText(editText.getText().insert(selectionEnd, m));
                int length = selectionEnd + m.length();
                editText.setSelection(length, length);
            } catch (Exception e) {
                tg4.g(e, true);
            }
        } finally {
            chatActivityEnterView.K3 = (byte) 0;
        }
    }

    @Override
    public final void l(TLRPC.StickerSet stickerSet, x7c x7cVar, boolean z) {
        ChatActivityEnterView chatActivityEnterView = this.a;
        rz1 rz1Var = chatActivityEnterView.S3;
        if (rz1Var != null && !rz1Var.L) {
            rz1Var.m1.b(stickerSet, x7cVar);
            return;
        }
        e eVar = chatActivityEnterView.H3;
        if (eVar == null) {
            eVar = LaunchActivity.R();
        }
        e eVar2 = eVar;
        if (eVar2 != null) {
            x7c x7cVar2 = x7cVar;
            if (chatActivityEnterView.G3 != null) {
                if (stickerSet != null) {
                    ?? tLObject = new TLObject();
                    tLObject.access_hash = stickerSet.access_hash;
                    tLObject.id = stickerSet.id;
                    x7cVar2 = tLObject;
                }
                tcb tcbVar = new tcb(chatActivityEnterView.G3, eVar2, x7cVar2, null, chatActivityEnterView, chatActivityEnterView.N4);
                eVar2.showDialog(tcbVar);
                if (z) {
                    tcbVar.D0();
                }
            }
        }
    }

    @Override
    public final void m(rrc rrcVar) {
        ChatActivityEnterView chatActivityEnterView = this.a;
        sy6.e0(chatActivityEnterView.U).j2(chatActivityEnterView.G3, rrcVar, 2, chatActivityEnterView.H3, false, false);
    }

    @Override
    public final void n() {
        Activity activity;
        ChatActivityEnterView chatActivityEnterView = this.a;
        yv1 yv1Var = chatActivityEnterView.H3;
        if (yv1Var != null && (activity = chatActivityEnterView.G3) != null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, chatActivityEnterView.N4, activity);
            String M0 = ki6.M0(2131751991, null);
            ze zeVar = alertDialog$Builder.a;
            zeVar.V = M0;
            zeVar.X = ki6.M0(2131751992, null);
            alertDialog$Builder.j(ki6.M0(2131752022, null), new ld1(this, (byte) 14));
            alertDialog$Builder.g(ki6.M0(2131752532, null), null);
            yv1Var.showDialog(zeVar);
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
        eVar.showDialog(new lt8(eVar, 11, false));
    }

    @Override
    public final void q(int i) {
        boolean z;
        ChatActivityEnterView chatActivityEnterView = this.a;
        chatActivityEnterView.R3.x();
        yz1 yz1Var = chatActivityEnterView.R3;
        if (i == 3) {
            z = true;
        } else {
            z = false;
        }
        yz1Var.R0(z);
        chatActivityEnterView.post(chatActivityEnterView.k4);
    }

    @Override
    public final void r(ArrayList arrayList) {
        yv1 yv1Var = this.a.H3;
        if (yv1Var != null) {
            yv1Var.presentFragment(new StickersActivity(5, arrayList));
        }
    }

    @Override
    public final void s() {
        this.a.invalidate();
    }

    @Override
    public final void t(View view, Object obj, String str, Object obj2, boolean z, int i, int i2) {
        B(view, obj, str, obj2, z, i, i2, null, false);
    }

    @Override
    public final void u() {
        yv1 yv1Var = this.a.H3;
        if (yv1Var != null) {
            yv1Var.presentFragment(new StickersActivity(0, null));
        }
    }

    @Override
    public final void v(long j, TLRPC.Document document, String str, boolean z) {
        ChatActivityEnterView chatActivityEnterView = this.a;
        nx3 nx3Var = chatActivityEnterView.P8;
        if (nx3Var == null) {
            nx3Var = chatActivityEnterView.I0;
        }
        nm.h3(new mu0(this, nx3Var, str, document, j, z));
    }

    @Override
    public final void w(View view, TLRPC.Document document, String str, Object obj, sa7 sa7Var, boolean z, int i) {
        ChatActivityEnterView chatActivityEnterView = this.a;
        f02 f02Var = chatActivityEnterView.J0;
        if (!chatActivityEnterView.o9) {
            rz1 rz1Var = chatActivityEnterView.S3;
            if (rz1Var != null) {
                rz1Var.dismiss();
                chatActivityEnterView.S3 = null;
            }
            if (chatActivityEnterView.K0 > 0 && !e()) {
                yz1 yz1Var = chatActivityEnterView.R3;
                if (yz1Var != null) {
                    if (view == null) {
                        view = f02Var;
                    }
                    yz1Var.D0(view, ((hua) f02Var.c).getText(), true);
                    return;
                }
                return;
            }
            if (chatActivityEnterView.r4) {
                if (chatActivityEnterView.J2 != 0) {
                    chatActivityEnterView.f2(0, true);
                    oz1 oz1Var = chatActivityEnterView.Y0;
                    long j = -1;
                    if (document != null) {
                        int i2 = 0;
                        while (true) {
                            if (i2 >= document.attributes.size()) {
                                break;
                            }
                            TLRPC.DocumentAttribute documentAttribute = document.attributes.get(i2);
                            if (documentAttribute instanceof TLRPC.TL_documentAttributeSticker) {
                                x7c x7cVar = documentAttribute.stickerset;
                                if (!(x7cVar instanceof e8c)) {
                                    j = x7cVar.id;
                                }
                            } else {
                                i2++;
                            }
                        }
                    }
                    oz1Var.q(j, true);
                    chatActivityEnterView.Y0.y();
                }
                chatActivityEnterView.g2(false, true, false, true);
            }
            chatActivityEnterView.d(document, str, obj, sa7Var, false, z, i, 0);
            if (fj3.B(chatActivityEnterView.I3) && xa7.F3(document, false)) {
                gj7.w1(chatActivityEnterView.V.a).L4(obj, document);
            }
        }
    }

    @Override
    public final void x(long j) {
        ChatActivityEnterView chatActivityEnterView = this.a;
        yv1 yv1Var = chatActivityEnterView.H3;
        if (yv1Var != null) {
            if (nm.S1()) {
                chatActivityEnterView.Q0(false);
            }
            ck5 ck5Var = new ck5(j);
            ck5Var.r0(chatActivityEnterView.V2);
            yv1Var.presentFragment(ck5Var);
        }
    }

    @Override
    public final boolean y() {
        if (this.a.J2 != 0) {
            return true;
        }
        return false;
    }

    @Override
    public final void z(rrc rrcVar) {
        ChatActivityEnterView chatActivityEnterView = this.a;
        sy6.e0(chatActivityEnterView.U).j2(chatActivityEnterView.G3, rrcVar, 0, chatActivityEnterView.H3, false, false);
    }
}

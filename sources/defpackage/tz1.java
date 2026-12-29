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
public final class tz1 implements w44 {
    public final ChatActivityEnterView a;

    public tz1(ChatActivityEnterView chatActivityEnterView) {
        this.a = chatActivityEnterView;
    }

    @Override
    public final boolean A() {
        return this.a.r4;
    }

    public final void B(View view, Object obj, String str, Object obj2, boolean z, int i, int i2, bw6 bw6Var, boolean z2) {
        g02 g02Var;
        ChatActivityEnterView chatActivityEnterView = this.a;
        g02 g02Var2 = chatActivityEnterView.J0;
        yv1 yv1Var = chatActivityEnterView.H3;
        pv1 pv1Var = chatActivityEnterView.N3;
        if (pv1Var != null && yv1Var != null && pv1Var.f) {
            yv1Var.Lc();
        } else if (e() && i == 0) {
            qk.I(chatActivityEnterView.G3, yv1Var.a(), new qz1(this, view, obj, str, obj2, bw6Var, z2), chatActivityEnterView.N4);
        } else if (chatActivityEnterView.K0 > 0 && !e()) {
            zz1 zz1Var = chatActivityEnterView.R3;
            if (zz1Var != null) {
                if (view != null) {
                    g02Var = view;
                } else {
                    g02Var = g02Var2;
                }
                zz1Var.E0(g02Var, ((bwa) g02Var2.c).getText(), true);
            }
        } else {
            qk.X(chatActivityEnterView.U, chatActivityEnterView.I3, 1, new nw1(this, obj, bw6Var, z, i, i2, z2, str, obj2));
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
                pg4.I(chatActivityEnterView.U);
                file = pg4.L((TLRPC.Document) obj);
            } else {
                file = null;
            }
            if (file != null) {
                File file2 = new File(pg4.B(4), file.getName());
                if (!file.exists()) {
                    if (file2.exists()) {
                        file = file2;
                    } else {
                        return;
                    }
                }
                ArrayList arrayList = new ArrayList();
                bw6 bw6Var = new bw6(0, file.getAbsolutePath(), 0, false, 0, 0);
                bw6Var.a = null;
                bw6Var.b = true;
                arrayList.add(bw6Var);
                PhotoViewer.s0().p1(arrayList, 0, 12, false, new rz1(this, obj, obj2, bw6Var), chatActivityEnterView.H3);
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
    public final void f(y4f y4fVar) {
        ChatActivityEnterView chatActivityEnterView = this.a;
        e eVar = chatActivityEnterView.H3;
        if (eVar == null) {
            eVar = LaunchActivity.R();
        }
        e eVar2 = eVar;
        if (eVar2 != null) {
            chatActivityEnterView.S3 = new sz1(this, chatActivityEnterView.getContext(), eVar2, y4fVar, chatActivityEnterView.N4);
            zz1 zz1Var = chatActivityEnterView.R3;
            if (zz1Var != null) {
                zz1Var.k(true);
            }
            eVar2.showDialog(chatActivityEnterView.S3);
        }
    }

    @Override
    public final boolean g() {
        ChatActivityEnterView chatActivityEnterView = this.a;
        if (chatActivityEnterView.I3 == t9f.h(chatActivityEnterView.U).e()) {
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
                CharSequence m = oz3.m(str, editText.getPaint().getFontMetricsInt(), false, null, 0);
                editText.setText(editText.getText().insert(selectionEnd, m));
                int length = selectionEnd + m.length();
                editText.setSelection(length, length);
            } catch (Exception e) {
                ug4.g(e, true);
            }
        } finally {
            chatActivityEnterView.K3 = (byte) 0;
        }
    }

    @Override
    public final void l(TLRPC.StickerSet stickerSet, oac oacVar, boolean z) {
        ChatActivityEnterView chatActivityEnterView = this.a;
        sz1 sz1Var = chatActivityEnterView.S3;
        if (sz1Var != null && !sz1Var.L) {
            sz1Var.m1.b(stickerSet, oacVar);
            return;
        }
        e eVar = chatActivityEnterView.H3;
        if (eVar == null) {
            eVar = LaunchActivity.R();
        }
        e eVar2 = eVar;
        if (eVar2 != null) {
            oac oacVar2 = oacVar;
            if (chatActivityEnterView.G3 != null) {
                if (stickerSet != null) {
                    ?? tLObject = new TLObject();
                    tLObject.access_hash = stickerSet.access_hash;
                    tLObject.id = stickerSet.id;
                    oacVar2 = tLObject;
                }
                meb mebVar = new meb(chatActivityEnterView.G3, eVar2, oacVar2, null, chatActivityEnterView, chatActivityEnterView.N4);
                eVar2.showDialog(mebVar);
                if (z) {
                    mebVar.D0();
                }
            }
        }
    }

    @Override
    public final void m(juc jucVar) {
        ChatActivityEnterView chatActivityEnterView = this.a;
        zz6.e0(chatActivityEnterView.U).j2(chatActivityEnterView.G3, jucVar, 2, chatActivityEnterView.H3, false, false);
    }

    @Override
    public final void n() {
        Activity activity;
        ChatActivityEnterView chatActivityEnterView = this.a;
        yv1 yv1Var = chatActivityEnterView.H3;
        if (yv1Var != null && (activity = chatActivityEnterView.G3) != null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, chatActivityEnterView.N4, activity);
            String M0 = fj6.M0(2131751991, null);
            ze zeVar = alertDialog$Builder.a;
            zeVar.V = M0;
            zeVar.X = fj6.M0(2131751992, null);
            alertDialog$Builder.j(fj6.M0(2131752022, null), new md1(this, (byte) 14));
            alertDialog$Builder.g(fj6.M0(2131752532, null), null);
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
        eVar.showDialog(new dv8(eVar, 11, false));
    }

    @Override
    public final void q(int i) {
        boolean z;
        ChatActivityEnterView chatActivityEnterView = this.a;
        chatActivityEnterView.R3.x();
        zz1 zz1Var = chatActivityEnterView.R3;
        if (i == 3) {
            z = true;
        } else {
            z = false;
        }
        zz1Var.X0(z);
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
        ox3 ox3Var = chatActivityEnterView.P8;
        if (ox3Var == null) {
            ox3Var = chatActivityEnterView.I0;
        }
        nm.h3(new mu0(this, ox3Var, str, document, j, z));
    }

    @Override
    public final void w(View view, TLRPC.Document document, String str, Object obj, yb7 yb7Var, boolean z, int i) {
        ChatActivityEnterView chatActivityEnterView = this.a;
        g02 g02Var = chatActivityEnterView.J0;
        if (!chatActivityEnterView.o9) {
            sz1 sz1Var = chatActivityEnterView.S3;
            if (sz1Var != null) {
                sz1Var.dismiss();
                chatActivityEnterView.S3 = null;
            }
            if (chatActivityEnterView.K0 > 0 && !e()) {
                zz1 zz1Var = chatActivityEnterView.R3;
                if (zz1Var != null) {
                    if (view == null) {
                        view = g02Var;
                    }
                    zz1Var.E0(view, ((bwa) g02Var.c).getText(), true);
                    return;
                }
                return;
            }
            if (chatActivityEnterView.r4) {
                if (chatActivityEnterView.J2 != 0) {
                    chatActivityEnterView.f2(0, true);
                    pz1 pz1Var = chatActivityEnterView.Y0;
                    long j = -1;
                    if (document != null) {
                        int i2 = 0;
                        while (true) {
                            if (i2 >= document.attributes.size()) {
                                break;
                            }
                            u0c u0cVar = document.attributes.get(i2);
                            if (u0cVar instanceof a1c) {
                                oac oacVar = u0cVar.stickerset;
                                if (!(oacVar instanceof vac)) {
                                    j = oacVar.id;
                                }
                            } else {
                                i2++;
                            }
                        }
                    }
                    pz1Var.q(j, true);
                    chatActivityEnterView.Y0.y();
                }
                chatActivityEnterView.g2(false, true, false, true);
            }
            chatActivityEnterView.d(document, str, obj, yb7Var, false, z, i, 0);
            if (gj3.B(chatActivityEnterView.I3) && dc7.G3(document, false)) {
                mk7.w1(chatActivityEnterView.V.a).J4(obj, document);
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
            ek5 ek5Var = new ek5(j);
            ek5Var.r0(chatActivityEnterView.V2);
            yv1Var.presentFragment(ek5Var);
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
    public final void z(juc jucVar) {
        ChatActivityEnterView chatActivityEnterView = this.a;
        zz6.e0(chatActivityEnterView.U).j2(chatActivityEnterView.G3, jucVar, 0, chatActivityEnterView.H3, false, false);
    }
}

package defpackage;

import android.text.Spannable;
import android.text.SpannableStringBuilder;
import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.PhotoViewer;
public final class q52 extends w52 {
    public final ChatAttachAlertPhotoLayout b;

    public q52(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout) {
        super(chatAttachAlertPhotoLayout);
        this.b = chatAttachAlertPhotoLayout;
    }

    @Override
    public final void C() {
        boolean z = ChatAttachAlertPhotoLayout.T1;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
        n52 n52Var = chatAttachAlertPhotoLayout.T;
        qz qzVar = chatAttachAlertPhotoLayout.d.b;
        if (qzVar != null) {
            qzVar.setScaleX(1.0f);
            qzVar.setScaleY(1.0f);
        }
        int childCount = n52Var.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = n52Var.getChildAt(i);
            if (childAt instanceof id8) {
                id8 id8Var = (id8) childAt;
                id8Var.getImageView().getImageReceiver().t0(true, true);
                id8Var.k(true);
            }
        }
        chatAttachAlertPhotoLayout.L0();
        pm.i3(new ro1(this, (byte) 26), 150L);
        chatAttachAlertPhotoLayout.N(ChatAttachAlertPhotoLayout.V1.size());
    }

    @Override
    public final void E(boolean z) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
        s12 s12Var = chatAttachAlertPhotoLayout.d;
        if (s12Var != null && s12Var.k1 != z) {
            s12Var.T0(z, true);
            chatAttachAlertPhotoLayout.B1.a(!s12Var.k1, true);
        }
    }

    @Override
    public final void F() {
        n52 n52Var = this.b.T;
        int childCount = n52Var.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = n52Var.getChildAt(i);
            if (childAt instanceof id8) {
                ((id8) childAt).k(true);
            }
        }
    }

    @Override
    public final void L(int i, bmf bmfVar, boolean z, int i2, int i3, boolean z2) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
        s12 s12Var = chatAttachAlertPhotoLayout.d;
        s12Var.x4 = true;
        boolean z3 = ChatAttachAlertPhotoLayout.T1;
        ds6 w0 = chatAttachAlertPhotoLayout.w0(i);
        if (w0 != null) {
            w0.s = bmfVar;
        }
        HashMap hashMap = ChatAttachAlertPhotoLayout.V1;
        if (hashMap.isEmpty() && w0 != null) {
            chatAttachAlertPhotoLayout.e0(w0, -1);
        }
        if (!s12Var.K(s12Var.i0().getText())) {
            s12Var.B();
            if (PhotoViewer.q0().D7) {
                ArrayList arrayList = ChatAttachAlertPhotoLayout.W1;
                if (!hashMap.isEmpty()) {
                    for (int i4 = 0; i4 < arrayList.size(); i4++) {
                        Object obj = hashMap.get(arrayList.get(i4));
                        if (obj instanceof ds6) {
                            ds6 ds6Var = (ds6) obj;
                            if (i4 == 0) {
                                CharSequence[] charSequenceArr = {PhotoViewer.q0().E7};
                                ds6Var.n = cw6.e0(zhf.w0).Z(charSequenceArr, false, true);
                                CharSequence charSequence = charSequenceArr[0];
                                ds6Var.a = charSequence;
                                if (s12Var.K(charSequence)) {
                                    return;
                                }
                            } else {
                                ds6Var.a = null;
                            }
                        }
                    }
                }
            }
            if (s12Var != null) {
                s12Var.P2 = false;
            }
            PhotoViewer.q0();
            PhotoViewer.q0().S = false;
            PhotoViewer.q0().y2 = false;
            sk.X(s12Var.Q2, s12Var.j0(), s12Var.e0() + ChatAttachAlertPhotoLayout.V1.size(), new i52(this, z, i2, z2));
        }
    }

    @Override
    public final li8 M(z77 z77Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        qh0 qh0Var;
        li8 closeIntoObject;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
        s12 s12Var = chatAttachAlertPhotoLayout.d;
        if (z2 && (qh0Var = s12Var.d2) != null && (closeIntoObject = ((gr5) qh0Var.b).getCloseIntoObject()) != null) {
            return closeIntoObject;
        }
        boolean z3 = ChatAttachAlertPhotoLayout.T1;
        id8 v0 = chatAttachAlertPhotoLayout.v0(i);
        if (v0 != null) {
            int[] iArr = new int[2];
            v0.getImageView().getLocationInWindow(iArr);
            li8 li8Var = new li8();
            li8Var.b = iArr[0];
            li8Var.c = iArr[1];
            li8Var.d = chatAttachAlertPhotoLayout.T;
            ImageReceiver imageReceiver = v0.getImageView().getImageReceiver();
            li8Var.a = imageReceiver;
            li8Var.e = imageReceiver.o();
            li8Var.k = v0.getScale();
            li8Var.i = (int) s12Var.h0();
            v0.k(false);
            return li8Var;
        }
        return null;
    }

    @Override
    public final void X(int i) {
        boolean z = ChatAttachAlertPhotoLayout.T1;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
        id8 v0 = chatAttachAlertPhotoLayout.v0(i);
        if (v0 != null) {
            v0.getImageView().r();
            ds6 w0 = chatAttachAlertPhotoLayout.w0(i);
            if (w0 != null) {
                int i2 = w0.C;
                if (w0.g != null) {
                    v0.getImageView().p(w0.g, null, v0.getPlaceholder());
                } else if (w0.c != null) {
                    v0.getImageView().p(w0.c, null, v0.getPlaceholder());
                } else if (w0.I != null) {
                    v0.getImageView().s(w0.J, w0.K, true);
                    if (w0.b) {
                        wf0 imageView = v0.getImageView();
                        StringBuilder n = loa.n(i2, "vthumb://", ":");
                        n.append(w0.I);
                        imageView.p(n.toString(), null, v0.getPlaceholder());
                        return;
                    }
                    wf0 imageView2 = v0.getImageView();
                    StringBuilder n2 = loa.n(i2, "thumb://", ":");
                    n2.append(w0.I);
                    imageView2.p(n2.toString(), null, v0.getPlaceholder());
                } else {
                    v0.getImageView().setImageDrawable(v0.getPlaceholder());
                }
            }
        }
    }

    @Override
    public final long a() {
        e eVar = this.b.d.n1;
        if (eVar instanceof wu1) {
            return ((wu1) eVar).a();
        }
        return 0L;
    }

    @Override
    public final void b0(int i) {
        boolean z = ChatAttachAlertPhotoLayout.T1;
        id8 v0 = this.b.v0(i);
        if (v0 != null) {
            v0.k(true);
        }
    }

    @Override
    public final void e() {
        boolean z = ChatAttachAlertPhotoLayout.T1;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
        chatAttachAlertPhotoLayout.J0();
        chatAttachAlertPhotoLayout.O0(-1, true);
    }

    @Override
    public final void f(CharSequence charSequence) {
        CharSequence charSequence2;
        ArrayList arrayList;
        SpannableStringBuilder spannableStringBuilder;
        HashMap hashMap = ChatAttachAlertPhotoLayout.V1;
        if (hashMap.size() > 0) {
            ArrayList arrayList2 = ChatAttachAlertPhotoLayout.W1;
            if (arrayList2.size() > 0) {
                Object obj = hashMap.get(arrayList2.get(0));
                if (obj instanceof ds6) {
                    ds6 ds6Var = (ds6) obj;
                    charSequence2 = ds6Var.a;
                    arrayList = ds6Var.n;
                } else {
                    charSequence2 = null;
                    arrayList = null;
                }
                if (obj instanceof hs6) {
                    hs6 hs6Var = (hs6) obj;
                    charSequence2 = hs6Var.I;
                    arrayList = hs6Var.n;
                }
                ArrayList arrayList3 = arrayList;
                if (charSequence2 != null && arrayList3 != null) {
                    if (!(charSequence2 instanceof Spannable)) {
                        spannableStringBuilder = new SpannableStringBuilder(charSequence2);
                    } else {
                        spannableStringBuilder = charSequence2;
                    }
                    z77.b(spannableStringBuilder, arrayList3, false, false, false, false, 0);
                    charSequence2 = spannableStringBuilder;
                }
                this.b.d.i0().setText(pn.cloneSpans(charSequence2, 3));
            }
        }
    }

    @Override
    public final void j() {
        boolean z = ChatAttachAlertPhotoLayout.T1;
    }

    @Override
    public final vq5 k(int i) {
        boolean z = ChatAttachAlertPhotoLayout.T1;
        id8 v0 = this.b.v0(i);
        if (v0 != null) {
            return v0.getImageView().getImageReceiver().o();
        }
        return null;
    }

    @Override
    public final boolean l() {
        s12 s12Var = this.b.d;
        if (s12Var != null && (s12Var.n1 instanceof wu1)) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean p() {
        s12 s12Var = this.b.d;
        if (s12Var != null && s12Var.O2 != null) {
            return true;
        }
        return false;
    }

    @Override
    public final void r() {
        boolean z = ChatAttachAlertPhotoLayout.T1;
        this.b.O0(-1, false);
    }

    @Override
    public final boolean v() {
        z77 z77Var;
        s12 s12Var = this.b.d;
        if (s12Var != null && (z77Var = s12Var.O2) != null && z77Var.F5()) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean y() {
        s12 s12Var = this.b.d;
        if (!s12Var.J0 && !s12Var.L0) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean z() {
        s12 s12Var = this.b.d;
        if (s12Var != null && s12Var.k1) {
            return true;
        }
        return false;
    }
}

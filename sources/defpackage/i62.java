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
public final class i62 extends o62 {
    public final ChatAttachAlertPhotoLayout b;

    public i62(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout) {
        super(chatAttachAlertPhotoLayout);
        this.b = chatAttachAlertPhotoLayout;
    }

    @Override
    public final void C() {
        boolean z = ChatAttachAlertPhotoLayout.J1;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
        f62 f62Var = chatAttachAlertPhotoLayout.Q;
        gy gyVar = chatAttachAlertPhotoLayout.d.b;
        if (gyVar != null) {
            gyVar.setScaleX(1.0f);
            gyVar.setScaleY(1.0f);
        }
        int childCount = f62Var.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = f62Var.getChildAt(i);
            if (childAt instanceof mc8) {
                mc8 mc8Var = (mc8) childAt;
                mc8Var.getImageView().getImageReceiver().v0(true, true);
                mc8Var.h(true);
            }
        }
        chatAttachAlertPhotoLayout.F0();
        gl.e3(new no1(this, (byte) 24), 150L);
        chatAttachAlertPhotoLayout.P(ChatAttachAlertPhotoLayout.L1.size());
    }

    @Override
    public final void E(boolean z) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
        j22 j22Var = chatAttachAlertPhotoLayout.d;
        if (j22Var != null && j22Var.h1 != z) {
            j22Var.T0(z, true);
            chatAttachAlertPhotoLayout.s1.a(!j22Var.h1, true);
        }
    }

    @Override
    public final void F() {
        f62 f62Var = this.b.Q;
        int childCount = f62Var.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = f62Var.getChildAt(i);
            if (childAt instanceof mc8) {
                ((mc8) childAt).h(true);
            }
        }
    }

    @Override
    public final void L(int i, sjc sjcVar, boolean z, int i2, int i3, boolean z2) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
        j22 j22Var = chatAttachAlertPhotoLayout.d;
        j22Var.u4 = true;
        boolean z3 = ChatAttachAlertPhotoLayout.J1;
        sr6 t0 = chatAttachAlertPhotoLayout.t0(i);
        if (t0 != null) {
            t0.s = sjcVar;
        }
        HashMap hashMap = ChatAttachAlertPhotoLayout.L1;
        if (hashMap.isEmpty() && t0 != null) {
            chatAttachAlertPhotoLayout.e0(t0, -1);
        }
        if (!j22Var.M(j22Var.j0().getText())) {
            j22Var.C();
            if (PhotoViewer.r0().v7) {
                ArrayList arrayList = ChatAttachAlertPhotoLayout.M1;
                if (!hashMap.isEmpty()) {
                    for (int i4 = 0; i4 < arrayList.size(); i4++) {
                        Object obj = hashMap.get(arrayList.get(i4));
                        if (obj instanceof sr6) {
                            sr6 sr6Var = (sr6) obj;
                            if (i4 == 0) {
                                CharSequence[] charSequenceArr = {PhotoViewer.r0().w7};
                                sr6Var.n = ov6.d0(bgc.t0).Y(charSequenceArr, false, true);
                                CharSequence charSequence = charSequenceArr[0];
                                sr6Var.a = charSequence;
                                if (j22Var.M(charSequence)) {
                                    return;
                                }
                            } else {
                                sr6Var.a = null;
                            }
                        }
                    }
                }
            }
            if (j22Var != null) {
                j22Var.M2 = false;
            }
            PhotoViewer.r0();
            PhotoViewer.r0().P = false;
            PhotoViewer.r0().v2 = false;
            ij.X(j22Var.N2, j22Var.k0(), j22Var.f0() + ChatAttachAlertPhotoLayout.L1.size(), new a62(this, z, i2, z2));
        }
    }

    @Override
    public final rh8 M(a87 a87Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        ig0 ig0Var;
        rh8 closeIntoObject;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
        j22 j22Var = chatAttachAlertPhotoLayout.d;
        if (z2 && (ig0Var = j22Var.a2) != null && (closeIntoObject = ((yq5) ig0Var.b).getCloseIntoObject()) != null) {
            return closeIntoObject;
        }
        boolean z3 = ChatAttachAlertPhotoLayout.J1;
        mc8 s0 = chatAttachAlertPhotoLayout.s0(i);
        if (s0 != null) {
            int[] iArr = new int[2];
            s0.getImageView().getLocationInWindow(iArr);
            rh8 rh8Var = new rh8();
            rh8Var.b = iArr[0];
            rh8Var.c = iArr[1];
            rh8Var.d = chatAttachAlertPhotoLayout.Q;
            ImageReceiver imageReceiver = s0.getImageView().getImageReceiver();
            rh8Var.a = imageReceiver;
            rh8Var.e = imageReceiver.p();
            rh8Var.k = s0.getScale();
            rh8Var.i = (int) j22Var.i0();
            s0.h(false);
            return rh8Var;
        }
        return null;
    }

    @Override
    public final void X(int i) {
        boolean z = ChatAttachAlertPhotoLayout.J1;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
        mc8 s0 = chatAttachAlertPhotoLayout.s0(i);
        if (s0 != null) {
            s0.getImageView().r();
            sr6 t0 = chatAttachAlertPhotoLayout.t0(i);
            if (t0 != null) {
                int i2 = t0.C;
                if (t0.g != null) {
                    s0.getImageView().p(t0.g, null, ctb.R4);
                } else if (t0.c != null) {
                    s0.getImageView().p(t0.c, null, ctb.R4);
                } else if (t0.I != null) {
                    s0.getImageView().s(t0.J, t0.K, true);
                    if (t0.b) {
                        ne0 imageView = s0.getImageView();
                        StringBuilder l = mm9.l(i2, "vthumb://", ":");
                        l.append(t0.I);
                        imageView.p(l.toString(), null, ctb.R4);
                        return;
                    }
                    ne0 imageView2 = s0.getImageView();
                    StringBuilder l2 = mm9.l(i2, "thumb://", ":");
                    l2.append(t0.I);
                    imageView2.p(l2.toString(), null, ctb.R4);
                } else {
                    s0.getImageView().setImageDrawable(ctb.R4);
                }
            }
        }
    }

    @Override
    public final long a() {
        e eVar = this.b.d.k1;
        if (eVar instanceof ov1) {
            return ((ov1) eVar).a();
        }
        return 0L;
    }

    @Override
    public final void b0(int i) {
        boolean z = ChatAttachAlertPhotoLayout.J1;
        mc8 s0 = this.b.s0(i);
        if (s0 != null) {
            s0.h(true);
        }
    }

    @Override
    public final void e() {
        boolean z = ChatAttachAlertPhotoLayout.J1;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
        chatAttachAlertPhotoLayout.D0();
        chatAttachAlertPhotoLayout.I0(-1, true);
    }

    @Override
    public final void f(CharSequence charSequence) {
        CharSequence charSequence2;
        ArrayList arrayList;
        SpannableStringBuilder spannableStringBuilder;
        HashMap hashMap = ChatAttachAlertPhotoLayout.L1;
        if (hashMap.size() > 0) {
            ArrayList arrayList2 = ChatAttachAlertPhotoLayout.M1;
            if (arrayList2.size() > 0) {
                Object obj = hashMap.get(arrayList2.get(0));
                if (obj instanceof sr6) {
                    sr6 sr6Var = (sr6) obj;
                    charSequence2 = sr6Var.a;
                    arrayList = sr6Var.n;
                } else {
                    charSequence2 = null;
                    arrayList = null;
                }
                if (obj instanceof wr6) {
                    wr6 wr6Var = (wr6) obj;
                    charSequence2 = wr6Var.I;
                    arrayList = wr6Var.n;
                }
                ArrayList arrayList3 = arrayList;
                if (charSequence2 != null && arrayList3 != null) {
                    if (!(charSequence2 instanceof Spannable)) {
                        spannableStringBuilder = new SpannableStringBuilder(charSequence2);
                    } else {
                        spannableStringBuilder = charSequence2;
                    }
                    a87.b(spannableStringBuilder, arrayList3, false, false, false, false, 0);
                    charSequence2 = spannableStringBuilder;
                }
                this.b.d.j0().setText(gm.cloneSpans(charSequence2, 3));
            }
        }
    }

    @Override
    public final void j() {
        boolean z = ChatAttachAlertPhotoLayout.J1;
    }

    @Override
    public final mq5 k(int i) {
        boolean z = ChatAttachAlertPhotoLayout.J1;
        mc8 s0 = this.b.s0(i);
        if (s0 != null) {
            return s0.getImageView().getImageReceiver().p();
        }
        return null;
    }

    @Override
    public final boolean l() {
        j22 j22Var = this.b.d;
        if (j22Var != null && (j22Var.k1 instanceof ov1)) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean p() {
        j22 j22Var = this.b.d;
        if (j22Var != null && j22Var.L2 != null) {
            return true;
        }
        return false;
    }

    @Override
    public final void r() {
        boolean z = ChatAttachAlertPhotoLayout.J1;
        this.b.I0(-1, false);
    }

    @Override
    public final boolean v() {
        a87 a87Var;
        j22 j22Var = this.b.d;
        if (j22Var != null && (a87Var = j22Var.L2) != null && a87Var.o5()) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean y() {
        j22 j22Var = this.b.d;
        if (!j22Var.G0 && !j22Var.I0) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean z() {
        j22 j22Var = this.b.d;
        if (j22Var != null && j22Var.h1) {
            return true;
        }
        return false;
    }
}

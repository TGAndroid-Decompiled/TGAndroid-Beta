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
            if (childAt instanceof jc8) {
                jc8 jc8Var = (jc8) childAt;
                jc8Var.getImageView().getImageReceiver().v0(true, true);
                jc8Var.h(true);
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
            if (childAt instanceof jc8) {
                ((jc8) childAt).h(true);
            }
        }
    }

    @Override
    public final void L(int i, pjc pjcVar, boolean z, int i2, int i3, boolean z2) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
        j22 j22Var = chatAttachAlertPhotoLayout.d;
        j22Var.u4 = true;
        boolean z3 = ChatAttachAlertPhotoLayout.J1;
        rr6 t0 = chatAttachAlertPhotoLayout.t0(i);
        if (t0 != null) {
            t0.s = pjcVar;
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
                        if (obj instanceof rr6) {
                            rr6 rr6Var = (rr6) obj;
                            if (i4 == 0) {
                                CharSequence[] charSequenceArr = {PhotoViewer.r0().w7};
                                rr6Var.n = nv6.d0(yfc.t0).Y(charSequenceArr, false, true);
                                CharSequence charSequence = charSequenceArr[0];
                                rr6Var.a = charSequence;
                                if (j22Var.M(charSequence)) {
                                    return;
                                }
                            } else {
                                rr6Var.a = null;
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
    public final oh8 M(z77 z77Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        ig0 ig0Var;
        oh8 closeIntoObject;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
        j22 j22Var = chatAttachAlertPhotoLayout.d;
        if (z2 && (ig0Var = j22Var.a2) != null && (closeIntoObject = ((xq5) ig0Var.b).getCloseIntoObject()) != null) {
            return closeIntoObject;
        }
        boolean z3 = ChatAttachAlertPhotoLayout.J1;
        jc8 s0 = chatAttachAlertPhotoLayout.s0(i);
        if (s0 != null) {
            int[] iArr = new int[2];
            s0.getImageView().getLocationInWindow(iArr);
            oh8 oh8Var = new oh8();
            oh8Var.b = iArr[0];
            oh8Var.c = iArr[1];
            oh8Var.d = chatAttachAlertPhotoLayout.Q;
            ImageReceiver imageReceiver = s0.getImageView().getImageReceiver();
            oh8Var.a = imageReceiver;
            oh8Var.e = imageReceiver.p();
            oh8Var.k = s0.getScale();
            oh8Var.i = (int) j22Var.i0();
            s0.h(false);
            return oh8Var;
        }
        return null;
    }

    @Override
    public final void X(int i) {
        boolean z = ChatAttachAlertPhotoLayout.J1;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
        jc8 s0 = chatAttachAlertPhotoLayout.s0(i);
        if (s0 != null) {
            s0.getImageView().r();
            rr6 t0 = chatAttachAlertPhotoLayout.t0(i);
            if (t0 != null) {
                int i2 = t0.C;
                if (t0.g != null) {
                    s0.getImageView().p(t0.g, null, zsb.R4);
                } else if (t0.c != null) {
                    s0.getImageView().p(t0.c, null, zsb.R4);
                } else if (t0.I != null) {
                    s0.getImageView().s(t0.J, t0.K, true);
                    if (t0.b) {
                        ne0 imageView = s0.getImageView();
                        StringBuilder l = jm9.l(i2, "vthumb://", ":");
                        l.append(t0.I);
                        imageView.p(l.toString(), null, zsb.R4);
                        return;
                    }
                    ne0 imageView2 = s0.getImageView();
                    StringBuilder l2 = jm9.l(i2, "thumb://", ":");
                    l2.append(t0.I);
                    imageView2.p(l2.toString(), null, zsb.R4);
                } else {
                    s0.getImageView().setImageDrawable(zsb.R4);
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
        jc8 s0 = this.b.s0(i);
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
                if (obj instanceof rr6) {
                    rr6 rr6Var = (rr6) obj;
                    charSequence2 = rr6Var.a;
                    arrayList = rr6Var.n;
                } else {
                    charSequence2 = null;
                    arrayList = null;
                }
                if (obj instanceof vr6) {
                    vr6 vr6Var = (vr6) obj;
                    charSequence2 = vr6Var.I;
                    arrayList = vr6Var.n;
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
                this.b.d.j0().setText(gm.cloneSpans(charSequence2, 3));
            }
        }
    }

    @Override
    public final void j() {
        boolean z = ChatAttachAlertPhotoLayout.J1;
    }

    @Override
    public final lq5 k(int i) {
        boolean z = ChatAttachAlertPhotoLayout.J1;
        jc8 s0 = this.b.s0(i);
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
        z77 z77Var;
        j22 j22Var = this.b.d;
        if (j22Var != null && (z77Var = j22Var.L2) != null && z77Var.o5()) {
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

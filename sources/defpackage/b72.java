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
public final class b72 extends h72 {
    public final ChatAttachAlertPhotoLayout b;

    public b72(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout) {
        super(chatAttachAlertPhotoLayout);
        this.b = chatAttachAlertPhotoLayout;
    }

    @Override
    public final void C() {
        boolean z = ChatAttachAlertPhotoLayout.J1;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
        y62 y62Var = chatAttachAlertPhotoLayout.Q;
        dz dzVar = chatAttachAlertPhotoLayout.d.b;
        if (dzVar != null) {
            dzVar.setScaleX(1.0f);
            dzVar.setScaleY(1.0f);
        }
        int childCount = y62Var.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = y62Var.getChildAt(i);
            if (childAt instanceof of8) {
                of8 of8Var = (of8) childAt;
                of8Var.getImageView().getImageReceiver().v0(true, true);
                of8Var.h(true);
            }
        }
        chatAttachAlertPhotoLayout.F0();
        am.g3(new jp1(this, (byte) 24), 150L);
        chatAttachAlertPhotoLayout.P(ChatAttachAlertPhotoLayout.L1.size());
    }

    @Override
    public final void E(boolean z) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
        b32 b32Var = chatAttachAlertPhotoLayout.d;
        if (b32Var != null && b32Var.h1 != z) {
            b32Var.T0(z, true);
            chatAttachAlertPhotoLayout.s1.a(!b32Var.h1, true);
        }
    }

    @Override
    public final void F() {
        y62 y62Var = this.b.Q;
        int childCount = y62Var.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = y62Var.getChildAt(i);
            if (childAt instanceof of8) {
                ((of8) childAt).h(true);
            }
        }
    }

    @Override
    public final void L(int i, wmc wmcVar, boolean z, int i2, int i3, boolean z2) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
        b32 b32Var = chatAttachAlertPhotoLayout.d;
        b32Var.u4 = true;
        boolean z3 = ChatAttachAlertPhotoLayout.J1;
        vt6 t0 = chatAttachAlertPhotoLayout.t0(i);
        if (t0 != null) {
            t0.s = wmcVar;
        }
        HashMap hashMap = ChatAttachAlertPhotoLayout.L1;
        if (hashMap.isEmpty() && t0 != null) {
            chatAttachAlertPhotoLayout.e0(t0, -1);
        }
        if (!b32Var.M(b32Var.j0().getText())) {
            b32Var.C();
            if (PhotoViewer.r0().w7) {
                ArrayList arrayList = ChatAttachAlertPhotoLayout.M1;
                if (!hashMap.isEmpty()) {
                    for (int i4 = 0; i4 < arrayList.size(); i4++) {
                        Object obj = hashMap.get(arrayList.get(i4));
                        if (obj instanceof vt6) {
                            vt6 vt6Var = (vt6) obj;
                            if (i4 == 0) {
                                CharSequence[] charSequenceArr = {PhotoViewer.r0().x7};
                                vt6Var.n = rx6.d0(djc.t0).Y(charSequenceArr, false, true);
                                CharSequence charSequence = charSequenceArr[0];
                                vt6Var.a = charSequence;
                                if (b32Var.M(charSequence)) {
                                    return;
                                }
                            } else {
                                vt6Var.a = null;
                            }
                        }
                    }
                }
            }
            if (b32Var != null) {
                b32Var.M2 = false;
            }
            PhotoViewer.r0();
            PhotoViewer.r0().P = false;
            PhotoViewer.r0().v2 = false;
            ck.X(b32Var.N2, b32Var.k0(), b32Var.f0() + ChatAttachAlertPhotoLayout.L1.size(), new t62(this, z, i2, z2));
        }
    }

    @Override
    public final vk8 M(ca7 ca7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        gh0 gh0Var;
        vk8 closeIntoObject;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
        b32 b32Var = chatAttachAlertPhotoLayout.d;
        if (z2 && (gh0Var = b32Var.a2) != null && (closeIntoObject = ((kt5) gh0Var.b).getCloseIntoObject()) != null) {
            return closeIntoObject;
        }
        boolean z3 = ChatAttachAlertPhotoLayout.J1;
        of8 s0 = chatAttachAlertPhotoLayout.s0(i);
        if (s0 != null) {
            int[] iArr = new int[2];
            s0.getImageView().getLocationInWindow(iArr);
            vk8 vk8Var = new vk8();
            vk8Var.b = iArr[0];
            vk8Var.c = iArr[1];
            vk8Var.d = chatAttachAlertPhotoLayout.Q;
            ImageReceiver imageReceiver = s0.getImageView().getImageReceiver();
            vk8Var.a = imageReceiver;
            vk8Var.e = imageReceiver.p();
            vk8Var.k = s0.getScale();
            vk8Var.i = (int) b32Var.i0();
            s0.h(false);
            return vk8Var;
        }
        return null;
    }

    @Override
    public final void X(int i) {
        boolean z = ChatAttachAlertPhotoLayout.J1;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
        of8 s0 = chatAttachAlertPhotoLayout.s0(i);
        if (s0 != null) {
            s0.getImageView().r();
            vt6 t0 = chatAttachAlertPhotoLayout.t0(i);
            if (t0 != null) {
                int i2 = t0.C;
                if (t0.g != null) {
                    s0.getImageView().p(t0.g, null, jwb.R4);
                } else if (t0.c != null) {
                    s0.getImageView().p(t0.c, null, jwb.R4);
                } else if (t0.I != null) {
                    s0.getImageView().s(t0.J, t0.K, true);
                    if (t0.b) {
                        lf0 imageView = s0.getImageView();
                        StringBuilder m = gp9.m(i2, "vthumb://", ":");
                        m.append(t0.I);
                        imageView.p(m.toString(), null, jwb.R4);
                        return;
                    }
                    lf0 imageView2 = s0.getImageView();
                    StringBuilder m2 = gp9.m(i2, "thumb://", ":");
                    m2.append(t0.I);
                    imageView2.p(m2.toString(), null, jwb.R4);
                } else {
                    s0.getImageView().setImageDrawable(jwb.R4);
                }
            }
        }
    }

    @Override
    public final long a() {
        e eVar = this.b.d.k1;
        if (eVar instanceof hw1) {
            return ((hw1) eVar).a();
        }
        return 0L;
    }

    @Override
    public final void b0(int i) {
        boolean z = ChatAttachAlertPhotoLayout.J1;
        of8 s0 = this.b.s0(i);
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
                if (obj instanceof vt6) {
                    vt6 vt6Var = (vt6) obj;
                    charSequence2 = vt6Var.a;
                    arrayList = vt6Var.n;
                } else {
                    charSequence2 = null;
                    arrayList = null;
                }
                if (obj instanceof zt6) {
                    zt6 zt6Var = (zt6) obj;
                    charSequence2 = zt6Var.I;
                    arrayList = zt6Var.n;
                }
                ArrayList arrayList3 = arrayList;
                if (charSequence2 != null && arrayList3 != null) {
                    if (!(charSequence2 instanceof Spannable)) {
                        spannableStringBuilder = new SpannableStringBuilder(charSequence2);
                    } else {
                        spannableStringBuilder = charSequence2;
                    }
                    ca7.b(spannableStringBuilder, arrayList3, false, false, false, false, 0);
                    charSequence2 = spannableStringBuilder;
                }
                this.b.d.j0().setText(an.cloneSpans(charSequence2, 3));
            }
        }
    }

    @Override
    public final void j() {
        boolean z = ChatAttachAlertPhotoLayout.J1;
    }

    @Override
    public final ys5 k(int i) {
        boolean z = ChatAttachAlertPhotoLayout.J1;
        of8 s0 = this.b.s0(i);
        if (s0 != null) {
            return s0.getImageView().getImageReceiver().p();
        }
        return null;
    }

    @Override
    public final boolean l() {
        b32 b32Var = this.b.d;
        if (b32Var != null && (b32Var.k1 instanceof hw1)) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean p() {
        b32 b32Var = this.b.d;
        if (b32Var != null && b32Var.L2 != null) {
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
        ca7 ca7Var;
        b32 b32Var = this.b.d;
        if (b32Var != null && (ca7Var = b32Var.L2) != null && ca7Var.r5()) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean y() {
        b32 b32Var = this.b.d;
        if (!b32Var.G0 && !b32Var.I0) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean z() {
        b32 b32Var = this.b.d;
        if (b32Var != null && b32Var.h1) {
            return true;
        }
        return false;
    }
}

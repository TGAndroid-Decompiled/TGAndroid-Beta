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
public final class t82 extends a92 {
    public final ChatAttachAlertPhotoLayout b;

    public t82(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout) {
        super(chatAttachAlertPhotoLayout);
        this.b = chatAttachAlertPhotoLayout;
    }

    @Override
    public final void C() {
        boolean z = ChatAttachAlertPhotoLayout.T1;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
        q82 q82Var = chatAttachAlertPhotoLayout.T;
        j00 j00Var = chatAttachAlertPhotoLayout.d.b;
        if (j00Var != null) {
            j00Var.setScaleX(1.0f);
            j00Var.setScaleY(1.0f);
        }
        int childCount = q82Var.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = q82Var.getChildAt(i);
            if (childAt instanceof uo8) {
                uo8 uo8Var = (uo8) childAt;
                uo8Var.getImageView().getImageReceiver().u0(true, true);
                uo8Var.k(true);
            }
        }
        chatAttachAlertPhotoLayout.L0();
        an.i3(new tq1(this, (byte) 26), 150L);
        chatAttachAlertPhotoLayout.N(ChatAttachAlertPhotoLayout.V1.size());
    }

    @Override
    public final void E(boolean z) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
        t42 t42Var = chatAttachAlertPhotoLayout.d;
        if (t42Var != null && t42Var.k1 != z) {
            t42Var.T0(z, true);
            chatAttachAlertPhotoLayout.B1.a(!t42Var.k1, true);
        }
    }

    @Override
    public final void F() {
        q82 q82Var = this.b.T;
        int childCount = q82Var.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = q82Var.getChildAt(i);
            if (childAt instanceof uo8) {
                ((uo8) childAt).k(true);
            }
        }
    }

    @Override
    public final void L(int i, sje sjeVar, boolean z, int i2, int i3, boolean z2) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
        t42 t42Var = chatAttachAlertPhotoLayout.d;
        t42Var.x4 = true;
        boolean z3 = ChatAttachAlertPhotoLayout.T1;
        t17 x0 = chatAttachAlertPhotoLayout.x0(i);
        if (x0 != null) {
            x0.s = sjeVar;
        }
        HashMap hashMap = ChatAttachAlertPhotoLayout.V1;
        if (hashMap.isEmpty() && x0 != null) {
            chatAttachAlertPhotoLayout.f0(x0, -1);
        }
        if (!t42Var.K(t42Var.j0().getText())) {
            t42Var.B();
            if (PhotoViewer.s0().z7) {
                ArrayList arrayList = ChatAttachAlertPhotoLayout.W1;
                if (!hashMap.isEmpty()) {
                    for (int i4 = 0; i4 < arrayList.size(); i4++) {
                        Object obj = hashMap.get(arrayList.get(i4));
                        if (obj instanceof t17) {
                            t17 t17Var = (t17) obj;
                            if (i4 == 0) {
                                CharSequence[] charSequenceArr = {PhotoViewer.s0().A7};
                                t17Var.n = q57.e0(mfe.w0).Z(charSequenceArr, false, true);
                                CharSequence charSequence = charSequenceArr[0];
                                t17Var.a = charSequence;
                                if (t42Var.K(charSequence)) {
                                    return;
                                }
                            } else {
                                t17Var.a = null;
                            }
                        }
                    }
                }
            }
            if (t42Var != null) {
                t42Var.P2 = false;
            }
            PhotoViewer.s0();
            PhotoViewer.s0().S = false;
            PhotoViewer.s0().y2 = false;
            dl.X(t42Var.Q2, t42Var.k0(), t42Var.f0() + ChatAttachAlertPhotoLayout.V1.size(), new l82(this, z, i2, z2));
        }
    }

    @Override
    public final zt8 M(vh7 vh7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        pi0 pi0Var;
        zt8 closeIntoObject;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
        t42 t42Var = chatAttachAlertPhotoLayout.d;
        if (z2 && (pi0Var = t42Var.d2) != null && (closeIntoObject = ((d06) pi0Var.b).getCloseIntoObject()) != null) {
            return closeIntoObject;
        }
        boolean z3 = ChatAttachAlertPhotoLayout.T1;
        uo8 w0 = chatAttachAlertPhotoLayout.w0(i);
        if (w0 != null) {
            int[] iArr = new int[2];
            w0.getImageView().getLocationInWindow(iArr);
            zt8 zt8Var = new zt8();
            zt8Var.b = iArr[0];
            zt8Var.c = iArr[1];
            zt8Var.d = chatAttachAlertPhotoLayout.T;
            ImageReceiver imageReceiver = w0.getImageView().getImageReceiver();
            zt8Var.a = imageReceiver;
            zt8Var.e = imageReceiver.o();
            zt8Var.k = w0.getScale();
            zt8Var.i = (int) t42Var.i0();
            w0.k(false);
            return zt8Var;
        }
        return null;
    }

    @Override
    public final void X(int i) {
        boolean z = ChatAttachAlertPhotoLayout.T1;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
        uo8 w0 = chatAttachAlertPhotoLayout.w0(i);
        if (w0 != null) {
            w0.getImageView().r();
            t17 x0 = chatAttachAlertPhotoLayout.x0(i);
            if (x0 != null) {
                int i2 = x0.C;
                if (x0.g != null) {
                    w0.getImageView().p(x0.g, null, w0.getPlaceholder());
                } else if (x0.c != null) {
                    w0.getImageView().p(x0.c, null, w0.getPlaceholder());
                } else if (x0.I != null) {
                    w0.getImageView().s(x0.J, x0.K, true);
                    if (x0.b) {
                        vg0 imageView = w0.getImageView();
                        StringBuilder l = ayb.l(i2, "vthumb://", ":");
                        l.append(x0.I);
                        imageView.p(l.toString(), null, w0.getPlaceholder());
                        return;
                    }
                    vg0 imageView2 = w0.getImageView();
                    StringBuilder l2 = ayb.l(i2, "thumb://", ":");
                    l2.append(x0.I);
                    imageView2.p(l2.toString(), null, w0.getPlaceholder());
                } else {
                    w0.getImageView().setImageDrawable(w0.getPlaceholder());
                }
            }
        }
    }

    @Override
    public final long a() {
        e eVar = this.b.d.n1;
        if (eVar instanceof rx1) {
            return ((rx1) eVar).a();
        }
        return 0L;
    }

    @Override
    public final void b0(int i) {
        boolean z = ChatAttachAlertPhotoLayout.T1;
        uo8 w0 = this.b.w0(i);
        if (w0 != null) {
            w0.k(true);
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
                if (obj instanceof t17) {
                    t17 t17Var = (t17) obj;
                    charSequence2 = t17Var.a;
                    arrayList = t17Var.n;
                } else {
                    charSequence2 = null;
                    arrayList = null;
                }
                if (obj instanceof x17) {
                    x17 x17Var = (x17) obj;
                    charSequence2 = x17Var.I;
                    arrayList = x17Var.n;
                }
                ArrayList arrayList3 = arrayList;
                if (charSequence2 != null && arrayList3 != null) {
                    if (!(charSequence2 instanceof Spannable)) {
                        spannableStringBuilder = new SpannableStringBuilder(charSequence2);
                    } else {
                        spannableStringBuilder = charSequence2;
                    }
                    vh7.b(spannableStringBuilder, arrayList3, false, false, false, false, 0);
                    charSequence2 = spannableStringBuilder;
                }
                this.b.d.j0().setText(ao.cloneSpans(charSequence2, 3));
            }
        }
    }

    @Override
    public final void j() {
        boolean z = ChatAttachAlertPhotoLayout.T1;
    }

    @Override
    public final qz5 k(int i) {
        boolean z = ChatAttachAlertPhotoLayout.T1;
        uo8 w0 = this.b.w0(i);
        if (w0 != null) {
            return w0.getImageView().getImageReceiver().o();
        }
        return null;
    }

    @Override
    public final boolean l() {
        t42 t42Var = this.b.d;
        if (t42Var != null && (t42Var.n1 instanceof rx1)) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean p() {
        t42 t42Var = this.b.d;
        if (t42Var != null && t42Var.O2 != null) {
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
        vh7 vh7Var;
        t42 t42Var = this.b.d;
        if (t42Var != null && (vh7Var = t42Var.O2) != null && vh7Var.D5()) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean y() {
        t42 t42Var = this.b.d;
        if (!t42Var.J0 && !t42Var.L0) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean z() {
        t42 t42Var = this.b.d;
        if (t42Var != null && t42Var.k1) {
            return true;
        }
        return false;
    }
}

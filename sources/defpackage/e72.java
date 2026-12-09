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
public final class e72 extends k72 {
    public final ChatAttachAlertPhotoLayout b;

    public e72(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout) {
        super(chatAttachAlertPhotoLayout);
        this.b = chatAttachAlertPhotoLayout;
    }

    @Override
    public final void C() {
        boolean z = ChatAttachAlertPhotoLayout.J1;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
        b72 b72Var = chatAttachAlertPhotoLayout.Q;
        fz fzVar = chatAttachAlertPhotoLayout.d.b;
        if (fzVar != null) {
            fzVar.setScaleX(1.0f);
            fzVar.setScaleY(1.0f);
        }
        int childCount = b72Var.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = b72Var.getChildAt(i);
            if (childAt instanceof xf8) {
                xf8 xf8Var = (xf8) childAt;
                xf8Var.getImageView().getImageReceiver().v0(true, true);
                xf8Var.h(true);
            }
        }
        chatAttachAlertPhotoLayout.F0();
        bm.g3(new wj1(this, (byte) 26), 150L);
        chatAttachAlertPhotoLayout.P(ChatAttachAlertPhotoLayout.L1.size());
    }

    @Override
    public final void E(boolean z) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
        f32 f32Var = chatAttachAlertPhotoLayout.d;
        if (f32Var != null && f32Var.h1 != z) {
            f32Var.T0(z, true);
            chatAttachAlertPhotoLayout.s1.a(!f32Var.h1, true);
        }
    }

    @Override
    public final void F() {
        b72 b72Var = this.b.Q;
        int childCount = b72Var.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = b72Var.getChildAt(i);
            if (childAt instanceof xf8) {
                ((xf8) childAt).h(true);
            }
        }
    }

    @Override
    public final void L(int i, gnc gncVar, boolean z, int i2, int i3, boolean z2) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
        f32 f32Var = chatAttachAlertPhotoLayout.d;
        f32Var.u4 = true;
        boolean z3 = ChatAttachAlertPhotoLayout.J1;
        hu6 t0 = chatAttachAlertPhotoLayout.t0(i);
        if (t0 != null) {
            t0.s = gncVar;
        }
        HashMap hashMap = ChatAttachAlertPhotoLayout.L1;
        if (hashMap.isEmpty() && t0 != null) {
            chatAttachAlertPhotoLayout.e0(t0, -1);
        }
        if (!f32Var.M(f32Var.j0().getText())) {
            f32Var.C();
            if (PhotoViewer.r0().w7) {
                ArrayList arrayList = ChatAttachAlertPhotoLayout.M1;
                if (!hashMap.isEmpty()) {
                    for (int i4 = 0; i4 < arrayList.size(); i4++) {
                        Object obj = hashMap.get(arrayList.get(i4));
                        if (obj instanceof hu6) {
                            hu6 hu6Var = (hu6) obj;
                            if (i4 == 0) {
                                CharSequence[] charSequenceArr = {PhotoViewer.r0().x7};
                                hu6Var.n = dy6.d0(njc.t0).Y(charSequenceArr, false, true);
                                CharSequence charSequence = charSequenceArr[0];
                                hu6Var.a = charSequence;
                                if (f32Var.M(charSequence)) {
                                    return;
                                }
                            } else {
                                hu6Var.a = null;
                            }
                        }
                    }
                }
            }
            if (f32Var != null) {
                f32Var.M2 = false;
            }
            PhotoViewer.r0();
            PhotoViewer.r0().P = false;
            PhotoViewer.r0().v2 = false;
            dk.X(f32Var.N2, f32Var.k0(), f32Var.f0() + ChatAttachAlertPhotoLayout.L1.size(), new w62(this, z, i2, z2));
        }
    }

    @Override
    public final el8 M(pa7 pa7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        gh0 gh0Var;
        el8 closeIntoObject;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
        f32 f32Var = chatAttachAlertPhotoLayout.d;
        if (z2 && (gh0Var = f32Var.a2) != null && (closeIntoObject = ((lt5) gh0Var.b).getCloseIntoObject()) != null) {
            return closeIntoObject;
        }
        boolean z3 = ChatAttachAlertPhotoLayout.J1;
        xf8 s0 = chatAttachAlertPhotoLayout.s0(i);
        if (s0 != null) {
            int[] iArr = new int[2];
            s0.getImageView().getLocationInWindow(iArr);
            el8 el8Var = new el8();
            el8Var.b = iArr[0];
            el8Var.c = iArr[1];
            el8Var.d = chatAttachAlertPhotoLayout.Q;
            ImageReceiver imageReceiver = s0.getImageView().getImageReceiver();
            el8Var.a = imageReceiver;
            el8Var.e = imageReceiver.p();
            el8Var.k = s0.getScale();
            el8Var.i = (int) f32Var.i0();
            s0.h(false);
            return el8Var;
        }
        return null;
    }

    @Override
    public final void X(int i) {
        boolean z = ChatAttachAlertPhotoLayout.J1;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
        xf8 s0 = chatAttachAlertPhotoLayout.s0(i);
        if (s0 != null) {
            s0.getImageView().r();
            hu6 t0 = chatAttachAlertPhotoLayout.t0(i);
            if (t0 != null) {
                int i2 = t0.C;
                if (t0.g != null) {
                    s0.getImageView().p(t0.g, null, nwb.R4);
                } else if (t0.c != null) {
                    s0.getImageView().p(t0.c, null, nwb.R4);
                } else if (t0.I != null) {
                    s0.getImageView().s(t0.J, t0.K, true);
                    if (t0.b) {
                        lf0 imageView = s0.getImageView();
                        StringBuilder m = op9.m(i2, "vthumb://", ":");
                        m.append(t0.I);
                        imageView.p(m.toString(), null, nwb.R4);
                        return;
                    }
                    lf0 imageView2 = s0.getImageView();
                    StringBuilder m2 = op9.m(i2, "thumb://", ":");
                    m2.append(t0.I);
                    imageView2.p(m2.toString(), null, nwb.R4);
                } else {
                    s0.getImageView().setImageDrawable(nwb.R4);
                }
            }
        }
    }

    @Override
    public final long a() {
        e eVar = this.b.d.k1;
        if (eVar instanceof kw1) {
            return ((kw1) eVar).a();
        }
        return 0L;
    }

    @Override
    public final void b0(int i) {
        boolean z = ChatAttachAlertPhotoLayout.J1;
        xf8 s0 = this.b.s0(i);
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
                if (obj instanceof hu6) {
                    hu6 hu6Var = (hu6) obj;
                    charSequence2 = hu6Var.a;
                    arrayList = hu6Var.n;
                } else {
                    charSequence2 = null;
                    arrayList = null;
                }
                if (obj instanceof lu6) {
                    lu6 lu6Var = (lu6) obj;
                    charSequence2 = lu6Var.I;
                    arrayList = lu6Var.n;
                }
                ArrayList arrayList3 = arrayList;
                if (charSequence2 != null && arrayList3 != null) {
                    if (!(charSequence2 instanceof Spannable)) {
                        spannableStringBuilder = new SpannableStringBuilder(charSequence2);
                    } else {
                        spannableStringBuilder = charSequence2;
                    }
                    pa7.b(spannableStringBuilder, arrayList3, false, false, false, false, 0);
                    charSequence2 = spannableStringBuilder;
                }
                this.b.d.j0().setText(bn.cloneSpans(charSequence2, 3));
            }
        }
    }

    @Override
    public final void j() {
        boolean z = ChatAttachAlertPhotoLayout.J1;
    }

    @Override
    public final zs5 k(int i) {
        boolean z = ChatAttachAlertPhotoLayout.J1;
        xf8 s0 = this.b.s0(i);
        if (s0 != null) {
            return s0.getImageView().getImageReceiver().p();
        }
        return null;
    }

    @Override
    public final boolean l() {
        f32 f32Var = this.b.d;
        if (f32Var != null && (f32Var.k1 instanceof kw1)) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean p() {
        f32 f32Var = this.b.d;
        if (f32Var != null && f32Var.L2 != null) {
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
        pa7 pa7Var;
        f32 f32Var = this.b.d;
        if (f32Var != null && (pa7Var = f32Var.L2) != null && pa7Var.q5()) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean y() {
        f32 f32Var = this.b.d;
        if (!f32Var.G0 && !f32Var.I0) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean z() {
        f32 f32Var = this.b.d;
        if (f32Var != null && f32Var.h1) {
            return true;
        }
        return false;
    }
}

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
public final class v62 extends b72 {
    public final ChatAttachAlertPhotoLayout b;

    public v62(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout) {
        super(chatAttachAlertPhotoLayout);
        this.b = chatAttachAlertPhotoLayout;
    }

    @Override
    public final void C() {
        boolean z = ChatAttachAlertPhotoLayout.J1;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
        s62 s62Var = chatAttachAlertPhotoLayout.Q;
        ty tyVar = chatAttachAlertPhotoLayout.d.b;
        if (tyVar != null) {
            tyVar.setScaleX(1.0f);
            tyVar.setScaleY(1.0f);
        }
        int childCount = s62Var.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = s62Var.getChildAt(i);
            if (childAt instanceof cd8) {
                cd8 cd8Var = (cd8) childAt;
                cd8Var.getImageView().getImageReceiver().v0(true, true);
                cd8Var.h(true);
            }
        }
        chatAttachAlertPhotoLayout.F0();
        ol.e3(new ap1(this, (byte) 24), 150L);
        chatAttachAlertPhotoLayout.P(ChatAttachAlertPhotoLayout.L1.size());
    }

    @Override
    public final void E(boolean z) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
        w22 w22Var = chatAttachAlertPhotoLayout.d;
        if (w22Var != null && w22Var.h1 != z) {
            w22Var.T0(z, true);
            chatAttachAlertPhotoLayout.s1.a(!w22Var.h1, true);
        }
    }

    @Override
    public final void F() {
        s62 s62Var = this.b.Q;
        int childCount = s62Var.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = s62Var.getChildAt(i);
            if (childAt instanceof cd8) {
                ((cd8) childAt).h(true);
            }
        }
    }

    @Override
    public final void L(int i, okc okcVar, boolean z, int i2, int i3, boolean z2) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
        w22 w22Var = chatAttachAlertPhotoLayout.d;
        w22Var.u4 = true;
        boolean z3 = ChatAttachAlertPhotoLayout.J1;
        ks6 t0 = chatAttachAlertPhotoLayout.t0(i);
        if (t0 != null) {
            t0.s = okcVar;
        }
        HashMap hashMap = ChatAttachAlertPhotoLayout.L1;
        if (hashMap.isEmpty() && t0 != null) {
            chatAttachAlertPhotoLayout.e0(t0, -1);
        }
        if (!w22Var.M(w22Var.j0().getText())) {
            w22Var.B();
            if (PhotoViewer.r0().v7) {
                ArrayList arrayList = ChatAttachAlertPhotoLayout.M1;
                if (!hashMap.isEmpty()) {
                    for (int i4 = 0; i4 < arrayList.size(); i4++) {
                        Object obj = hashMap.get(arrayList.get(i4));
                        if (obj instanceof ks6) {
                            ks6 ks6Var = (ks6) obj;
                            if (i4 == 0) {
                                CharSequence[] charSequenceArr = {PhotoViewer.r0().w7};
                                ks6Var.n = gw6.d0(xgc.t0).Y(charSequenceArr, false, true);
                                CharSequence charSequence = charSequenceArr[0];
                                ks6Var.a = charSequence;
                                if (w22Var.M(charSequence)) {
                                    return;
                                }
                            } else {
                                ks6Var.a = null;
                            }
                        }
                    }
                }
            }
            if (w22Var != null) {
                w22Var.M2 = false;
            }
            PhotoViewer.r0();
            PhotoViewer.r0().P = false;
            PhotoViewer.r0().v2 = false;
            qj.X(w22Var.N2, w22Var.k0(), w22Var.f0() + ChatAttachAlertPhotoLayout.L1.size(), new n62(this, z, i2, z2));
        }
    }

    @Override
    public final hi8 M(s87 s87Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        vg0 vg0Var;
        hi8 closeIntoObject;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
        w22 w22Var = chatAttachAlertPhotoLayout.d;
        if (z2 && (vg0Var = w22Var.a2) != null && (closeIntoObject = ((rr5) vg0Var.b).getCloseIntoObject()) != null) {
            return closeIntoObject;
        }
        boolean z3 = ChatAttachAlertPhotoLayout.J1;
        cd8 s0 = chatAttachAlertPhotoLayout.s0(i);
        if (s0 != null) {
            int[] iArr = new int[2];
            s0.getImageView().getLocationInWindow(iArr);
            hi8 hi8Var = new hi8();
            hi8Var.b = iArr[0];
            hi8Var.c = iArr[1];
            hi8Var.d = chatAttachAlertPhotoLayout.Q;
            ImageReceiver imageReceiver = s0.getImageView().getImageReceiver();
            hi8Var.a = imageReceiver;
            hi8Var.e = imageReceiver.p();
            hi8Var.k = s0.getScale();
            hi8Var.i = (int) w22Var.i0();
            s0.h(false);
            return hi8Var;
        }
        return null;
    }

    @Override
    public final void X(int i) {
        boolean z = ChatAttachAlertPhotoLayout.J1;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
        cd8 s0 = chatAttachAlertPhotoLayout.s0(i);
        if (s0 != null) {
            s0.getImageView().r();
            ks6 t0 = chatAttachAlertPhotoLayout.t0(i);
            if (t0 != null) {
                int i2 = t0.C;
                if (t0.g != null) {
                    s0.getImageView().p(t0.g, null, wtb.R4);
                } else if (t0.c != null) {
                    s0.getImageView().p(t0.c, null, wtb.R4);
                } else if (t0.I != null) {
                    s0.getImageView().s(t0.J, t0.K, true);
                    if (t0.b) {
                        af0 imageView = s0.getImageView();
                        StringBuilder m = cn9.m(i2, "vthumb://", ":");
                        m.append(t0.I);
                        imageView.p(m.toString(), null, wtb.R4);
                        return;
                    }
                    af0 imageView2 = s0.getImageView();
                    StringBuilder m2 = cn9.m(i2, "thumb://", ":");
                    m2.append(t0.I);
                    imageView2.p(m2.toString(), null, wtb.R4);
                } else {
                    s0.getImageView().setImageDrawable(wtb.R4);
                }
            }
        }
    }

    @Override
    public final long a() {
        e eVar = this.b.d.k1;
        if (eVar instanceof bw1) {
            return ((bw1) eVar).a();
        }
        return 0L;
    }

    @Override
    public final void b0(int i) {
        boolean z = ChatAttachAlertPhotoLayout.J1;
        cd8 s0 = this.b.s0(i);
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
                if (obj instanceof ks6) {
                    ks6 ks6Var = (ks6) obj;
                    charSequence2 = ks6Var.a;
                    arrayList = ks6Var.n;
                } else {
                    charSequence2 = null;
                    arrayList = null;
                }
                if (obj instanceof os6) {
                    os6 os6Var = (os6) obj;
                    charSequence2 = os6Var.I;
                    arrayList = os6Var.n;
                }
                ArrayList arrayList3 = arrayList;
                if (charSequence2 != null && arrayList3 != null) {
                    if (!(charSequence2 instanceof Spannable)) {
                        spannableStringBuilder = new SpannableStringBuilder(charSequence2);
                    } else {
                        spannableStringBuilder = charSequence2;
                    }
                    s87.b(spannableStringBuilder, arrayList3, false, false, false, false, 0);
                    charSequence2 = spannableStringBuilder;
                }
                this.b.d.j0().setText(om.cloneSpans(charSequence2, 3));
            }
        }
    }

    @Override
    public final void j() {
        boolean z = ChatAttachAlertPhotoLayout.J1;
    }

    @Override
    public final fr5 k(int i) {
        boolean z = ChatAttachAlertPhotoLayout.J1;
        cd8 s0 = this.b.s0(i);
        if (s0 != null) {
            return s0.getImageView().getImageReceiver().p();
        }
        return null;
    }

    @Override
    public final boolean l() {
        w22 w22Var = this.b.d;
        if (w22Var != null && (w22Var.k1 instanceof bw1)) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean p() {
        w22 w22Var = this.b.d;
        if (w22Var != null && w22Var.L2 != null) {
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
        s87 s87Var;
        w22 w22Var = this.b.d;
        if (w22Var != null && (s87Var = w22Var.L2) != null && s87Var.p5()) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean y() {
        w22 w22Var = this.b.d;
        if (!w22Var.G0 && !w22Var.I0) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean z() {
        w22 w22Var = this.b.d;
        if (w22Var != null && w22Var.h1) {
            return true;
        }
        return false;
    }
}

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
        uy uyVar = chatAttachAlertPhotoLayout.d.b;
        if (uyVar != null) {
            uyVar.setScaleX(1.0f);
            uyVar.setScaleY(1.0f);
        }
        int childCount = s62Var.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = s62Var.getChildAt(i);
            if (childAt instanceof le8) {
                le8 le8Var = (le8) childAt;
                le8Var.getImageView().getImageReceiver().v0(true, true);
                le8Var.h(true);
            }
        }
        chatAttachAlertPhotoLayout.F0();
        pl.f3(new bp1(this, (byte) 24), 150L);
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
            if (childAt instanceof le8) {
                ((le8) childAt).h(true);
            }
        }
    }

    @Override
    public final void L(int i, emc emcVar, boolean z, int i2, int i3, boolean z2) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
        w22 w22Var = chatAttachAlertPhotoLayout.d;
        w22Var.u4 = true;
        boolean z3 = ChatAttachAlertPhotoLayout.J1;
        ws6 t0 = chatAttachAlertPhotoLayout.t0(i);
        if (t0 != null) {
            t0.s = emcVar;
        }
        HashMap hashMap = ChatAttachAlertPhotoLayout.L1;
        if (hashMap.isEmpty() && t0 != null) {
            chatAttachAlertPhotoLayout.e0(t0, -1);
        }
        if (!w22Var.M(w22Var.j0().getText())) {
            w22Var.C();
            if (PhotoViewer.r0().v7) {
                ArrayList arrayList = ChatAttachAlertPhotoLayout.M1;
                if (!hashMap.isEmpty()) {
                    for (int i4 = 0; i4 < arrayList.size(); i4++) {
                        Object obj = hashMap.get(arrayList.get(i4));
                        if (obj instanceof ws6) {
                            ws6 ws6Var = (ws6) obj;
                            if (i4 == 0) {
                                CharSequence[] charSequenceArr = {PhotoViewer.r0().w7};
                                ws6Var.n = sw6.d0(nic.t0).Y(charSequenceArr, false, true);
                                CharSequence charSequence = charSequenceArr[0];
                                ws6Var.a = charSequence;
                                if (w22Var.M(charSequence)) {
                                    return;
                                }
                            } else {
                                ws6Var.a = null;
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
            rj.X(w22Var.N2, w22Var.k0(), w22Var.f0() + ChatAttachAlertPhotoLayout.L1.size(), new n62(this, z, i2, z2));
        }
    }

    @Override
    public final pj8 M(e97 e97Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        wg0 wg0Var;
        pj8 closeIntoObject;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
        w22 w22Var = chatAttachAlertPhotoLayout.d;
        if (z2 && (wg0Var = w22Var.a2) != null && (closeIntoObject = ((as5) wg0Var.b).getCloseIntoObject()) != null) {
            return closeIntoObject;
        }
        boolean z3 = ChatAttachAlertPhotoLayout.J1;
        le8 s0 = chatAttachAlertPhotoLayout.s0(i);
        if (s0 != null) {
            int[] iArr = new int[2];
            s0.getImageView().getLocationInWindow(iArr);
            pj8 pj8Var = new pj8();
            pj8Var.b = iArr[0];
            pj8Var.c = iArr[1];
            pj8Var.d = chatAttachAlertPhotoLayout.Q;
            ImageReceiver imageReceiver = s0.getImageView().getImageReceiver();
            pj8Var.a = imageReceiver;
            pj8Var.e = imageReceiver.p();
            pj8Var.k = s0.getScale();
            pj8Var.i = (int) w22Var.i0();
            s0.h(false);
            return pj8Var;
        }
        return null;
    }

    @Override
    public final void X(int i) {
        boolean z = ChatAttachAlertPhotoLayout.J1;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
        le8 s0 = chatAttachAlertPhotoLayout.s0(i);
        if (s0 != null) {
            s0.getImageView().r();
            ws6 t0 = chatAttachAlertPhotoLayout.t0(i);
            if (t0 != null) {
                int i2 = t0.C;
                if (t0.g != null) {
                    s0.getImageView().p(t0.g, null, lvb.R4);
                } else if (t0.c != null) {
                    s0.getImageView().p(t0.c, null, lvb.R4);
                } else if (t0.I != null) {
                    s0.getImageView().s(t0.J, t0.K, true);
                    if (t0.b) {
                        bf0 imageView = s0.getImageView();
                        StringBuilder l = io9.l(i2, "vthumb://", ":");
                        l.append(t0.I);
                        imageView.p(l.toString(), null, lvb.R4);
                        return;
                    }
                    bf0 imageView2 = s0.getImageView();
                    StringBuilder l2 = io9.l(i2, "thumb://", ":");
                    l2.append(t0.I);
                    imageView2.p(l2.toString(), null, lvb.R4);
                } else {
                    s0.getImageView().setImageDrawable(lvb.R4);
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
        le8 s0 = this.b.s0(i);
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
                if (obj instanceof ws6) {
                    ws6 ws6Var = (ws6) obj;
                    charSequence2 = ws6Var.a;
                    arrayList = ws6Var.n;
                } else {
                    charSequence2 = null;
                    arrayList = null;
                }
                if (obj instanceof at6) {
                    at6 at6Var = (at6) obj;
                    charSequence2 = at6Var.I;
                    arrayList = at6Var.n;
                }
                ArrayList arrayList3 = arrayList;
                if (charSequence2 != null && arrayList3 != null) {
                    if (!(charSequence2 instanceof Spannable)) {
                        spannableStringBuilder = new SpannableStringBuilder(charSequence2);
                    } else {
                        spannableStringBuilder = charSequence2;
                    }
                    e97.b(spannableStringBuilder, arrayList3, false, false, false, false, 0);
                    charSequence2 = spannableStringBuilder;
                }
                this.b.d.j0().setText(pm.cloneSpans(charSequence2, 3));
            }
        }
    }

    @Override
    public final void j() {
        boolean z = ChatAttachAlertPhotoLayout.J1;
    }

    @Override
    public final or5 k(int i) {
        boolean z = ChatAttachAlertPhotoLayout.J1;
        le8 s0 = this.b.s0(i);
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
        e97 e97Var;
        w22 w22Var = this.b.d;
        if (w22Var != null && (e97Var = w22Var.L2) != null && e97Var.q5()) {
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

package defpackage;

import android.os.Build;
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
public final class m62 extends s62 {
    public final ChatAttachAlertPhotoLayout b;

    public m62(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout) {
        super(chatAttachAlertPhotoLayout);
        this.b = chatAttachAlertPhotoLayout;
    }

    @Override
    public final void C() {
        boolean z = ChatAttachAlertPhotoLayout.x1;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
        chatAttachAlertPhotoLayout.q0();
        hm.d3(new zo1(this, (byte) 24), 150L);
        chatAttachAlertPhotoLayout.E(ChatAttachAlertPhotoLayout.z1.size());
    }

    @Override
    public final void E(boolean z) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
        o22 o22Var = chatAttachAlertPhotoLayout.b;
        if (o22Var != null && o22Var.W1 != z) {
            o22Var.r1(z, true);
            chatAttachAlertPhotoLayout.i1.a(!o22Var.W1, true);
        }
    }

    @Override
    public final void F() {
        j62 j62Var = this.b.F;
        int childCount = j62Var.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = j62Var.getChildAt(i);
            if (childAt instanceof ma8) {
                ((ma8) childAt).g(true);
            }
        }
    }

    @Override
    public final void L(int i, qhc qhcVar, boolean z, int i2, int i3, boolean z2) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
        o22 o22Var = chatAttachAlertPhotoLayout.b;
        o22Var.s4 = true;
        boolean z3 = ChatAttachAlertPhotoLayout.x1;
        lq6 e0 = chatAttachAlertPhotoLayout.e0(i);
        if (e0 != null) {
            e0.s = qhcVar;
        }
        HashMap hashMap = ChatAttachAlertPhotoLayout.z1;
        if (hashMap.isEmpty() && e0 != null) {
            chatAttachAlertPhotoLayout.Q(e0, -1);
        }
        if (!o22Var.H0(o22Var.V0().getText())) {
            o22Var.F0();
            if (PhotoViewer.r0().v7) {
                ArrayList arrayList = ChatAttachAlertPhotoLayout.A1;
                if (!hashMap.isEmpty()) {
                    for (int i4 = 0; i4 < arrayList.size(); i4++) {
                        Object obj = hashMap.get(arrayList.get(i4));
                        if (obj instanceof lq6) {
                            lq6 lq6Var = (lq6) obj;
                            if (i4 == 0) {
                                CharSequence[] charSequenceArr = {PhotoViewer.r0().w7};
                                lq6Var.n = iu6.d0(aec.t0).Y(charSequenceArr, false, true);
                                CharSequence charSequence = charSequenceArr[0];
                                lq6Var.a = charSequence;
                                if (o22Var.H0(charSequence)) {
                                    return;
                                }
                            } else {
                                lq6Var.a = null;
                            }
                        }
                    }
                }
            }
            if (o22Var != null) {
                o22Var.F3 = false;
            }
            PhotoViewer.r0();
            PhotoViewer.r0().P = false;
            PhotoViewer.r0().v2 = false;
            jk.X(o22Var.G3, o22Var.W0(), o22Var.S0() + ChatAttachAlertPhotoLayout.z1.size(), new e62(this, z, i2, z2));
        }
    }

    @Override
    public final pf8 M(s67 s67Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        yg0 yg0Var;
        pf8 closeIntoObject;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
        o22 o22Var = chatAttachAlertPhotoLayout.b;
        if (z2 && (yg0Var = o22Var.O2) != null && (closeIntoObject = ((tp5) yg0Var.b).getCloseIntoObject()) != null) {
            return closeIntoObject;
        }
        boolean z3 = ChatAttachAlertPhotoLayout.x1;
        ma8 d0 = chatAttachAlertPhotoLayout.d0(i);
        if (d0 != null) {
            int[] iArr = new int[2];
            d0.getImageView().getLocationInWindow(iArr);
            if (Build.VERSION.SDK_INT < 26) {
                iArr[0] = iArr[0] - o22Var.Q();
            }
            pf8 pf8Var = new pf8();
            pf8Var.b = iArr[0];
            pf8Var.c = iArr[1];
            pf8Var.d = chatAttachAlertPhotoLayout.F;
            ImageReceiver imageReceiver = d0.getImageView().getImageReceiver();
            pf8Var.a = imageReceiver;
            pf8Var.e = imageReceiver.p();
            pf8Var.k = d0.getScale();
            pf8Var.i = (int) o22Var.U0();
            d0.g(false);
            return pf8Var;
        }
        return null;
    }

    @Override
    public final void X(int i) {
        boolean z = ChatAttachAlertPhotoLayout.x1;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
        ma8 d0 = chatAttachAlertPhotoLayout.d0(i);
        if (d0 != null) {
            d0.getImageView().r();
            lq6 e0 = chatAttachAlertPhotoLayout.e0(i);
            if (e0 != null) {
                int i2 = e0.C;
                if (e0.g != null) {
                    d0.getImageView().p(e0.g, null, brb.R4);
                } else if (e0.c != null) {
                    d0.getImageView().p(e0.c, null, brb.R4);
                } else if (e0.I != null) {
                    d0.getImageView().s(e0.J, e0.K, true);
                    if (e0.b) {
                        df0 imageView = d0.getImageView();
                        StringBuilder m = mk9.m(i2, "vthumb://", ":");
                        m.append(e0.I);
                        imageView.p(m.toString(), null, brb.R4);
                        return;
                    }
                    df0 imageView2 = d0.getImageView();
                    StringBuilder m2 = mk9.m(i2, "thumb://", ":");
                    m2.append(e0.I);
                    imageView2.p(m2.toString(), null, brb.R4);
                } else {
                    d0.getImageView().setImageDrawable(brb.R4);
                }
            }
        }
    }

    @Override
    public final long a() {
        e eVar = this.b.b.Z1;
        if (eVar instanceof zv1) {
            return ((zv1) eVar).a();
        }
        return 0L;
    }

    @Override
    public final void b0(int i) {
        boolean z = ChatAttachAlertPhotoLayout.x1;
        ma8 d0 = this.b.d0(i);
        if (d0 != null) {
            d0.g(true);
        }
    }

    @Override
    public final void e() {
        boolean z = ChatAttachAlertPhotoLayout.x1;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
        chatAttachAlertPhotoLayout.o0();
        chatAttachAlertPhotoLayout.t0(-1, true);
    }

    @Override
    public final void f(CharSequence charSequence) {
        CharSequence charSequence2;
        ArrayList arrayList;
        SpannableStringBuilder spannableStringBuilder;
        HashMap hashMap = ChatAttachAlertPhotoLayout.z1;
        if (hashMap.size() > 0) {
            ArrayList arrayList2 = ChatAttachAlertPhotoLayout.A1;
            if (arrayList2.size() > 0) {
                Object obj = hashMap.get(arrayList2.get(0));
                if (obj instanceof lq6) {
                    lq6 lq6Var = (lq6) obj;
                    charSequence2 = lq6Var.a;
                    arrayList = lq6Var.n;
                } else {
                    charSequence2 = null;
                    arrayList = null;
                }
                if (obj instanceof pq6) {
                    pq6 pq6Var = (pq6) obj;
                    charSequence2 = pq6Var.I;
                    arrayList = pq6Var.n;
                }
                ArrayList arrayList3 = arrayList;
                if (charSequence2 != null && arrayList3 != null) {
                    if (!(charSequence2 instanceof Spannable)) {
                        spannableStringBuilder = new SpannableStringBuilder(charSequence2);
                    } else {
                        spannableStringBuilder = charSequence2;
                    }
                    s67.b(spannableStringBuilder, arrayList3, false, false, false, false, 0);
                    charSequence2 = spannableStringBuilder;
                }
                this.b.b.V0().setText(hn.cloneSpans(charSequence2, 3));
            }
        }
    }

    @Override
    public final void j() {
        boolean z = ChatAttachAlertPhotoLayout.x1;
    }

    @Override
    public final hp5 k(int i) {
        boolean z = ChatAttachAlertPhotoLayout.x1;
        ma8 d0 = this.b.d0(i);
        if (d0 != null) {
            return d0.getImageView().getImageReceiver().p();
        }
        return null;
    }

    @Override
    public final boolean l() {
        o22 o22Var = this.b.b;
        if (o22Var != null && (o22Var.Z1 instanceof zv1)) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean p() {
        o22 o22Var = this.b.b;
        if (o22Var != null && o22Var.E3 != null) {
            return true;
        }
        return false;
    }

    @Override
    public final void r() {
        boolean z = ChatAttachAlertPhotoLayout.x1;
        this.b.t0(-1, false);
    }

    @Override
    public final boolean v() {
        s67 s67Var;
        o22 o22Var = this.b.b;
        if (o22Var != null && (s67Var = o22Var.E3) != null && s67Var.o5()) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean y() {
        o22 o22Var = this.b.b;
        if (!o22Var.z1 && !o22Var.B1) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean z() {
        o22 o22Var = this.b.b;
        if (o22Var != null && o22Var.W1) {
            return true;
        }
        return false;
    }
}

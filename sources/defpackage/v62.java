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
public final class v62 extends c72 {
    public final ChatAttachAlertPhotoLayout b;

    public v62(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout) {
        super(chatAttachAlertPhotoLayout);
        this.b = chatAttachAlertPhotoLayout;
    }

    @Override
    public final void C() {
        boolean z = ChatAttachAlertPhotoLayout.Q1;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
        s62 s62Var = chatAttachAlertPhotoLayout.Q;
        ez ezVar = chatAttachAlertPhotoLayout.d.b;
        if (ezVar != null) {
            ezVar.setScaleX(1.0f);
            ezVar.setScaleY(1.0f);
        }
        int childCount = s62Var.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = s62Var.getChildAt(i);
            if (childAt instanceof li8) {
                li8 li8Var = (li8) childAt;
                li8Var.getImageView().getImageReceiver().t0(true, true);
                li8Var.k(true);
            }
        }
        chatAttachAlertPhotoLayout.L0();
        bm.h3(new ep1(this, (byte) 24), 150L);
        chatAttachAlertPhotoLayout.P(ChatAttachAlertPhotoLayout.S1.size());
    }

    @Override
    public final void E(boolean z) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
        u22 u22Var = chatAttachAlertPhotoLayout.d;
        if (u22Var != null && u22Var.h1 != z) {
            u22Var.T0(z, true);
            chatAttachAlertPhotoLayout.y1.a(!u22Var.h1, true);
        }
    }

    @Override
    public final void F() {
        s62 s62Var = this.b.Q;
        int childCount = s62Var.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = s62Var.getChildAt(i);
            if (childAt instanceof li8) {
                ((li8) childAt).k(true);
            }
        }
    }

    @Override
    public final void L(int i, fsc fscVar, boolean z, int i2, int i3, boolean z2) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
        u22 u22Var = chatAttachAlertPhotoLayout.d;
        u22Var.u4 = true;
        boolean z3 = ChatAttachAlertPhotoLayout.Q1;
        xv6 x0 = chatAttachAlertPhotoLayout.x0(i);
        if (x0 != null) {
            x0.s = fscVar;
        }
        HashMap hashMap = ChatAttachAlertPhotoLayout.S1;
        if (hashMap.isEmpty() && x0 != null) {
            chatAttachAlertPhotoLayout.e0(x0, -1);
        }
        if (!u22Var.L(u22Var.i0().getText())) {
            u22Var.C();
            if (PhotoViewer.s0().w7) {
                ArrayList arrayList = ChatAttachAlertPhotoLayout.T1;
                if (!hashMap.isEmpty()) {
                    for (int i4 = 0; i4 < arrayList.size(); i4++) {
                        Object obj = hashMap.get(arrayList.get(i4));
                        if (obj instanceof xv6) {
                            xv6 xv6Var = (xv6) obj;
                            if (i4 == 0) {
                                CharSequence[] charSequenceArr = {PhotoViewer.s0().x7};
                                xv6Var.n = uz6.e0(znc.t0).Z(charSequenceArr, false, true);
                                CharSequence charSequence = charSequenceArr[0];
                                xv6Var.a = charSequence;
                                if (u22Var.L(charSequence)) {
                                    return;
                                }
                            } else {
                                xv6Var.a = null;
                            }
                        }
                    }
                }
            }
            if (u22Var != null) {
                u22Var.M2 = false;
            }
            PhotoViewer.s0();
            PhotoViewer.s0().P = false;
            PhotoViewer.s0().v2 = false;
            dk.X(u22Var.N2, u22Var.j0(), u22Var.e0() + ChatAttachAlertPhotoLayout.S1.size(), new n62(this, z, i2, z2));
        }
    }

    @Override
    public final rn8 M(fc7 fc7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        gh0 gh0Var;
        rn8 closeIntoObject;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
        u22 u22Var = chatAttachAlertPhotoLayout.d;
        if (z2 && (gh0Var = u22Var.a2) != null && (closeIntoObject = ((uu5) gh0Var.b).getCloseIntoObject()) != null) {
            return closeIntoObject;
        }
        boolean z3 = ChatAttachAlertPhotoLayout.Q1;
        li8 w0 = chatAttachAlertPhotoLayout.w0(i);
        if (w0 != null) {
            int[] iArr = new int[2];
            w0.getImageView().getLocationInWindow(iArr);
            rn8 rn8Var = new rn8();
            rn8Var.b = iArr[0];
            rn8Var.c = iArr[1];
            rn8Var.d = chatAttachAlertPhotoLayout.Q;
            ImageReceiver imageReceiver = w0.getImageView().getImageReceiver();
            rn8Var.a = imageReceiver;
            rn8Var.e = imageReceiver.o();
            rn8Var.k = w0.getScale();
            rn8Var.i = (int) u22Var.h0();
            w0.k(false);
            return rn8Var;
        }
        return null;
    }

    @Override
    public final void X(int i) {
        boolean z = ChatAttachAlertPhotoLayout.Q1;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
        li8 w0 = chatAttachAlertPhotoLayout.w0(i);
        if (w0 != null) {
            w0.getImageView().r();
            xv6 x0 = chatAttachAlertPhotoLayout.x0(i);
            if (x0 != null) {
                int i2 = x0.C;
                if (x0.g != null) {
                    w0.getImageView().p(x0.g, null, w0.getPlaceholder());
                } else if (x0.c != null) {
                    w0.getImageView().p(x0.c, null, w0.getPlaceholder());
                } else if (x0.I != null) {
                    w0.getImageView().s(x0.J, x0.K, true);
                    if (x0.b) {
                        mf0 imageView = w0.getImageView();
                        StringBuilder m = nu9.m(i2, "vthumb://", ":");
                        m.append(x0.I);
                        imageView.p(m.toString(), null, w0.getPlaceholder());
                        return;
                    }
                    mf0 imageView2 = w0.getImageView();
                    StringBuilder m2 = nu9.m(i2, "thumb://", ":");
                    m2.append(x0.I);
                    imageView2.p(m2.toString(), null, w0.getPlaceholder());
                } else {
                    w0.getImageView().setImageDrawable(w0.getPlaceholder());
                }
            }
        }
    }

    @Override
    public final long a() {
        e eVar = this.b.d.k1;
        if (eVar instanceof zv1) {
            return ((zv1) eVar).a();
        }
        return 0L;
    }

    @Override
    public final void b0(int i) {
        boolean z = ChatAttachAlertPhotoLayout.Q1;
        li8 w0 = this.b.w0(i);
        if (w0 != null) {
            w0.k(true);
        }
    }

    @Override
    public final void e() {
        boolean z = ChatAttachAlertPhotoLayout.Q1;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
        chatAttachAlertPhotoLayout.J0();
        chatAttachAlertPhotoLayout.O0(-1, true);
    }

    @Override
    public final void f(CharSequence charSequence) {
        CharSequence charSequence2;
        ArrayList arrayList;
        SpannableStringBuilder spannableStringBuilder;
        HashMap hashMap = ChatAttachAlertPhotoLayout.S1;
        if (hashMap.size() > 0) {
            ArrayList arrayList2 = ChatAttachAlertPhotoLayout.T1;
            if (arrayList2.size() > 0) {
                Object obj = hashMap.get(arrayList2.get(0));
                if (obj instanceof xv6) {
                    xv6 xv6Var = (xv6) obj;
                    charSequence2 = xv6Var.a;
                    arrayList = xv6Var.n;
                } else {
                    charSequence2 = null;
                    arrayList = null;
                }
                if (obj instanceof bw6) {
                    bw6 bw6Var = (bw6) obj;
                    charSequence2 = bw6Var.I;
                    arrayList = bw6Var.n;
                }
                ArrayList arrayList3 = arrayList;
                if (charSequence2 != null && arrayList3 != null) {
                    if (!(charSequence2 instanceof Spannable)) {
                        spannableStringBuilder = new SpannableStringBuilder(charSequence2);
                    } else {
                        spannableStringBuilder = charSequence2;
                    }
                    fc7.b(spannableStringBuilder, arrayList3, false, false, false, false, 0);
                    charSequence2 = spannableStringBuilder;
                }
                this.b.d.i0().setText(bn.cloneSpans(charSequence2, 3));
            }
        }
    }

    @Override
    public final void j() {
        boolean z = ChatAttachAlertPhotoLayout.Q1;
    }

    @Override
    public final iu5 k(int i) {
        boolean z = ChatAttachAlertPhotoLayout.Q1;
        li8 w0 = this.b.w0(i);
        if (w0 != null) {
            return w0.getImageView().getImageReceiver().o();
        }
        return null;
    }

    @Override
    public final boolean l() {
        u22 u22Var = this.b.d;
        if (u22Var != null && (u22Var.k1 instanceof zv1)) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean p() {
        u22 u22Var = this.b.d;
        if (u22Var != null && u22Var.L2 != null) {
            return true;
        }
        return false;
    }

    @Override
    public final void r() {
        boolean z = ChatAttachAlertPhotoLayout.Q1;
        this.b.O0(-1, false);
    }

    @Override
    public final boolean v() {
        fc7 fc7Var;
        u22 u22Var = this.b.d;
        if (u22Var != null && (fc7Var = u22Var.L2) != null && fc7Var.B5()) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean y() {
        u22 u22Var = this.b.d;
        if (!u22Var.G0 && !u22Var.I0) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean z() {
        u22 u22Var = this.b.d;
        if (u22Var != null && u22Var.h1) {
            return true;
        }
        return false;
    }
}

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
public final class d82 extends k82 {
    public final ChatAttachAlertPhotoLayout b;

    public d82(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout) {
        super(chatAttachAlertPhotoLayout);
        this.b = chatAttachAlertPhotoLayout;
    }

    @Override
    public final void C() {
        boolean z = ChatAttachAlertPhotoLayout.T1;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
        a82 a82Var = chatAttachAlertPhotoLayout.T;
        jz jzVar = chatAttachAlertPhotoLayout.d.b;
        if (jzVar != null) {
            jzVar.setScaleX(1.0f);
            jzVar.setScaleY(1.0f);
        }
        int childCount = a82Var.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = a82Var.getChildAt(i);
            if (childAt instanceof mn8) {
                mn8 mn8Var = (mn8) childAt;
                mn8Var.getImageView().getImageReceiver().u0(true, true);
                mn8Var.k(true);
            }
        }
        chatAttachAlertPhotoLayout.L0();
        cm.g3(new fq1(this, (byte) 23), 150L);
        chatAttachAlertPhotoLayout.O(ChatAttachAlertPhotoLayout.V1.size());
    }

    @Override
    public final void E(boolean z) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
        d42 d42Var = chatAttachAlertPhotoLayout.d;
        if (d42Var != null && d42Var.k1 != z) {
            d42Var.T0(z, true);
            chatAttachAlertPhotoLayout.B1.a(!d42Var.k1, true);
        }
    }

    @Override
    public final void F() {
        a82 a82Var = this.b.T;
        int childCount = a82Var.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = a82Var.getChildAt(i);
            if (childAt instanceof mn8) {
                ((mn8) childAt).k(true);
            }
        }
    }

    @Override
    public final void L(int i, byc bycVar, boolean z, int i2, int i3, boolean z2) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
        d42 d42Var = chatAttachAlertPhotoLayout.d;
        d42Var.x4 = true;
        boolean z3 = ChatAttachAlertPhotoLayout.T1;
        p07 w0 = chatAttachAlertPhotoLayout.w0(i);
        if (w0 != null) {
            w0.s = bycVar;
        }
        HashMap hashMap = ChatAttachAlertPhotoLayout.V1;
        if (hashMap.isEmpty() && w0 != null) {
            chatAttachAlertPhotoLayout.e0(w0, -1);
        }
        if (!d42Var.K(d42Var.i0().getText())) {
            d42Var.B();
            if (PhotoViewer.q0().z7) {
                ArrayList arrayList = ChatAttachAlertPhotoLayout.W1;
                if (!hashMap.isEmpty()) {
                    for (int i4 = 0; i4 < arrayList.size(); i4++) {
                        Object obj = hashMap.get(arrayList.get(i4));
                        if (obj instanceof p07) {
                            p07 p07Var = (p07) obj;
                            if (i4 == 0) {
                                CharSequence[] charSequenceArr = {PhotoViewer.q0().A7};
                                p07Var.n = l47.d0(ztc.w0).Y(charSequenceArr, false, true);
                                CharSequence charSequence = charSequenceArr[0];
                                p07Var.a = charSequence;
                                if (d42Var.K(charSequence)) {
                                    return;
                                }
                            } else {
                                p07Var.a = null;
                            }
                        }
                    }
                }
            }
            if (d42Var != null) {
                d42Var.P2 = false;
            }
            PhotoViewer.q0();
            PhotoViewer.q0().S = false;
            PhotoViewer.q0().y2 = false;
            ek.X(d42Var.Q2, d42Var.j0(), d42Var.e0() + ChatAttachAlertPhotoLayout.V1.size(), new v72(this, z, i2, z2));
        }
    }

    @Override
    public final qs8 M(ug7 ug7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        rh0 rh0Var;
        qs8 closeIntoObject;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
        d42 d42Var = chatAttachAlertPhotoLayout.d;
        if (z2 && (rh0Var = d42Var.d2) != null && (closeIntoObject = ((ez5) rh0Var.b).getCloseIntoObject()) != null) {
            return closeIntoObject;
        }
        boolean z3 = ChatAttachAlertPhotoLayout.T1;
        mn8 v0 = chatAttachAlertPhotoLayout.v0(i);
        if (v0 != null) {
            int[] iArr = new int[2];
            v0.getImageView().getLocationInWindow(iArr);
            qs8 qs8Var = new qs8();
            qs8Var.b = iArr[0];
            qs8Var.c = iArr[1];
            qs8Var.d = chatAttachAlertPhotoLayout.T;
            ImageReceiver imageReceiver = v0.getImageView().getImageReceiver();
            qs8Var.a = imageReceiver;
            qs8Var.e = imageReceiver.o();
            qs8Var.k = v0.getScale();
            qs8Var.i = (int) d42Var.h0();
            v0.k(false);
            return qs8Var;
        }
        return null;
    }

    @Override
    public final void X(int i) {
        boolean z = ChatAttachAlertPhotoLayout.T1;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
        mn8 v0 = chatAttachAlertPhotoLayout.v0(i);
        if (v0 != null) {
            v0.getImageView().r();
            p07 w0 = chatAttachAlertPhotoLayout.w0(i);
            if (w0 != null) {
                int i2 = w0.C;
                if (w0.g != null) {
                    v0.getImageView().p(w0.g, null, v0.getPlaceholder());
                } else if (w0.c != null) {
                    v0.getImageView().p(w0.c, null, v0.getPlaceholder());
                } else if (w0.I != null) {
                    v0.getImageView().s(w0.J, w0.K, true);
                    if (w0.b) {
                        xf0 imageView = v0.getImageView();
                        StringBuilder m = le9.m(i2, "vthumb://", ":");
                        m.append(w0.I);
                        imageView.p(m.toString(), null, v0.getPlaceholder());
                        return;
                    }
                    xf0 imageView2 = v0.getImageView();
                    StringBuilder m2 = le9.m(i2, "thumb://", ":");
                    m2.append(w0.I);
                    imageView2.p(m2.toString(), null, v0.getPlaceholder());
                } else {
                    v0.getImageView().setImageDrawable(v0.getPlaceholder());
                }
            }
        }
    }

    @Override
    public final long a() {
        e eVar = this.b.d.n1;
        if (eVar instanceof zw1) {
            return ((zw1) eVar).a();
        }
        return 0L;
    }

    @Override
    public final void b0(int i) {
        boolean z = ChatAttachAlertPhotoLayout.T1;
        mn8 v0 = this.b.v0(i);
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
                if (obj instanceof p07) {
                    p07 p07Var = (p07) obj;
                    charSequence2 = p07Var.a;
                    arrayList = p07Var.n;
                } else {
                    charSequence2 = null;
                    arrayList = null;
                }
                if (obj instanceof t07) {
                    t07 t07Var = (t07) obj;
                    charSequence2 = t07Var.I;
                    arrayList = t07Var.n;
                }
                ArrayList arrayList3 = arrayList;
                if (charSequence2 != null && arrayList3 != null) {
                    if (!(charSequence2 instanceof Spannable)) {
                        spannableStringBuilder = new SpannableStringBuilder(charSequence2);
                    } else {
                        spannableStringBuilder = charSequence2;
                    }
                    ug7.b(spannableStringBuilder, arrayList3, false, false, false, false, 0);
                    charSequence2 = spannableStringBuilder;
                }
                this.b.d.i0().setText(cn.cloneSpans(charSequence2, 3));
            }
        }
    }

    @Override
    public final void j() {
        boolean z = ChatAttachAlertPhotoLayout.T1;
    }

    @Override
    public final sy5 k(int i) {
        boolean z = ChatAttachAlertPhotoLayout.T1;
        mn8 v0 = this.b.v0(i);
        if (v0 != null) {
            return v0.getImageView().getImageReceiver().o();
        }
        return null;
    }

    @Override
    public final boolean l() {
        d42 d42Var = this.b.d;
        if (d42Var != null && (d42Var.n1 instanceof zw1)) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean p() {
        d42 d42Var = this.b.d;
        if (d42Var != null && d42Var.O2 != null) {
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
        ug7 ug7Var;
        d42 d42Var = this.b.d;
        if (d42Var != null && (ug7Var = d42Var.O2) != null && ug7Var.w5()) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean y() {
        d42 d42Var = this.b.d;
        if (!d42Var.J0 && !d42Var.L0) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean z() {
        d42 d42Var = this.b.d;
        if (d42Var != null && d42Var.k1) {
            return true;
        }
        return false;
    }
}

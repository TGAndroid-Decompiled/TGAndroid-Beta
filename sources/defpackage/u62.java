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
public final class u62 extends b72 {
    public final ChatAttachAlertPhotoLayout b;

    public u62(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout) {
        super(chatAttachAlertPhotoLayout);
        this.b = chatAttachAlertPhotoLayout;
    }

    @Override
    public final void C() {
        boolean z = ChatAttachAlertPhotoLayout.T1;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
        r62 r62Var = chatAttachAlertPhotoLayout.T;
        uz uzVar = chatAttachAlertPhotoLayout.d.b;
        if (uzVar != null) {
            uzVar.setScaleX(1.0f);
            uzVar.setScaleY(1.0f);
        }
        int childCount = r62Var.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = r62Var.getChildAt(i);
            if (childAt instanceof ei8) {
                ei8 ei8Var = (ei8) childAt;
                ei8Var.getImageView().getImageReceiver().t0(true, true);
                ei8Var.k(true);
            }
        }
        chatAttachAlertPhotoLayout.L0();
        nm.i3(new jp1(this, (byte) 26), 150L);
        chatAttachAlertPhotoLayout.O(ChatAttachAlertPhotoLayout.V1.size());
    }

    @Override
    public final void E(boolean z) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
        w22 w22Var = chatAttachAlertPhotoLayout.d;
        if (w22Var != null && w22Var.k1 != z) {
            w22Var.T0(z, true);
            chatAttachAlertPhotoLayout.B1.a(!w22Var.k1, true);
        }
    }

    @Override
    public final void F() {
        r62 r62Var = this.b.T;
        int childCount = r62Var.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = r62Var.getChildAt(i);
            if (childAt instanceof ei8) {
                ((ei8) childAt).k(true);
            }
        }
    }

    @Override
    public final void L(int i, ydf ydfVar, boolean z, int i2, int i3, boolean z2) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
        w22 w22Var = chatAttachAlertPhotoLayout.d;
        w22Var.x4 = true;
        boolean z3 = ChatAttachAlertPhotoLayout.T1;
        bw6 x0 = chatAttachAlertPhotoLayout.x0(i);
        if (x0 != null) {
            x0.s = ydfVar;
        }
        HashMap hashMap = ChatAttachAlertPhotoLayout.V1;
        if (hashMap.isEmpty() && x0 != null) {
            chatAttachAlertPhotoLayout.f0(x0, -1);
        }
        if (!w22Var.L(w22Var.j0().getText())) {
            w22Var.B();
            if (PhotoViewer.s0().D7) {
                ArrayList arrayList = ChatAttachAlertPhotoLayout.W1;
                if (!hashMap.isEmpty()) {
                    for (int i4 = 0; i4 < arrayList.size(); i4++) {
                        Object obj = hashMap.get(arrayList.get(i4));
                        if (obj instanceof bw6) {
                            bw6 bw6Var = (bw6) obj;
                            if (i4 == 0) {
                                CharSequence[] charSequenceArr = {PhotoViewer.s0().E7};
                                bw6Var.n = zz6.e0(t9f.w0).Z(charSequenceArr, false, true);
                                CharSequence charSequence = charSequenceArr[0];
                                bw6Var.a = charSequence;
                                if (w22Var.L(charSequence)) {
                                    return;
                                }
                            } else {
                                bw6Var.a = null;
                            }
                        }
                    }
                }
            }
            if (w22Var != null) {
                w22Var.P2 = false;
            }
            PhotoViewer.s0();
            PhotoViewer.s0().S = false;
            PhotoViewer.s0().y2 = false;
            qk.X(w22Var.Q2, w22Var.k0(), w22Var.f0() + ChatAttachAlertPhotoLayout.V1.size(), new m62(this, z, i2, z2));
        }
    }

    @Override
    public final gn8 M(dc7 dc7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        wh0 wh0Var;
        gn8 closeIntoObject;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
        w22 w22Var = chatAttachAlertPhotoLayout.d;
        if (z2 && (wh0Var = w22Var.d2) != null && (closeIntoObject = ((pu5) wh0Var.b).getCloseIntoObject()) != null) {
            return closeIntoObject;
        }
        boolean z3 = ChatAttachAlertPhotoLayout.T1;
        ei8 w0 = chatAttachAlertPhotoLayout.w0(i);
        if (w0 != null) {
            int[] iArr = new int[2];
            w0.getImageView().getLocationInWindow(iArr);
            gn8 gn8Var = new gn8();
            gn8Var.b = iArr[0];
            gn8Var.c = iArr[1];
            gn8Var.d = chatAttachAlertPhotoLayout.T;
            ImageReceiver imageReceiver = w0.getImageView().getImageReceiver();
            gn8Var.a = imageReceiver;
            gn8Var.e = imageReceiver.o();
            gn8Var.k = w0.getScale();
            gn8Var.i = (int) w22Var.i0();
            w0.k(false);
            return gn8Var;
        }
        return null;
    }

    @Override
    public final void X(int i) {
        boolean z = ChatAttachAlertPhotoLayout.T1;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
        ei8 w0 = chatAttachAlertPhotoLayout.w0(i);
        if (w0 != null) {
            w0.getImageView().r();
            bw6 x0 = chatAttachAlertPhotoLayout.x0(i);
            if (x0 != null) {
                int i2 = x0.C;
                if (x0.g != null) {
                    w0.getImageView().p(x0.g, null, w0.getPlaceholder());
                } else if (x0.c != null) {
                    w0.getImageView().p(x0.c, null, w0.getPlaceholder());
                } else if (x0.I != null) {
                    w0.getImageView().s(x0.J, x0.K, true);
                    if (x0.b) {
                        cg0 imageView = w0.getImageView();
                        StringBuilder m = mob.m(i2, "vthumb://", ":");
                        m.append(x0.I);
                        imageView.p(m.toString(), null, w0.getPlaceholder());
                        return;
                    }
                    cg0 imageView2 = w0.getImageView();
                    StringBuilder m2 = mob.m(i2, "thumb://", ":");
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
        e eVar = this.b.d.n1;
        if (eVar instanceof yv1) {
            return ((yv1) eVar).a();
        }
        return 0L;
    }

    @Override
    public final void b0(int i) {
        boolean z = ChatAttachAlertPhotoLayout.T1;
        ei8 w0 = this.b.w0(i);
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
                if (obj instanceof bw6) {
                    bw6 bw6Var = (bw6) obj;
                    charSequence2 = bw6Var.a;
                    arrayList = bw6Var.n;
                } else {
                    charSequence2 = null;
                    arrayList = null;
                }
                if (obj instanceof fw6) {
                    fw6 fw6Var = (fw6) obj;
                    charSequence2 = fw6Var.I;
                    arrayList = fw6Var.n;
                }
                ArrayList arrayList3 = arrayList;
                if (charSequence2 != null && arrayList3 != null) {
                    if (!(charSequence2 instanceof Spannable)) {
                        spannableStringBuilder = new SpannableStringBuilder(charSequence2);
                    } else {
                        spannableStringBuilder = charSequence2;
                    }
                    dc7.b(spannableStringBuilder, arrayList3, false, false, false, false, 0);
                    charSequence2 = spannableStringBuilder;
                }
                this.b.d.j0().setText(nn.cloneSpans(charSequence2, 3));
            }
        }
    }

    @Override
    public final void j() {
        boolean z = ChatAttachAlertPhotoLayout.T1;
    }

    @Override
    public final cu5 k(int i) {
        boolean z = ChatAttachAlertPhotoLayout.T1;
        ei8 w0 = this.b.w0(i);
        if (w0 != null) {
            return w0.getImageView().getImageReceiver().o();
        }
        return null;
    }

    @Override
    public final boolean l() {
        w22 w22Var = this.b.d;
        if (w22Var != null && (w22Var.n1 instanceof yv1)) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean p() {
        w22 w22Var = this.b.d;
        if (w22Var != null && w22Var.O2 != null) {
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
        dc7 dc7Var;
        w22 w22Var = this.b.d;
        if (w22Var != null && (dc7Var = w22Var.O2) != null && dc7Var.F5()) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean y() {
        w22 w22Var = this.b.d;
        if (!w22Var.J0 && !w22Var.L0) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean z() {
        w22 w22Var = this.b.d;
        if (w22Var != null && w22Var.k1) {
            return true;
        }
        return false;
    }
}

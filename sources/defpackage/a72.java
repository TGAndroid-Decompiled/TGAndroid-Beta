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
public final class a72 extends h72 {
    public final ChatAttachAlertPhotoLayout b;

    public a72(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout) {
        super(chatAttachAlertPhotoLayout);
        this.b = chatAttachAlertPhotoLayout;
    }

    @Override
    public final void C() {
        boolean z = ChatAttachAlertPhotoLayout.W1;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
        x20 x20Var = chatAttachAlertPhotoLayout.Q;
        ez ezVar = chatAttachAlertPhotoLayout.d.b;
        if (ezVar != null) {
            ezVar.setScaleX(1.0f);
            ezVar.setScaleY(1.0f);
        }
        int childCount = x20Var.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = x20Var.getChildAt(i);
            if (childAt instanceof qg8) {
                qg8 qg8Var = (qg8) childAt;
                qg8Var.getImageView().getImageReceiver().v0(true, true);
                qg8Var.k(true);
            }
        }
        chatAttachAlertPhotoLayout.M0();
        bm.g3(new hp1(this, (byte) 24), 150L);
        chatAttachAlertPhotoLayout.Q(ChatAttachAlertPhotoLayout.Y1.size());
    }

    @Override
    public final void E(boolean z) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
        b32 b32Var = chatAttachAlertPhotoLayout.d;
        if (b32Var != null && b32Var.h1 != z) {
            b32Var.T0(z, true);
            chatAttachAlertPhotoLayout.E1.a(!b32Var.h1, true);
        }
    }

    @Override
    public final void F() {
        x20 x20Var = this.b.Q;
        int childCount = x20Var.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = x20Var.getChildAt(i);
            if (childAt instanceof qg8) {
                ((qg8) childAt).k(true);
            }
        }
    }

    @Override
    public final void L(int i, qoc qocVar, boolean z, int i2, int i3, boolean z2) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
        b32 b32Var = chatAttachAlertPhotoLayout.d;
        b32Var.u4 = true;
        boolean z3 = ChatAttachAlertPhotoLayout.W1;
        qu6 y0 = chatAttachAlertPhotoLayout.y0(i);
        if (y0 != null) {
            y0.s = qocVar;
        }
        HashMap hashMap = ChatAttachAlertPhotoLayout.Y1;
        if (hashMap.isEmpty() && y0 != null) {
            chatAttachAlertPhotoLayout.f0(y0, -1);
        }
        if (!b32Var.M(b32Var.j0().getText())) {
            b32Var.C();
            if (PhotoViewer.r0().w7) {
                ArrayList arrayList = ChatAttachAlertPhotoLayout.Z1;
                if (!hashMap.isEmpty()) {
                    for (int i4 = 0; i4 < arrayList.size(); i4++) {
                        Object obj = hashMap.get(arrayList.get(i4));
                        if (obj instanceof qu6) {
                            qu6 qu6Var = (qu6) obj;
                            if (i4 == 0) {
                                CharSequence[] charSequenceArr = {PhotoViewer.r0().x7};
                                qu6Var.n = my6.d0(wkc.t0).Y(charSequenceArr, false, true);
                                CharSequence charSequence = charSequenceArr[0];
                                qu6Var.a = charSequence;
                                if (b32Var.M(charSequence)) {
                                    return;
                                }
                            } else {
                                qu6Var.a = null;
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
            dk.X(b32Var.N2, b32Var.k0(), b32Var.f0() + ChatAttachAlertPhotoLayout.Y1.size(), new t62(this, z, i2, z2));
        }
    }

    @Override
    public final vl8 M(xa7 xa7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        gh0 gh0Var;
        vl8 closeIntoObject;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
        b32 b32Var = chatAttachAlertPhotoLayout.d;
        if (z2 && (gh0Var = b32Var.a2) != null && (closeIntoObject = ((fu5) gh0Var.b).getCloseIntoObject()) != null) {
            return closeIntoObject;
        }
        boolean z3 = ChatAttachAlertPhotoLayout.W1;
        qg8 x0 = chatAttachAlertPhotoLayout.x0(i);
        if (x0 != null) {
            int[] iArr = new int[2];
            x0.getImageView().getLocationInWindow(iArr);
            vl8 vl8Var = new vl8();
            vl8Var.b = iArr[0];
            vl8Var.c = iArr[1];
            vl8Var.d = chatAttachAlertPhotoLayout.Q;
            ImageReceiver imageReceiver = x0.getImageView().getImageReceiver();
            vl8Var.a = imageReceiver;
            vl8Var.e = imageReceiver.p();
            vl8Var.k = x0.getScale();
            vl8Var.i = (int) b32Var.i0();
            x0.k(false);
            return vl8Var;
        }
        return null;
    }

    @Override
    public final void X(int i) {
        boolean z = ChatAttachAlertPhotoLayout.W1;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
        qg8 x0 = chatAttachAlertPhotoLayout.x0(i);
        if (x0 != null) {
            x0.getImageView().r();
            qu6 y0 = chatAttachAlertPhotoLayout.y0(i);
            if (y0 != null) {
                int i2 = y0.C;
                if (y0.g != null) {
                    x0.getImageView().p(y0.g, null, x0.getPlaceholder());
                } else if (y0.c != null) {
                    x0.getImageView().p(y0.c, null, x0.getPlaceholder());
                } else if (y0.I != null) {
                    x0.getImageView().s(y0.J, y0.K, true);
                    if (y0.b) {
                        mf0 imageView = x0.getImageView();
                        StringBuilder l = ms9.l(i2, "vthumb://", ":");
                        l.append(y0.I);
                        imageView.p(l.toString(), null, x0.getPlaceholder());
                        return;
                    }
                    mf0 imageView2 = x0.getImageView();
                    StringBuilder l2 = ms9.l(i2, "thumb://", ":");
                    l2.append(y0.I);
                    imageView2.p(l2.toString(), null, x0.getPlaceholder());
                } else {
                    x0.getImageView().setImageDrawable(x0.getPlaceholder());
                }
            }
        }
    }

    @Override
    public final long a() {
        e eVar = this.b.d.k1;
        if (eVar instanceof gw1) {
            return ((gw1) eVar).a();
        }
        return 0L;
    }

    @Override
    public final void b0(int i) {
        boolean z = ChatAttachAlertPhotoLayout.W1;
        qg8 x0 = this.b.x0(i);
        if (x0 != null) {
            x0.k(true);
        }
    }

    @Override
    public final void e() {
        boolean z = ChatAttachAlertPhotoLayout.W1;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
        chatAttachAlertPhotoLayout.K0();
        chatAttachAlertPhotoLayout.P0(-1, true);
    }

    @Override
    public final void f(CharSequence charSequence) {
        CharSequence charSequence2;
        ArrayList arrayList;
        SpannableStringBuilder spannableStringBuilder;
        HashMap hashMap = ChatAttachAlertPhotoLayout.Y1;
        if (hashMap.size() > 0) {
            ArrayList arrayList2 = ChatAttachAlertPhotoLayout.Z1;
            if (arrayList2.size() > 0) {
                Object obj = hashMap.get(arrayList2.get(0));
                if (obj instanceof qu6) {
                    qu6 qu6Var = (qu6) obj;
                    charSequence2 = qu6Var.a;
                    arrayList = qu6Var.n;
                } else {
                    charSequence2 = null;
                    arrayList = null;
                }
                if (obj instanceof uu6) {
                    uu6 uu6Var = (uu6) obj;
                    charSequence2 = uu6Var.I;
                    arrayList = uu6Var.n;
                }
                ArrayList arrayList3 = arrayList;
                if (charSequence2 != null && arrayList3 != null) {
                    if (!(charSequence2 instanceof Spannable)) {
                        spannableStringBuilder = new SpannableStringBuilder(charSequence2);
                    } else {
                        spannableStringBuilder = charSequence2;
                    }
                    xa7.b(spannableStringBuilder, arrayList3, false, false, false, false, 0);
                    charSequence2 = spannableStringBuilder;
                }
                this.b.d.j0().setText(bn.cloneSpans(charSequence2, 3));
            }
        }
    }

    @Override
    public final void j() {
        boolean z = ChatAttachAlertPhotoLayout.W1;
    }

    @Override
    public final tt5 k(int i) {
        boolean z = ChatAttachAlertPhotoLayout.W1;
        qg8 x0 = this.b.x0(i);
        if (x0 != null) {
            return x0.getImageView().getImageReceiver().p();
        }
        return null;
    }

    @Override
    public final boolean l() {
        b32 b32Var = this.b.d;
        if (b32Var != null && (b32Var.k1 instanceof gw1)) {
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
        boolean z = ChatAttachAlertPhotoLayout.W1;
        this.b.P0(-1, false);
    }

    @Override
    public final boolean v() {
        xa7 xa7Var;
        b32 b32Var = this.b.d;
        if (b32Var != null && (xa7Var = b32Var.L2) != null && xa7Var.t5()) {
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

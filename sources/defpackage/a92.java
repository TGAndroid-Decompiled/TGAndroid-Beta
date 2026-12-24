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
public final class a92 extends h92 {
    public final ChatAttachAlertPhotoLayout b;

    public a92(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout) {
        super(chatAttachAlertPhotoLayout);
        this.b = chatAttachAlertPhotoLayout;
    }

    @Override
    public final void C() {
        boolean z = ChatAttachAlertPhotoLayout.T1;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
        x82 x82Var = chatAttachAlertPhotoLayout.T;
        l00 l00Var = chatAttachAlertPhotoLayout.d.b;
        if (l00Var != null) {
            l00Var.setScaleX(1.0f);
            l00Var.setScaleY(1.0f);
        }
        int childCount = x82Var.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = x82Var.getChildAt(i);
            if (childAt instanceof yo8) {
                yo8 yo8Var = (yo8) childAt;
                yo8Var.getImageView().getImageReceiver().u0(true, true);
                yo8Var.k(true);
            }
        }
        chatAttachAlertPhotoLayout.L0();
        cn.h3(new zq1(this, (byte) 25), 150L);
        chatAttachAlertPhotoLayout.O(ChatAttachAlertPhotoLayout.V1.size());
    }

    @Override
    public final void E(boolean z) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
        a52 a52Var = chatAttachAlertPhotoLayout.d;
        if (a52Var != null && a52Var.k1 != z) {
            a52Var.T0(z, true);
            chatAttachAlertPhotoLayout.B1.a(!a52Var.k1, true);
        }
    }

    @Override
    public final void F() {
        x82 x82Var = this.b.T;
        int childCount = x82Var.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = x82Var.getChildAt(i);
            if (childAt instanceof yo8) {
                ((yo8) childAt).k(true);
            }
        }
    }

    @Override
    public final void L(int i, n0d n0dVar, boolean z, int i2, int i3, boolean z2) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
        a52 a52Var = chatAttachAlertPhotoLayout.d;
        a52Var.x4 = true;
        boolean z3 = ChatAttachAlertPhotoLayout.T1;
        a27 x0 = chatAttachAlertPhotoLayout.x0(i);
        if (x0 != null) {
            x0.s = n0dVar;
        }
        HashMap hashMap = ChatAttachAlertPhotoLayout.V1;
        if (hashMap.isEmpty() && x0 != null) {
            chatAttachAlertPhotoLayout.e0(x0, -1);
        }
        if (!a52Var.L(a52Var.i0().getText())) {
            a52Var.C();
            if (PhotoViewer.r0().z7) {
                ArrayList arrayList = ChatAttachAlertPhotoLayout.W1;
                if (!hashMap.isEmpty()) {
                    for (int i4 = 0; i4 < arrayList.size(); i4++) {
                        Object obj = hashMap.get(arrayList.get(i4));
                        if (obj instanceof a27) {
                            a27 a27Var = (a27) obj;
                            if (i4 == 0) {
                                CharSequence[] charSequenceArr = {PhotoViewer.r0().A7};
                                a27Var.n = x57.e0(hwc.w0).Z(charSequenceArr, false, true);
                                CharSequence charSequence = charSequenceArr[0];
                                a27Var.a = charSequence;
                                if (a52Var.L(charSequence)) {
                                    return;
                                }
                            } else {
                                a27Var.a = null;
                            }
                        }
                    }
                }
            }
            if (a52Var != null) {
                a52Var.P2 = false;
            }
            PhotoViewer.r0();
            PhotoViewer.r0().S = false;
            PhotoViewer.r0().y2 = false;
            el.X(a52Var.Q2, a52Var.j0(), a52Var.e0() + ChatAttachAlertPhotoLayout.V1.size(), new s82(this, z, i2, z2));
        }
    }

    @Override
    public final du8 M(fi7 fi7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        si0 si0Var;
        du8 closeIntoObject;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
        a52 a52Var = chatAttachAlertPhotoLayout.d;
        if (z2 && (si0Var = a52Var.d2) != null && (closeIntoObject = ((l06) si0Var.b).getCloseIntoObject()) != null) {
            return closeIntoObject;
        }
        boolean z3 = ChatAttachAlertPhotoLayout.T1;
        yo8 w0 = chatAttachAlertPhotoLayout.w0(i);
        if (w0 != null) {
            int[] iArr = new int[2];
            w0.getImageView().getLocationInWindow(iArr);
            du8 du8Var = new du8();
            du8Var.b = iArr[0];
            du8Var.c = iArr[1];
            du8Var.d = chatAttachAlertPhotoLayout.T;
            ImageReceiver imageReceiver = w0.getImageView().getImageReceiver();
            du8Var.a = imageReceiver;
            du8Var.e = imageReceiver.o();
            du8Var.k = w0.getScale();
            du8Var.i = (int) a52Var.h0();
            w0.k(false);
            return du8Var;
        }
        return null;
    }

    @Override
    public final void X(int i) {
        boolean z = ChatAttachAlertPhotoLayout.T1;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
        yo8 w0 = chatAttachAlertPhotoLayout.w0(i);
        if (w0 != null) {
            w0.getImageView().r();
            a27 x0 = chatAttachAlertPhotoLayout.x0(i);
            if (x0 != null) {
                int i2 = x0.C;
                if (x0.g != null) {
                    w0.getImageView().p(x0.g, null, w0.getPlaceholder());
                } else if (x0.c != null) {
                    w0.getImageView().p(x0.c, null, w0.getPlaceholder());
                } else if (x0.I != null) {
                    w0.getImageView().s(x0.J, x0.K, true);
                    if (x0.b) {
                        yg0 imageView = w0.getImageView();
                        StringBuilder k = xyb.k(i2, "vthumb://", ":");
                        k.append(x0.I);
                        imageView.p(k.toString(), null, w0.getPlaceholder());
                        return;
                    }
                    yg0 imageView2 = w0.getImageView();
                    StringBuilder k2 = xyb.k(i2, "thumb://", ":");
                    k2.append(x0.I);
                    imageView2.p(k2.toString(), null, w0.getPlaceholder());
                } else {
                    w0.getImageView().setImageDrawable(w0.getPlaceholder());
                }
            }
        }
    }

    @Override
    public final long a() {
        e eVar = this.b.d.n1;
        if (eVar instanceof yx1) {
            return ((yx1) eVar).a();
        }
        return 0L;
    }

    @Override
    public final void b0(int i) {
        boolean z = ChatAttachAlertPhotoLayout.T1;
        yo8 w0 = this.b.w0(i);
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
                if (obj instanceof a27) {
                    a27 a27Var = (a27) obj;
                    charSequence2 = a27Var.a;
                    arrayList = a27Var.n;
                } else {
                    charSequence2 = null;
                    arrayList = null;
                }
                if (obj instanceof e27) {
                    e27 e27Var = (e27) obj;
                    charSequence2 = e27Var.I;
                    arrayList = e27Var.n;
                }
                ArrayList arrayList3 = arrayList;
                if (charSequence2 != null && arrayList3 != null) {
                    if (!(charSequence2 instanceof Spannable)) {
                        spannableStringBuilder = new SpannableStringBuilder(charSequence2);
                    } else {
                        spannableStringBuilder = charSequence2;
                    }
                    fi7.b(spannableStringBuilder, arrayList3, false, false, false, false, 0);
                    charSequence2 = spannableStringBuilder;
                }
                this.b.d.i0().setText(co.cloneSpans(charSequence2, 3));
            }
        }
    }

    @Override
    public final void j() {
        boolean z = ChatAttachAlertPhotoLayout.T1;
    }

    @Override
    public final zz5 k(int i) {
        boolean z = ChatAttachAlertPhotoLayout.T1;
        yo8 w0 = this.b.w0(i);
        if (w0 != null) {
            return w0.getImageView().getImageReceiver().o();
        }
        return null;
    }

    @Override
    public final boolean l() {
        a52 a52Var = this.b.d;
        if (a52Var != null && (a52Var.n1 instanceof yx1)) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean p() {
        a52 a52Var = this.b.d;
        if (a52Var != null && a52Var.O2 != null) {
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
        fi7 fi7Var;
        a52 a52Var = this.b.d;
        if (a52Var != null && (fi7Var = a52Var.O2) != null && fi7Var.D5()) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean y() {
        a52 a52Var = this.b.d;
        if (!a52Var.J0 && !a52Var.L0) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean z() {
        a52 a52Var = this.b.d;
        if (a52Var != null && a52Var.k1) {
            return true;
        }
        return false;
    }
}

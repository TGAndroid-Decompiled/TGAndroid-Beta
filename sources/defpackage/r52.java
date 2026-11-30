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
public final class r52 extends w52 {
    public final ChatAttachAlertPhotoLayout b;

    public r52(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout) {
        super(chatAttachAlertPhotoLayout);
        this.b = chatAttachAlertPhotoLayout;
    }

    @Override
    public final void C() {
        boolean z = ChatAttachAlertPhotoLayout.t1;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
        chatAttachAlertPhotoLayout.o0();
        gl.e3(new io1(this, (byte) 22), 150L);
        chatAttachAlertPhotoLayout.E(ChatAttachAlertPhotoLayout.v1.size());
    }

    @Override
    public final void E(boolean z) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
        s12 s12Var = chatAttachAlertPhotoLayout.b;
        if (s12Var != null && s12Var.W1 != z) {
            s12Var.r1(z, true);
            chatAttachAlertPhotoLayout.e1.a(!s12Var.W1, true);
        }
    }

    @Override
    public final void F() {
        o52 o52Var = this.b.F;
        int childCount = o52Var.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = o52Var.getChildAt(i);
            if (childAt instanceof ba8) {
                ((ba8) childAt).g(true);
            }
        }
    }

    @Override
    public final void L(int i, fhc fhcVar, boolean z, int i2, int i3, boolean z2) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
        s12 s12Var = chatAttachAlertPhotoLayout.b;
        s12Var.s4 = true;
        boolean z3 = ChatAttachAlertPhotoLayout.t1;
        rp6 c0 = chatAttachAlertPhotoLayout.c0(i);
        if (c0 != null) {
            c0.s = fhcVar;
        }
        HashMap hashMap = ChatAttachAlertPhotoLayout.v1;
        if (hashMap.isEmpty() && c0 != null) {
            chatAttachAlertPhotoLayout.Q(c0, -1);
        }
        if (!s12Var.H0(s12Var.V0().getText())) {
            s12Var.F0();
            if (PhotoViewer.q0().u7) {
                ArrayList arrayList = ChatAttachAlertPhotoLayout.w1;
                if (!hashMap.isEmpty()) {
                    for (int i4 = 0; i4 < arrayList.size(); i4++) {
                        Object obj = hashMap.get(arrayList.get(i4));
                        if (obj instanceof rp6) {
                            rp6 rp6Var = (rp6) obj;
                            if (i4 == 0) {
                                CharSequence[] charSequenceArr = {PhotoViewer.q0().v7};
                                rp6Var.n = ot6.d0(pdc.t0).Y(charSequenceArr, false, true);
                                CharSequence charSequence = charSequenceArr[0];
                                rp6Var.a = charSequence;
                                if (s12Var.H0(charSequence)) {
                                    return;
                                }
                            } else {
                                rp6Var.a = null;
                            }
                        }
                    }
                }
            }
            if (s12Var != null) {
                s12Var.F3 = false;
            }
            PhotoViewer.q0();
            PhotoViewer.q0().P = false;
            PhotoViewer.q0().v2 = false;
            ij.X(s12Var.G3, s12Var.W0(), s12Var.S0() + ChatAttachAlertPhotoLayout.v1.size(), new j52(this, z, i2, z2));
        }
    }

    @Override
    public final ff8 M(y57 y57Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        yf0 yf0Var;
        ff8 closeIntoObject;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
        s12 s12Var = chatAttachAlertPhotoLayout.b;
        if (z2 && (yf0Var = s12Var.O2) != null && (closeIntoObject = ((xo5) yf0Var.b).getCloseIntoObject()) != null) {
            return closeIntoObject;
        }
        boolean z3 = ChatAttachAlertPhotoLayout.t1;
        ba8 b0 = chatAttachAlertPhotoLayout.b0(i);
        if (b0 != null) {
            int[] iArr = new int[2];
            b0.getImageView().getLocationInWindow(iArr);
            if (Build.VERSION.SDK_INT < 26) {
                iArr[0] = iArr[0] - s12Var.Q();
            }
            ff8 ff8Var = new ff8();
            ff8Var.b = iArr[0];
            ff8Var.c = iArr[1];
            ff8Var.d = chatAttachAlertPhotoLayout.F;
            ImageReceiver imageReceiver = b0.getImageView().getImageReceiver();
            ff8Var.a = imageReceiver;
            ff8Var.e = imageReceiver.p();
            ff8Var.k = b0.getScale();
            ff8Var.i = (int) s12Var.U0();
            b0.g(false);
            return ff8Var;
        }
        return null;
    }

    @Override
    public final void X(int i) {
        boolean z = ChatAttachAlertPhotoLayout.t1;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
        ba8 b0 = chatAttachAlertPhotoLayout.b0(i);
        if (b0 != null) {
            b0.getImageView().r();
            rp6 c0 = chatAttachAlertPhotoLayout.c0(i);
            if (c0 != null) {
                int i2 = c0.C;
                String str = c0.I;
                if (c0.g != null) {
                    b0.getImageView().p(c0.g, null, pqb.R4);
                } else if (c0.c != null) {
                    b0.getImageView().p(c0.c, null, pqb.R4);
                } else if (str != null) {
                    b0.getImageView().s(c0.J, c0.K, true);
                    if (c0.b) {
                        b0.getImageView().p(a2f.d("vthumb://", i2, ":", str), null, pqb.R4);
                    } else {
                        b0.getImageView().p(a2f.d("thumb://", i2, ":", str), null, pqb.R4);
                    }
                } else {
                    b0.getImageView().setImageDrawable(pqb.R4);
                }
            }
        }
    }

    @Override
    public final long a() {
        e eVar = this.b.b.Z1;
        if (eVar instanceof cv1) {
            return ((cv1) eVar).a();
        }
        return 0L;
    }

    @Override
    public final void b0(int i) {
        boolean z = ChatAttachAlertPhotoLayout.t1;
        ba8 b0 = this.b.b0(i);
        if (b0 != null) {
            b0.g(true);
        }
    }

    @Override
    public final void e() {
        boolean z = ChatAttachAlertPhotoLayout.t1;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
        chatAttachAlertPhotoLayout.m0();
        chatAttachAlertPhotoLayout.r0(-1, true);
    }

    @Override
    public final void f(CharSequence charSequence) {
        CharSequence charSequence2;
        ArrayList arrayList;
        SpannableStringBuilder spannableStringBuilder;
        HashMap hashMap = ChatAttachAlertPhotoLayout.v1;
        if (hashMap.size() > 0) {
            ArrayList arrayList2 = ChatAttachAlertPhotoLayout.w1;
            if (arrayList2.size() > 0) {
                Object obj = hashMap.get(arrayList2.get(0));
                if (obj instanceof rp6) {
                    rp6 rp6Var = (rp6) obj;
                    charSequence2 = rp6Var.a;
                    arrayList = rp6Var.n;
                } else {
                    charSequence2 = null;
                    arrayList = null;
                }
                if (obj instanceof vp6) {
                    vp6 vp6Var = (vp6) obj;
                    charSequence2 = vp6Var.I;
                    arrayList = vp6Var.n;
                }
                ArrayList arrayList3 = arrayList;
                if (charSequence2 != null && arrayList3 != null) {
                    if (!(charSequence2 instanceof Spannable)) {
                        spannableStringBuilder = new SpannableStringBuilder(charSequence2);
                    } else {
                        spannableStringBuilder = charSequence2;
                    }
                    y57.b(spannableStringBuilder, arrayList3, false, false, false, false, 0);
                    charSequence2 = spannableStringBuilder;
                }
                this.b.b.V0().setText(gm.cloneSpans(charSequence2, 3));
            }
        }
    }

    @Override
    public final void j() {
        boolean z = ChatAttachAlertPhotoLayout.t1;
    }

    @Override
    public final lo5 k(int i) {
        boolean z = ChatAttachAlertPhotoLayout.t1;
        ba8 b0 = this.b.b0(i);
        if (b0 != null) {
            return b0.getImageView().getImageReceiver().p();
        }
        return null;
    }

    @Override
    public final boolean l() {
        s12 s12Var = this.b.b;
        if (s12Var != null && (s12Var.Z1 instanceof cv1)) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean p() {
        s12 s12Var = this.b.b;
        if (s12Var != null && s12Var.E3 != null) {
            return true;
        }
        return false;
    }

    @Override
    public final void r() {
        boolean z = ChatAttachAlertPhotoLayout.t1;
        this.b.r0(-1, false);
    }

    @Override
    public final boolean v() {
        y57 y57Var;
        s12 s12Var = this.b.b;
        if (s12Var != null && (y57Var = s12Var.E3) != null && y57Var.o5()) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean y() {
        s12 s12Var = this.b.b;
        if (!s12Var.z1 && !s12Var.B1) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean z() {
        s12 s12Var = this.b.b;
        if (s12Var != null && s12Var.W1) {
            return true;
        }
        return false;
    }
}

package defpackage;

import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.voip.NativeInstance;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class t95 implements cc9, lw7, NativeInstance.AudioLevelsCallback, k8, m7 {
    public final byte a;
    public final fd5 b;

    public t95(fd5 fd5Var, byte b) {
        this.a = b;
        this.b = fd5Var;
    }

    @Override
    public final boolean c(int i, View view) {
        byte b = this.a;
        fd5 fd5Var = this.b;
        switch (b) {
            case 0:
                if (fd5Var.v1(view)) {
                    try {
                        fd5Var.F1.performHapticFeedback(0);
                    } catch (Exception unused) {
                    }
                }
                return false;
            default:
                if (view instanceof md5) {
                    return fd5Var.v1(view);
                }
                if (!(view instanceof vf5)) {
                    return false;
                }
                fd5Var.z1();
                o79 o79Var = ((vf5) view).f;
                if (!o79Var.isEnabled()) {
                    return false;
                }
                o79Var.callOnClick();
                return true;
        }
    }

    @Override
    public final void j(KeyEvent keyEvent) {
        fd5 fd5Var;
        ic5 ic5Var;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (ic5Var = (fd5Var = this.b).Q4) != null && ic5Var.isShowing()) {
            fd5Var.Q4.dismiss();
        }
    }

    @Override
    public final void k(int i) {
        this.b.D1.getActionBarMenuOnItemClick().b(i);
    }

    @Override
    public final d9d p0(View view, d9d d9dVar) {
        int keyboardHeight;
        a9d a9dVar = d9dVar.a;
        gu5 f = a9dVar.f(647);
        gu5 f2 = a9dVar.f(8);
        fd5 fd5Var = this.b;
        kb5 kb5Var = fd5Var.w1;
        if (!kb5Var.N && !kb5Var.e) {
            keyboardHeight = 0;
        } else {
            keyboardHeight = kb5Var.getKeyboardHeight();
        }
        int max = Math.max(f2.d, keyboardHeight);
        ViewGroup.LayoutParams layoutParams = fd5Var.Q3.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = -f.d;
        }
        if (kb5Var.getEmojiView() != null) {
            kb5Var.getEmojiView().setBottomInset(f.d);
        }
        ViewGroup viewGroup = fd5Var.b;
        int i = fd5Var.s0;
        viewGroup.setPadding(f.a + i, f.b, i + f.c, f.d);
        fd5Var.b.requestLayout();
        if (max == 0 && !kb5Var.N && !kb5Var.e && !kb5Var.O) {
            kb5Var.k();
        }
        if (max > 0) {
            s99 s99Var = fd5Var.z1;
            if (s99Var == null) {
                e Q = LaunchActivity.Q();
                s99Var = null;
                if (Q != null) {
                    s99 s99Var2 = new s99(1, fd5Var.a, fd5Var.H0, fd5Var.getContext(), Q);
                    fd5Var.z1 = s99Var2;
                    s99Var2.setDelegate(new kc5(fd5Var));
                    fd5Var.b.addView(fd5Var.z1, sye.e(-2, 52, 81));
                    fd5Var.z1.m(null, null, false);
                    fd5Var.v1.bringToFront();
                    fd5Var.u1.bringToFront();
                    s99Var = fd5Var.z1;
                }
            }
            fd5Var.z1 = s99Var;
        }
        kb5Var.M(f2.d, false);
        fd5Var.s3.j(d9dVar);
        return d9d.b;
    }

    @Override
    public final void run(int[] iArr, float[] fArr, boolean[] zArr) {
        ArrayList arrayList;
        pd9 L;
        fd5 fd5Var = this.b;
        wa5 wa5Var = fd5Var.a4;
        ab5 ab5Var = fd5Var.P3;
        for (int i = 0; i < iArr.length; i++) {
            TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) fd5Var.P2.p.get(iArr[i]);
            if (groupCallParticipant != null) {
                if (!ab5Var.b) {
                    if (fd5Var.h2) {
                        arrayList = fd5Var.t2;
                    } else {
                        arrayList = fd5Var.P2.g;
                    }
                    int indexOf = arrayList.indexOf(groupCallParticipant);
                    if (indexOf >= 0 && (L = fd5Var.F1.L(indexOf + fd5Var.E1.d)) != null) {
                        View view = L.a;
                        if (view instanceof vf5) {
                            ((vf5) view).setAmplitude(fArr[i] * 15.0f);
                            if (view == fd5Var.I4 && !fd5Var.Z3) {
                                fd5Var.b.invalidate();
                            }
                        }
                    }
                } else {
                    for (int i2 = 0; i2 < wa5Var.getChildCount(); i2++) {
                        kd5 kd5Var = (kd5) wa5Var.getChildAt(i2);
                        if (u87.C1(kd5Var.getParticipant().peer) == u87.C1(groupCallParticipant.peer)) {
                            kd5Var.setAmplitude(fArr[i] * 15.0f);
                        }
                    }
                }
                ab5Var.i(groupCallParticipant, fArr[i] * 15.0f);
            }
        }
    }
}

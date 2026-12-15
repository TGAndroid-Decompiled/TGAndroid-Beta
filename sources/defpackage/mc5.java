package defpackage;

import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.voip.NativeInstance;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class mc5 implements uf9, wz7, NativeInstance.AudioLevelsCallback, m8, o7 {
    public final byte a;
    public final vf5 b;

    public mc5(vf5 vf5Var, byte b) {
        this.a = b;
        this.b = vf5Var;
    }

    @Override
    public final boolean c(int i, View view) {
        byte b = this.a;
        vf5 vf5Var = this.b;
        switch (b) {
            case 0:
                if (vf5Var.v1(view)) {
                    try {
                        vf5Var.F1.performHapticFeedback(0);
                    } catch (Exception unused) {
                    }
                }
                return false;
            default:
                if (view instanceof cg5) {
                    return vf5Var.v1(view);
                }
                if (!(view instanceof ki5)) {
                    return false;
                }
                vf5Var.z1();
                hb9 hb9Var = ((ki5) view).f;
                if (!hb9Var.isEnabled()) {
                    return false;
                }
                hb9Var.callOnClick();
                return true;
        }
    }

    @Override
    public final void l(int i) {
        this.b.D1.getActionBarMenuOnItemClick().b(i);
    }

    @Override
    public final void n(KeyEvent keyEvent) {
        vf5 vf5Var;
        ze5 ze5Var;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (ze5Var = (vf5Var = this.b).Q4) != null && ze5Var.isShowing()) {
            vf5Var.Q4.dismiss();
        }
    }

    @Override
    public final pdd r1(View view, pdd pddVar) {
        int keyboardHeight;
        mdd mddVar = pddVar.a;
        vw5 f = mddVar.f(647);
        vw5 f2 = mddVar.f(8);
        vf5 vf5Var = this.b;
        be5 be5Var = vf5Var.w1;
        if (!be5Var.N && !be5Var.e) {
            keyboardHeight = 0;
        } else {
            keyboardHeight = be5Var.getKeyboardHeight();
        }
        int max = Math.max(f2.d, keyboardHeight);
        ViewGroup.LayoutParams layoutParams = vf5Var.Q3.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = -f.d;
        }
        if (be5Var.getEmojiView() != null) {
            be5Var.getEmojiView().setBottomInset(f.d);
        }
        ViewGroup viewGroup = vf5Var.b;
        int i = vf5Var.s0;
        viewGroup.setPadding(f.a + i, f.b, i + f.c, f.d);
        vf5Var.b.requestLayout();
        if (max == 0 && !be5Var.N && !be5Var.e && !be5Var.O) {
            be5Var.k();
        }
        if (max > 0) {
            kd9 kd9Var = vf5Var.z1;
            if (kd9Var == null) {
                e Q = LaunchActivity.Q();
                kd9Var = null;
                if (Q != null) {
                    kd9 kd9Var2 = new kd9(1, vf5Var.a, vf5Var.H0, vf5Var.getContext(), Q);
                    vf5Var.z1 = kd9Var2;
                    kd9Var2.setDelegate(new bf5(vf5Var));
                    vf5Var.b.addView(vf5Var.z1, j3f.e(-2, 52, 81));
                    vf5Var.z1.m(null, null, false);
                    vf5Var.v1.bringToFront();
                    vf5Var.u1.bringToFront();
                    kd9Var = vf5Var.z1;
                }
            }
            vf5Var.z1 = kd9Var;
        }
        be5Var.M(f2.d, false);
        vf5Var.s3.j(pddVar);
        return pdd.b;
    }

    @Override
    public final void run(int[] iArr, float[] fArr, boolean[] zArr) {
        ArrayList arrayList;
        fh9 M;
        vf5 vf5Var = this.b;
        nd5 nd5Var = vf5Var.a4;
        rd5 rd5Var = vf5Var.P3;
        for (int i = 0; i < iArr.length; i++) {
            TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) vf5Var.P2.p.get(iArr[i]);
            if (groupCallParticipant != null) {
                if (!rd5Var.b) {
                    if (vf5Var.h2) {
                        arrayList = vf5Var.t2;
                    } else {
                        arrayList = vf5Var.P2.g;
                    }
                    int indexOf = arrayList.indexOf(groupCallParticipant);
                    if (indexOf >= 0 && (M = vf5Var.F1.M(indexOf + vf5Var.E1.d)) != null) {
                        View view = M.a;
                        if (view instanceof ki5) {
                            ((ki5) view).setAmplitude(fArr[i] * 15.0f);
                            if (view == vf5Var.I4 && !vf5Var.Z3) {
                                vf5Var.b.invalidate();
                            }
                        }
                    }
                } else {
                    for (int i2 = 0; i2 < nd5Var.getChildCount(); i2++) {
                        ag5 ag5Var = (ag5) nd5Var.getChildAt(i2);
                        if (bb7.C1(ag5Var.getParticipant().peer) == bb7.C1(groupCallParticipant.peer)) {
                            ag5Var.setAmplitude(fArr[i] * 15.0f);
                        }
                    }
                }
                rd5Var.i(groupCallParticipant, fArr[i] * 15.0f);
            }
        }
    }
}

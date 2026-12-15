package defpackage;

import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.voip.NativeInstance;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class jc5 implements qf9, sz7, NativeInstance.AudioLevelsCallback, m8, o7 {
    public final byte a;
    public final sf5 b;

    public jc5(sf5 sf5Var, byte b) {
        this.a = b;
        this.b = sf5Var;
    }

    @Override
    public final boolean c(int i, View view) {
        byte b = this.a;
        sf5 sf5Var = this.b;
        switch (b) {
            case 0:
                if (sf5Var.v1(view)) {
                    try {
                        sf5Var.F1.performHapticFeedback(0);
                    } catch (Exception unused) {
                    }
                }
                return false;
            default:
                if (view instanceof zf5) {
                    return sf5Var.v1(view);
                }
                if (!(view instanceof hi5)) {
                    return false;
                }
                sf5Var.z1();
                db9 db9Var = ((hi5) view).f;
                if (!db9Var.isEnabled()) {
                    return false;
                }
                db9Var.callOnClick();
                return true;
        }
    }

    @Override
    public final void l(int i) {
        this.b.D1.getActionBarMenuOnItemClick().b(i);
    }

    @Override
    public final void n(KeyEvent keyEvent) {
        sf5 sf5Var;
        we5 we5Var;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (we5Var = (sf5Var = this.b).Q4) != null && we5Var.isShowing()) {
            sf5Var.Q4.dismiss();
        }
    }

    @Override
    public final edd r1(View view, edd eddVar) {
        int keyboardHeight;
        bdd bddVar = eddVar.a;
        sw5 f = bddVar.f(647);
        sw5 f2 = bddVar.f(8);
        sf5 sf5Var = this.b;
        yd5 yd5Var = sf5Var.w1;
        if (!yd5Var.N && !yd5Var.e) {
            keyboardHeight = 0;
        } else {
            keyboardHeight = yd5Var.getKeyboardHeight();
        }
        int max = Math.max(f2.d, keyboardHeight);
        ViewGroup.LayoutParams layoutParams = sf5Var.Q3.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = -f.d;
        }
        if (yd5Var.getEmojiView() != null) {
            yd5Var.getEmojiView().setBottomInset(f.d);
        }
        ViewGroup viewGroup = sf5Var.b;
        int i = sf5Var.s0;
        viewGroup.setPadding(f.a + i, f.b, i + f.c, f.d);
        sf5Var.b.requestLayout();
        if (max == 0 && !yd5Var.N && !yd5Var.e && !yd5Var.O) {
            yd5Var.k();
        }
        if (max > 0) {
            gd9 gd9Var = sf5Var.z1;
            if (gd9Var == null) {
                e Q = LaunchActivity.Q();
                gd9Var = null;
                if (Q != null) {
                    gd9 gd9Var2 = new gd9(1, sf5Var.a, sf5Var.H0, sf5Var.getContext(), Q);
                    sf5Var.z1 = gd9Var2;
                    gd9Var2.setDelegate(new ye5(sf5Var));
                    sf5Var.b.addView(sf5Var.z1, x2f.e(-2, 52, 81));
                    sf5Var.z1.m(null, null, false);
                    sf5Var.v1.bringToFront();
                    sf5Var.u1.bringToFront();
                    gd9Var = sf5Var.z1;
                }
            }
            sf5Var.z1 = gd9Var;
        }
        yd5Var.M(f2.d, false);
        sf5Var.s3.j(eddVar);
        return edd.b;
    }

    @Override
    public final void run(int[] iArr, float[] fArr, boolean[] zArr) {
        ArrayList arrayList;
        bh9 M;
        sf5 sf5Var = this.b;
        kd5 kd5Var = sf5Var.a4;
        od5 od5Var = sf5Var.P3;
        for (int i = 0; i < iArr.length; i++) {
            TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) sf5Var.P2.p.get(iArr[i]);
            if (groupCallParticipant != null) {
                if (!od5Var.b) {
                    if (sf5Var.h2) {
                        arrayList = sf5Var.t2;
                    } else {
                        arrayList = sf5Var.P2.g;
                    }
                    int indexOf = arrayList.indexOf(groupCallParticipant);
                    if (indexOf >= 0 && (M = sf5Var.F1.M(indexOf + sf5Var.E1.d)) != null) {
                        View view = M.a;
                        if (view instanceof hi5) {
                            ((hi5) view).setAmplitude(fArr[i] * 15.0f);
                            if (view == sf5Var.I4 && !sf5Var.Z3) {
                                sf5Var.b.invalidate();
                            }
                        }
                    }
                } else {
                    for (int i2 = 0; i2 < kd5Var.getChildCount(); i2++) {
                        xf5 xf5Var = (xf5) kd5Var.getChildAt(i2);
                        if (xa7.C1(xf5Var.getParticipant().peer) == xa7.C1(groupCallParticipant.peer)) {
                            xf5Var.setAmplitude(fArr[i] * 15.0f);
                        }
                    }
                }
                od5Var.i(groupCallParticipant, fArr[i] * 15.0f);
            }
        }
    }
}

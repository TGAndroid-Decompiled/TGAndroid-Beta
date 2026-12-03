package defpackage;

import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.voip.NativeInstance;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class r95 implements bc9, kw7, NativeInstance.AudioLevelsCallback, k8, m7 {
    public final byte a;
    public final dd5 b;

    public r95(dd5 dd5Var, byte b) {
        this.a = b;
        this.b = dd5Var;
    }

    @Override
    public final boolean c(int i, View view) {
        byte b = this.a;
        dd5 dd5Var = this.b;
        switch (b) {
            case 0:
                if (dd5Var.v1(view)) {
                    try {
                        dd5Var.F1.performHapticFeedback(0);
                    } catch (Exception unused) {
                    }
                }
                return false;
            default:
                if (view instanceof kd5) {
                    return dd5Var.v1(view);
                }
                if (!(view instanceof tf5)) {
                    return false;
                }
                dd5Var.z1();
                n79 n79Var = ((tf5) view).f;
                if (!n79Var.isEnabled()) {
                    return false;
                }
                n79Var.callOnClick();
                return true;
        }
    }

    @Override
    public final void j(KeyEvent keyEvent) {
        dd5 dd5Var;
        gc5 gc5Var;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (gc5Var = (dd5Var = this.b).Q4) != null && gc5Var.isShowing()) {
            dd5Var.Q4.dismiss();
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
        eu5 f = a9dVar.f(647);
        eu5 f2 = a9dVar.f(8);
        dd5 dd5Var = this.b;
        ib5 ib5Var = dd5Var.w1;
        if (!ib5Var.N && !ib5Var.e) {
            keyboardHeight = 0;
        } else {
            keyboardHeight = ib5Var.getKeyboardHeight();
        }
        int max = Math.max(f2.d, keyboardHeight);
        ViewGroup.LayoutParams layoutParams = dd5Var.Q3.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = -f.d;
        }
        if (ib5Var.getEmojiView() != null) {
            ib5Var.getEmojiView().setBottomInset(f.d);
        }
        ViewGroup viewGroup = dd5Var.b;
        int i = dd5Var.s0;
        viewGroup.setPadding(f.a + i, f.b, i + f.c, f.d);
        dd5Var.b.requestLayout();
        if (max == 0 && !ib5Var.N && !ib5Var.e && !ib5Var.O) {
            ib5Var.k();
        }
        if (max > 0) {
            q99 q99Var = dd5Var.z1;
            if (q99Var == null) {
                e Q = LaunchActivity.Q();
                q99Var = null;
                if (Q != null) {
                    q99 q99Var2 = new q99(1, dd5Var.a, dd5Var.H0, dd5Var.getContext(), Q);
                    dd5Var.z1 = q99Var2;
                    q99Var2.setDelegate(new ic5(dd5Var));
                    dd5Var.b.addView(dd5Var.z1, sye.e(-2, 52, 81));
                    dd5Var.z1.m(null, null, false);
                    dd5Var.v1.bringToFront();
                    dd5Var.u1.bringToFront();
                    q99Var = dd5Var.z1;
                }
            }
            dd5Var.z1 = q99Var;
        }
        ib5Var.M(f2.d, false);
        dd5Var.s3.j(d9dVar);
        return d9d.b;
    }

    @Override
    public final void run(int[] iArr, float[] fArr, boolean[] zArr) {
        ArrayList arrayList;
        od9 L;
        dd5 dd5Var = this.b;
        ua5 ua5Var = dd5Var.a4;
        ya5 ya5Var = dd5Var.P3;
        for (int i = 0; i < iArr.length; i++) {
            TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) dd5Var.P2.p.get(iArr[i]);
            if (groupCallParticipant != null) {
                if (!ya5Var.b) {
                    if (dd5Var.h2) {
                        arrayList = dd5Var.t2;
                    } else {
                        arrayList = dd5Var.P2.g;
                    }
                    int indexOf = arrayList.indexOf(groupCallParticipant);
                    if (indexOf >= 0 && (L = dd5Var.F1.L(indexOf + dd5Var.E1.d)) != null) {
                        View view = L.a;
                        if (view instanceof tf5) {
                            ((tf5) view).setAmplitude(fArr[i] * 15.0f);
                            if (view == dd5Var.I4 && !dd5Var.Z3) {
                                dd5Var.b.invalidate();
                            }
                        }
                    }
                } else {
                    for (int i2 = 0; i2 < ua5Var.getChildCount(); i2++) {
                        id5 id5Var = (id5) ua5Var.getChildAt(i2);
                        if (s87.B1(id5Var.getParticipant().peer) == s87.B1(groupCallParticipant.peer)) {
                            id5Var.setAmplitude(fArr[i] * 15.0f);
                        }
                    }
                }
                ya5Var.i(groupCallParticipant, fArr[i] * 15.0f);
            }
        }
    }
}

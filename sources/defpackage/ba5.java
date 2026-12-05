package defpackage;

import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.voip.NativeInstance;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class ba5 implements jd9, ux7, NativeInstance.AudioLevelsCallback, l8, n7 {
    public final byte a;
    public final nd5 b;

    public ba5(nd5 nd5Var, byte b) {
        this.a = b;
        this.b = nd5Var;
    }

    @Override
    public final tad A0(View view, tad tadVar) {
        int keyboardHeight;
        qad qadVar = tadVar.a;
        nu5 f = qadVar.f(647);
        nu5 f2 = qadVar.f(8);
        nd5 nd5Var = this.b;
        sb5 sb5Var = nd5Var.w1;
        if (!sb5Var.N && !sb5Var.e) {
            keyboardHeight = 0;
        } else {
            keyboardHeight = sb5Var.getKeyboardHeight();
        }
        int max = Math.max(f2.d, keyboardHeight);
        ViewGroup.LayoutParams layoutParams = nd5Var.Q3.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = -f.d;
        }
        if (sb5Var.getEmojiView() != null) {
            sb5Var.getEmojiView().setBottomInset(f.d);
        }
        ViewGroup viewGroup = nd5Var.b;
        int i = nd5Var.s0;
        viewGroup.setPadding(f.a + i, f.b, i + f.c, f.d);
        nd5Var.b.requestLayout();
        if (max == 0 && !sb5Var.N && !sb5Var.e && !sb5Var.O) {
            sb5Var.k();
        }
        if (max > 0) {
            za9 za9Var = nd5Var.z1;
            if (za9Var == null) {
                e Q = LaunchActivity.Q();
                za9Var = null;
                if (Q != null) {
                    za9 za9Var2 = new za9(1, nd5Var.a, nd5Var.H0, nd5Var.getContext(), Q);
                    nd5Var.z1 = za9Var2;
                    za9Var2.setDelegate(new sc5(nd5Var));
                    nd5Var.b.addView(nd5Var.z1, j0f.e(-2, 52, 81));
                    nd5Var.z1.m(null, null, false);
                    nd5Var.v1.bringToFront();
                    nd5Var.u1.bringToFront();
                    za9Var = nd5Var.z1;
                }
            }
            nd5Var.z1 = za9Var;
        }
        sb5Var.M(f2.d, false);
        nd5Var.s3.j(tadVar);
        return tad.b;
    }

    @Override
    public final boolean c(int i, View view) {
        byte b = this.a;
        nd5 nd5Var = this.b;
        switch (b) {
            case 0:
                if (nd5Var.v1(view)) {
                    try {
                        nd5Var.F1.performHapticFeedback(0);
                    } catch (Exception unused) {
                    }
                }
                return false;
            default:
                if (view instanceof ud5) {
                    return nd5Var.v1(view);
                }
                if (!(view instanceof cg5)) {
                    return false;
                }
                nd5Var.z1();
                x89 x89Var = ((cg5) view).f;
                if (!x89Var.isEnabled()) {
                    return false;
                }
                x89Var.callOnClick();
                return true;
        }
    }

    @Override
    public final void h(int i) {
        this.b.D1.getActionBarMenuOnItemClick().b(i);
    }

    @Override
    public final void m(KeyEvent keyEvent) {
        nd5 nd5Var;
        qc5 qc5Var;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (qc5Var = (nd5Var = this.b).Q4) != null && qc5Var.isShowing()) {
            nd5Var.Q4.dismiss();
        }
    }

    @Override
    public final void run(int[] iArr, float[] fArr, boolean[] zArr) {
        ArrayList arrayList;
        ue9 L;
        nd5 nd5Var = this.b;
        eb5 eb5Var = nd5Var.a4;
        ib5 ib5Var = nd5Var.P3;
        for (int i = 0; i < iArr.length; i++) {
            TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) nd5Var.P2.p.get(iArr[i]);
            if (groupCallParticipant != null) {
                if (!ib5Var.b) {
                    if (nd5Var.h2) {
                        arrayList = nd5Var.t2;
                    } else {
                        arrayList = nd5Var.P2.g;
                    }
                    int indexOf = arrayList.indexOf(groupCallParticipant);
                    if (indexOf >= 0 && (L = nd5Var.F1.L(indexOf + nd5Var.E1.d)) != null) {
                        View view = L.a;
                        if (view instanceof cg5) {
                            ((cg5) view).setAmplitude(fArr[i] * 15.0f);
                            if (view == nd5Var.I4 && !nd5Var.Z3) {
                                nd5Var.b.invalidate();
                            }
                        }
                    }
                } else {
                    for (int i2 = 0; i2 < eb5Var.getChildCount(); i2++) {
                        sd5 sd5Var = (sd5) eb5Var.getChildAt(i2);
                        if (e97.C1(sd5Var.getParticipant().peer) == e97.C1(groupCallParticipant.peer)) {
                            sd5Var.setAmplitude(fArr[i] * 15.0f);
                        }
                    }
                }
                ib5Var.i(groupCallParticipant, fArr[i] * 15.0f);
            }
        }
    }
}

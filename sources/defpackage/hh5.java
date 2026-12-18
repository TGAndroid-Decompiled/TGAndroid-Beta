package defpackage;

import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.voip.NativeInstance;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class hh5 implements rm9, i68, NativeInstance.AudioLevelsCallback, m8, o7 {
    public final byte a;
    public final rk5 b;

    public hh5(rk5 rk5Var, byte b) {
        this.a = b;
        this.b = rk5Var;
    }

    @Override
    public final cod J0(View view, cod codVar) {
        int keyboardHeight;
        znd zndVar = codVar.a;
        u16 f = zndVar.f(647);
        u16 f2 = zndVar.f(8);
        rk5 rk5Var = this.b;
        wi5 wi5Var = rk5Var.z1;
        if (!wi5Var.Q && !wi5Var.e) {
            keyboardHeight = 0;
        } else {
            keyboardHeight = wi5Var.getKeyboardHeight();
        }
        int max = Math.max(f2.d, keyboardHeight);
        ViewGroup.LayoutParams layoutParams = rk5Var.T3.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = -f.d;
        }
        if (wi5Var.getEmojiView() != null) {
            wi5Var.getEmojiView().setBottomInset(f.d);
        }
        ViewGroup viewGroup = rk5Var.b;
        int i = rk5Var.v0;
        viewGroup.setPadding(f.a + i, f.b, i + f.c, f.d);
        rk5Var.b.requestLayout();
        if (max == 0 && !wi5Var.Q && !wi5Var.e && !wi5Var.R) {
            wi5Var.k();
        }
        if (max > 0) {
            hk9 hk9Var = rk5Var.C1;
            if (hk9Var == null) {
                e Q = LaunchActivity.Q();
                hk9Var = null;
                if (Q != null) {
                    hk9 hk9Var2 = new hk9(1, rk5Var.a, rk5Var.K0, rk5Var.getContext(), Q);
                    rk5Var.C1 = hk9Var2;
                    hk9Var2.setDelegate(new wj5(rk5Var));
                    rk5Var.b.addView(rk5Var.C1, zdf.e(-2, 52, 81));
                    rk5Var.C1.m(null, null, false);
                    rk5Var.y1.bringToFront();
                    rk5Var.x1.bringToFront();
                    hk9Var = rk5Var.C1;
                }
            }
            rk5Var.C1 = hk9Var;
        }
        wi5Var.Q(f2.d, false);
        rk5Var.v3.j(codVar);
        return cod.b;
    }

    @Override
    public final boolean d(int i, View view) {
        byte b = this.a;
        rk5 rk5Var = this.b;
        switch (b) {
            case 0:
                if (rk5Var.v1(view)) {
                    try {
                        rk5Var.I1.performHapticFeedback(0);
                    } catch (Exception unused) {
                    }
                }
                return false;
            default:
                if (view instanceof yk5) {
                    return rk5Var.v1(view);
                }
                if (!(view instanceof fn5)) {
                    return false;
                }
                rk5Var.z1();
                ei9 ei9Var = ((fn5) view).f;
                if (!ei9Var.isEnabled()) {
                    return false;
                }
                ei9Var.callOnClick();
                return true;
        }
    }

    @Override
    public final void g(int i) {
        this.b.G1.getActionBarMenuOnItemClick().b(i);
    }

    @Override
    public final void o(KeyEvent keyEvent) {
        rk5 rk5Var;
        uj5 uj5Var;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (uj5Var = (rk5Var = this.b).T4) != null && uj5Var.isShowing()) {
            rk5Var.T4.dismiss();
        }
    }

    @Override
    public final void run(int[] iArr, float[] fArr, boolean[] zArr) {
        ArrayList arrayList;
        co9 N;
        rk5 rk5Var = this.b;
        ii5 ii5Var = rk5Var.d4;
        mi5 mi5Var = rk5Var.S3;
        for (int i = 0; i < iArr.length; i++) {
            TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) rk5Var.S2.p.get(iArr[i]);
            if (groupCallParticipant != null) {
                if (!mi5Var.b) {
                    if (rk5Var.k2) {
                        arrayList = rk5Var.w2;
                    } else {
                        arrayList = rk5Var.S2.g;
                    }
                    int indexOf = arrayList.indexOf(groupCallParticipant);
                    if (indexOf >= 0 && (N = rk5Var.I1.N(indexOf + rk5Var.H1.d)) != null) {
                        View view = N.a;
                        if (view instanceof fn5) {
                            ((fn5) view).setAmplitude(fArr[i] * 15.0f);
                            if (view == rk5Var.L4 && !rk5Var.c4) {
                                rk5Var.b.invalidate();
                            }
                        }
                    }
                } else {
                    for (int i2 = 0; i2 < ii5Var.getChildCount(); i2++) {
                        wk5 wk5Var = (wk5) ii5Var.getChildAt(i2);
                        if (ug7.C1(wk5Var.getParticipant().peer) == ug7.C1(groupCallParticipant.peer)) {
                            wk5Var.setAmplitude(fArr[i] * 15.0f);
                        }
                    }
                }
                mi5Var.i(groupCallParticipant, fArr[i] * 15.0f);
            }
        }
    }
}

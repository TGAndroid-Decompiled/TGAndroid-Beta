package defpackage;

import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.voip.NativeInstance;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class fi5 implements eo9, s78, NativeInstance.AudioLevelsCallback, m8, o7 {
    public final byte a;
    public final pl5 b;

    public fi5(pl5 pl5Var, byte b) {
        this.a = b;
        this.b = pl5Var;
    }

    @Override
    public final w9f D1(View view, w9f w9fVar) {
        int keyboardHeight;
        t9f t9fVar = w9fVar.a;
        t26 f = t9fVar.f(647);
        t26 f2 = t9fVar.f(8);
        pl5 pl5Var = this.b;
        uj5 uj5Var = pl5Var.z1;
        if (!uj5Var.Q && !uj5Var.e) {
            keyboardHeight = 0;
        } else {
            keyboardHeight = uj5Var.getKeyboardHeight();
        }
        int max = Math.max(f2.d, keyboardHeight);
        ViewGroup.LayoutParams layoutParams = pl5Var.T3.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = -f.d;
        }
        if (uj5Var.getEmojiView() != null) {
            uj5Var.getEmojiView().setBottomInset(f.d);
        }
        ViewGroup viewGroup = pl5Var.b;
        int i = pl5Var.v0;
        viewGroup.setPadding(f.a + i, f.b, i + f.c, f.d);
        pl5Var.b.requestLayout();
        if (max == 0 && !uj5Var.Q && !uj5Var.e && !uj5Var.R) {
            uj5Var.k();
        }
        if (max > 0) {
            vl9 vl9Var = pl5Var.C1;
            if (vl9Var == null) {
                e R = LaunchActivity.R();
                vl9Var = null;
                if (R != null) {
                    vl9 vl9Var2 = new vl9(1, pl5Var.a, pl5Var.K0, pl5Var.getContext(), R);
                    pl5Var.C1 = vl9Var2;
                    vl9Var2.setDelegate(new vk5(pl5Var));
                    pl5Var.b.addView(pl5Var.C1, tzg.e(-2, 52, 81));
                    pl5Var.C1.m(null, null, false);
                    pl5Var.y1.bringToFront();
                    pl5Var.x1.bringToFront();
                    vl9Var = pl5Var.C1;
                }
            }
            pl5Var.C1 = vl9Var;
        }
        uj5Var.Q(f2.d, false);
        pl5Var.v3.j(w9fVar);
        return w9f.b;
    }

    @Override
    public final boolean e(int i, View view) {
        byte b = this.a;
        pl5 pl5Var = this.b;
        switch (b) {
            case 0:
                if (pl5Var.w1(view)) {
                    try {
                        pl5Var.I1.performHapticFeedback(0);
                    } catch (Exception unused) {
                    }
                }
                return false;
            default:
                if (view instanceof wl5) {
                    return pl5Var.w1(view);
                }
                if (!(view instanceof do5)) {
                    return false;
                }
                pl5Var.A1();
                tj9 tj9Var = ((do5) view).f;
                if (!tj9Var.isEnabled()) {
                    return false;
                }
                tj9Var.callOnClick();
                return true;
        }
    }

    @Override
    public final void l(int i) {
        this.b.G1.getActionBarMenuOnItemClick().b(i);
    }

    @Override
    public final void n(KeyEvent keyEvent) {
        pl5 pl5Var;
        tk5 tk5Var;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (tk5Var = (pl5Var = this.b).T4) != null && tk5Var.isShowing()) {
            pl5Var.T4.dismiss();
        }
    }

    @Override
    public final void run(int[] iArr, float[] fArr, boolean[] zArr) {
        ArrayList arrayList;
        pp9 N;
        pl5 pl5Var = this.b;
        gj5 gj5Var = pl5Var.d4;
        kj5 kj5Var = pl5Var.S3;
        for (int i = 0; i < iArr.length; i++) {
            TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) pl5Var.S2.p.get(iArr[i]);
            if (groupCallParticipant != null) {
                if (!kj5Var.b) {
                    if (pl5Var.k2) {
                        arrayList = pl5Var.w2;
                    } else {
                        arrayList = pl5Var.S2.g;
                    }
                    int indexOf = arrayList.indexOf(groupCallParticipant);
                    if (indexOf >= 0 && (N = pl5Var.I1.N(indexOf + pl5Var.H1.d)) != null) {
                        View view = N.a;
                        if (view instanceof do5) {
                            ((do5) view).setAmplitude(fArr[i] * 15.0f);
                            if (view == pl5Var.L4 && !pl5Var.c4) {
                                pl5Var.b.invalidate();
                            }
                        }
                    }
                } else {
                    for (int i2 = 0; i2 < gj5Var.getChildCount(); i2++) {
                        ul5 ul5Var = (ul5) gj5Var.getChildAt(i2);
                        if (vh7.F1(ul5Var.getParticipant().peer) == vh7.F1(groupCallParticipant.peer)) {
                            ul5Var.setAmplitude(fArr[i] * 15.0f);
                        }
                    }
                }
                kj5Var.i(groupCallParticipant, fArr[i] * 15.0f);
            }
        }
    }
}

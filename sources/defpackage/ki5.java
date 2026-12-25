package defpackage;

import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.voip.NativeInstance;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class ki5 implements kn9, a78, NativeInstance.AudioLevelsCallback, m8, o7 {
    public final byte a;
    public final ul5 b;

    public ki5(ul5 ul5Var, byte b) {
        this.a = b;
        this.b = ul5Var;
    }

    @Override
    public final boolean d(int i, View view) {
        byte b = this.a;
        ul5 ul5Var = this.b;
        switch (b) {
            case 0:
                if (ul5Var.w1(view)) {
                    try {
                        ul5Var.I1.performHapticFeedback(0);
                    } catch (Exception unused) {
                    }
                }
                return false;
            default:
                if (view instanceof bm5) {
                    return ul5Var.w1(view);
                }
                if (!(view instanceof io5)) {
                    return false;
                }
                ul5Var.A1();
                yi9 yi9Var = ((io5) view).f;
                if (!yi9Var.isEnabled()) {
                    return false;
                }
                yi9Var.callOnClick();
                return true;
        }
    }

    @Override
    public final void h(int i) {
        this.b.G1.getActionBarMenuOnItemClick().b(i);
    }

    @Override
    public final void n(KeyEvent keyEvent) {
        ul5 ul5Var;
        yk5 yk5Var;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (yk5Var = (ul5Var = this.b).T4) != null && yk5Var.isShowing()) {
            ul5Var.T4.dismiss();
        }
    }

    @Override
    public final void run(int[] iArr, float[] fArr, boolean[] zArr) {
        ArrayList arrayList;
        vo9 N;
        ul5 ul5Var = this.b;
        lj5 lj5Var = ul5Var.d4;
        pj5 pj5Var = ul5Var.S3;
        for (int i = 0; i < iArr.length; i++) {
            TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) ul5Var.S2.p.get(iArr[i]);
            if (groupCallParticipant != null) {
                if (!pj5Var.b) {
                    if (ul5Var.k2) {
                        arrayList = ul5Var.w2;
                    } else {
                        arrayList = ul5Var.S2.g;
                    }
                    int indexOf = arrayList.indexOf(groupCallParticipant);
                    if (indexOf >= 0 && (N = ul5Var.I1.N(indexOf + ul5Var.H1.d)) != null) {
                        View view = N.a;
                        if (view instanceof io5) {
                            ((io5) view).setAmplitude(fArr[i] * 15.0f);
                            if (view == ul5Var.L4 && !ul5Var.c4) {
                                ul5Var.b.invalidate();
                            }
                        }
                    }
                } else {
                    for (int i2 = 0; i2 < lj5Var.getChildCount(); i2++) {
                        zl5 zl5Var = (zl5) lj5Var.getChildAt(i2);
                        if (qh7.F1(zl5Var.getParticipant().peer) == qh7.F1(groupCallParticipant.peer)) {
                            zl5Var.setAmplitude(fArr[i] * 15.0f);
                        }
                    }
                }
                pj5Var.i(groupCallParticipant, fArr[i] * 15.0f);
            }
        }
    }

    @Override
    public final ipd z1(View view, ipd ipdVar) {
        int keyboardHeight;
        fpd fpdVar = ipdVar.a;
        x26 f = fpdVar.f(647);
        x26 f2 = fpdVar.f(8);
        ul5 ul5Var = this.b;
        zj5 zj5Var = ul5Var.z1;
        if (!zj5Var.Q && !zj5Var.e) {
            keyboardHeight = 0;
        } else {
            keyboardHeight = zj5Var.getKeyboardHeight();
        }
        int max = Math.max(f2.d, keyboardHeight);
        ViewGroup.LayoutParams layoutParams = ul5Var.T3.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = -f.d;
        }
        if (zj5Var.getEmojiView() != null) {
            zj5Var.getEmojiView().setBottomInset(f.d);
        }
        ViewGroup viewGroup = ul5Var.b;
        int i = ul5Var.v0;
        viewGroup.setPadding(f.a + i, f.b, i + f.c, f.d);
        ul5Var.b.requestLayout();
        if (max == 0 && !zj5Var.Q && !zj5Var.e && !zj5Var.R) {
            zj5Var.k();
        }
        if (max > 0) {
            bl9 bl9Var = ul5Var.C1;
            if (bl9Var == null) {
                e R = LaunchActivity.R();
                bl9Var = null;
                if (R != null) {
                    bl9 bl9Var2 = new bl9(1, ul5Var.a, ul5Var.K0, ul5Var.getContext(), R);
                    ul5Var.C1 = bl9Var2;
                    bl9Var2.setDelegate(new al5(ul5Var));
                    ul5Var.b.addView(ul5Var.C1, eff.e(-2, 52, 81));
                    ul5Var.C1.m(null, null, false);
                    ul5Var.y1.bringToFront();
                    ul5Var.x1.bringToFront();
                    bl9Var = ul5Var.C1;
                }
            }
            ul5Var.C1 = bl9Var;
        }
        zj5Var.Q(f2.d, false);
        ul5Var.v3.j(ipdVar);
        return ipd.b;
    }
}

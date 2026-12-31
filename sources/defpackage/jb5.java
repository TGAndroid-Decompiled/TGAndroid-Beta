package defpackage;

import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.voip.NativeInstance;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class jb5 implements hb9, lx7, NativeInstance.AudioLevelsCallback, m8, o7 {
    public final byte a;
    public final rd5 b;

    public jb5(rd5 rd5Var, byte b) {
        this.a = b;
        this.b = rd5Var;
    }

    @Override
    public final qbg V0(View view, qbg qbgVar) {
        int keyboardHeight;
        nbg nbgVar = qbgVar.a;
        ut5 f = nbgVar.f(647);
        ut5 f2 = nbgVar.f(8);
        rd5 rd5Var = this.b;
        jc5 jc5Var = rd5Var.z1;
        if (!jc5Var.Q && !jc5Var.e) {
            keyboardHeight = 0;
        } else {
            keyboardHeight = jc5Var.getKeyboardHeight();
        }
        int max = Math.max(f2.d, keyboardHeight);
        ViewGroup.LayoutParams layoutParams = rd5Var.T3.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = -f.d;
        }
        if (jc5Var.getEmojiView() != null) {
            jc5Var.getEmojiView().setBottomInset(f.d);
        }
        ViewGroup viewGroup = rd5Var.b;
        int i = rd5Var.v0;
        viewGroup.setPadding(f.a + i, f.b, i + f.c, f.d);
        rd5Var.b.requestLayout();
        if (max == 0 && !jc5Var.Q && !jc5Var.e && !jc5Var.R) {
            jc5Var.k();
        }
        if (max > 0) {
            c99 c99Var = rd5Var.C1;
            if (c99Var == null) {
                e R = LaunchActivity.R();
                c99Var = null;
                if (R != null) {
                    c99 c99Var2 = new c99(1, rd5Var.a, rd5Var.K0, rd5Var.getContext(), R);
                    rd5Var.C1 = c99Var2;
                    c99Var2.setDelegate(new zc5(rd5Var));
                    rd5Var.b.addView(rd5Var.C1, g2i.e(-2, 52, 81));
                    rd5Var.C1.m(null, null, false);
                    rd5Var.y1.bringToFront();
                    rd5Var.x1.bringToFront();
                    c99Var = rd5Var.C1;
                }
            }
            rd5Var.C1 = c99Var;
        }
        jc5Var.P(f2.d, false);
        rd5Var.v3.j(qbgVar);
        return qbg.b;
    }

    @Override
    public final boolean f(int i, View view) {
        byte b = this.a;
        rd5 rd5Var = this.b;
        switch (b) {
            case 0:
                if (rd5Var.w1(view)) {
                    try {
                        rd5Var.I1.performHapticFeedback(0);
                    } catch (Exception unused) {
                    }
                }
                return false;
            default:
                if (view instanceof xd5) {
                    return rd5Var.w1(view);
                }
                if (!(view instanceof vf5)) {
                    return false;
                }
                rd5Var.A1();
                d79 d79Var = ((vf5) view).f;
                if (!d79Var.isEnabled()) {
                    return false;
                }
                d79Var.callOnClick();
                return true;
        }
    }

    @Override
    public final void l(int i) {
        this.b.G1.getActionBarMenuOnItemClick().b(i);
    }

    @Override
    public final void n(KeyEvent keyEvent) {
        rd5 rd5Var;
        yc5 yc5Var;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (yc5Var = (rd5Var = this.b).T4) != null && yc5Var.isShowing()) {
            rd5Var.T4.dismiss();
        }
    }

    @Override
    public final void run(int[] iArr, float[] fArr, boolean[] zArr) {
        ArrayList arrayList;
        rc9 N;
        rd5 rd5Var = this.b;
        pv pvVar = rd5Var.d4;
        dc5 dc5Var = rd5Var.S3;
        for (int i = 0; i < iArr.length; i++) {
            xyb xybVar = (xyb) rd5Var.S2.p.get(iArr[i]);
            if (xybVar != null) {
                if (!dc5Var.b) {
                    if (rd5Var.k2) {
                        arrayList = rd5Var.w2;
                    } else {
                        arrayList = rd5Var.S2.g;
                    }
                    int indexOf = arrayList.indexOf(xybVar);
                    if (indexOf >= 0 && (N = rd5Var.I1.N(indexOf + rd5Var.H1.d)) != null) {
                        View view = N.a;
                        if (view instanceof vf5) {
                            ((vf5) view).setAmplitude(fArr[i] * 15.0f);
                            if (view == rd5Var.L4 && !rd5Var.c4) {
                                rd5Var.b.invalidate();
                            }
                        }
                    }
                } else {
                    for (int i2 = 0; i2 < pvVar.getChildCount(); i2++) {
                        vd5 vd5Var = (vd5) pvVar.getChildAt(i2);
                        if (z77.G1(vd5Var.getParticipant().peer) == z77.G1(xybVar.peer)) {
                            vd5Var.setAmplitude(fArr[i] * 15.0f);
                        }
                    }
                }
                dc5Var.i(xybVar, fArr[i] * 15.0f);
            }
        }
    }
}

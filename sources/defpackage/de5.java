package defpackage;

import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.voip.NativeInstance;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class de5 implements sg9, t18, NativeInstance.AudioLevelsCallback, k8, m7 {
    public final byte a;
    public final og5 b;

    public de5(og5 og5Var, byte b) {
        this.a = b;
        this.b = og5Var;
    }

    @Override
    public final boolean f(int i, View view) {
        byte b = this.a;
        og5 og5Var = this.b;
        switch (b) {
            case 0:
                if (og5Var.w1(view)) {
                    try {
                        og5Var.I1.performHapticFeedback(0);
                    } catch (Exception unused) {
                    }
                }
                return false;
            default:
                if (view instanceof ug5) {
                    return og5Var.w1(view);
                }
                if (!(view instanceof ui5)) {
                    return false;
                }
                og5Var.A1();
                lc9 lc9Var = ((ui5) view).f;
                if (!lc9Var.isEnabled()) {
                    return false;
                }
                lc9Var.callOnClick();
                return true;
        }
    }

    @Override
    public final void h(int i) {
        this.b.G1.getActionBarMenuOnItemClick().b(i);
    }

    @Override
    public final void n(KeyEvent keyEvent) {
        og5 og5Var;
        vf5 vf5Var;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (vf5Var = (og5Var = this.b).T4) != null && vf5Var.isShowing()) {
            og5Var.T4.dismiss();
        }
    }

    @Override
    public final void run(int[] iArr, float[] fArr, boolean[] zArr) {
        ArrayList arrayList;
        ci9 N;
        og5 og5Var = this.b;
        ov ovVar = og5Var.d4;
        ye5 ye5Var = og5Var.S3;
        for (int i = 0; i < iArr.length; i++) {
            u3c u3cVar = (u3c) og5Var.S2.p.get(iArr[i]);
            if (u3cVar != null) {
                if (!ye5Var.b) {
                    if (og5Var.k2) {
                        arrayList = og5Var.w2;
                    } else {
                        arrayList = og5Var.S2.g;
                    }
                    int indexOf = arrayList.indexOf(u3cVar);
                    if (indexOf >= 0 && (N = og5Var.I1.N(indexOf + og5Var.H1.d)) != null) {
                        View view = N.a;
                        if (view instanceof ui5) {
                            ((ui5) view).setAmplitude(fArr[i] * 15.0f);
                            if (view == og5Var.L4 && !og5Var.c4) {
                                og5Var.b.invalidate();
                            }
                        }
                    }
                } else {
                    for (int i2 = 0; i2 < ovVar.getChildCount(); i2++) {
                        sg5 sg5Var = (sg5) ovVar.getChildAt(i2);
                        if (dc7.G1(sg5Var.getParticipant().peer) == dc7.G1(u3cVar.peer)) {
                            sg5Var.setAmplitude(fArr[i] * 15.0f);
                        }
                    }
                }
                ye5Var.i(u3cVar, fArr[i] * 15.0f);
            }
        }
    }

    @Override
    public final b4g w1(View view, b4g b4gVar) {
        int keyboardHeight;
        y3g y3gVar = b4gVar.a;
        ex5 f = y3gVar.f(647);
        ex5 f2 = y3gVar.f(8);
        og5 og5Var = this.b;
        ef5 ef5Var = og5Var.z1;
        if (!ef5Var.Q && !ef5Var.e) {
            keyboardHeight = 0;
        } else {
            keyboardHeight = ef5Var.getKeyboardHeight();
        }
        int max = Math.max(f2.d, keyboardHeight);
        ViewGroup.LayoutParams layoutParams = og5Var.T3.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = -f.d;
        }
        if (ef5Var.getEmojiView() != null) {
            ef5Var.getEmojiView().setBottomInset(f.d);
        }
        ViewGroup viewGroup = og5Var.b;
        int i = og5Var.v0;
        viewGroup.setPadding(f.a + i, f.b, i + f.c, f.d);
        og5Var.b.requestLayout();
        if (max == 0 && !ef5Var.Q && !ef5Var.e && !ef5Var.R) {
            ef5Var.k();
        }
        if (max > 0) {
            ne9 ne9Var = og5Var.C1;
            if (ne9Var == null) {
                e R = LaunchActivity.R();
                ne9Var = null;
                if (R != null) {
                    ne9 ne9Var2 = new ne9(1, og5Var.a, og5Var.K0, og5Var.getContext(), R);
                    og5Var.C1 = ne9Var2;
                    ne9Var2.setDelegate(new wf5(og5Var));
                    og5Var.b.addView(og5Var.C1, euh.e(-2, 52, 81));
                    og5Var.C1.m(null, null, false);
                    og5Var.y1.bringToFront();
                    og5Var.x1.bringToFront();
                    ne9Var = og5Var.C1;
                }
            }
            og5Var.C1 = ne9Var;
        }
        ef5Var.R(f2.d, false);
        og5Var.v3.j(b4gVar);
        return b4g.b;
    }
}

package defpackage;

import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.voip.NativeInstance;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class a85 implements ha9, qu7, NativeInstance.AudioLevelsCallback, k8, m7 {
    public final byte a;
    public final lb5 b;

    public a85(lb5 lb5Var, byte b) {
        this.a = b;
        this.b = lb5Var;
    }

    @Override
    public final a7d O(View view, a7d a7dVar) {
        int keyboardHeight;
        x6d x6dVar = a7dVar.a;
        os5 f = x6dVar.f(647);
        os5 f2 = x6dVar.f(8);
        lb5 lb5Var = this.b;
        r95 r95Var = lb5Var.A1;
        if (!r95Var.O && !r95Var.e) {
            keyboardHeight = 0;
        } else {
            keyboardHeight = r95Var.getKeyboardHeight();
        }
        int max = Math.max(f2.d, keyboardHeight);
        ViewGroup.LayoutParams layoutParams = lb5Var.U3.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = -f.d;
        }
        if (r95Var.getEmojiView() != null) {
            r95Var.getEmojiView().setBottomInset(f.d);
        }
        ViewGroup viewGroup = lb5Var.b;
        int i = lb5Var.u0;
        viewGroup.setPadding(f.a + i, f.b, i + f.c, f.d);
        lb5Var.b.requestLayout();
        if (max == 0 && !r95Var.O && !r95Var.e && !r95Var.P) {
            r95Var.j();
        }
        if (max > 0) {
            w79 w79Var = lb5Var.D1;
            if (w79Var == null) {
                e Q = LaunchActivity.Q();
                w79Var = null;
                if (Q != null) {
                    w79 w79Var2 = new w79(1, lb5Var.a, lb5Var.J0, lb5Var.getContext(), Q);
                    lb5Var.D1 = w79Var2;
                    w79Var2.setDelegate(new ra5(lb5Var));
                    lb5Var.b.addView(lb5Var.D1, rwe.e(-2, 52, 81));
                    lb5Var.D1.m(null, null, false);
                    lb5Var.z1.bringToFront();
                    lb5Var.y1.bringToFront();
                    w79Var = lb5Var.D1;
                }
            }
            lb5Var.D1 = w79Var;
        }
        r95Var.K(f2.d, false);
        lb5Var.w3.j(a7dVar);
        return a7d.b;
    }

    @Override
    public final boolean d(int i, View view) {
        byte b = this.a;
        lb5 lb5Var = this.b;
        switch (b) {
            case 0:
                if (lb5Var.B1(view)) {
                    try {
                        lb5Var.J1.performHapticFeedback(0);
                    } catch (Exception unused) {
                    }
                }
                return false;
            default:
                if (view instanceof sb5) {
                    return lb5Var.B1(view);
                }
                if (!(view instanceof be5)) {
                    return false;
                }
                lb5Var.F1();
                s59 s59Var = ((be5) view).f;
                if (!s59Var.isEnabled()) {
                    return false;
                }
                s59Var.callOnClick();
                return true;
        }
    }

    @Override
    public final void m(int i) {
        this.b.H1.getActionBarMenuOnItemClick().b(i);
    }

    @Override
    public final void q(KeyEvent keyEvent) {
        lb5 lb5Var;
        pa5 pa5Var;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (pa5Var = (lb5Var = this.b).U4) != null && pa5Var.isShowing()) {
            lb5Var.U4.dismiss();
        }
    }

    @Override
    public final void run(int[] iArr, float[] fArr, boolean[] zArr) {
        ArrayList arrayList;
        ub9 L;
        lb5 lb5Var = this.b;
        d95 d95Var = lb5Var.e4;
        h95 h95Var = lb5Var.T3;
        for (int i = 0; i < iArr.length; i++) {
            TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) lb5Var.T2.p.get(iArr[i]);
            if (groupCallParticipant != null) {
                if (!h95Var.b) {
                    if (lb5Var.l2) {
                        arrayList = lb5Var.x2;
                    } else {
                        arrayList = lb5Var.T2.g;
                    }
                    int indexOf = arrayList.indexOf(groupCallParticipant);
                    if (indexOf >= 0 && (L = lb5Var.J1.L(indexOf + lb5Var.I1.d)) != null) {
                        View view = L.a;
                        if (view instanceof be5) {
                            ((be5) view).setAmplitude(fArr[i] * 15.0f);
                            if (view == lb5Var.M4 && !lb5Var.d4) {
                                lb5Var.b.invalidate();
                            }
                        }
                    }
                } else {
                    for (int i2 = 0; i2 < d95Var.getChildCount(); i2++) {
                        qb5 qb5Var = (qb5) d95Var.getChildAt(i2);
                        if (a77.B1(qb5Var.getParticipant().peer) == a77.B1(groupCallParticipant.peer)) {
                            qb5Var.setAmplitude(fArr[i] * 15.0f);
                        }
                    }
                }
                h95Var.i(groupCallParticipant, fArr[i] * 15.0f);
            }
        }
    }
}

package defpackage;

import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.voip.NativeInstance;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class ha5 implements sd9, by7, NativeInstance.AudioLevelsCallback, m8, o7 {
    public final byte a;
    public final td5 b;

    public ha5(td5 td5Var, byte b) {
        this.a = b;
        this.b = td5Var;
    }

    @Override
    public final boolean d(int i, View view) {
        byte b = this.a;
        td5 td5Var = this.b;
        switch (b) {
            case 0:
                if (td5Var.v1(view)) {
                    try {
                        td5Var.F1.performHapticFeedback(0);
                    } catch (Exception unused) {
                    }
                }
                return false;
            default:
                if (view instanceof ae5) {
                    return td5Var.v1(view);
                }
                if (!(view instanceof ig5)) {
                    return false;
                }
                td5Var.z1();
                g99 g99Var = ((ig5) view).f;
                if (!g99Var.isEnabled()) {
                    return false;
                }
                g99Var.callOnClick();
                return true;
        }
    }

    @Override
    public final void g(int i) {
        this.b.D1.getActionBarMenuOnItemClick().b(i);
    }

    @Override
    public final void l(KeyEvent keyEvent) {
        td5 td5Var;
        wc5 wc5Var;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (wc5Var = (td5Var = this.b).Q4) != null && wc5Var.isShowing()) {
            td5Var.Q4.dismiss();
        }
    }

    @Override
    public final void run(int[] iArr, float[] fArr, boolean[] zArr) {
        ArrayList arrayList;
        ef9 L;
        td5 td5Var = this.b;
        kb5 kb5Var = td5Var.a4;
        ob5 ob5Var = td5Var.P3;
        for (int i = 0; i < iArr.length; i++) {
            TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) td5Var.P2.p.get(iArr[i]);
            if (groupCallParticipant != null) {
                if (!ob5Var.b) {
                    if (td5Var.h2) {
                        arrayList = td5Var.t2;
                    } else {
                        arrayList = td5Var.P2.g;
                    }
                    int indexOf = arrayList.indexOf(groupCallParticipant);
                    if (indexOf >= 0 && (L = td5Var.F1.L(indexOf + td5Var.E1.d)) != null) {
                        View view = L.a;
                        if (view instanceof ig5) {
                            ((ig5) view).setAmplitude(fArr[i] * 15.0f);
                            if (view == td5Var.I4 && !td5Var.Z3) {
                                td5Var.b.invalidate();
                            }
                        }
                    }
                } else {
                    for (int i2 = 0; i2 < kb5Var.getChildCount(); i2++) {
                        yd5 yd5Var = (yd5) kb5Var.getChildAt(i2);
                        if (k97.C1(yd5Var.getParticipant().peer) == k97.C1(groupCallParticipant.peer)) {
                            yd5Var.setAmplitude(fArr[i] * 15.0f);
                        }
                    }
                }
                ob5Var.i(groupCallParticipant, fArr[i] * 15.0f);
            }
        }
    }

    @Override
    public final zad w0(View view, zad zadVar) {
        int keyboardHeight;
        wad wadVar = zadVar.a;
        uu5 f = wadVar.f(647);
        uu5 f2 = wadVar.f(8);
        td5 td5Var = this.b;
        yb5 yb5Var = td5Var.w1;
        if (!yb5Var.N && !yb5Var.e) {
            keyboardHeight = 0;
        } else {
            keyboardHeight = yb5Var.getKeyboardHeight();
        }
        int max = Math.max(f2.d, keyboardHeight);
        ViewGroup.LayoutParams layoutParams = td5Var.Q3.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = -f.d;
        }
        if (yb5Var.getEmojiView() != null) {
            yb5Var.getEmojiView().setBottomInset(f.d);
        }
        ViewGroup viewGroup = td5Var.b;
        int i = td5Var.s0;
        viewGroup.setPadding(f.a + i, f.b, i + f.c, f.d);
        td5Var.b.requestLayout();
        if (max == 0 && !yb5Var.N && !yb5Var.e && !yb5Var.O) {
            yb5Var.k();
        }
        if (max > 0) {
            ib9 ib9Var = td5Var.z1;
            if (ib9Var == null) {
                e Q = LaunchActivity.Q();
                ib9Var = null;
                if (Q != null) {
                    ib9 ib9Var2 = new ib9(1, td5Var.a, td5Var.H0, td5Var.getContext(), Q);
                    td5Var.z1 = ib9Var2;
                    ib9Var2.setDelegate(new yc5(td5Var));
                    td5Var.b.addView(td5Var.z1, n0f.e(-2, 52, 81));
                    td5Var.z1.m(null, null, false);
                    td5Var.v1.bringToFront();
                    td5Var.u1.bringToFront();
                    ib9Var = td5Var.z1;
                }
            }
            td5Var.z1 = ib9Var;
        }
        yb5Var.M(f2.d, false);
        td5Var.s3.j(zadVar);
        return zad.b;
    }
}

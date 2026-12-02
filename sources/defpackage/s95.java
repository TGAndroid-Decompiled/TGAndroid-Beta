package defpackage;

import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.voip.NativeInstance;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class s95 implements cc9, lw7, NativeInstance.AudioLevelsCallback, k8, m7 {
    public final byte a;
    public final ed5 b;

    public s95(ed5 ed5Var, byte b) {
        this.a = b;
        this.b = ed5Var;
    }

    @Override
    public final boolean c(int i, View view) {
        byte b = this.a;
        ed5 ed5Var = this.b;
        switch (b) {
            case 0:
                if (ed5Var.v1(view)) {
                    try {
                        ed5Var.F1.performHapticFeedback(0);
                    } catch (Exception unused) {
                    }
                }
                return false;
            default:
                if (view instanceof ld5) {
                    return ed5Var.v1(view);
                }
                if (!(view instanceof uf5)) {
                    return false;
                }
                ed5Var.z1();
                o79 o79Var = ((uf5) view).f;
                if (!o79Var.isEnabled()) {
                    return false;
                }
                o79Var.callOnClick();
                return true;
        }
    }

    @Override
    public final void j(KeyEvent keyEvent) {
        ed5 ed5Var;
        hc5 hc5Var;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (hc5Var = (ed5Var = this.b).Q4) != null && hc5Var.isShowing()) {
            ed5Var.Q4.dismiss();
        }
    }

    @Override
    public final void k(int i) {
        this.b.D1.getActionBarMenuOnItemClick().b(i);
    }

    @Override
    public final e9d p0(View view, e9d e9dVar) {
        int keyboardHeight;
        b9d b9dVar = e9dVar.a;
        fu5 f = b9dVar.f(647);
        fu5 f2 = b9dVar.f(8);
        ed5 ed5Var = this.b;
        jb5 jb5Var = ed5Var.w1;
        if (!jb5Var.N && !jb5Var.e) {
            keyboardHeight = 0;
        } else {
            keyboardHeight = jb5Var.getKeyboardHeight();
        }
        int max = Math.max(f2.d, keyboardHeight);
        ViewGroup.LayoutParams layoutParams = ed5Var.Q3.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = -f.d;
        }
        if (jb5Var.getEmojiView() != null) {
            jb5Var.getEmojiView().setBottomInset(f.d);
        }
        ViewGroup viewGroup = ed5Var.b;
        int i = ed5Var.s0;
        viewGroup.setPadding(f.a + i, f.b, i + f.c, f.d);
        ed5Var.b.requestLayout();
        if (max == 0 && !jb5Var.N && !jb5Var.e && !jb5Var.O) {
            jb5Var.k();
        }
        if (max > 0) {
            r99 r99Var = ed5Var.z1;
            if (r99Var == null) {
                e Q = LaunchActivity.Q();
                r99Var = null;
                if (Q != null) {
                    r99 r99Var2 = new r99(1, ed5Var.a, ed5Var.H0, ed5Var.getContext(), Q);
                    ed5Var.z1 = r99Var2;
                    r99Var2.setDelegate(new jc5(ed5Var));
                    ed5Var.b.addView(ed5Var.z1, tye.e(-2, 52, 81));
                    ed5Var.z1.m(null, null, false);
                    ed5Var.v1.bringToFront();
                    ed5Var.u1.bringToFront();
                    r99Var = ed5Var.z1;
                }
            }
            ed5Var.z1 = r99Var;
        }
        jb5Var.M(f2.d, false);
        ed5Var.s3.j(e9dVar);
        return e9d.b;
    }

    @Override
    public final void run(int[] iArr, float[] fArr, boolean[] zArr) {
        ArrayList arrayList;
        pd9 L;
        ed5 ed5Var = this.b;
        va5 va5Var = ed5Var.a4;
        za5 za5Var = ed5Var.P3;
        for (int i = 0; i < iArr.length; i++) {
            TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) ed5Var.P2.p.get(iArr[i]);
            if (groupCallParticipant != null) {
                if (!za5Var.b) {
                    if (ed5Var.h2) {
                        arrayList = ed5Var.t2;
                    } else {
                        arrayList = ed5Var.P2.g;
                    }
                    int indexOf = arrayList.indexOf(groupCallParticipant);
                    if (indexOf >= 0 && (L = ed5Var.F1.L(indexOf + ed5Var.E1.d)) != null) {
                        View view = L.a;
                        if (view instanceof uf5) {
                            ((uf5) view).setAmplitude(fArr[i] * 15.0f);
                            if (view == ed5Var.I4 && !ed5Var.Z3) {
                                ed5Var.b.invalidate();
                            }
                        }
                    }
                } else {
                    for (int i2 = 0; i2 < va5Var.getChildCount(); i2++) {
                        jd5 jd5Var = (jd5) va5Var.getChildAt(i2);
                        if (t87.B1(jd5Var.getParticipant().peer) == t87.B1(groupCallParticipant.peer)) {
                            jd5Var.setAmplitude(fArr[i] * 15.0f);
                        }
                    }
                }
                za5Var.i(groupCallParticipant, fArr[i] * 15.0f);
            }
        }
    }
}

package defpackage;

import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.voip.NativeInstance;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class lc5 implements tf9, vz7, NativeInstance.AudioLevelsCallback, m8, o7 {
    public final byte a;
    public final uf5 b;

    public lc5(uf5 uf5Var, byte b) {
        this.a = b;
        this.b = uf5Var;
    }

    @Override
    public final boolean c(int i, View view) {
        byte b = this.a;
        uf5 uf5Var = this.b;
        switch (b) {
            case 0:
                if (uf5Var.v1(view)) {
                    try {
                        uf5Var.F1.performHapticFeedback(0);
                    } catch (Exception unused) {
                    }
                }
                return false;
            default:
                if (view instanceof bg5) {
                    return uf5Var.v1(view);
                }
                if (!(view instanceof ji5)) {
                    return false;
                }
                uf5Var.z1();
                gb9 gb9Var = ((ji5) view).f;
                if (!gb9Var.isEnabled()) {
                    return false;
                }
                gb9Var.callOnClick();
                return true;
        }
    }

    @Override
    public final void l(int i) {
        this.b.D1.getActionBarMenuOnItemClick().b(i);
    }

    @Override
    public final void n(KeyEvent keyEvent) {
        uf5 uf5Var;
        ye5 ye5Var;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (ye5Var = (uf5Var = this.b).Q4) != null && ye5Var.isShowing()) {
            uf5Var.Q4.dismiss();
        }
    }

    @Override
    public final ndd r1(View view, ndd nddVar) {
        int keyboardHeight;
        kdd kddVar = nddVar.a;
        uw5 f = kddVar.f(647);
        uw5 f2 = kddVar.f(8);
        uf5 uf5Var = this.b;
        ae5 ae5Var = uf5Var.w1;
        if (!ae5Var.N && !ae5Var.e) {
            keyboardHeight = 0;
        } else {
            keyboardHeight = ae5Var.getKeyboardHeight();
        }
        int max = Math.max(f2.d, keyboardHeight);
        ViewGroup.LayoutParams layoutParams = uf5Var.Q3.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = -f.d;
        }
        if (ae5Var.getEmojiView() != null) {
            ae5Var.getEmojiView().setBottomInset(f.d);
        }
        ViewGroup viewGroup = uf5Var.b;
        int i = uf5Var.s0;
        viewGroup.setPadding(f.a + i, f.b, i + f.c, f.d);
        uf5Var.b.requestLayout();
        if (max == 0 && !ae5Var.N && !ae5Var.e && !ae5Var.O) {
            ae5Var.k();
        }
        if (max > 0) {
            jd9 jd9Var = uf5Var.z1;
            if (jd9Var == null) {
                e Q = LaunchActivity.Q();
                jd9Var = null;
                if (Q != null) {
                    jd9 jd9Var2 = new jd9(1, uf5Var.a, uf5Var.H0, uf5Var.getContext(), Q);
                    uf5Var.z1 = jd9Var2;
                    jd9Var2.setDelegate(new af5(uf5Var));
                    uf5Var.b.addView(uf5Var.z1, h3f.e(-2, 52, 81));
                    uf5Var.z1.m(null, null, false);
                    uf5Var.v1.bringToFront();
                    uf5Var.u1.bringToFront();
                    jd9Var = uf5Var.z1;
                }
            }
            uf5Var.z1 = jd9Var;
        }
        ae5Var.M(f2.d, false);
        uf5Var.s3.j(nddVar);
        return ndd.b;
    }

    @Override
    public final void run(int[] iArr, float[] fArr, boolean[] zArr) {
        ArrayList arrayList;
        eh9 M;
        uf5 uf5Var = this.b;
        md5 md5Var = uf5Var.a4;
        qd5 qd5Var = uf5Var.P3;
        for (int i = 0; i < iArr.length; i++) {
            TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) uf5Var.P2.p.get(iArr[i]);
            if (groupCallParticipant != null) {
                if (!qd5Var.b) {
                    if (uf5Var.h2) {
                        arrayList = uf5Var.t2;
                    } else {
                        arrayList = uf5Var.P2.g;
                    }
                    int indexOf = arrayList.indexOf(groupCallParticipant);
                    if (indexOf >= 0 && (M = uf5Var.F1.M(indexOf + uf5Var.E1.d)) != null) {
                        View view = M.a;
                        if (view instanceof ji5) {
                            ((ji5) view).setAmplitude(fArr[i] * 15.0f);
                            if (view == uf5Var.I4 && !uf5Var.Z3) {
                                uf5Var.b.invalidate();
                            }
                        }
                    }
                } else {
                    for (int i2 = 0; i2 < md5Var.getChildCount(); i2++) {
                        zf5 zf5Var = (zf5) md5Var.getChildAt(i2);
                        if (ab7.C1(zf5Var.getParticipant().peer) == ab7.C1(groupCallParticipant.peer)) {
                            zf5Var.setAmplitude(fArr[i] * 15.0f);
                        }
                    }
                }
                qd5Var.i(groupCallParticipant, fArr[i] * 15.0f);
            }
        }
    }
}

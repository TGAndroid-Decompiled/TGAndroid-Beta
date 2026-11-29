package defpackage;

import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.voip.NativeInstance;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class s75 implements k99, st7, NativeInstance.AudioLevelsCallback, k8, m7 {
    public final byte a;
    public final db5 b;

    public s75(db5 db5Var, byte b) {
        this.a = b;
        this.b = db5Var;
    }

    @Override
    public final t5d R(View view, t5d t5dVar) {
        int keyboardHeight;
        q5d q5dVar = t5dVar.a;
        gs5 f = q5dVar.f(647);
        gs5 f2 = q5dVar.f(8);
        db5 db5Var = this.b;
        i95 i95Var = db5Var.A1;
        if (!i95Var.O && !i95Var.e) {
            keyboardHeight = 0;
        } else {
            keyboardHeight = i95Var.getKeyboardHeight();
        }
        int max = Math.max(f2.d, keyboardHeight);
        ViewGroup.LayoutParams layoutParams = db5Var.U3.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = -f.d;
        }
        if (i95Var.getEmojiView() != null) {
            i95Var.getEmojiView().setBottomInset(f.d);
        }
        ViewGroup viewGroup = db5Var.b;
        int i = db5Var.u0;
        viewGroup.setPadding(f.a + i, f.b, i + f.c, f.d);
        db5Var.b.requestLayout();
        if (max == 0 && !i95Var.O && !i95Var.e && !i95Var.P) {
            i95Var.j();
        }
        if (max > 0) {
            x69 x69Var = db5Var.D1;
            if (x69Var == null) {
                e Q = LaunchActivity.Q();
                x69Var = null;
                if (Q != null) {
                    x69 x69Var2 = new x69(1, db5Var.a, db5Var.J0, db5Var.getContext(), Q);
                    db5Var.D1 = x69Var2;
                    x69Var2.setDelegate(new ia5(db5Var));
                    db5Var.b.addView(db5Var.D1, dve.e(-2, 52, 81));
                    db5Var.D1.m(null, null, false);
                    db5Var.z1.bringToFront();
                    db5Var.y1.bringToFront();
                    x69Var = db5Var.D1;
                }
            }
            db5Var.D1 = x69Var;
        }
        i95Var.L(f2.d, false);
        db5Var.w3.j(t5dVar);
        return t5d.b;
    }

    @Override
    public final boolean d(int i, View view) {
        byte b = this.a;
        db5 db5Var = this.b;
        switch (b) {
            case 0:
                if (db5Var.B1(view)) {
                    try {
                        db5Var.J1.performHapticFeedback(0);
                    } catch (Exception unused) {
                    }
                }
                return false;
            default:
                if (view instanceof kb5) {
                    return db5Var.B1(view);
                }
                if (!(view instanceof td5)) {
                    return false;
                }
                db5Var.F1();
                t49 t49Var = ((td5) view).f;
                if (!t49Var.isEnabled()) {
                    return false;
                }
                t49Var.callOnClick();
                return true;
        }
    }

    @Override
    public final void j(int i) {
        this.b.H1.getActionBarMenuOnItemClick().b(i);
    }

    @Override
    public final void q(KeyEvent keyEvent) {
        db5 db5Var;
        ga5 ga5Var;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (ga5Var = (db5Var = this.b).U4) != null && ga5Var.isShowing()) {
            db5Var.U4.dismiss();
        }
    }

    @Override
    public final void run(int[] iArr, float[] fArr, boolean[] zArr) {
        ArrayList arrayList;
        xa9 L;
        db5 db5Var = this.b;
        u85 u85Var = db5Var.e4;
        y85 y85Var = db5Var.T3;
        for (int i = 0; i < iArr.length; i++) {
            TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) db5Var.T2.p.get(iArr[i]);
            if (groupCallParticipant != null) {
                if (!y85Var.b) {
                    if (db5Var.l2) {
                        arrayList = db5Var.x2;
                    } else {
                        arrayList = db5Var.T2.g;
                    }
                    int indexOf = arrayList.indexOf(groupCallParticipant);
                    if (indexOf >= 0 && (L = db5Var.J1.L(indexOf + db5Var.I1.d)) != null) {
                        View view = L.a;
                        if (view instanceof td5) {
                            ((td5) view).setAmplitude(fArr[i] * 15.0f);
                            if (view == db5Var.M4 && !db5Var.d4) {
                                db5Var.b.invalidate();
                            }
                        }
                    }
                } else {
                    for (int i2 = 0; i2 < u85Var.getChildCount(); i2++) {
                        ib5 ib5Var = (ib5) u85Var.getChildAt(i2);
                        if (s67.B1(ib5Var.getParticipant().peer) == s67.B1(groupCallParticipant.peer)) {
                            ib5Var.setAmplitude(fArr[i] * 15.0f);
                        }
                    }
                }
                y85Var.i(groupCallParticipant, fArr[i] * 15.0f);
            }
        }
    }
}

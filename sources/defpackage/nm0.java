package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.text.TextUtils;
import android.util.Property;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class nm0 extends n7 {
    public final byte a;
    public Object b;
    public final Object c;

    public nm0(om0 om0Var) {
        this.a = (byte) 0;
        this.c = om0Var;
        this.b = new rz(this, (byte) 16);
    }

    public static boolean n(String str, String str2) {
        if (str != null && str2 != null) {
            String lowerCase = str.toLowerCase();
            String lowerCase2 = str2.toLowerCase();
            if (!lowerCase.startsWith(lowerCase2) && !mm9.s(" ", lowerCase2, lowerCase) && !mm9.s(".", lowerCase2, lowerCase)) {
                String J3 = gl.J3(lowerCase);
                String J32 = gl.J3(lowerCase2);
                if (J3.startsWith(J32) || J3.contains(" ".concat(J32)) || J3.contains(".".concat(J32))) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return false;
    }

    @Override
    public final boolean b() {
        switch (this.a) {
            case 3:
                ((td8) this.c).finishFragment();
                return false;
            default:
                return super.b();
        }
    }

    @Override
    public final void h() {
        int i;
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                om0 om0Var = (om0) obj;
                om0Var.w = null;
                gl.r((rz) this.b);
                cb cbVar = om0Var.f;
                if (cbVar != null) {
                    cbVar.c();
                    om0Var.f = null;
                }
                va vaVar = om0Var.a;
                if (vaVar != null) {
                    vaVar.g3.O(true);
                    om0Var.a.f3.g1(0, 0);
                    return;
                }
                return;
            case 1:
                zv4 zv4Var = (zv4) obj;
                eu euVar = zv4Var.d;
                k62 k62Var = zv4Var.G;
                AnimatorSet animatorSet = (AnimatorSet) this.b;
                if (animatorSet != null) {
                    animatorSet.cancel();
                }
                ArrayList arrayList = new ArrayList();
                k62Var.setVisibility(0);
                Property property = View.SCALE_X;
                arrayList.add(ObjectAnimator.ofFloat(k62Var, property, 1.0f));
                Property property2 = View.SCALE_Y;
                arrayList.add(ObjectAnimator.ofFloat(k62Var, property2, 1.0f));
                Property property3 = View.ALPHA;
                arrayList.add(ObjectAnimator.ofFloat(k62Var, property3, 1.0f));
                EditTextBoldCursor searchField = zv4Var.H.getSearchField();
                if (searchField != null) {
                    arrayList.add(ObjectAnimator.ofFloat(searchField, property, 0.8f));
                    arrayList.add(ObjectAnimator.ofFloat(searchField, property2, 0.8f));
                    arrayList.add(ObjectAnimator.ofFloat(searchField, property3, 0.0f));
                }
                euVar.setVisibility(0);
                arrayList.add(ObjectAnimator.ofFloat(euVar, property3, 1.0f));
                euVar.setFastScrollVisible(true);
                arrayList.add(ObjectAnimator.ofFloat(zv4Var.h, property3, 0.0f));
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new pv4(this, (byte) 1));
                arrayList.add(ofFloat);
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.b = animatorSet2;
                animatorSet2.setDuration(320L);
                ((AnimatorSet) this.b).setInterpolator(q53.h);
                ((AnimatorSet) this.b).playTogether(arrayList);
                ((AnimatorSet) this.b).addListener(new v5(this, searchField, (byte) 24));
                ((AnimatorSet) this.b).start();
                return;
            case 2:
                oj5 oj5Var = (oj5) obj;
                oj5Var.r = null;
                oj5Var.n = false;
                gl.r((kc5) this.b);
                va vaVar2 = oj5Var.a;
                if (vaVar2 != null) {
                    vaVar2.g3.O(true);
                    oj5Var.a.f3.g1(0, 0);
                }
                rua ruaVar = oj5Var.y.d;
                if (TextUtils.isEmpty(oj5Var.r)) {
                    i = 2131742468;
                } else {
                    i = 2131742467;
                }
                ruaVar.setText(ve6.M0(i, null));
                return;
            default:
                return;
        }
    }

    @Override
    public final void i() {
        switch (this.a) {
            case 0:
                return;
            case 1:
                zv4 zv4Var = (zv4) this.c;
                eu euVar = zv4Var.d;
                FrameLayout frameLayout = zv4Var.h;
                k62 k62Var = zv4Var.G;
                AnimatorSet animatorSet = (AnimatorSet) this.b;
                if (animatorSet != null) {
                    animatorSet.cancel();
                }
                ArrayList arrayList = new ArrayList();
                Property property = View.SCALE_X;
                arrayList.add(ObjectAnimator.ofFloat(k62Var, property, 0.8f));
                Property property2 = View.SCALE_Y;
                arrayList.add(ObjectAnimator.ofFloat(k62Var, property2, 0.8f));
                Property property3 = View.ALPHA;
                arrayList.add(ObjectAnimator.ofFloat(k62Var, property3, 0.0f));
                EditTextBoldCursor searchField = zv4Var.H.getSearchField();
                if (searchField != null) {
                    searchField.setVisibility(0);
                    searchField.setHandlesColor(-1);
                    arrayList.add(ObjectAnimator.ofFloat(searchField, property, 1.0f));
                    arrayList.add(ObjectAnimator.ofFloat(searchField, property2, 1.0f));
                    arrayList.add(ObjectAnimator.ofFloat(searchField, property3, 1.0f));
                }
                frameLayout.setVisibility(0);
                arrayList.add(ObjectAnimator.ofFloat(euVar, property3, 0.0f));
                euVar.setFastScrollVisible(false);
                arrayList.add(ObjectAnimator.ofFloat(frameLayout, property3, 1.0f));
                zv4Var.s.setVisibility(0);
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new pv4(this, (byte) 0));
                arrayList.add(ofFloat);
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.b = animatorSet2;
                animatorSet2.setDuration(320L);
                ((AnimatorSet) this.b).setInterpolator(q53.h);
                ((AnimatorSet) this.b).playTogether(arrayList);
                ((AnimatorSet) this.b).addListener(new rh2(this, (byte) 26));
                ((AnimatorSet) this.b).start();
                return;
            case 2:
            default:
                return;
        }
    }

    @Override
    public final void k(EditTextBoldCursor editTextBoldCursor) {
        switch (this.a) {
            case 3:
                ((td8) this.c).f0(editTextBoldCursor);
                return;
            default:
                return;
        }
    }

    @Override
    public final void l(EditTextBoldCursor editTextBoldCursor) {
        int i;
        int i2;
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                om0 om0Var = (om0) obj;
                boolean z = !TextUtils.isEmpty(om0Var.w);
                String obj2 = editTextBoldCursor.getText().toString();
                if (!TextUtils.equals(om0Var.w, obj2)) {
                    om0Var.w = obj2;
                    cb cbVar = om0Var.f;
                    if (cbVar != null) {
                        cbVar.c();
                    }
                    cb cbVar2 = new cb(obj2, om0.e0(om0Var), new rz(om0Var, (byte) 15));
                    om0Var.f = cbVar2;
                    cbVar2.a();
                    rz rzVar = (rz) this.b;
                    gl.r(rzVar);
                    gl.e3(rzVar, 500L);
                }
                va vaVar = om0Var.a;
                if (vaVar != null) {
                    vaVar.g3.O(true);
                    if (z != (!TextUtils.isEmpty(obj2))) {
                        om0Var.a.f3.g1(0, 0);
                        return;
                    }
                    return;
                }
                return;
            case 1:
                String obj3 = editTextBoldCursor.getText().toString();
                rv4 rv4Var = ((zv4) obj).r;
                ql4 ql4Var = rv4Var.w;
                if (!TextUtils.equals(rv4Var.f, obj3)) {
                    if (rv4Var.e != -1) {
                        ConnectionsManager.getInstance(rv4Var.x.a).cancelRequest(rv4Var.e, true);
                        rv4Var.e = -1;
                    }
                    rv4Var.d = false;
                    rv4Var.h = null;
                }
                rv4Var.f = obj3;
                gl.r(ql4Var);
                if (TextUtils.isEmpty(obj3)) {
                    rv4Var.c.clear();
                    rv4Var.F(false);
                    rv4Var.f();
                    return;
                }
                rv4Var.F(true);
                gl.e3(ql4Var, 1500L);
                return;
            case 2:
                oj5 oj5Var = (oj5) obj;
                boolean z2 = !TextUtils.isEmpty(oj5Var.r);
                String obj4 = editTextBoldCursor.getText().toString();
                if (!TextUtils.equals(oj5Var.r, obj4)) {
                    oj5Var.r = obj4;
                    oj5Var.n = true;
                    kc5 kc5Var = (kc5) this.b;
                    gl.r(kc5Var);
                    gl.e3(kc5Var, 500L);
                    rua ruaVar = oj5Var.y.d;
                    if (TextUtils.isEmpty(obj4)) {
                        i = 2131742468;
                    } else {
                        i = 2131742467;
                    }
                    ruaVar.setText(ve6.M0(i, null));
                }
                va vaVar2 = oj5Var.a;
                if (vaVar2 != null) {
                    vaVar2.g3.O(true);
                    if (z2 != (!TextUtils.isEmpty(obj4))) {
                        oj5Var.a.f3.g1(0, 0);
                        return;
                    }
                    return;
                }
                return;
            default:
                a78 a78Var = (a78) this.b;
                td8 td8Var = (td8) obj;
                if (editTextBoldCursor.getText().length() == 0) {
                    td8Var.f.clear();
                    td8Var.h.clear();
                    td8Var.w = null;
                    td8Var.s = true;
                    td8Var.r = false;
                    if (td8Var.y != 0) {
                        i2 = ((e) td8Var).currentAccount;
                        ConnectionsManager.getInstance(i2).cancelRequest(td8Var.y, true);
                        td8Var.y = 0;
                    }
                    td8Var.O.d.setText(ve6.M0(2131747892, null));
                    td8Var.O.e(false, true);
                    td8Var.n0();
                    return;
                }
                gl.r(a78Var);
                gl.e3(a78Var, 1200L);
                return;
        }
    }

    public nm0(zv4 zv4Var) {
        this.a = (byte) 1;
        this.c = zv4Var;
    }

    public nm0(oj5 oj5Var) {
        this.a = (byte) 2;
        this.c = oj5Var;
        this.b = new kc5(this, (byte) 10);
    }

    public nm0(td8 td8Var) {
        this.a = (byte) 3;
        this.c = td8Var;
        this.b = new a78(this, (byte) 10);
    }

    private final void o() {
    }

    private final void p() {
    }

    private final void q() {
    }
}

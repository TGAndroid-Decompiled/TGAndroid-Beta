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
public final class ln0 extends p7 {
    public final byte a;
    public Object b;
    public final Object c;

    public ln0(mn0 mn0Var) {
        this.a = (byte) 0;
        this.c = mn0Var;
        this.b = new tz(this, (byte) 17);
    }

    public static boolean n(String str, String str2) {
        if (str != null && str2 != null) {
            String lowerCase = str.toLowerCase();
            String lowerCase2 = str2.toLowerCase();
            if (!lowerCase.startsWith(lowerCase2) && !gp9.t(" ", lowerCase2, lowerCase) && !gp9.t(".", lowerCase2, lowerCase)) {
                String L3 = am.L3(lowerCase);
                String L32 = am.L3(lowerCase2);
                if (L3.startsWith(L32) || L3.contains(" ".concat(L32)) || L3.contains(".".concat(L32))) {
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
                ((vg8) this.c).finishFragment();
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
                mn0 mn0Var = (mn0) obj;
                mn0Var.w = null;
                am.r((tz) this.b);
                fb fbVar = mn0Var.f;
                if (fbVar != null) {
                    fbVar.c();
                    mn0Var.f = null;
                }
                ya yaVar = mn0Var.a;
                if (yaVar != null) {
                    yaVar.h3.O(true);
                    mn0Var.a.g3.g1(0, 0);
                    return;
                }
                return;
            case 1:
                kx4 kx4Var = (kx4) obj;
                bv bvVar = kx4Var.d;
                d72 d72Var = kx4Var.G;
                AnimatorSet animatorSet = (AnimatorSet) this.b;
                if (animatorSet != null) {
                    animatorSet.cancel();
                }
                ArrayList arrayList = new ArrayList();
                d72Var.setVisibility(0);
                Property property = View.SCALE_X;
                arrayList.add(ObjectAnimator.ofFloat(d72Var, property, 1.0f));
                Property property2 = View.SCALE_Y;
                arrayList.add(ObjectAnimator.ofFloat(d72Var, property2, 1.0f));
                Property property3 = View.ALPHA;
                arrayList.add(ObjectAnimator.ofFloat(d72Var, property3, 1.0f));
                EditTextBoldCursor searchField = kx4Var.H.getSearchField();
                if (searchField != null) {
                    arrayList.add(ObjectAnimator.ofFloat(searchField, property, 0.8f));
                    arrayList.add(ObjectAnimator.ofFloat(searchField, property2, 0.8f));
                    arrayList.add(ObjectAnimator.ofFloat(searchField, property3, 0.0f));
                }
                bvVar.setVisibility(0);
                arrayList.add(ObjectAnimator.ofFloat(bvVar, property3, 1.0f));
                bvVar.setFastScrollVisible(true);
                arrayList.add(ObjectAnimator.ofFloat(kx4Var.h, property3, 0.0f));
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new zw4(this, (byte) 1));
                arrayList.add(ofFloat);
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.b = animatorSet2;
                animatorSet2.setDuration(320L);
                ((AnimatorSet) this.b).setInterpolator(r63.h);
                ((AnimatorSet) this.b).playTogether(arrayList);
                ((AnimatorSet) this.b).addListener(new v5(this, searchField, (byte) 25));
                ((AnimatorSet) this.b).start();
                return;
            case 2:
                am5 am5Var = (am5) obj;
                am5Var.r = null;
                am5Var.n = false;
                am.r((cb5) this.b);
                ya yaVar2 = am5Var.a;
                if (yaVar2 != null) {
                    yaVar2.h3.O(true);
                    am5Var.a.g3.g1(0, 0);
                }
                xxa xxaVar = am5Var.w.d;
                if (TextUtils.isEmpty(am5Var.r)) {
                    i = 2131742395;
                } else {
                    i = 2131742394;
                }
                xxaVar.setText(jh6.M0(i, null));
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
                kx4 kx4Var = (kx4) this.c;
                bv bvVar = kx4Var.d;
                FrameLayout frameLayout = kx4Var.h;
                d72 d72Var = kx4Var.G;
                AnimatorSet animatorSet = (AnimatorSet) this.b;
                if (animatorSet != null) {
                    animatorSet.cancel();
                }
                ArrayList arrayList = new ArrayList();
                Property property = View.SCALE_X;
                arrayList.add(ObjectAnimator.ofFloat(d72Var, property, 0.8f));
                Property property2 = View.SCALE_Y;
                arrayList.add(ObjectAnimator.ofFloat(d72Var, property2, 0.8f));
                Property property3 = View.ALPHA;
                arrayList.add(ObjectAnimator.ofFloat(d72Var, property3, 0.0f));
                EditTextBoldCursor searchField = kx4Var.H.getSearchField();
                if (searchField != null) {
                    searchField.setVisibility(0);
                    searchField.setHandlesColor(-1);
                    arrayList.add(ObjectAnimator.ofFloat(searchField, property, 1.0f));
                    arrayList.add(ObjectAnimator.ofFloat(searchField, property2, 1.0f));
                    arrayList.add(ObjectAnimator.ofFloat(searchField, property3, 1.0f));
                }
                frameLayout.setVisibility(0);
                arrayList.add(ObjectAnimator.ofFloat(bvVar, property3, 0.0f));
                bvVar.setFastScrollVisible(false);
                arrayList.add(ObjectAnimator.ofFloat(frameLayout, property3, 1.0f));
                kx4Var.s.setVisibility(0);
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new zw4(this, (byte) 0));
                arrayList.add(ofFloat);
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.b = animatorSet2;
                animatorSet2.setDuration(320L);
                ((AnimatorSet) this.b).setInterpolator(r63.h);
                ((AnimatorSet) this.b).playTogether(arrayList);
                ((AnimatorSet) this.b).addListener(new ax4(this, (byte) 0));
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
                ((vg8) this.c).h0(editTextBoldCursor);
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
                mn0 mn0Var = (mn0) obj;
                boolean z = !TextUtils.isEmpty(mn0Var.w);
                String obj2 = editTextBoldCursor.getText().toString();
                if (!TextUtils.equals(mn0Var.w, obj2)) {
                    mn0Var.w = obj2;
                    fb fbVar = mn0Var.f;
                    if (fbVar != null) {
                        fbVar.c();
                    }
                    fb fbVar2 = new fb(obj2, mn0.f0(mn0Var), new tz(mn0Var, (byte) 16));
                    mn0Var.f = fbVar2;
                    fbVar2.a();
                    tz tzVar = (tz) this.b;
                    am.r(tzVar);
                    am.g3(tzVar, 500L);
                }
                ya yaVar = mn0Var.a;
                if (yaVar != null) {
                    yaVar.h3.O(true);
                    if (z != (!TextUtils.isEmpty(obj2))) {
                        mn0Var.a.g3.g1(0, 0);
                        return;
                    }
                    return;
                }
                return;
            case 1:
                String obj3 = editTextBoldCursor.getText().toString();
                cx4 cx4Var = ((kx4) obj).r;
                wk4 wk4Var = cx4Var.w;
                if (!TextUtils.equals(cx4Var.f, obj3)) {
                    if (cx4Var.e != -1) {
                        ConnectionsManager.getInstance(cx4Var.x.a).cancelRequest(cx4Var.e, true);
                        cx4Var.e = -1;
                    }
                    cx4Var.d = false;
                    cx4Var.h = null;
                }
                cx4Var.f = obj3;
                am.r(wk4Var);
                if (TextUtils.isEmpty(obj3)) {
                    cx4Var.c.clear();
                    cx4Var.F(false);
                    cx4Var.f();
                    return;
                }
                cx4Var.F(true);
                am.g3(wk4Var, 1500L);
                return;
            case 2:
                am5 am5Var = (am5) obj;
                boolean z2 = !TextUtils.isEmpty(am5Var.r);
                String obj4 = editTextBoldCursor.getText().toString();
                if (!TextUtils.equals(am5Var.r, obj4)) {
                    am5Var.r = obj4;
                    am5Var.n = true;
                    cb5 cb5Var = (cb5) this.b;
                    am.r(cb5Var);
                    am.g3(cb5Var, 500L);
                    xxa xxaVar = am5Var.w.d;
                    if (TextUtils.isEmpty(obj4)) {
                        i = 2131742395;
                    } else {
                        i = 2131742394;
                    }
                    xxaVar.setText(jh6.M0(i, null));
                }
                ya yaVar2 = am5Var.a;
                if (yaVar2 != null) {
                    yaVar2.h3.O(true);
                    if (z2 != (!TextUtils.isEmpty(obj4))) {
                        am5Var.a.g3.g1(0, 0);
                        return;
                    }
                    return;
                }
                return;
            default:
                w48 w48Var = (w48) this.b;
                vg8 vg8Var = (vg8) obj;
                if (editTextBoldCursor.getText().length() == 0) {
                    vg8Var.f.clear();
                    vg8Var.h.clear();
                    vg8Var.w = null;
                    vg8Var.s = true;
                    vg8Var.r = false;
                    if (vg8Var.y != 0) {
                        i2 = ((e) vg8Var).currentAccount;
                        ConnectionsManager.getInstance(i2).cancelRequest(vg8Var.y, true);
                        vg8Var.y = 0;
                    }
                    vg8Var.O.d.setText(jh6.M0(2131747831, null));
                    vg8Var.O.e(false, true);
                    vg8Var.p0();
                    return;
                }
                am.r(w48Var);
                am.g3(w48Var, 1200L);
                return;
        }
    }

    public ln0(kx4 kx4Var) {
        this.a = (byte) 1;
        this.c = kx4Var;
    }

    public ln0(am5 am5Var) {
        this.a = (byte) 2;
        this.c = am5Var;
        this.b = new cb5(this, (byte) 13);
    }

    public ln0(vg8 vg8Var) {
        this.a = (byte) 3;
        this.c = vg8Var;
        this.b = new w48(this, (byte) 19);
    }

    private final void o() {
    }

    private final void p() {
    }

    private final void q() {
    }
}

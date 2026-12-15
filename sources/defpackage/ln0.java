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
        this.b = new uz(this, (byte) 17);
    }

    public static boolean n(String str, String str2) {
        if (str != null && str2 != null) {
            String lowerCase = str.toLowerCase();
            String lowerCase2 = str2.toLowerCase();
            if (!lowerCase.startsWith(lowerCase2) && !ms9.s(" ", lowerCase2, lowerCase) && !ms9.s(".", lowerCase2, lowerCase)) {
                String L3 = bm.L3(lowerCase);
                String L32 = bm.L3(lowerCase2);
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
                ((wh8) this.c).finishFragment();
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
                bm.r((uz) this.b);
                gb gbVar = mn0Var.f;
                if (gbVar != null) {
                    gbVar.c();
                    mn0Var.f = null;
                }
                za zaVar = mn0Var.a;
                if (zaVar != null) {
                    zaVar.h3.O(true);
                    mn0Var.a.g3.g1(0, 0);
                    return;
                }
                return;
            case 1:
                yx4 yx4Var = (yx4) obj;
                cv cvVar = yx4Var.d;
                c72 c72Var = yx4Var.G;
                AnimatorSet animatorSet = (AnimatorSet) this.b;
                if (animatorSet != null) {
                    animatorSet.cancel();
                }
                ArrayList arrayList = new ArrayList();
                c72Var.setVisibility(0);
                Property property = View.SCALE_X;
                arrayList.add(ObjectAnimator.ofFloat(c72Var, property, 1.0f));
                Property property2 = View.SCALE_Y;
                arrayList.add(ObjectAnimator.ofFloat(c72Var, property2, 1.0f));
                Property property3 = View.ALPHA;
                arrayList.add(ObjectAnimator.ofFloat(c72Var, property3, 1.0f));
                EditTextBoldCursor searchField = yx4Var.H.getSearchField();
                if (searchField != null) {
                    arrayList.add(ObjectAnimator.ofFloat(searchField, property, 0.8f));
                    arrayList.add(ObjectAnimator.ofFloat(searchField, property2, 0.8f));
                    arrayList.add(ObjectAnimator.ofFloat(searchField, property3, 0.0f));
                }
                cvVar.setVisibility(0);
                arrayList.add(ObjectAnimator.ofFloat(cvVar, property3, 1.0f));
                cvVar.setFastScrollVisible(true);
                arrayList.add(ObjectAnimator.ofFloat(yx4Var.h, property3, 0.0f));
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new mx4(this, (byte) 1));
                arrayList.add(ofFloat);
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.b = animatorSet2;
                animatorSet2.setDuration(320L);
                ((AnimatorSet) this.b).setInterpolator(f73.h);
                ((AnimatorSet) this.b).playTogether(arrayList);
                ((AnimatorSet) this.b).addListener(new v5(this, searchField, (byte) 26));
                ((AnimatorSet) this.b).start();
                return;
            case 2:
                vm5 vm5Var = (vm5) obj;
                vm5Var.r = null;
                vm5Var.n = false;
                bm.r((ub5) this.b);
                za zaVar2 = vm5Var.a;
                if (zaVar2 != null) {
                    zaVar2.h3.O(true);
                    vm5Var.a.g3.g1(0, 0);
                }
                hza hzaVar = vm5Var.w.d;
                if (TextUtils.isEmpty(vm5Var.r)) {
                    i = 2131742375;
                } else {
                    i = 2131742374;
                }
                hzaVar.setText(fi6.M0(i, null));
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
                yx4 yx4Var = (yx4) this.c;
                cv cvVar = yx4Var.d;
                FrameLayout frameLayout = yx4Var.h;
                c72 c72Var = yx4Var.G;
                AnimatorSet animatorSet = (AnimatorSet) this.b;
                if (animatorSet != null) {
                    animatorSet.cancel();
                }
                ArrayList arrayList = new ArrayList();
                Property property = View.SCALE_X;
                arrayList.add(ObjectAnimator.ofFloat(c72Var, property, 0.8f));
                Property property2 = View.SCALE_Y;
                arrayList.add(ObjectAnimator.ofFloat(c72Var, property2, 0.8f));
                Property property3 = View.ALPHA;
                arrayList.add(ObjectAnimator.ofFloat(c72Var, property3, 0.0f));
                EditTextBoldCursor searchField = yx4Var.H.getSearchField();
                if (searchField != null) {
                    searchField.setVisibility(0);
                    searchField.setHandlesColor(-1);
                    arrayList.add(ObjectAnimator.ofFloat(searchField, property, 1.0f));
                    arrayList.add(ObjectAnimator.ofFloat(searchField, property2, 1.0f));
                    arrayList.add(ObjectAnimator.ofFloat(searchField, property3, 1.0f));
                }
                frameLayout.setVisibility(0);
                arrayList.add(ObjectAnimator.ofFloat(cvVar, property3, 0.0f));
                cvVar.setFastScrollVisible(false);
                arrayList.add(ObjectAnimator.ofFloat(frameLayout, property3, 1.0f));
                yx4Var.s.setVisibility(0);
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new mx4(this, (byte) 0));
                arrayList.add(ofFloat);
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.b = animatorSet2;
                animatorSet2.setDuration(320L);
                ((AnimatorSet) this.b).setInterpolator(f73.h);
                ((AnimatorSet) this.b).playTogether(arrayList);
                ((AnimatorSet) this.b).addListener(new nx4(this, (byte) 0));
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
                ((wh8) this.c).h0(editTextBoldCursor);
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
                    gb gbVar = mn0Var.f;
                    if (gbVar != null) {
                        gbVar.c();
                    }
                    gb gbVar2 = new gb(obj2, mn0.f0(mn0Var), new uz(mn0Var, (byte) 16));
                    mn0Var.f = gbVar2;
                    gbVar2.a();
                    uz uzVar = (uz) this.b;
                    bm.r(uzVar);
                    bm.g3(uzVar, 500L);
                }
                za zaVar = mn0Var.a;
                if (zaVar != null) {
                    zaVar.h3.O(true);
                    if (z != (!TextUtils.isEmpty(obj2))) {
                        mn0Var.a.g3.g1(0, 0);
                        return;
                    }
                    return;
                }
                return;
            case 1:
                String obj3 = editTextBoldCursor.getText().toString();
                px4 px4Var = ((yx4) obj).r;
                il4 il4Var = px4Var.w;
                if (!TextUtils.equals(px4Var.f, obj3)) {
                    if (px4Var.e != -1) {
                        ConnectionsManager.getInstance(px4Var.x.a).cancelRequest(px4Var.e, true);
                        px4Var.e = -1;
                    }
                    px4Var.d = false;
                    px4Var.h = null;
                }
                px4Var.f = obj3;
                bm.r(il4Var);
                if (TextUtils.isEmpty(obj3)) {
                    px4Var.c.clear();
                    px4Var.F(false);
                    px4Var.f();
                    return;
                }
                px4Var.F(true);
                bm.g3(il4Var, 1500L);
                return;
            case 2:
                vm5 vm5Var = (vm5) obj;
                boolean z2 = !TextUtils.isEmpty(vm5Var.r);
                String obj4 = editTextBoldCursor.getText().toString();
                if (!TextUtils.equals(vm5Var.r, obj4)) {
                    vm5Var.r = obj4;
                    vm5Var.n = true;
                    ub5 ub5Var = (ub5) this.b;
                    bm.r(ub5Var);
                    bm.g3(ub5Var, 500L);
                    hza hzaVar = vm5Var.w.d;
                    if (TextUtils.isEmpty(obj4)) {
                        i = 2131742375;
                    } else {
                        i = 2131742374;
                    }
                    hzaVar.setText(fi6.M0(i, null));
                }
                za zaVar2 = vm5Var.a;
                if (zaVar2 != null) {
                    zaVar2.h3.O(true);
                    if (z2 != (!TextUtils.isEmpty(obj4))) {
                        vm5Var.a.g3.g1(0, 0);
                        return;
                    }
                    return;
                }
                return;
            default:
                e38 e38Var = (e38) this.b;
                wh8 wh8Var = (wh8) obj;
                if (editTextBoldCursor.getText().length() == 0) {
                    wh8Var.f.clear();
                    wh8Var.h.clear();
                    wh8Var.w = null;
                    wh8Var.s = true;
                    wh8Var.r = false;
                    if (wh8Var.y != 0) {
                        i2 = ((e) wh8Var).currentAccount;
                        ConnectionsManager.getInstance(i2).cancelRequest(wh8Var.y, true);
                        wh8Var.y = 0;
                    }
                    wh8Var.O.d.setText(fi6.M0(2131747815, null));
                    wh8Var.O.e(false, true);
                    wh8Var.p0();
                    return;
                }
                bm.r(e38Var);
                bm.g3(e38Var, 1200L);
                return;
        }
    }

    public ln0(yx4 yx4Var) {
        this.a = (byte) 1;
        this.c = yx4Var;
    }

    public ln0(vm5 vm5Var) {
        this.a = (byte) 2;
        this.c = vm5Var;
        this.b = new ub5(this, (byte) 14);
    }

    public ln0(wh8 wh8Var) {
        this.a = (byte) 3;
        this.c = wh8Var;
        this.b = new e38(this, (byte) 21);
    }

    private final void o() {
    }

    private final void p() {
    }

    private final void q() {
    }
}

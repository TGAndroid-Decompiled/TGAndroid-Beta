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
            if (!lowerCase.startsWith(lowerCase2) && !ps9.s(" ", lowerCase2, lowerCase) && !ps9.s(".", lowerCase2, lowerCase)) {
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
                ((zh8) this.c).finishFragment();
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
                ay4 ay4Var = (ay4) obj;
                cv cvVar = ay4Var.d;
                c72 c72Var = ay4Var.G;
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
                EditTextBoldCursor searchField = ay4Var.H.getSearchField();
                if (searchField != null) {
                    arrayList.add(ObjectAnimator.ofFloat(searchField, property, 0.8f));
                    arrayList.add(ObjectAnimator.ofFloat(searchField, property2, 0.8f));
                    arrayList.add(ObjectAnimator.ofFloat(searchField, property3, 0.0f));
                }
                cvVar.setVisibility(0);
                arrayList.add(ObjectAnimator.ofFloat(cvVar, property3, 1.0f));
                cvVar.setFastScrollVisible(true);
                arrayList.add(ObjectAnimator.ofFloat(ay4Var.h, property3, 0.0f));
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new ox4(this, (byte) 1));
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
                xm5 xm5Var = (xm5) obj;
                xm5Var.r = null;
                xm5Var.n = false;
                bm.r((wb5) this.b);
                za zaVar2 = xm5Var.a;
                if (zaVar2 != null) {
                    zaVar2.h3.O(true);
                    xm5Var.a.g3.g1(0, 0);
                }
                kza kzaVar = xm5Var.w.d;
                if (TextUtils.isEmpty(xm5Var.r)) {
                    i = 2131742375;
                } else {
                    i = 2131742374;
                }
                kzaVar.setText(hi6.M0(i, null));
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
                ay4 ay4Var = (ay4) this.c;
                cv cvVar = ay4Var.d;
                FrameLayout frameLayout = ay4Var.h;
                c72 c72Var = ay4Var.G;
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
                EditTextBoldCursor searchField = ay4Var.H.getSearchField();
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
                ay4Var.s.setVisibility(0);
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new ox4(this, (byte) 0));
                arrayList.add(ofFloat);
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.b = animatorSet2;
                animatorSet2.setDuration(320L);
                ((AnimatorSet) this.b).setInterpolator(f73.h);
                ((AnimatorSet) this.b).playTogether(arrayList);
                ((AnimatorSet) this.b).addListener(new px4(this, (byte) 0));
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
                ((zh8) this.c).h0(editTextBoldCursor);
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
                rx4 rx4Var = ((ay4) obj).r;
                kl4 kl4Var = rx4Var.w;
                if (!TextUtils.equals(rx4Var.f, obj3)) {
                    if (rx4Var.e != -1) {
                        ConnectionsManager.getInstance(rx4Var.x.a).cancelRequest(rx4Var.e, true);
                        rx4Var.e = -1;
                    }
                    rx4Var.d = false;
                    rx4Var.h = null;
                }
                rx4Var.f = obj3;
                bm.r(kl4Var);
                if (TextUtils.isEmpty(obj3)) {
                    rx4Var.c.clear();
                    rx4Var.F(false);
                    rx4Var.f();
                    return;
                }
                rx4Var.F(true);
                bm.g3(kl4Var, 1500L);
                return;
            case 2:
                xm5 xm5Var = (xm5) obj;
                boolean z2 = !TextUtils.isEmpty(xm5Var.r);
                String obj4 = editTextBoldCursor.getText().toString();
                if (!TextUtils.equals(xm5Var.r, obj4)) {
                    xm5Var.r = obj4;
                    xm5Var.n = true;
                    wb5 wb5Var = (wb5) this.b;
                    bm.r(wb5Var);
                    bm.g3(wb5Var, 500L);
                    kza kzaVar = xm5Var.w.d;
                    if (TextUtils.isEmpty(obj4)) {
                        i = 2131742375;
                    } else {
                        i = 2131742374;
                    }
                    kzaVar.setText(hi6.M0(i, null));
                }
                za zaVar2 = xm5Var.a;
                if (zaVar2 != null) {
                    zaVar2.h3.O(true);
                    if (z2 != (!TextUtils.isEmpty(obj4))) {
                        xm5Var.a.g3.g1(0, 0);
                        return;
                    }
                    return;
                }
                return;
            default:
                i38 i38Var = (i38) this.b;
                zh8 zh8Var = (zh8) obj;
                if (editTextBoldCursor.getText().length() == 0) {
                    zh8Var.f.clear();
                    zh8Var.h.clear();
                    zh8Var.w = null;
                    zh8Var.s = true;
                    zh8Var.r = false;
                    if (zh8Var.y != 0) {
                        i2 = ((e) zh8Var).currentAccount;
                        ConnectionsManager.getInstance(i2).cancelRequest(zh8Var.y, true);
                        zh8Var.y = 0;
                    }
                    zh8Var.O.d.setText(hi6.M0(2131747815, null));
                    zh8Var.O.e(false, true);
                    zh8Var.p0();
                    return;
                }
                bm.r(i38Var);
                bm.g3(i38Var, 1200L);
                return;
        }
    }

    public ln0(ay4 ay4Var) {
        this.a = (byte) 1;
        this.c = ay4Var;
    }

    public ln0(xm5 xm5Var) {
        this.a = (byte) 2;
        this.c = xm5Var;
        this.b = new wb5(this, (byte) 14);
    }

    public ln0(zh8 zh8Var) {
        this.a = (byte) 3;
        this.c = zh8Var;
        this.b = new i38(this, (byte) 21);
    }

    private final void o() {
    }

    private final void p() {
    }

    private final void q() {
    }
}

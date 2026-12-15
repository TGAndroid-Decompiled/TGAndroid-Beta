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
            if (!lowerCase.startsWith(lowerCase2) && !ss9.s(" ", lowerCase2, lowerCase) && !ss9.s(".", lowerCase2, lowerCase)) {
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
                ((ci8) this.c).finishFragment();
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
                dy4 dy4Var = (dy4) obj;
                cv cvVar = dy4Var.d;
                c72 c72Var = dy4Var.G;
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
                EditTextBoldCursor searchField = dy4Var.H.getSearchField();
                if (searchField != null) {
                    arrayList.add(ObjectAnimator.ofFloat(searchField, property, 0.8f));
                    arrayList.add(ObjectAnimator.ofFloat(searchField, property2, 0.8f));
                    arrayList.add(ObjectAnimator.ofFloat(searchField, property3, 0.0f));
                }
                cvVar.setVisibility(0);
                arrayList.add(ObjectAnimator.ofFloat(cvVar, property3, 1.0f));
                cvVar.setFastScrollVisible(true);
                arrayList.add(ObjectAnimator.ofFloat(dy4Var.h, property3, 0.0f));
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new rx4(this, (byte) 1));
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
                an5 an5Var = (an5) obj;
                an5Var.r = null;
                an5Var.n = false;
                bm.r((ra5) this.b);
                za zaVar2 = an5Var.a;
                if (zaVar2 != null) {
                    zaVar2.h3.O(true);
                    an5Var.a.g3.g1(0, 0);
                }
                nza nzaVar = an5Var.w.d;
                if (TextUtils.isEmpty(an5Var.r)) {
                    i = 2131742375;
                } else {
                    i = 2131742374;
                }
                nzaVar.setText(ki6.M0(i, null));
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
                dy4 dy4Var = (dy4) this.c;
                cv cvVar = dy4Var.d;
                FrameLayout frameLayout = dy4Var.h;
                c72 c72Var = dy4Var.G;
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
                EditTextBoldCursor searchField = dy4Var.H.getSearchField();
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
                dy4Var.s.setVisibility(0);
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new rx4(this, (byte) 0));
                arrayList.add(ofFloat);
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.b = animatorSet2;
                animatorSet2.setDuration(320L);
                ((AnimatorSet) this.b).setInterpolator(f73.h);
                ((AnimatorSet) this.b).playTogether(arrayList);
                ((AnimatorSet) this.b).addListener(new sx4(this, (byte) 0));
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
                ((ci8) this.c).h0(editTextBoldCursor);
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
                ux4 ux4Var = ((dy4) obj).r;
                ll4 ll4Var = ux4Var.w;
                if (!TextUtils.equals(ux4Var.f, obj3)) {
                    if (ux4Var.e != -1) {
                        ConnectionsManager.getInstance(ux4Var.x.a).cancelRequest(ux4Var.e, true);
                        ux4Var.e = -1;
                    }
                    ux4Var.d = false;
                    ux4Var.h = null;
                }
                ux4Var.f = obj3;
                bm.r(ll4Var);
                if (TextUtils.isEmpty(obj3)) {
                    ux4Var.c.clear();
                    ux4Var.F(false);
                    ux4Var.f();
                    return;
                }
                ux4Var.F(true);
                bm.g3(ll4Var, 1500L);
                return;
            case 2:
                an5 an5Var = (an5) obj;
                boolean z2 = !TextUtils.isEmpty(an5Var.r);
                String obj4 = editTextBoldCursor.getText().toString();
                if (!TextUtils.equals(an5Var.r, obj4)) {
                    an5Var.r = obj4;
                    an5Var.n = true;
                    ra5 ra5Var = (ra5) this.b;
                    bm.r(ra5Var);
                    bm.g3(ra5Var, 500L);
                    nza nzaVar = an5Var.w.d;
                    if (TextUtils.isEmpty(obj4)) {
                        i = 2131742375;
                    } else {
                        i = 2131742374;
                    }
                    nzaVar.setText(ki6.M0(i, null));
                }
                za zaVar2 = an5Var.a;
                if (zaVar2 != null) {
                    zaVar2.h3.O(true);
                    if (z2 != (!TextUtils.isEmpty(obj4))) {
                        an5Var.a.g3.g1(0, 0);
                        return;
                    }
                    return;
                }
                return;
            default:
                j28 j28Var = (j28) this.b;
                ci8 ci8Var = (ci8) obj;
                if (editTextBoldCursor.getText().length() == 0) {
                    ci8Var.f.clear();
                    ci8Var.h.clear();
                    ci8Var.w = null;
                    ci8Var.s = true;
                    ci8Var.r = false;
                    if (ci8Var.y != 0) {
                        i2 = ((e) ci8Var).currentAccount;
                        ConnectionsManager.getInstance(i2).cancelRequest(ci8Var.y, true);
                        ci8Var.y = 0;
                    }
                    ci8Var.O.d.setText(ki6.M0(2131747815, null));
                    ci8Var.O.e(false, true);
                    ci8Var.p0();
                    return;
                }
                bm.r(j28Var);
                bm.g3(j28Var, 1200L);
                return;
        }
    }

    public ln0(dy4 dy4Var) {
        this.a = (byte) 1;
        this.c = dy4Var;
    }

    public ln0(an5 an5Var) {
        this.a = (byte) 2;
        this.c = an5Var;
        this.b = new ra5(this, (byte) 15);
    }

    public ln0(ci8 ci8Var) {
        this.a = (byte) 3;
        this.c = ci8Var;
        this.b = new j28(this, (byte) 22);
    }

    private final void o() {
    }

    private final void p() {
    }

    private final void q() {
    }
}

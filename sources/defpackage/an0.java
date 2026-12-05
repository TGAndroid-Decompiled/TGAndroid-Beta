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
public final class an0 extends o7 {
    public final byte a;
    public Object b;
    public final Object c;

    public an0(bn0 bn0Var) {
        this.a = (byte) 0;
        this.c = bn0Var;
        this.b = new f00(this, (byte) 16);
    }

    public static boolean n(String str, String str2) {
        if (str != null && str2 != null) {
            String lowerCase = str.toLowerCase();
            String lowerCase2 = str2.toLowerCase();
            if (!lowerCase.startsWith(lowerCase2) && !io9.s(" ", lowerCase2, lowerCase) && !io9.s(".", lowerCase2, lowerCase)) {
                String K3 = pl.K3(lowerCase);
                String K32 = pl.K3(lowerCase2);
                if (K3.startsWith(K32) || K3.contains(" ".concat(K32)) || K3.contains(".".concat(K32))) {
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
                ((sf8) this.c).finishFragment();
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
                bn0 bn0Var = (bn0) obj;
                bn0Var.w = null;
                pl.r((f00) this.b);
                db dbVar = bn0Var.f;
                if (dbVar != null) {
                    dbVar.c();
                    bn0Var.f = null;
                }
                wa waVar = bn0Var.a;
                if (waVar != null) {
                    waVar.g3.O(true);
                    bn0Var.a.f3.g1(0, 0);
                    return;
                }
                return;
            case 1:
                cx4 cx4Var = (cx4) obj;
                su suVar = cx4Var.d;
                x62 x62Var = cx4Var.G;
                AnimatorSet animatorSet = (AnimatorSet) this.b;
                if (animatorSet != null) {
                    animatorSet.cancel();
                }
                ArrayList arrayList = new ArrayList();
                x62Var.setVisibility(0);
                Property property = View.SCALE_X;
                arrayList.add(ObjectAnimator.ofFloat(x62Var, property, 1.0f));
                Property property2 = View.SCALE_Y;
                arrayList.add(ObjectAnimator.ofFloat(x62Var, property2, 1.0f));
                Property property3 = View.ALPHA;
                arrayList.add(ObjectAnimator.ofFloat(x62Var, property3, 1.0f));
                EditTextBoldCursor searchField = cx4Var.H.getSearchField();
                if (searchField != null) {
                    arrayList.add(ObjectAnimator.ofFloat(searchField, property, 0.8f));
                    arrayList.add(ObjectAnimator.ofFloat(searchField, property2, 0.8f));
                    arrayList.add(ObjectAnimator.ofFloat(searchField, property3, 0.0f));
                }
                suVar.setVisibility(0);
                arrayList.add(ObjectAnimator.ofFloat(suVar, property3, 1.0f));
                suVar.setFastScrollVisible(true);
                arrayList.add(ObjectAnimator.ofFloat(cx4Var.h, property3, 0.0f));
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new rw4(this, (byte) 1));
                arrayList.add(ofFloat);
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.b = animatorSet2;
                animatorSet2.setDuration(320L);
                ((AnimatorSet) this.b).setInterpolator(j63.h);
                ((AnimatorSet) this.b).playTogether(arrayList);
                ((AnimatorSet) this.b).addListener(new v5(this, searchField, (byte) 24));
                ((AnimatorSet) this.b).start();
                return;
            case 2:
                rk5 rk5Var = (rk5) obj;
                rk5Var.r = null;
                rk5Var.n = false;
                pl.r((xc5) this.b);
                wa waVar2 = rk5Var.a;
                if (waVar2 != null) {
                    waVar2.g3.O(true);
                    rk5Var.a.f3.g1(0, 0);
                }
                ywa ywaVar = rk5Var.y.d;
                if (TextUtils.isEmpty(rk5Var.r)) {
                    i = 2131742417;
                } else {
                    i = 2131742416;
                }
                ywaVar.setText(ag6.M0(i, null));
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
                cx4 cx4Var = (cx4) this.c;
                su suVar = cx4Var.d;
                FrameLayout frameLayout = cx4Var.h;
                x62 x62Var = cx4Var.G;
                AnimatorSet animatorSet = (AnimatorSet) this.b;
                if (animatorSet != null) {
                    animatorSet.cancel();
                }
                ArrayList arrayList = new ArrayList();
                Property property = View.SCALE_X;
                arrayList.add(ObjectAnimator.ofFloat(x62Var, property, 0.8f));
                Property property2 = View.SCALE_Y;
                arrayList.add(ObjectAnimator.ofFloat(x62Var, property2, 0.8f));
                Property property3 = View.ALPHA;
                arrayList.add(ObjectAnimator.ofFloat(x62Var, property3, 0.0f));
                EditTextBoldCursor searchField = cx4Var.H.getSearchField();
                if (searchField != null) {
                    searchField.setVisibility(0);
                    searchField.setHandlesColor(-1);
                    arrayList.add(ObjectAnimator.ofFloat(searchField, property, 1.0f));
                    arrayList.add(ObjectAnimator.ofFloat(searchField, property2, 1.0f));
                    arrayList.add(ObjectAnimator.ofFloat(searchField, property3, 1.0f));
                }
                frameLayout.setVisibility(0);
                arrayList.add(ObjectAnimator.ofFloat(suVar, property3, 0.0f));
                suVar.setFastScrollVisible(false);
                arrayList.add(ObjectAnimator.ofFloat(frameLayout, property3, 1.0f));
                cx4Var.s.setVisibility(0);
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new rw4(this, (byte) 0));
                arrayList.add(ofFloat);
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.b = animatorSet2;
                animatorSet2.setDuration(320L);
                ((AnimatorSet) this.b).setInterpolator(j63.h);
                ((AnimatorSet) this.b).playTogether(arrayList);
                ((AnimatorSet) this.b).addListener(new sw4(this, (byte) 0));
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
                ((sf8) this.c).g0(editTextBoldCursor);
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
                bn0 bn0Var = (bn0) obj;
                boolean z = !TextUtils.isEmpty(bn0Var.w);
                String obj2 = editTextBoldCursor.getText().toString();
                if (!TextUtils.equals(bn0Var.w, obj2)) {
                    bn0Var.w = obj2;
                    db dbVar = bn0Var.f;
                    if (dbVar != null) {
                        dbVar.c();
                    }
                    db dbVar2 = new db(obj2, bn0.f0(bn0Var), new f00(bn0Var, (byte) 15));
                    bn0Var.f = dbVar2;
                    dbVar2.a();
                    f00 f00Var = (f00) this.b;
                    pl.r(f00Var);
                    pl.f3(f00Var, 500L);
                }
                wa waVar = bn0Var.a;
                if (waVar != null) {
                    waVar.g3.O(true);
                    if (z != (!TextUtils.isEmpty(obj2))) {
                        bn0Var.a.f3.g1(0, 0);
                        return;
                    }
                    return;
                }
                return;
            case 1:
                String obj3 = editTextBoldCursor.getText().toString();
                uw4 uw4Var = ((cx4) obj).r;
                qk4 qk4Var = uw4Var.w;
                if (!TextUtils.equals(uw4Var.f, obj3)) {
                    if (uw4Var.e != -1) {
                        ConnectionsManager.getInstance(uw4Var.x.a).cancelRequest(uw4Var.e, true);
                        uw4Var.e = -1;
                    }
                    uw4Var.d = false;
                    uw4Var.h = null;
                }
                uw4Var.f = obj3;
                pl.r(qk4Var);
                if (TextUtils.isEmpty(obj3)) {
                    uw4Var.c.clear();
                    uw4Var.F(false);
                    uw4Var.f();
                    return;
                }
                uw4Var.F(true);
                pl.f3(qk4Var, 1500L);
                return;
            case 2:
                rk5 rk5Var = (rk5) obj;
                boolean z2 = !TextUtils.isEmpty(rk5Var.r);
                String obj4 = editTextBoldCursor.getText().toString();
                if (!TextUtils.equals(rk5Var.r, obj4)) {
                    rk5Var.r = obj4;
                    rk5Var.n = true;
                    xc5 xc5Var = (xc5) this.b;
                    pl.r(xc5Var);
                    pl.f3(xc5Var, 500L);
                    ywa ywaVar = rk5Var.y.d;
                    if (TextUtils.isEmpty(obj4)) {
                        i = 2131742417;
                    } else {
                        i = 2131742416;
                    }
                    ywaVar.setText(ag6.M0(i, null));
                }
                wa waVar2 = rk5Var.a;
                if (waVar2 != null) {
                    waVar2.g3.O(true);
                    if (z2 != (!TextUtils.isEmpty(obj4))) {
                        rk5Var.a.f3.g1(0, 0);
                        return;
                    }
                    return;
                }
                return;
            default:
                s58 s58Var = (s58) this.b;
                sf8 sf8Var = (sf8) obj;
                if (editTextBoldCursor.getText().length() == 0) {
                    sf8Var.f.clear();
                    sf8Var.h.clear();
                    sf8Var.w = null;
                    sf8Var.s = true;
                    sf8Var.r = false;
                    if (sf8Var.y != 0) {
                        i2 = ((e) sf8Var).currentAccount;
                        ConnectionsManager.getInstance(i2).cancelRequest(sf8Var.y, true);
                        sf8Var.y = 0;
                    }
                    sf8Var.O.d.setText(ag6.M0(2131747847, null));
                    sf8Var.O.e(false, true);
                    sf8Var.o0();
                    return;
                }
                pl.r(s58Var);
                pl.f3(s58Var, 1200L);
                return;
        }
    }

    public an0(cx4 cx4Var) {
        this.a = (byte) 1;
        this.c = cx4Var;
    }

    public an0(rk5 rk5Var) {
        this.a = (byte) 2;
        this.c = rk5Var;
        this.b = new xc5(this, (byte) 12);
    }

    public an0(sf8 sf8Var) {
        this.a = (byte) 3;
        this.c = sf8Var;
        this.b = new s58(this, (byte) 16);
    }

    private final void o() {
    }

    private final void p() {
    }

    private final void q() {
    }
}

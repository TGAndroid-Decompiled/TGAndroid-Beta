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
public final class cn0 extends n7 {
    public final byte a;
    public Object b;
    public final Object c;

    public cn0(dn0 dn0Var) {
        this.a = (byte) 0;
        this.c = dn0Var;
        this.b = new f00(this, (byte) 16);
    }

    public static boolean n(String str, String str2) {
        if (str != null && str2 != null) {
            String lowerCase = str.toLowerCase();
            String lowerCase2 = str2.toLowerCase();
            if (!lowerCase.startsWith(lowerCase2) && !mk9.t(" ", lowerCase2, lowerCase) && !mk9.t(".", lowerCase2, lowerCase)) {
                String I3 = hm.I3(lowerCase);
                String I32 = hm.I3(lowerCase2);
                if (I3.startsWith(I32) || I3.contains(" ".concat(I32)) || I3.contains(".".concat(I32))) {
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
                ((sb8) this.c).finishFragment();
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
                dn0 dn0Var = (dn0) obj;
                dn0Var.w = null;
                hm.r((f00) this.b);
                db dbVar = dn0Var.f;
                if (dbVar != null) {
                    dbVar.c();
                    dn0Var.f = null;
                }
                wa waVar = dn0Var.a;
                if (waVar != null) {
                    waVar.g3.O(true);
                    dn0Var.a.f3.g1(0, 0);
                    return;
                }
                return;
            case 1:
                cv4 cv4Var = (cv4) obj;
                fv fvVar = cv4Var.d;
                o62 o62Var = cv4Var.G;
                AnimatorSet animatorSet = (AnimatorSet) this.b;
                if (animatorSet != null) {
                    animatorSet.cancel();
                }
                ArrayList arrayList = new ArrayList();
                o62Var.setVisibility(0);
                Property property = View.SCALE_X;
                arrayList.add(ObjectAnimator.ofFloat(o62Var, property, 1.0f));
                Property property2 = View.SCALE_Y;
                arrayList.add(ObjectAnimator.ofFloat(o62Var, property2, 1.0f));
                Property property3 = View.ALPHA;
                arrayList.add(ObjectAnimator.ofFloat(o62Var, property3, 1.0f));
                EditTextBoldCursor searchField = cv4Var.H.getSearchField();
                if (searchField != null) {
                    arrayList.add(ObjectAnimator.ofFloat(searchField, property, 0.8f));
                    arrayList.add(ObjectAnimator.ofFloat(searchField, property2, 0.8f));
                    arrayList.add(ObjectAnimator.ofFloat(searchField, property3, 0.0f));
                }
                fvVar.setVisibility(0);
                arrayList.add(ObjectAnimator.ofFloat(fvVar, property3, 1.0f));
                fvVar.setFastScrollVisible(true);
                arrayList.add(ObjectAnimator.ofFloat(cv4Var.h, property3, 0.0f));
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new su4(this, (byte) 1));
                arrayList.add(ofFloat);
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.b = animatorSet2;
                animatorSet2.setDuration(320L);
                ((AnimatorSet) this.b).setInterpolator(r53.h);
                ((AnimatorSet) this.b).playTogether(arrayList);
                ((AnimatorSet) this.b).addListener(new v5(this, searchField, (byte) 24));
                ((AnimatorSet) this.b).start();
                return;
            case 2:
                ii5 ii5Var = (ii5) obj;
                ii5Var.r = null;
                ii5Var.n = false;
                hm.r((na5) this.b);
                wa waVar2 = ii5Var.a;
                if (waVar2 != null) {
                    waVar2.g3.O(true);
                    ii5Var.a.f3.g1(0, 0);
                }
                osa osaVar = ii5Var.y.d;
                if (TextUtils.isEmpty(ii5Var.r)) {
                    i = 2131742517;
                } else {
                    i = 2131742516;
                }
                osaVar.setText(nd6.M0(i, null));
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
                cv4 cv4Var = (cv4) this.c;
                fv fvVar = cv4Var.d;
                FrameLayout frameLayout = cv4Var.h;
                o62 o62Var = cv4Var.G;
                AnimatorSet animatorSet = (AnimatorSet) this.b;
                if (animatorSet != null) {
                    animatorSet.cancel();
                }
                ArrayList arrayList = new ArrayList();
                Property property = View.SCALE_X;
                arrayList.add(ObjectAnimator.ofFloat(o62Var, property, 0.8f));
                Property property2 = View.SCALE_Y;
                arrayList.add(ObjectAnimator.ofFloat(o62Var, property2, 0.8f));
                Property property3 = View.ALPHA;
                arrayList.add(ObjectAnimator.ofFloat(o62Var, property3, 0.0f));
                EditTextBoldCursor searchField = cv4Var.H.getSearchField();
                if (searchField != null) {
                    searchField.setVisibility(0);
                    searchField.setHandlesColor(-1);
                    arrayList.add(ObjectAnimator.ofFloat(searchField, property, 1.0f));
                    arrayList.add(ObjectAnimator.ofFloat(searchField, property2, 1.0f));
                    arrayList.add(ObjectAnimator.ofFloat(searchField, property3, 1.0f));
                }
                frameLayout.setVisibility(0);
                arrayList.add(ObjectAnimator.ofFloat(fvVar, property3, 0.0f));
                fvVar.setFastScrollVisible(false);
                arrayList.add(ObjectAnimator.ofFloat(frameLayout, property3, 1.0f));
                cv4Var.s.setVisibility(0);
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new su4(this, (byte) 0));
                arrayList.add(ofFloat);
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.b = animatorSet2;
                animatorSet2.setDuration(320L);
                ((AnimatorSet) this.b).setInterpolator(r53.h);
                ((AnimatorSet) this.b).playTogether(arrayList);
                ((AnimatorSet) this.b).addListener(new wh2(this, (byte) 26));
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
                ((sb8) this.c).g0(editTextBoldCursor);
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
                dn0 dn0Var = (dn0) obj;
                boolean z = !TextUtils.isEmpty(dn0Var.w);
                String obj2 = editTextBoldCursor.getText().toString();
                if (!TextUtils.equals(dn0Var.w, obj2)) {
                    dn0Var.w = obj2;
                    db dbVar = dn0Var.f;
                    if (dbVar != null) {
                        dbVar.c();
                    }
                    db dbVar2 = new db(obj2, dn0.f0(dn0Var), new f00(dn0Var, (byte) 15));
                    dn0Var.f = dbVar2;
                    dbVar2.a();
                    f00 f00Var = (f00) this.b;
                    hm.r(f00Var);
                    hm.d3(f00Var, 500L);
                }
                wa waVar = dn0Var.a;
                if (waVar != null) {
                    waVar.g3.O(true);
                    if (z != (!TextUtils.isEmpty(obj2))) {
                        dn0Var.a.f3.g1(0, 0);
                        return;
                    }
                    return;
                }
                return;
            case 1:
                String obj3 = editTextBoldCursor.getText().toString();
                uu4 uu4Var = ((cv4) obj).r;
                qi4 qi4Var = uu4Var.w;
                if (!TextUtils.equals(uu4Var.f, obj3)) {
                    if (uu4Var.e != -1) {
                        ConnectionsManager.getInstance(uu4Var.x.a).cancelRequest(uu4Var.e, true);
                        uu4Var.e = -1;
                    }
                    uu4Var.d = false;
                    uu4Var.h = null;
                }
                uu4Var.f = obj3;
                hm.r(qi4Var);
                if (TextUtils.isEmpty(obj3)) {
                    uu4Var.c.clear();
                    uu4Var.F(false);
                    uu4Var.f();
                    return;
                }
                uu4Var.F(true);
                hm.d3(qi4Var, 1500L);
                return;
            case 2:
                ii5 ii5Var = (ii5) obj;
                boolean z2 = !TextUtils.isEmpty(ii5Var.r);
                String obj4 = editTextBoldCursor.getText().toString();
                if (!TextUtils.equals(ii5Var.r, obj4)) {
                    ii5Var.r = obj4;
                    ii5Var.n = true;
                    na5 na5Var = (na5) this.b;
                    hm.r(na5Var);
                    hm.d3(na5Var, 500L);
                    osa osaVar = ii5Var.y.d;
                    if (TextUtils.isEmpty(obj4)) {
                        i = 2131742517;
                    } else {
                        i = 2131742516;
                    }
                    osaVar.setText(nd6.M0(i, null));
                }
                wa waVar2 = ii5Var.a;
                if (waVar2 != null) {
                    waVar2.g3.O(true);
                    if (z2 != (!TextUtils.isEmpty(obj4))) {
                        ii5Var.a.f3.g1(0, 0);
                        return;
                    }
                    return;
                }
                return;
            default:
                z48 z48Var = (z48) this.b;
                sb8 sb8Var = (sb8) obj;
                if (editTextBoldCursor.getText().length() == 0) {
                    sb8Var.f.clear();
                    sb8Var.h.clear();
                    sb8Var.w = null;
                    sb8Var.s = true;
                    sb8Var.r = false;
                    if (sb8Var.y != 0) {
                        i2 = ((e) sb8Var).currentAccount;
                        ConnectionsManager.getInstance(i2).cancelRequest(sb8Var.y, true);
                        sb8Var.y = 0;
                    }
                    sb8Var.O.d.setText(nd6.M0(2131747868, null));
                    sb8Var.O.e(false, true);
                    sb8Var.o0();
                    return;
                }
                hm.r(z48Var);
                hm.d3(z48Var, 1200L);
                return;
        }
    }

    public cn0(cv4 cv4Var) {
        this.a = (byte) 1;
        this.c = cv4Var;
    }

    public cn0(ii5 ii5Var) {
        this.a = (byte) 2;
        this.c = ii5Var;
        this.b = new na5(this, (byte) 12);
    }

    public cn0(sb8 sb8Var) {
        this.a = (byte) 3;
        this.c = sb8Var;
        this.b = new z48(this, (byte) 10);
    }

    private final void o() {
    }

    private final void p() {
    }

    private final void q() {
    }
}

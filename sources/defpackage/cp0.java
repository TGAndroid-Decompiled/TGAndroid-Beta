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
public final class cp0 extends p7 {
    public final byte a;
    public Object b;
    public final Object c;

    public cp0(dp0 dp0Var) {
        this.a = (byte) 0;
        this.c = dp0Var;
        this.b = new h00(this, (byte) 18);
    }

    public static boolean n(String str, String str2) {
        if (str != null && str2 != null) {
            String lowerCase = str.toLowerCase();
            String lowerCase2 = str2.toLowerCase();
            if (!lowerCase.startsWith(lowerCase2) && !dg9.t(" ", lowerCase2, lowerCase) && !dg9.t(".", lowerCase2, lowerCase)) {
                String M3 = cn.M3(lowerCase);
                String M32 = cn.M3(lowerCase2);
                if (M3.startsWith(M32) || M3.contains(" ".concat(M32)) || M3.contains(".".concat(M32))) {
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
                ((gq8) this.c).finishFragment();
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
                dp0 dp0Var = (dp0) obj;
                dp0Var.w = null;
                cn.r((h00) this.b);
                gb gbVar = dp0Var.f;
                if (gbVar != null) {
                    gbVar.c();
                    dp0Var.f = null;
                }
                za zaVar = dp0Var.a;
                if (zaVar != null) {
                    zaVar.j3.O(true);
                    dp0Var.a.i3.g1(0, 0);
                    return;
                }
                return;
            case 1:
                i35 i35Var = (i35) obj;
                ew ewVar = i35Var.d;
                c92 c92Var = i35Var.J;
                AnimatorSet animatorSet = (AnimatorSet) this.b;
                if (animatorSet != null) {
                    animatorSet.cancel();
                }
                ArrayList arrayList = new ArrayList();
                c92Var.setVisibility(0);
                Property property = View.SCALE_X;
                arrayList.add(ObjectAnimator.ofFloat(c92Var, property, 1.0f));
                Property property2 = View.SCALE_Y;
                arrayList.add(ObjectAnimator.ofFloat(c92Var, property2, 1.0f));
                Property property3 = View.ALPHA;
                arrayList.add(ObjectAnimator.ofFloat(c92Var, property3, 1.0f));
                EditTextBoldCursor searchField = i35Var.K.getSearchField();
                if (searchField != null) {
                    arrayList.add(ObjectAnimator.ofFloat(searchField, property, 0.8f));
                    arrayList.add(ObjectAnimator.ofFloat(searchField, property2, 0.8f));
                    arrayList.add(ObjectAnimator.ofFloat(searchField, property3, 0.0f));
                }
                ewVar.setVisibility(0);
                arrayList.add(ObjectAnimator.ofFloat(ewVar, property3, 1.0f));
                ewVar.setFastScrollVisible(true);
                arrayList.add(ObjectAnimator.ofFloat(i35Var.h, property3, 0.0f));
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new y25(this, (byte) 1));
                arrayList.add(ofFloat);
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.b = animatorSet2;
                animatorSet2.setDuration(320L);
                ((AnimatorSet) this.b).setInterpolator(m93.h);
                ((AnimatorSet) this.b).playTogether(arrayList);
                ((AnimatorSet) this.b).addListener(new v5(this, searchField, (byte) 26));
                ((AnimatorSet) this.b).start();
                return;
            case 2:
                zs5 zs5Var = (zs5) obj;
                zs5Var.r = null;
                zs5Var.n = false;
                cn.r((rb5) this.b);
                za zaVar2 = zs5Var.a;
                if (zaVar2 != null) {
                    zaVar2.j3.O(true);
                    zs5Var.a.i3.g1(0, 0);
                }
                e9b e9bVar = zs5Var.w.d;
                if (TextUtils.isEmpty(zs5Var.r)) {
                    i = 2131742261;
                } else {
                    i = 2131742260;
                }
                e9bVar.setText(xo6.M0(i, null));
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
                i35 i35Var = (i35) this.c;
                ew ewVar = i35Var.d;
                FrameLayout frameLayout = i35Var.h;
                c92 c92Var = i35Var.J;
                AnimatorSet animatorSet = (AnimatorSet) this.b;
                if (animatorSet != null) {
                    animatorSet.cancel();
                }
                ArrayList arrayList = new ArrayList();
                Property property = View.SCALE_X;
                arrayList.add(ObjectAnimator.ofFloat(c92Var, property, 0.8f));
                Property property2 = View.SCALE_Y;
                arrayList.add(ObjectAnimator.ofFloat(c92Var, property2, 0.8f));
                Property property3 = View.ALPHA;
                arrayList.add(ObjectAnimator.ofFloat(c92Var, property3, 0.0f));
                EditTextBoldCursor searchField = i35Var.K.getSearchField();
                if (searchField != null) {
                    searchField.setVisibility(0);
                    searchField.setHandlesColor(-1);
                    arrayList.add(ObjectAnimator.ofFloat(searchField, property, 1.0f));
                    arrayList.add(ObjectAnimator.ofFloat(searchField, property2, 1.0f));
                    arrayList.add(ObjectAnimator.ofFloat(searchField, property3, 1.0f));
                }
                frameLayout.setVisibility(0);
                arrayList.add(ObjectAnimator.ofFloat(ewVar, property3, 0.0f));
                ewVar.setFastScrollVisible(false);
                arrayList.add(ObjectAnimator.ofFloat(frameLayout, property3, 1.0f));
                i35Var.s.setVisibility(0);
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new y25(this, (byte) 0));
                arrayList.add(ofFloat);
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.b = animatorSet2;
                animatorSet2.setDuration(320L);
                ((AnimatorSet) this.b).setInterpolator(m93.h);
                ((AnimatorSet) this.b).playTogether(arrayList);
                ((AnimatorSet) this.b).addListener(new so4(this, (byte) 3));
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
                ((gq8) this.c).n0(editTextBoldCursor);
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
                dp0 dp0Var = (dp0) obj;
                boolean z = !TextUtils.isEmpty(dp0Var.w);
                String obj2 = editTextBoldCursor.getText().toString();
                if (!TextUtils.equals(dp0Var.w, obj2)) {
                    dp0Var.w = obj2;
                    gb gbVar = dp0Var.f;
                    if (gbVar != null) {
                        gbVar.c();
                    }
                    gb gbVar2 = new gb(obj2, dp0.l0(dp0Var), new h00(dp0Var, (byte) 17));
                    dp0Var.f = gbVar2;
                    gbVar2.a();
                    h00 h00Var = (h00) this.b;
                    cn.r(h00Var);
                    cn.h3(h00Var, 500L);
                }
                za zaVar = dp0Var.a;
                if (zaVar != null) {
                    zaVar.j3.O(true);
                    if (z != (!TextUtils.isEmpty(obj2))) {
                        dp0Var.a.i3.g1(0, 0);
                        return;
                    }
                    return;
                }
                return;
            case 1:
                String obj3 = editTextBoldCursor.getText().toString();
                a35 a35Var = ((i35) obj).r;
                dp4 dp4Var = a35Var.w;
                if (!TextUtils.equals(a35Var.f, obj3)) {
                    if (a35Var.e != -1) {
                        ConnectionsManager.getInstance(a35Var.x.a).cancelRequest(a35Var.e, true);
                        a35Var.e = -1;
                    }
                    a35Var.d = false;
                    a35Var.h = null;
                }
                a35Var.f = obj3;
                cn.r(dp4Var);
                if (TextUtils.isEmpty(obj3)) {
                    a35Var.c.clear();
                    a35Var.F(false);
                    a35Var.f();
                    return;
                }
                a35Var.F(true);
                cn.h3(dp4Var, 1500L);
                return;
            case 2:
                zs5 zs5Var = (zs5) obj;
                boolean z2 = !TextUtils.isEmpty(zs5Var.r);
                String obj4 = editTextBoldCursor.getText().toString();
                if (!TextUtils.equals(zs5Var.r, obj4)) {
                    zs5Var.r = obj4;
                    zs5Var.n = true;
                    rb5 rb5Var = (rb5) this.b;
                    cn.r(rb5Var);
                    cn.h3(rb5Var, 500L);
                    e9b e9bVar = zs5Var.w.d;
                    if (TextUtils.isEmpty(obj4)) {
                        i = 2131742261;
                    } else {
                        i = 2131742260;
                    }
                    e9bVar.setText(xo6.M0(i, null));
                }
                za zaVar2 = zs5Var.a;
                if (zaVar2 != null) {
                    zaVar2.j3.O(true);
                    if (z2 != (!TextUtils.isEmpty(obj4))) {
                        zs5Var.a.i3.g1(0, 0);
                        return;
                    }
                    return;
                }
                return;
            default:
                x28 x28Var = (x28) this.b;
                gq8 gq8Var = (gq8) obj;
                if (editTextBoldCursor.getText().length() == 0) {
                    gq8Var.f.clear();
                    gq8Var.h.clear();
                    gq8Var.w = null;
                    gq8Var.s = true;
                    gq8Var.r = false;
                    if (gq8Var.y != 0) {
                        i2 = ((e) gq8Var).currentAccount;
                        ConnectionsManager.getInstance(i2).cancelRequest(gq8Var.y, true);
                        gq8Var.y = 0;
                    }
                    gq8Var.R.d.setText(xo6.M0(2131747735, null));
                    gq8Var.R.e(false, true);
                    gq8Var.w0();
                    return;
                }
                cn.r(x28Var);
                cn.h3(x28Var, 1200L);
                return;
        }
    }

    public cp0(i35 i35Var) {
        this.a = (byte) 1;
        this.c = i35Var;
    }

    public cp0(zs5 zs5Var) {
        this.a = (byte) 2;
        this.c = zs5Var;
        this.b = new rb5(this, (byte) 21);
    }

    public cp0(gq8 gq8Var) {
        this.a = (byte) 3;
        this.c = gq8Var;
        this.b = new x28(this, (byte) 29);
    }

    private final void o() {
    }

    private final void p() {
    }

    private final void q() {
    }
}

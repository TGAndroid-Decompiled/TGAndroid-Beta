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
public final class co0 extends p7 {
    public final byte a;
    public Object b;
    public final Object c;

    public co0(do0 do0Var) {
        this.a = (byte) 0;
        this.c = do0Var;
        this.b = new a00(this, (byte) 16);
    }

    public static boolean n(String str, String str2) {
        if (str != null && str2 != null) {
            String lowerCase = str.toLowerCase();
            String lowerCase2 = str2.toLowerCase();
            if (!lowerCase.startsWith(lowerCase2) && !le9.t(" ", lowerCase2, lowerCase) && !le9.t(".", lowerCase2, lowerCase)) {
                String L3 = cm.L3(lowerCase);
                String L32 = cm.L3(lowerCase2);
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
                ((so8) this.c).finishFragment();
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
                do0 do0Var = (do0) obj;
                do0Var.w = null;
                cm.r((a00) this.b);
                gb gbVar = do0Var.f;
                if (gbVar != null) {
                    gbVar.c();
                    do0Var.f = null;
                }
                za zaVar = do0Var.a;
                if (zaVar != null) {
                    zaVar.k3.O(true);
                    do0Var.a.j3.g1(0, 0);
                    return;
                }
                return;
            case 1:
                e25 e25Var = (e25) obj;
                ev evVar = e25Var.d;
                f82 f82Var = e25Var.J;
                AnimatorSet animatorSet = (AnimatorSet) this.b;
                if (animatorSet != null) {
                    animatorSet.cancel();
                }
                ArrayList arrayList = new ArrayList();
                f82Var.setVisibility(0);
                Property property = View.SCALE_X;
                arrayList.add(ObjectAnimator.ofFloat(f82Var, property, 1.0f));
                Property property2 = View.SCALE_Y;
                arrayList.add(ObjectAnimator.ofFloat(f82Var, property2, 1.0f));
                Property property3 = View.ALPHA;
                arrayList.add(ObjectAnimator.ofFloat(f82Var, property3, 1.0f));
                EditTextBoldCursor searchField = e25Var.K.getSearchField();
                if (searchField != null) {
                    arrayList.add(ObjectAnimator.ofFloat(searchField, property, 0.8f));
                    arrayList.add(ObjectAnimator.ofFloat(searchField, property2, 0.8f));
                    arrayList.add(ObjectAnimator.ofFloat(searchField, property3, 0.0f));
                }
                evVar.setVisibility(0);
                arrayList.add(ObjectAnimator.ofFloat(evVar, property3, 1.0f));
                evVar.setFastScrollVisible(true);
                arrayList.add(ObjectAnimator.ofFloat(e25Var.h, property3, 0.0f));
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new u15(this, (byte) 1));
                arrayList.add(ofFloat);
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.b = animatorSet2;
                animatorSet2.setDuration(320L);
                ((AnimatorSet) this.b).setInterpolator(i83.h);
                ((AnimatorSet) this.b).playTogether(arrayList);
                ((AnimatorSet) this.b).addListener(new v5(this, searchField, (byte) 26));
                ((AnimatorSet) this.b).start();
                return;
            case 2:
                sr5 sr5Var = (sr5) obj;
                sr5Var.r = null;
                sr5Var.n = false;
                cm.r((ff5) this.b);
                za zaVar2 = sr5Var.a;
                if (zaVar2 != null) {
                    zaVar2.k3.O(true);
                    sr5Var.a.j3.g1(0, 0);
                }
                h7b h7bVar = sr5Var.w.d;
                if (TextUtils.isEmpty(sr5Var.r)) {
                    i = 2131742337;
                } else {
                    i = 2131742336;
                }
                h7bVar.setText(on6.M0(i, null));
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
                e25 e25Var = (e25) this.c;
                ev evVar = e25Var.d;
                FrameLayout frameLayout = e25Var.h;
                f82 f82Var = e25Var.J;
                AnimatorSet animatorSet = (AnimatorSet) this.b;
                if (animatorSet != null) {
                    animatorSet.cancel();
                }
                ArrayList arrayList = new ArrayList();
                Property property = View.SCALE_X;
                arrayList.add(ObjectAnimator.ofFloat(f82Var, property, 0.8f));
                Property property2 = View.SCALE_Y;
                arrayList.add(ObjectAnimator.ofFloat(f82Var, property2, 0.8f));
                Property property3 = View.ALPHA;
                arrayList.add(ObjectAnimator.ofFloat(f82Var, property3, 0.0f));
                EditTextBoldCursor searchField = e25Var.K.getSearchField();
                if (searchField != null) {
                    searchField.setVisibility(0);
                    searchField.setHandlesColor(-1);
                    arrayList.add(ObjectAnimator.ofFloat(searchField, property, 1.0f));
                    arrayList.add(ObjectAnimator.ofFloat(searchField, property2, 1.0f));
                    arrayList.add(ObjectAnimator.ofFloat(searchField, property3, 1.0f));
                }
                frameLayout.setVisibility(0);
                arrayList.add(ObjectAnimator.ofFloat(evVar, property3, 0.0f));
                evVar.setFastScrollVisible(false);
                arrayList.add(ObjectAnimator.ofFloat(frameLayout, property3, 1.0f));
                e25Var.s.setVisibility(0);
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new u15(this, (byte) 0));
                arrayList.add(ofFloat);
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.b = animatorSet2;
                animatorSet2.setDuration(320L);
                ((AnimatorSet) this.b).setInterpolator(i83.h);
                ((AnimatorSet) this.b).playTogether(arrayList);
                ((AnimatorSet) this.b).addListener(new g15(this, (byte) 1));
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
                ((so8) this.c).n0(editTextBoldCursor);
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
                do0 do0Var = (do0) obj;
                boolean z = !TextUtils.isEmpty(do0Var.w);
                String obj2 = editTextBoldCursor.getText().toString();
                if (!TextUtils.equals(do0Var.w, obj2)) {
                    do0Var.w = obj2;
                    gb gbVar = do0Var.f;
                    if (gbVar != null) {
                        gbVar.c();
                    }
                    gb gbVar2 = new gb(obj2, do0.l0(do0Var), new a00(do0Var, (byte) 15));
                    do0Var.f = gbVar2;
                    gbVar2.a();
                    a00 a00Var = (a00) this.b;
                    cm.r(a00Var);
                    cm.g3(a00Var, 500L);
                }
                za zaVar = do0Var.a;
                if (zaVar != null) {
                    zaVar.k3.O(true);
                    if (z != (!TextUtils.isEmpty(obj2))) {
                        do0Var.a.j3.g1(0, 0);
                        return;
                    }
                    return;
                }
                return;
            case 1:
                String obj3 = editTextBoldCursor.getText().toString();
                w15 w15Var = ((e25) obj).r;
                cp4 cp4Var = w15Var.w;
                if (!TextUtils.equals(w15Var.f, obj3)) {
                    if (w15Var.e != -1) {
                        ConnectionsManager.getInstance(w15Var.x.a).cancelRequest(w15Var.e, true);
                        w15Var.e = -1;
                    }
                    w15Var.d = false;
                    w15Var.h = null;
                }
                w15Var.f = obj3;
                cm.r(cp4Var);
                if (TextUtils.isEmpty(obj3)) {
                    w15Var.c.clear();
                    w15Var.F(false);
                    w15Var.f();
                    return;
                }
                w15Var.F(true);
                cm.g3(cp4Var, 1500L);
                return;
            case 2:
                sr5 sr5Var = (sr5) obj;
                boolean z2 = !TextUtils.isEmpty(sr5Var.r);
                String obj4 = editTextBoldCursor.getText().toString();
                if (!TextUtils.equals(sr5Var.r, obj4)) {
                    sr5Var.r = obj4;
                    sr5Var.n = true;
                    ff5 ff5Var = (ff5) this.b;
                    cm.r(ff5Var);
                    cm.g3(ff5Var, 500L);
                    h7b h7bVar = sr5Var.w.d;
                    if (TextUtils.isEmpty(obj4)) {
                        i = 2131742337;
                    } else {
                        i = 2131742336;
                    }
                    h7bVar.setText(on6.M0(i, null));
                }
                za zaVar2 = sr5Var.a;
                if (zaVar2 != null) {
                    zaVar2.k3.O(true);
                    if (z2 != (!TextUtils.isEmpty(obj4))) {
                        sr5Var.a.j3.g1(0, 0);
                        return;
                    }
                    return;
                }
                return;
            default:
                p88 p88Var = (p88) this.b;
                so8 so8Var = (so8) obj;
                if (editTextBoldCursor.getText().length() == 0) {
                    so8Var.f.clear();
                    so8Var.h.clear();
                    so8Var.w = null;
                    so8Var.s = true;
                    so8Var.r = false;
                    if (so8Var.y != 0) {
                        i2 = ((e) so8Var).currentAccount;
                        ConnectionsManager.getInstance(i2).cancelRequest(so8Var.y, true);
                        so8Var.y = 0;
                    }
                    so8Var.R.d.setText(on6.M0(2131747779, null));
                    so8Var.R.e(false, true);
                    so8Var.v0();
                    return;
                }
                cm.r(p88Var);
                cm.g3(p88Var, 1200L);
                return;
        }
    }

    public co0(e25 e25Var) {
        this.a = (byte) 1;
        this.c = e25Var;
    }

    public co0(sr5 sr5Var) {
        this.a = (byte) 2;
        this.c = sr5Var;
        this.b = new ff5(this, (byte) 15);
    }

    public co0(so8 so8Var) {
        this.a = (byte) 3;
        this.c = so8Var;
        this.b = new p88(this, (byte) 23);
    }

    private final void o() {
    }

    private final void p() {
    }

    private final void q() {
    }
}

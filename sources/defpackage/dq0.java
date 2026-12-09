package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.WeakHashMap;
import org.telegram.ui.ActionBar.e;
public final class dq0 extends e {
    public gic a;
    public final ArrayList b;
    public final HashMap c;

    public dq0() {
        super(null);
        this.b = new ArrayList();
        this.c = new HashMap();
    }

    public final void Z(ArrayList arrayList) {
        int i = 0;
        while (true) {
            ArrayList arrayList2 = this.b;
            if (i < arrayList2.size()) {
                bq0 bq0Var = (bq0) arrayList2.get(i);
                HashMap hashMap = this.c;
                SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) hashMap.get(bq0Var);
                if (spannableStringBuilder == null) {
                    spannableStringBuilder = new SpannableStringBuilder();
                    spannableStringBuilder.append((CharSequence) "a   ");
                    od0 od0Var = new od0(24.0f, this.currentAccount, null);
                    od0Var.e(bq0Var.a);
                    spannableStringBuilder.setSpan(od0Var, 0, 1, 33);
                    spannableStringBuilder.append((CharSequence) bkc.r(bq0Var.a));
                    hashMap.put(bq0Var, spannableStringBuilder);
                }
                sgc i2 = sgc.i(i, spannableStringBuilder);
                i2.M(!bq0Var.b);
                arrayList.add(i2);
                i++;
            } else {
                arrayList.add(sgc.D(kh6.M0(2131746529, null)));
                return;
            }
        }
    }

    public final void a0(sgc sgcVar) {
        int i;
        bic bicVar;
        if (sgcVar.a == 4 && (i = sgcVar.d) >= 0) {
            ArrayList arrayList = this.b;
            if (i < arrayList.size()) {
                bq0 bq0Var = (bq0) arrayList.get(sgcVar.d);
                bq0Var.b = !bq0Var.b;
                Activity parentActivity = getParentActivity();
                int i2 = this.currentAccount;
                long j = bq0Var.a.id;
                boolean z = bq0Var.b;
                WeakHashMap weakHashMap = cq0.k;
                SharedPreferences sharedPreferences = parentActivity.getSharedPreferences("2botbiometry_" + i2, 0);
                SharedPreferences.Editor edit = sharedPreferences.edit();
                edit.putBoolean(j + "_disabled", z);
                if (!z && sharedPreferences.getString(String.valueOf(j), null) == null) {
                    edit.putString(String.valueOf(j), "");
                }
                edit.apply();
                gic gicVar = this.a;
                if (gicVar != null && (bicVar = gicVar.h3) != null) {
                    bicVar.O(true);
                }
            }
        }
    }

    @Override
    public final View createView(Context context) {
        this.actionBar.setBackButtonDrawable(new oe0(false));
        this.actionBar.setAllowOverlayTitle(true);
        this.actionBar.setTitle(kh6.M0(2131746531, null));
        this.actionBar.setActionBarMenuOnItemClick(new t8(this, (byte) 8));
        FrameLayout frameLayout = new FrameLayout(context);
        lxb.h(nwb.a7, this.resourceProvider, frameLayout);
        gic gicVar = new gic(this, new c(this, (byte) 15), new lh0(this, (byte) 9), new zn0(this, (byte) 3));
        this.a = gicVar;
        frameLayout.addView(gicVar, k1f.e(-1, -1, 119));
        cq0.c(getParentActivity(), this.currentAccount, new sg2(this, (byte) 7));
        this.fragmentView = frameLayout;
        return frameLayout;
    }
}

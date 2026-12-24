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
public final class cq0 extends e {
    public pmc a;
    public final ArrayList b;
    public final HashMap c;

    public cq0() {
        super(null);
        this.b = new ArrayList();
        this.c = new HashMap();
    }

    public final void Z(ArrayList arrayList) {
        int i = 0;
        while (true) {
            ArrayList arrayList2 = this.b;
            if (i < arrayList2.size()) {
                aq0 aq0Var = (aq0) arrayList2.get(i);
                HashMap hashMap = this.c;
                SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) hashMap.get(aq0Var);
                if (spannableStringBuilder == null) {
                    spannableStringBuilder = new SpannableStringBuilder();
                    spannableStringBuilder.append((CharSequence) "a   ");
                    pd0 pd0Var = new pd0(24.0f, this.currentAccount, null);
                    pd0Var.e(aq0Var.a);
                    spannableStringBuilder.setSpan(pd0Var, 0, 1, 33);
                    spannableStringBuilder.append((CharSequence) moc.r(aq0Var.a));
                    hashMap.put(aq0Var, spannableStringBuilder);
                }
                ykc i2 = ykc.i(i, spannableStringBuilder);
                i2.N(!aq0Var.b);
                arrayList.add(i2);
                i++;
            } else {
                arrayList.add(ykc.E(wi6.M0(2131746455, null)));
                return;
            }
        }
    }

    public final void a0(ykc ykcVar) {
        int i;
        jmc jmcVar;
        if (ykcVar.a == 4 && (i = ykcVar.d) >= 0) {
            ArrayList arrayList = this.b;
            if (i < arrayList.size()) {
                aq0 aq0Var = (aq0) arrayList.get(ykcVar.d);
                aq0Var.b = !aq0Var.b;
                Activity parentActivity = getParentActivity();
                int i2 = this.currentAccount;
                long j = aq0Var.a.id;
                boolean z = aq0Var.b;
                WeakHashMap weakHashMap = bq0.k;
                SharedPreferences sharedPreferences = parentActivity.getSharedPreferences("2botbiometry_" + i2, 0);
                SharedPreferences.Editor edit = sharedPreferences.edit();
                edit.putBoolean(j + "_disabled", z);
                if (!z && sharedPreferences.getString(String.valueOf(j), null) == null) {
                    edit.putString(String.valueOf(j), "");
                }
                edit.apply();
                pmc pmcVar = this.a;
                if (pmcVar != null && (jmcVar = pmcVar.g3) != null) {
                    jmcVar.O(true);
                }
            }
        }
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231248);
        this.simpleActionBar.setTitle(wi6.M0(2131746457, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new u8(this, (byte) 9));
        FrameLayout frameLayout = new FrameLayout(context);
        r1c.h(p0c.U6, this.resourceProvider, frameLayout);
        pmc pmcVar = new pmc(this, new c(this, (byte) 15), new mh0(this, (byte) 9), new yn0(this, (byte) 3));
        this.a = pmcVar;
        pmcVar.z1();
        frameLayout.addView(this.a, n6f.e(-1, -1, 119));
        bq0.c(getParentActivity(), this.currentAccount, new ah2(this, (byte) 7));
        this.fragmentView = frameLayout;
        return frameLayout;
    }

    @Override
    public final bi9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}

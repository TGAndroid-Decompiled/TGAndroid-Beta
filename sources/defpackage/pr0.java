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
public final class pr0 extends e {
    public cee a;
    public final ArrayList b;
    public final HashMap c;

    public pr0() {
        super(null);
        this.b = new ArrayList();
        this.c = new HashMap();
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231249);
        this.simpleActionBar.setTitle(qo6.M0(2131746429, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new u8(this, (byte) 9));
        FrameLayout frameLayout = new FrameLayout(context);
        qsd.h(ord.U6, this.resourceProvider, frameLayout);
        cee ceeVar = new cee(this, new d(this, (byte) 15), new tg0(this, (byte) 11), new lo0(this, (byte) 5));
        this.a = ceeVar;
        ceeVar.z1();
        frameLayout.addView(this.a, tzg.e(-1, -1, 119));
        or0.c(getParentActivity(), this.currentAccount, new yi2(this, (byte) 6));
        this.fragmentView = frameLayout;
        return frameLayout;
    }

    @Override
    public final oo9 getListViewForSimpleGlass() {
        return this.a;
    }

    public final void h0(ArrayList arrayList) {
        int i = 0;
        while (true) {
            ArrayList arrayList2 = this.b;
            if (i < arrayList2.size()) {
                nr0 nr0Var = (nr0) arrayList2.get(i);
                HashMap hashMap = this.c;
                SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) hashMap.get(nr0Var);
                if (spannableStringBuilder == null) {
                    spannableStringBuilder = new SpannableStringBuilder();
                    spannableStringBuilder.append((CharSequence) "a   ");
                    ye0 ye0Var = new ye0(24.0f, this.currentAccount, null);
                    ye0Var.e(nr0Var.a);
                    spannableStringBuilder.setSpan(ye0Var, 0, 1, 33);
                    spannableStringBuilder.append((CharSequence) zfe.r(nr0Var.a));
                    hashMap.put(nr0Var, spannableStringBuilder);
                }
                lce i2 = lce.i(i, spannableStringBuilder);
                i2.N(!nr0Var.b);
                arrayList.add(i2);
                i++;
            } else {
                arrayList.add(lce.E(qo6.M0(2131746427, null)));
                return;
            }
        }
    }

    public final void i0(lce lceVar) {
        int i;
        wde wdeVar;
        if (lceVar.a == 4 && (i = lceVar.d) >= 0) {
            ArrayList arrayList = this.b;
            if (i < arrayList.size()) {
                nr0 nr0Var = (nr0) arrayList.get(lceVar.d);
                nr0Var.b = !nr0Var.b;
                Activity parentActivity = getParentActivity();
                int i2 = this.currentAccount;
                long j = nr0Var.a.id;
                boolean z = nr0Var.b;
                WeakHashMap weakHashMap = or0.k;
                SharedPreferences sharedPreferences = parentActivity.getSharedPreferences("2botbiometry_" + i2, 0);
                SharedPreferences.Editor edit = sharedPreferences.edit();
                edit.putBoolean(j + "_disabled", z);
                if (!z && sharedPreferences.getString(String.valueOf(j), null) == null) {
                    edit.putString(String.valueOf(j), "");
                }
                edit.apply();
                cee ceeVar = this.a;
                if (ceeVar != null && (wdeVar = ceeVar.j3) != null) {
                    wdeVar.O(true);
                }
            }
        }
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

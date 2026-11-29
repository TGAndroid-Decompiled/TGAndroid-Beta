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
public final class vp0 extends e {
    public scc a;
    public final ArrayList b;
    public final HashMap c;

    public vp0() {
        super(null);
        this.b = new ArrayList();
        this.c = new HashMap();
    }

    public final void Z(ArrayList arrayList) {
        int i = 0;
        while (true) {
            ArrayList arrayList2 = this.b;
            if (i < arrayList2.size()) {
                tp0 tp0Var = (tp0) arrayList2.get(i);
                HashMap hashMap = this.c;
                SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) hashMap.get(tp0Var);
                if (spannableStringBuilder == null) {
                    spannableStringBuilder = new SpannableStringBuilder();
                    spannableStringBuilder.append((CharSequence) "a   ");
                    gd0 gd0Var = new gd0(24.0f, this.currentAccount, null);
                    gd0Var.e(tp0Var.a);
                    spannableStringBuilder.setSpan(gd0Var, 0, 1, 33);
                    spannableStringBuilder.append((CharSequence) nec.r(tp0Var.a));
                    hashMap.put(tp0Var, spannableStringBuilder);
                }
                ebc i2 = ebc.i(i, spannableStringBuilder);
                i2.L(!tp0Var.b);
                arrayList.add(i2);
                i++;
            } else {
                arrayList.add(ebc.C(nd6.M0(2131746558, null)));
                return;
            }
        }
    }

    public final void a0(ebc ebcVar) {
        int i;
        ncc nccVar;
        if (ebcVar.a == 4 && (i = ebcVar.d) >= 0) {
            ArrayList arrayList = this.b;
            if (i < arrayList.size()) {
                tp0 tp0Var = (tp0) arrayList.get(ebcVar.d);
                tp0Var.b = !tp0Var.b;
                Activity parentActivity = getParentActivity();
                int i2 = this.currentAccount;
                long j = tp0Var.a.id;
                boolean z = tp0Var.b;
                WeakHashMap weakHashMap = up0.k;
                SharedPreferences sharedPreferences = parentActivity.getSharedPreferences("2botbiometry_" + i2, 0);
                SharedPreferences.Editor edit = sharedPreferences.edit();
                edit.putBoolean(j + "_disabled", z);
                if (!z && sharedPreferences.getString(String.valueOf(j), null) == null) {
                    edit.putString(String.valueOf(j), "");
                }
                edit.apply();
                scc sccVar = this.a;
                if (sccVar != null && (nccVar = sccVar.g3) != null) {
                    nccVar.O(true);
                }
            }
        }
    }

    @Override
    public final View createView(Context context) {
        this.actionBar.setBackButtonDrawable(new ge0(false));
        this.actionBar.setAllowOverlayTitle(true);
        this.actionBar.setTitle(nd6.M0(2131746560, null));
        this.actionBar.setActionBarMenuOnItemClick(new r8(this, (byte) 8));
        FrameLayout frameLayout = new FrameLayout(context);
        asb.h(brb.a7, this.resourceProvider, frameLayout);
        scc sccVar = new scc(this, new c(this, (byte) 15), new zg0(this, (byte) 10), new rn0(this, (byte) 3));
        this.a = sccVar;
        frameLayout.addView(sccVar, dve.e(-1, -1, 119));
        up0.c(getParentActivity(), this.currentAccount, new zf2(this, (byte) 7));
        this.fragmentView = frameLayout;
        return frameLayout;
    }
}

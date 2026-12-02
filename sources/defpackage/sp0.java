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
public final class sp0 extends e {
    public qfc a;
    public final ArrayList b;
    public final HashMap c;

    public sp0() {
        super(null);
        this.b = new ArrayList();
        this.c = new HashMap();
    }

    public final void Z(ArrayList arrayList) {
        int i = 0;
        while (true) {
            ArrayList arrayList2 = this.b;
            if (i < arrayList2.size()) {
                qp0 qp0Var = (qp0) arrayList2.get(i);
                HashMap hashMap = this.c;
                SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) hashMap.get(qp0Var);
                if (spannableStringBuilder == null) {
                    spannableStringBuilder = new SpannableStringBuilder();
                    spannableStringBuilder.append((CharSequence) "a   ");
                    dd0 dd0Var = new dd0(24.0f, this.currentAccount, null);
                    dd0Var.e(qp0Var.a);
                    spannableStringBuilder.setSpan(dd0Var, 0, 1, 33);
                    spannableStringBuilder.append((CharSequence) mhc.r(qp0Var.a));
                    hashMap.put(qp0Var, spannableStringBuilder);
                }
                cec i2 = cec.i(i, spannableStringBuilder);
                i2.M(!qp0Var.b);
                arrayList.add(i2);
                i++;
            } else {
                arrayList.add(cec.D(pf6.M0(2131746577, null)));
                return;
            }
        }
    }

    public final void a0(cec cecVar) {
        int i;
        lfc lfcVar;
        if (cecVar.a == 4 && (i = cecVar.d) >= 0) {
            ArrayList arrayList = this.b;
            if (i < arrayList.size()) {
                qp0 qp0Var = (qp0) arrayList.get(cecVar.d);
                qp0Var.b = !qp0Var.b;
                Activity parentActivity = getParentActivity();
                int i2 = this.currentAccount;
                long j = qp0Var.a.id;
                boolean z = qp0Var.b;
                WeakHashMap weakHashMap = rp0.k;
                SharedPreferences sharedPreferences = parentActivity.getSharedPreferences("2botbiometry_" + i2, 0);
                SharedPreferences.Editor edit = sharedPreferences.edit();
                edit.putBoolean(j + "_disabled", z);
                if (!z && sharedPreferences.getString(String.valueOf(j), null) == null) {
                    edit.putString(String.valueOf(j), "");
                }
                edit.apply();
                qfc qfcVar = this.a;
                if (qfcVar != null && (lfcVar = qfcVar.g3) != null) {
                    lfcVar.O(true);
                }
            }
        }
    }

    @Override
    public final View createView(Context context) {
        this.actionBar.setBackButtonDrawable(new de0(false));
        this.actionBar.setAllowOverlayTitle(true);
        this.actionBar.setTitle(pf6.M0(2131746579, null));
        this.actionBar.setActionBarMenuOnItemClick(new r8(this, (byte) 8));
        FrameLayout frameLayout = new FrameLayout(context);
        vub.h(xtb.a7, this.resourceProvider, frameLayout);
        qfc qfcVar = new qfc(this, new c(this, (byte) 15), new ah0(this, (byte) 9), new on0(this, (byte) 3));
        this.a = qfcVar;
        frameLayout.addView(qfcVar, tye.e(-1, -1, 119));
        rp0.c(getParentActivity(), this.currentAccount, new jg2(this, (byte) 7));
        this.fragmentView = frameLayout;
        return frameLayout;
    }
}

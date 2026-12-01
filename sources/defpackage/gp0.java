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
public final class gp0 extends e {
    public qec a;
    public final ArrayList b;
    public final HashMap c;

    public gp0() {
        super(null);
        this.b = new ArrayList();
        this.c = new HashMap();
    }

    public final void Y(ArrayList arrayList) {
        int i = 0;
        while (true) {
            ArrayList arrayList2 = this.b;
            if (i < arrayList2.size()) {
                ep0 ep0Var = (ep0) arrayList2.get(i);
                HashMap hashMap = this.c;
                SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) hashMap.get(ep0Var);
                if (spannableStringBuilder == null) {
                    spannableStringBuilder = new SpannableStringBuilder();
                    spannableStringBuilder.append((CharSequence) "a   ");
                    qc0 qc0Var = new qc0(24.0f, this.currentAccount, null);
                    qc0Var.e(ep0Var.a);
                    spannableStringBuilder.setSpan(qc0Var, 0, 1, 33);
                    spannableStringBuilder.append((CharSequence) lgc.r(ep0Var.a));
                    hashMap.put(ep0Var, spannableStringBuilder);
                }
                cdc i2 = cdc.i(i, spannableStringBuilder);
                i2.L(!ep0Var.b);
                arrayList.add(i2);
                i++;
            } else {
                arrayList.add(cdc.C(ue6.M0(2131746582, null)));
                return;
            }
        }
    }

    public final void Z(cdc cdcVar) {
        int i;
        lec lecVar;
        if (cdcVar.a == 4 && (i = cdcVar.d) >= 0) {
            ArrayList arrayList = this.b;
            if (i < arrayList.size()) {
                ep0 ep0Var = (ep0) arrayList.get(cdcVar.d);
                ep0Var.b = !ep0Var.b;
                Activity parentActivity = getParentActivity();
                int i2 = this.currentAccount;
                long j = ep0Var.a.id;
                boolean z = ep0Var.b;
                WeakHashMap weakHashMap = fp0.k;
                SharedPreferences sharedPreferences = parentActivity.getSharedPreferences("2botbiometry_" + i2, 0);
                SharedPreferences.Editor edit = sharedPreferences.edit();
                edit.putBoolean(j + "_disabled", z);
                if (!z && sharedPreferences.getString(String.valueOf(j), null) == null) {
                    edit.putString(String.valueOf(j), "");
                }
                edit.apply();
                qec qecVar = this.a;
                if (qecVar != null && (lecVar = qecVar.g3) != null) {
                    lecVar.O(true);
                }
            }
        }
    }

    @Override
    public final View createView(Context context) {
        this.actionBar.setBackButtonDrawable(new qd0(false));
        this.actionBar.setAllowOverlayTitle(true);
        this.actionBar.setTitle(ue6.M0(2131746584, null));
        this.actionBar.setActionBarMenuOnItemClick(new r8(this, (byte) 8));
        FrameLayout frameLayout = new FrameLayout(context);
        xtb.h(zsb.a7, this.resourceProvider, frameLayout);
        qec qecVar = new qec(this, new c(this, (byte) 15), new ng0(this, (byte) 9), new cn0(this, (byte) 3));
        this.a = qecVar;
        frameLayout.addView(qecVar, rxe.e(-1, -1, 119));
        fp0.c(getParentActivity(), this.currentAccount, new wf2(this, (byte) 7));
        this.fragmentView = frameLayout;
        return frameLayout;
    }
}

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
    public vec a;
    public final ArrayList b;
    public final HashMap c;

    public gp0() {
        super(null);
        this.b = new ArrayList();
        this.c = new HashMap();
    }

    public final void Z(ArrayList arrayList) {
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
                    spannableStringBuilder.append((CharSequence) rgc.r(ep0Var.a));
                    hashMap.put(ep0Var, spannableStringBuilder);
                }
                hdc i2 = hdc.i(i, spannableStringBuilder);
                i2.M(!ep0Var.b);
                arrayList.add(i2);
                i++;
            } else {
                arrayList.add(hdc.D(ue6.M0(2131746577, null)));
                return;
            }
        }
    }

    public final void a0(hdc hdcVar) {
        int i;
        qec qecVar;
        if (hdcVar.a == 4 && (i = hdcVar.d) >= 0) {
            ArrayList arrayList = this.b;
            if (i < arrayList.size()) {
                ep0 ep0Var = (ep0) arrayList.get(hdcVar.d);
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
                vec vecVar = this.a;
                if (vecVar != null && (qecVar = vecVar.g3) != null) {
                    qecVar.O(true);
                }
            }
        }
    }

    @Override
    public final View createView(Context context) {
        this.actionBar.setBackButtonDrawable(new qd0(false));
        this.actionBar.setAllowOverlayTitle(true);
        this.actionBar.setTitle(ue6.M0(2131746579, null));
        this.actionBar.setActionBarMenuOnItemClick(new r8(this, (byte) 8));
        FrameLayout frameLayout = new FrameLayout(context);
        cub.h(etb.a7, this.resourceProvider, frameLayout);
        vec vecVar = new vec(this, new c(this, (byte) 15), new ng0(this, (byte) 9), new cn0(this, (byte) 3));
        this.a = vecVar;
        frameLayout.addView(vecVar, vxe.e(-1, -1, 119));
        fp0.c(getParentActivity(), this.currentAccount, new wf2(this, (byte) 7));
        this.fragmentView = frameLayout;
        return frameLayout;
    }
}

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
public final class vo0 extends e {
    public hcc a;
    public final ArrayList b;
    public final HashMap c;

    public vo0() {
        super(null);
        this.b = new ArrayList();
        this.c = new HashMap();
    }

    public final void X(ArrayList arrayList) {
        int i = 0;
        while (true) {
            ArrayList arrayList2 = this.b;
            if (i < arrayList2.size()) {
                to0 to0Var = (to0) arrayList2.get(i);
                HashMap hashMap = this.c;
                SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) hashMap.get(to0Var);
                if (spannableStringBuilder == null) {
                    spannableStringBuilder = new SpannableStringBuilder();
                    spannableStringBuilder.append((CharSequence) "a   ");
                    gc0 gc0Var = new gc0(24.0f, this.currentAccount, null);
                    gc0Var.e(to0Var.a);
                    spannableStringBuilder.setSpan(gc0Var, 0, 1, 33);
                    spannableStringBuilder.append((CharSequence) cec.r(to0Var.a));
                    hashMap.put(to0Var, spannableStringBuilder);
                }
                tac i2 = tac.i(i, spannableStringBuilder);
                i2.L(!to0Var.b);
                arrayList.add(i2);
                i++;
            } else {
                arrayList.add(tac.C(sc6.M0(2131746582, null)));
                return;
            }
        }
    }

    public final void Y(tac tacVar) {
        int i;
        ccc cccVar;
        if (tacVar.a == 4 && (i = tacVar.d) >= 0) {
            ArrayList arrayList = this.b;
            if (i < arrayList.size()) {
                to0 to0Var = (to0) arrayList.get(tacVar.d);
                to0Var.b = !to0Var.b;
                Activity parentActivity = getParentActivity();
                int i2 = this.currentAccount;
                long j = to0Var.a.id;
                boolean z = to0Var.b;
                WeakHashMap weakHashMap = uo0.k;
                SharedPreferences sharedPreferences = parentActivity.getSharedPreferences("2botbiometry_" + i2, 0);
                SharedPreferences.Editor edit = sharedPreferences.edit();
                edit.putBoolean(j + "_disabled", z);
                if (!z && sharedPreferences.getString(String.valueOf(j), null) == null) {
                    edit.putString(String.valueOf(j), "");
                }
                edit.apply();
                hcc hccVar = this.a;
                if (hccVar != null && (cccVar = hccVar.g3) != null) {
                    cccVar.O(true);
                }
            }
        }
    }

    @Override
    public final View createView(Context context) {
        this.actionBar.setBackButtonDrawable(new gd0(false));
        this.actionBar.setAllowOverlayTitle(true);
        this.actionBar.setTitle(sc6.M0(2131746584, null));
        this.actionBar.setActionBarMenuOnItemClick(new r8(this, (byte) 8));
        FrameLayout frameLayout = new FrameLayout(context);
        nrb.h(pqb.a7, this.resourceProvider, frameLayout);
        hcc hccVar = new hcc(this, new c(this, (byte) 15), new tg0(this, (byte) 8), new rm0(this, (byte) 3));
        this.a = hccVar;
        frameLayout.addView(hccVar, que.e(-1, -1, 119));
        uo0.c(getParentActivity(), this.currentAccount, new cf2(this, (byte) 7));
        this.fragmentView = frameLayout;
        return frameLayout;
    }
}

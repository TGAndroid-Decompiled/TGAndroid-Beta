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
public final class tr0 extends e {
    public ptc a;
    public final ArrayList b;
    public final HashMap c;

    public tr0() {
        super(null);
        this.b = new ArrayList();
        this.c = new HashMap();
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231249);
        this.simpleActionBar.setTitle(uo6.M0(2131746429, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new u8(this, (byte) 9));
        FrameLayout frameLayout = new FrameLayout(context);
        f8c.h(d7c.U6, this.resourceProvider, frameLayout);
        ptc ptcVar = new ptc(this, new c(this, (byte) 15), new wg0(this, (byte) 11), new oo0(this, (byte) 5));
        this.a = ptcVar;
        ptcVar.z1();
        frameLayout.addView(this.a, eff.e(-1, -1, 119));
        sr0.c(getParentActivity(), this.currentAccount, new fj2(this, (byte) 6));
        this.fragmentView = frameLayout;
        return frameLayout;
    }

    public final void g0(ArrayList arrayList) {
        int i = 0;
        while (true) {
            ArrayList arrayList2 = this.b;
            if (i < arrayList2.size()) {
                rr0 rr0Var = (rr0) arrayList2.get(i);
                HashMap hashMap = this.c;
                SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) hashMap.get(rr0Var);
                if (spannableStringBuilder == null) {
                    spannableStringBuilder = new SpannableStringBuilder();
                    spannableStringBuilder.append((CharSequence) "a   ");
                    af0 af0Var = new af0(24.0f, this.currentAccount, null);
                    af0Var.e(rr0Var.a);
                    spannableStringBuilder.setSpan(af0Var, 0, 1, 33);
                    spannableStringBuilder.append((CharSequence) lvc.r(rr0Var.a));
                    hashMap.put(rr0Var, spannableStringBuilder);
                }
                yrc i2 = yrc.i(i, spannableStringBuilder);
                i2.N(!rr0Var.b);
                arrayList.add(i2);
                i++;
            } else {
                arrayList.add(yrc.E(uo6.M0(2131746427, null)));
                return;
            }
        }
    }

    @Override
    public final un9 getListViewForSimpleGlass() {
        return this.a;
    }

    public final void h0(yrc yrcVar) {
        int i;
        jtc jtcVar;
        if (yrcVar.a == 4 && (i = yrcVar.d) >= 0) {
            ArrayList arrayList = this.b;
            if (i < arrayList.size()) {
                rr0 rr0Var = (rr0) arrayList.get(yrcVar.d);
                rr0Var.b = !rr0Var.b;
                Activity parentActivity = getParentActivity();
                int i2 = this.currentAccount;
                long j = rr0Var.a.id;
                boolean z = rr0Var.b;
                WeakHashMap weakHashMap = sr0.k;
                SharedPreferences sharedPreferences = parentActivity.getSharedPreferences("2botbiometry_" + i2, 0);
                SharedPreferences.Editor edit = sharedPreferences.edit();
                edit.putBoolean(j + "_disabled", z);
                if (!z && sharedPreferences.getString(String.valueOf(j), null) == null) {
                    edit.putString(String.valueOf(j), "");
                }
                edit.apply();
                ptc ptcVar = this.a;
                if (ptcVar != null && (jtcVar = ptcVar.j3) != null) {
                    jtcVar.O(true);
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

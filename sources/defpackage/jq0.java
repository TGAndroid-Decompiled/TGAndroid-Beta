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
public final class jq0 extends e {
    public pgf a;
    public final ArrayList b;
    public final HashMap c;

    public jq0() {
        super(null);
        this.b = new ArrayList();
        this.c = new HashMap();
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231249);
        this.simpleActionBar.setTitle(rf6.M0(2131746396, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new u8(this, (byte) 9));
        FrameLayout frameLayout = new FrameLayout(context);
        bwe.h(ave.U6, this.resourceProvider, frameLayout);
        pgf pgfVar = new pgf(this, new d(this, (byte) 15), new uf0(this, (byte) 11), new jn0(this, (byte) 5));
        this.a = pgfVar;
        pgfVar.z1();
        frameLayout.addView(this.a, g2i.e(-1, -1, 119));
        iq0.c(getParentActivity(), this.currentAccount, new af2(this, (byte) 6));
        this.fragmentView = frameLayout;
        return frameLayout;
    }

    public final void e0(ArrayList arrayList) {
        int i = 0;
        while (true) {
            ArrayList arrayList2 = this.b;
            if (i < arrayList2.size()) {
                hq0 hq0Var = (hq0) arrayList2.get(i);
                HashMap hashMap = this.c;
                SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) hashMap.get(hq0Var);
                if (spannableStringBuilder == null) {
                    spannableStringBuilder = new SpannableStringBuilder();
                    spannableStringBuilder.append((CharSequence) "a   ");
                    ae0 ae0Var = new ae0(24.0f, this.currentAccount, null);
                    ae0Var.e(hq0Var.a);
                    spannableStringBuilder.setSpan(ae0Var, 0, 1, 33);
                    spannableStringBuilder.append((CharSequence) iif.r(hq0Var.a));
                    hashMap.put(hq0Var, spannableStringBuilder);
                }
                aff i2 = aff.i(i, spannableStringBuilder);
                i2.N(!hq0Var.b);
                arrayList.add(i2);
                i++;
            } else {
                arrayList.add(aff.E(rf6.M0(2131746394, null)));
                return;
            }
        }
    }

    public final void f0(aff affVar) {
        int i;
        kgf kgfVar;
        if (affVar.a == 4 && (i = affVar.d) >= 0) {
            ArrayList arrayList = this.b;
            if (i < arrayList.size()) {
                hq0 hq0Var = (hq0) arrayList.get(affVar.d);
                hq0Var.b = !hq0Var.b;
                Activity parentActivity = getParentActivity();
                int i2 = this.currentAccount;
                long j = hq0Var.a.id;
                boolean z = hq0Var.b;
                WeakHashMap weakHashMap = iq0.k;
                SharedPreferences sharedPreferences = parentActivity.getSharedPreferences("2botbiometry_" + i2, 0);
                SharedPreferences.Editor edit = sharedPreferences.edit();
                edit.putBoolean(j + "_disabled", z);
                if (!z && sharedPreferences.getString(String.valueOf(j), null) == null) {
                    edit.putString(String.valueOf(j), "");
                }
                edit.apply();
                pgf pgfVar = this.a;
                if (pgfVar != null && (kgfVar = pgfVar.j3) != null) {
                    kgfVar.O(true);
                }
            }
        }
    }

    @Override
    public final rb9 getListViewForSimpleGlass() {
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

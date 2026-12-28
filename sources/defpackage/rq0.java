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
public final class rq0 extends e {
    public t4f a;
    public final ArrayList b;
    public final HashMap c;

    public rq0() {
        super(null);
        this.b = new ArrayList();
        this.c = new HashMap();
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231249);
        this.simpleActionBar.setTitle(ki6.M0(2131746429, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new s8(this, (byte) 9));
        FrameLayout frameLayout = new FrameLayout(context);
        cke.h(aje.U6, this.resourceProvider, frameLayout);
        t4f t4fVar = new t4f(this, new d(this, (byte) 15), new ag0(this, (byte) 11), new pn0(this, (byte) 5));
        this.a = t4fVar;
        t4fVar.z1();
        frameLayout.addView(this.a, nqh.e(-1, -1, 119));
        qq0.c(getParentActivity(), this.currentAccount, new mg2(this, (byte) 6));
        this.fragmentView = frameLayout;
        return frameLayout;
    }

    @Override
    public final kf9 getListViewForSimpleGlass() {
        return this.a;
    }

    public final void h0(ArrayList arrayList) {
        int i = 0;
        while (true) {
            ArrayList arrayList2 = this.b;
            if (i < arrayList2.size()) {
                pq0 pq0Var = (pq0) arrayList2.get(i);
                HashMap hashMap = this.c;
                SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) hashMap.get(pq0Var);
                if (spannableStringBuilder == null) {
                    spannableStringBuilder = new SpannableStringBuilder();
                    spannableStringBuilder.append((CharSequence) "a   ");
                    fe0 fe0Var = new fe0(24.0f, this.currentAccount, null);
                    fe0Var.e(pq0Var.a);
                    spannableStringBuilder.setSpan(fe0Var, 0, 1, 33);
                    spannableStringBuilder.append((CharSequence) n6f.r(pq0Var.a));
                    hashMap.put(pq0Var, spannableStringBuilder);
                }
                d3f i2 = d3f.i(i, spannableStringBuilder);
                i2.N(!pq0Var.b);
                arrayList.add(i2);
                i++;
            } else {
                arrayList.add(d3f.E(ki6.M0(2131746427, null)));
                return;
            }
        }
    }

    public final void i0(d3f d3fVar) {
        int i;
        o4f o4fVar;
        if (d3fVar.a == 4 && (i = d3fVar.d) >= 0) {
            ArrayList arrayList = this.b;
            if (i < arrayList.size()) {
                pq0 pq0Var = (pq0) arrayList.get(d3fVar.d);
                pq0Var.b = !pq0Var.b;
                Activity parentActivity = getParentActivity();
                int i2 = this.currentAccount;
                long j = pq0Var.a.id;
                boolean z = pq0Var.b;
                WeakHashMap weakHashMap = qq0.k;
                SharedPreferences sharedPreferences = parentActivity.getSharedPreferences("2botbiometry_" + i2, 0);
                SharedPreferences.Editor edit = sharedPreferences.edit();
                edit.putBoolean(j + "_disabled", z);
                if (!z && sharedPreferences.getString(String.valueOf(j), null) == null) {
                    edit.putString(String.valueOf(j), "");
                }
                edit.apply();
                t4f t4fVar = this.a;
                if (t4fVar != null && (o4fVar = t4fVar.j3) != null) {
                    o4fVar.O(true);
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

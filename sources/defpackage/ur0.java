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
public final class ur0 extends e {
    public yuc a;
    public final ArrayList b;
    public final HashMap c;

    public ur0() {
        super(null);
        this.b = new ArrayList();
        this.c = new HashMap();
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231249);
        this.simpleActionBar.setTitle(xo6.M0(2131746426, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new u8(this, (byte) 9));
        FrameLayout frameLayout = new FrameLayout(context);
        n9c.h(l8c.U6, this.resourceProvider, frameLayout);
        yuc yucVar = new yuc(this, new c(this, (byte) 15), new wg0(this, (byte) 11), new po0(this, (byte) 5));
        this.a = yucVar;
        yucVar.z1();
        frameLayout.addView(this.a, mgf.e(-1, -1, 119));
        tr0.c(getParentActivity(), this.currentAccount, new hj2(this, (byte) 6));
        this.fragmentView = frameLayout;
        return frameLayout;
    }

    public final void g0(ArrayList arrayList) {
        int i = 0;
        while (true) {
            ArrayList arrayList2 = this.b;
            if (i < arrayList2.size()) {
                sr0 sr0Var = (sr0) arrayList2.get(i);
                HashMap hashMap = this.c;
                SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) hashMap.get(sr0Var);
                if (spannableStringBuilder == null) {
                    spannableStringBuilder = new SpannableStringBuilder();
                    spannableStringBuilder.append((CharSequence) "a   ");
                    af0 af0Var = new af0(24.0f, this.currentAccount, null);
                    af0Var.e(sr0Var.a);
                    spannableStringBuilder.setSpan(af0Var, 0, 1, 33);
                    spannableStringBuilder.append((CharSequence) uwc.r(sr0Var.a));
                    hashMap.put(sr0Var, spannableStringBuilder);
                }
                htc i2 = htc.i(i, spannableStringBuilder);
                i2.N(!sr0Var.b);
                arrayList.add(i2);
                i++;
            } else {
                arrayList.add(htc.E(xo6.M0(2131746424, null)));
                return;
            }
        }
    }

    @Override
    public final uo9 getListViewForSimpleGlass() {
        return this.a;
    }

    public final void h0(htc htcVar) {
        int i;
        suc sucVar;
        if (htcVar.a == 4 && (i = htcVar.d) >= 0) {
            ArrayList arrayList = this.b;
            if (i < arrayList.size()) {
                sr0 sr0Var = (sr0) arrayList.get(htcVar.d);
                sr0Var.b = !sr0Var.b;
                Activity parentActivity = getParentActivity();
                int i2 = this.currentAccount;
                long j = sr0Var.a.id;
                boolean z = sr0Var.b;
                WeakHashMap weakHashMap = tr0.k;
                SharedPreferences sharedPreferences = parentActivity.getSharedPreferences("2botbiometry_" + i2, 0);
                SharedPreferences.Editor edit = sharedPreferences.edit();
                edit.putBoolean(j + "_disabled", z);
                if (!z && sharedPreferences.getString(String.valueOf(j), null) == null) {
                    edit.putString(String.valueOf(j), "");
                }
                edit.apply();
                yuc yucVar = this.a;
                if (yucVar != null && (sucVar = yucVar.j3) != null) {
                    sucVar.O(true);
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

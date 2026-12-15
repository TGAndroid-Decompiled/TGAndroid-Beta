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
public final class eq0 extends e {
    public akc a;
    public final ArrayList b;
    public final HashMap c;

    public eq0() {
        super(null);
        this.b = new ArrayList();
        this.c = new HashMap();
    }

    public final void a0(ArrayList arrayList) {
        int i = 0;
        while (true) {
            ArrayList arrayList2 = this.b;
            if (i < arrayList2.size()) {
                cq0 cq0Var = (cq0) arrayList2.get(i);
                HashMap hashMap = this.c;
                SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) hashMap.get(cq0Var);
                if (spannableStringBuilder == null) {
                    spannableStringBuilder = new SpannableStringBuilder();
                    spannableStringBuilder.append((CharSequence) "a   ");
                    pd0 pd0Var = new pd0(24.0f, this.currentAccount, null);
                    pd0Var.e(cq0Var.a);
                    spannableStringBuilder.setSpan(pd0Var, 0, 1, 33);
                    spannableStringBuilder.append((CharSequence) wlc.r(cq0Var.a));
                    hashMap.put(cq0Var, spannableStringBuilder);
                }
                kic i2 = kic.i(i, spannableStringBuilder);
                i2.N(!cq0Var.b);
                arrayList.add(i2);
                i++;
            } else {
                arrayList.add(kic.E(ki6.M0(2131746505, null)));
                return;
            }
        }
    }

    public final void b0(kic kicVar) {
        int i;
        vjc vjcVar;
        if (kicVar.a == 4 && (i = kicVar.d) >= 0) {
            ArrayList arrayList = this.b;
            if (i < arrayList.size()) {
                cq0 cq0Var = (cq0) arrayList.get(kicVar.d);
                cq0Var.b = !cq0Var.b;
                Activity parentActivity = getParentActivity();
                int i2 = this.currentAccount;
                long j = cq0Var.a.id;
                boolean z = cq0Var.b;
                WeakHashMap weakHashMap = dq0.k;
                SharedPreferences sharedPreferences = parentActivity.getSharedPreferences("2botbiometry_" + i2, 0);
                SharedPreferences.Editor edit = sharedPreferences.edit();
                edit.putBoolean(j + "_disabled", z);
                if (!z && sharedPreferences.getString(String.valueOf(j), null) == null) {
                    edit.putString(String.valueOf(j), "");
                }
                edit.apply();
                akc akcVar = this.a;
                if (akcVar != null && (vjcVar = akcVar.h3) != null) {
                    vjcVar.O(true);
                }
            }
        }
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231246);
        this.simpleActionBar.setTitle(ki6.M0(2131746507, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new u8(this, (byte) 9));
        FrameLayout frameLayout = new FrameLayout(context);
        izb.h(gyb.U6, this.resourceProvider, frameLayout);
        akc akcVar = new akc(this, new c(this, (byte) 15), new mh0(this, (byte) 9), new ao0(this, (byte) 3));
        this.a = akcVar;
        akcVar.y1();
        frameLayout.addView(this.a, l3f.e(-1, -1, 119));
        dq0.c(getParentActivity(), this.currentAccount, new ah2(this, (byte) 7));
        this.fragmentView = frameLayout;
        return frameLayout;
    }

    @Override
    public final gg9 getListViewForSimpleGlass() {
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

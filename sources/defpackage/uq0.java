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
public final class uq0 extends e {
    public qsc a;
    public final ArrayList b;
    public final HashMap c;

    public uq0() {
        super(null);
        this.b = new ArrayList();
        this.c = new HashMap();
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231248);
        this.simpleActionBar.setTitle(on6.M0(2131746471, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new u8(this, (byte) 9));
        FrameLayout frameLayout = new FrameLayout(context);
        m7c.h(j6c.U6, this.resourceProvider, frameLayout);
        qsc qscVar = new qsc(this, new c(this, (byte) 15), new xh0(this, (byte) 9), new pn0(this, (byte) 5));
        this.a = qscVar;
        qscVar.y1();
        frameLayout.addView(this.a, zdf.e(-1, -1, 119));
        tq0.c(getParentActivity(), this.currentAccount, new di2(this, (byte) 6));
        this.fragmentView = frameLayout;
        return frameLayout;
    }

    public final void g0(ArrayList arrayList) {
        int i = 0;
        while (true) {
            ArrayList arrayList2 = this.b;
            if (i < arrayList2.size()) {
                sq0 sq0Var = (sq0) arrayList2.get(i);
                HashMap hashMap = this.c;
                SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) hashMap.get(sq0Var);
                if (spannableStringBuilder == null) {
                    spannableStringBuilder = new SpannableStringBuilder();
                    spannableStringBuilder.append((CharSequence) "a   ");
                    ae0 ae0Var = new ae0(24.0f, this.currentAccount, null);
                    ae0Var.e(sq0Var.a);
                    spannableStringBuilder.setSpan(ae0Var, 0, 1, 33);
                    spannableStringBuilder.append((CharSequence) muc.r(sq0Var.a));
                    hashMap.put(sq0Var, spannableStringBuilder);
                }
                zqc i2 = zqc.i(i, spannableStringBuilder);
                i2.N(!sq0Var.b);
                arrayList.add(i2);
                i++;
            } else {
                arrayList.add(zqc.E(on6.M0(2131746469, null)));
                return;
            }
        }
    }

    @Override
    public final bn9 getListViewForSimpleGlass() {
        return this.a;
    }

    public final void h0(zqc zqcVar) {
        int i;
        ksc kscVar;
        if (zqcVar.a == 4 && (i = zqcVar.d) >= 0) {
            ArrayList arrayList = this.b;
            if (i < arrayList.size()) {
                sq0 sq0Var = (sq0) arrayList.get(zqcVar.d);
                sq0Var.b = !sq0Var.b;
                Activity parentActivity = getParentActivity();
                int i2 = this.currentAccount;
                long j = sq0Var.a.id;
                boolean z = sq0Var.b;
                WeakHashMap weakHashMap = tq0.k;
                SharedPreferences sharedPreferences = parentActivity.getSharedPreferences("2botbiometry_" + i2, 0);
                SharedPreferences.Editor edit = sharedPreferences.edit();
                edit.putBoolean(j + "_disabled", z);
                if (!z && sharedPreferences.getString(String.valueOf(j), null) == null) {
                    edit.putString(String.valueOf(j), "");
                }
                edit.apply();
                qsc qscVar = this.a;
                if (qscVar != null && (kscVar = qscVar.k3) != null) {
                    kscVar.O(true);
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

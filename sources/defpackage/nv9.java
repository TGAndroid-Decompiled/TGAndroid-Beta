package defpackage;

import android.os.Bundle;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.SaveToGallerySettingsActivity;
public final class nv9 implements a99, c99, xj3 {
    public final SaveToGallerySettingsActivity a;

    public nv9(SaveToGallerySettingsActivity saveToGallerySettingsActivity) {
        this.a = saveToGallerySettingsActivity;
    }

    @Override
    public final boolean C(View view) {
        return false;
    }

    @Override
    public final boolean E() {
        return false;
    }

    @Override
    public final void d(float f, float f2, int i, View view) {
        SaveToGallerySettingsActivity saveToGallerySettingsActivity = this.a;
        ArrayList arrayList = saveToGallerySettingsActivity.s;
        if (i == saveToGallerySettingsActivity.e) {
            sv9 a0 = saveToGallerySettingsActivity.a0();
            a0.a = !a0.a;
            saveToGallerySettingsActivity.b0();
            saveToGallerySettingsActivity.c0();
        } else if (i == saveToGallerySettingsActivity.f) {
            sv9 a02 = saveToGallerySettingsActivity.a0();
            a02.b = !a02.b;
            saveToGallerySettingsActivity.b0();
            saveToGallerySettingsActivity.c0();
        } else if (((pv9) arrayList.get(i)).a == 1) {
            Bundle bundle = new Bundle();
            bundle.putBoolean("onlySelect", true);
            bundle.putBoolean("checkCanWrite", false);
            int i2 = saveToGallerySettingsActivity.a;
            if (i2 == 2) {
                bundle.putInt("dialogsType", 6);
            } else if (i2 == 4) {
                bundle.putInt("dialogsType", 5);
            } else {
                bundle.putInt("dialogsType", 4);
            }
            bundle.putBoolean("allowGlobalSearch", false);
            dk3 dk3Var = new dk3(bundle);
            dk3Var.E2 = new nv9(saveToGallerySettingsActivity);
            saveToGallerySettingsActivity.presentFragment(dk3Var);
        } else if (((pv9) arrayList.get(i)).a == 2) {
            Bundle bundle2 = new Bundle();
            bundle2.putLong("dialog_id", ((pv9) arrayList.get(i)).c.d);
            bundle2.putInt("type", saveToGallerySettingsActivity.a);
            saveToGallerySettingsActivity.presentFragment(new SaveToGallerySettingsActivity(bundle2));
        } else if (((pv9) arrayList.get(i)).a == 4) {
            hd hdVar = ij.L(saveToGallerySettingsActivity.getParentActivity(), sc6.M0(2131747632, null), sc6.M0(2131747633, null), sc6.M0(2131751555, null), new d89(saveToGallerySettingsActivity, (byte) 24), null).a;
            hdVar.show();
            hdVar.h();
        }
    }

    @Override
    public final boolean q(dk3 dk3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, k2c k2cVar) {
        Bundle bundle = new Bundle();
        bundle.putLong("dialog_id", ((qg7) arrayList.get(0)).a);
        SaveToGallerySettingsActivity saveToGallerySettingsActivity = this.a;
        bundle.putInt("type", saveToGallerySettingsActivity.a);
        saveToGallerySettingsActivity.presentFragment(new SaveToGallerySettingsActivity(bundle), true);
        return true;
    }

    @Override
    public final boolean s(dk3 dk3Var) {
        return false;
    }

    @Override
    public final void f() {
    }

    @Override
    public final void h(float f) {
    }

    @Override
    public final void u(View view, float f, float f2) {
    }

    @Override
    public final boolean mo8d(float f, float f2, int i, View view) {
        SaveToGallerySettingsActivity saveToGallerySettingsActivity = this.a;
        ArrayList arrayList = saveToGallerySettingsActivity.s;
        if (((pv9) arrayList.get(i)).a == 2) {
            rv9 rv9Var = ((pv9) arrayList.get(i)).c;
            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(saveToGallerySettingsActivity.getParentActivity(), null);
            a8 c = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 2131232114, sc6.M0(2131751237, null), false, null);
            a8 c2 = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 2131232116, sc6.M0(2131751499, null), false, null);
            int i2 = pqb.p7;
            c2.d(pqb.w0(null, i2, false), pqb.w0(null, i2, false));
            m8 N = ij.N(saveToGallerySettingsActivity, actionBarPopupWindow$ActionBarPopupWindowLayout, view, f, f2);
            actionBarPopupWindow$ActionBarPopupWindowLayout.setParentWindow(N);
            c.setOnClickListener(new zd(saveToGallerySettingsActivity, N, i, (byte) 14));
            c2.setOnClickListener(new ix4(saveToGallerySettingsActivity, N, rv9Var, (byte) 19));
            return true;
        }
        return false;
    }
}

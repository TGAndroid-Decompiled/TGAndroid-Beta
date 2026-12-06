package defpackage;

import android.os.Bundle;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.SaveToGallerySettingsActivity;
public final class g0a implements rd9, td9, rl3 {
    public final SaveToGallerySettingsActivity a;

    public g0a(SaveToGallerySettingsActivity saveToGallerySettingsActivity) {
        this.a = saveToGallerySettingsActivity;
    }

    @Override
    public final boolean F() {
        return false;
    }

    @Override
    public final void c(float f, float f2, int i, View view) {
        SaveToGallerySettingsActivity saveToGallerySettingsActivity = this.a;
        ArrayList arrayList = saveToGallerySettingsActivity.s;
        if (i == saveToGallerySettingsActivity.e) {
            l0a c0 = saveToGallerySettingsActivity.c0();
            c0.a = !c0.a;
            saveToGallerySettingsActivity.d0();
            saveToGallerySettingsActivity.e0();
        } else if (i == saveToGallerySettingsActivity.f) {
            l0a c02 = saveToGallerySettingsActivity.c0();
            c02.b = !c02.b;
            saveToGallerySettingsActivity.d0();
            saveToGallerySettingsActivity.e0();
        } else if (((i0a) arrayList.get(i)).a == 1) {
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
            xl3 xl3Var = new xl3(bundle);
            xl3Var.E2 = new g0a(saveToGallerySettingsActivity);
            saveToGallerySettingsActivity.presentFragment(xl3Var);
        } else if (((i0a) arrayList.get(i)).a == 2) {
            Bundle bundle2 = new Bundle();
            bundle2.putLong("dialog_id", ((i0a) arrayList.get(i)).c.d);
            bundle2.putInt("type", saveToGallerySettingsActivity.a);
            saveToGallerySettingsActivity.presentFragment(new SaveToGallerySettingsActivity(bundle2));
        } else if (((i0a) arrayList.get(i)).a == 4) {
            wd wdVar = xj.L(saveToGallerySettingsActivity.getParentActivity(), fg6.M0(2131747588, null), fg6.M0(2131747589, null), fg6.M0(2131751556, null), new lx9(saveToGallerySettingsActivity, (byte) 2), null).a;
            wdVar.show();
            wdVar.k();
        }
    }

    @Override
    public final boolean o0(View view) {
        return false;
    }

    @Override
    public final boolean s(xl3 xl3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, l7c l7cVar) {
        Bundle bundle = new Bundle();
        bundle.putLong("dialog_id", ((fk7) arrayList.get(0)).a);
        SaveToGallerySettingsActivity saveToGallerySettingsActivity = this.a;
        bundle.putInt("type", saveToGallerySettingsActivity.a);
        saveToGallerySettingsActivity.presentFragment(new SaveToGallerySettingsActivity(bundle), true);
        return true;
    }

    @Override
    public final boolean u(xl3 xl3Var) {
        return false;
    }

    @Override
    public final void j() {
    }

    @Override
    public final void o(float f) {
    }

    @Override
    public final void Q(View view, float f, float f2) {
    }

    @Override
    public final boolean mo5c(float f, float f2, int i, View view) {
        SaveToGallerySettingsActivity saveToGallerySettingsActivity = this.a;
        ArrayList arrayList = saveToGallerySettingsActivity.s;
        if (((i0a) arrayList.get(i)).a == 2) {
            k0a k0aVar = ((i0a) arrayList.get(i)).c;
            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(saveToGallerySettingsActivity.getParentActivity(), null);
            c8 c = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 2131232114, fg6.M0(2131751238, null), false, null);
            c8 c2 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 2131232116, fg6.M0(2131751500, null), false, null);
            int i2 = svb.p7;
            c2.d(svb.x0(null, i2, false), svb.x0(null, i2, false));
            o8 N = xj.N(saveToGallerySettingsActivity, actionBarPopupWindow$ActionBarPopupWindowLayout, view, f, f2);
            actionBarPopupWindow$ActionBarPopupWindowLayout.setParentWindow(N);
            c.setOnClickListener(new oe(saveToGallerySettingsActivity, N, i, (byte) 14));
            c2.setOnClickListener(new j05(saveToGallerySettingsActivity, N, k0aVar, (byte) 19));
            return true;
        }
        return false;
    }
}

package defpackage;

import android.os.Bundle;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.SaveToGallerySettingsActivity;
public final class b2a implements sf9, uf9, im3 {
    public final SaveToGallerySettingsActivity a;

    public b2a(SaveToGallerySettingsActivity saveToGallerySettingsActivity) {
        this.a = saveToGallerySettingsActivity;
    }

    @Override
    public final boolean G() {
        return false;
    }

    @Override
    public final void g(float f, float f2, int i, View view) {
        SaveToGallerySettingsActivity saveToGallerySettingsActivity = this.a;
        ArrayList arrayList = saveToGallerySettingsActivity.s;
        if (i == saveToGallerySettingsActivity.e) {
            g2a d0 = saveToGallerySettingsActivity.d0();
            d0.a = !d0.a;
            saveToGallerySettingsActivity.e0();
            saveToGallerySettingsActivity.f0();
        } else if (i == saveToGallerySettingsActivity.f) {
            g2a d02 = saveToGallerySettingsActivity.d0();
            d02.b = !d02.b;
            saveToGallerySettingsActivity.e0();
            saveToGallerySettingsActivity.f0();
        } else if (((d2a) arrayList.get(i)).a == 1) {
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
            om3 om3Var = new om3(bundle);
            om3Var.E2 = new b2a(saveToGallerySettingsActivity);
            saveToGallerySettingsActivity.presentFragment(om3Var);
        } else if (((d2a) arrayList.get(i)).a == 2) {
            Bundle bundle2 = new Bundle();
            bundle2.putLong("dialog_id", ((d2a) arrayList.get(i)).c.d);
            bundle2.putInt("type", saveToGallerySettingsActivity.a);
            saveToGallerySettingsActivity.presentFragment(new SaveToGallerySettingsActivity(bundle2));
        } else if (((d2a) arrayList.get(i)).a == 4) {
            de deVar = dk.L(saveToGallerySettingsActivity.getParentActivity(), hi6.M0(2131747555, null), hi6.M0(2131747556, null), hi6.M0(2131751557, null), new iv9(saveToGallerySettingsActivity, (byte) 9), null).a;
            deVar.show();
            deVar.i();
        }
    }

    @Override
    public final boolean r(om3 om3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, z9c z9cVar) {
        Bundle bundle = new Bundle();
        bundle.putLong("dialog_id", ((yl7) arrayList.get(0)).a);
        SaveToGallerySettingsActivity saveToGallerySettingsActivity = this.a;
        bundle.putInt("type", saveToGallerySettingsActivity.a);
        saveToGallerySettingsActivity.presentFragment(new SaveToGallerySettingsActivity(bundle), true);
        return true;
    }

    @Override
    public final boolean v(om3 om3Var) {
        return false;
    }

    @Override
    public final boolean z(View view) {
        return false;
    }

    @Override
    public final void e() {
    }

    @Override
    public final void h(float f) {
    }

    @Override
    public final void l(View view, float f, float f2) {
    }

    @Override
    public final boolean mo4g(float f, float f2, int i, View view) {
        SaveToGallerySettingsActivity saveToGallerySettingsActivity = this.a;
        ArrayList arrayList = saveToGallerySettingsActivity.s;
        if (((d2a) arrayList.get(i)).a == 2) {
            f2a f2aVar = ((d2a) arrayList.get(i)).c;
            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(saveToGallerySettingsActivity.getParentActivity(), null);
            c8 c = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 2131232116, hi6.M0(2131751239, null), false, null);
            c8 c2 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 2131232118, hi6.M0(2131751501, null), false, null);
            int i2 = cyb.j7;
            c2.d(cyb.v0(null, i2, false), cyb.v0(null, i2, false));
            o8 N = dk.N(saveToGallerySettingsActivity, actionBarPopupWindow$ActionBarPopupWindowLayout, view, f, f2);
            actionBarPopupWindow$ActionBarPopupWindowLayout.setParentWindow(N);
            c.setOnClickListener(new ue(saveToGallerySettingsActivity, N, i, (byte) 14));
            c2.setOnClickListener(new tx4(saveToGallerySettingsActivity, N, f2aVar, (byte) 20));
            return true;
        }
        return false;
    }
}

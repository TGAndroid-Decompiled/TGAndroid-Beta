package defpackage;

import android.os.Bundle;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.SaveToGallerySettingsActivity;
public final class s0a implements ne9, pe9, ul3 {
    public final SaveToGallerySettingsActivity a;

    public s0a(SaveToGallerySettingsActivity saveToGallerySettingsActivity) {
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
            x0a d0 = saveToGallerySettingsActivity.d0();
            d0.a = !d0.a;
            saveToGallerySettingsActivity.e0();
            saveToGallerySettingsActivity.f0();
        } else if (i == saveToGallerySettingsActivity.f) {
            x0a d02 = saveToGallerySettingsActivity.d0();
            d02.b = !d02.b;
            saveToGallerySettingsActivity.e0();
            saveToGallerySettingsActivity.f0();
        } else if (((u0a) arrayList.get(i)).a == 1) {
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
            am3 am3Var = new am3(bundle);
            am3Var.E2 = new s0a(saveToGallerySettingsActivity);
            saveToGallerySettingsActivity.presentFragment(am3Var);
        } else if (((u0a) arrayList.get(i)).a == 2) {
            Bundle bundle2 = new Bundle();
            bundle2.putLong("dialog_id", ((u0a) arrayList.get(i)).c.d);
            bundle2.putInt("type", saveToGallerySettingsActivity.a);
            saveToGallerySettingsActivity.presentFragment(new SaveToGallerySettingsActivity(bundle2));
        } else if (((u0a) arrayList.get(i)).a == 4) {
            ce ceVar = ck.L(saveToGallerySettingsActivity.getParentActivity(), jh6.M0(2131747571, null), jh6.M0(2131747572, null), jh6.M0(2131751557, null), new mw9(saveToGallerySettingsActivity, (byte) 6), null).a;
            ceVar.show();
            ceVar.i();
        }
    }

    @Override
    public final boolean o0(View view) {
        return false;
    }

    @Override
    public final boolean t(am3 am3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, z7c z7cVar) {
        Bundle bundle = new Bundle();
        bundle.putLong("dialog_id", ((yk7) arrayList.get(0)).a);
        SaveToGallerySettingsActivity saveToGallerySettingsActivity = this.a;
        bundle.putInt("type", saveToGallerySettingsActivity.a);
        saveToGallerySettingsActivity.presentFragment(new SaveToGallerySettingsActivity(bundle), true);
        return true;
    }

    @Override
    public final boolean u(am3 am3Var) {
        return false;
    }

    @Override
    public final void g() {
    }

    @Override
    public final void n(float f) {
    }

    @Override
    public final void O(View view, float f, float f2) {
    }

    @Override
    public final boolean mo14c(float f, float f2, int i, View view) {
        SaveToGallerySettingsActivity saveToGallerySettingsActivity = this.a;
        ArrayList arrayList = saveToGallerySettingsActivity.s;
        if (((u0a) arrayList.get(i)).a == 2) {
            w0a w0aVar = ((u0a) arrayList.get(i)).c;
            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(saveToGallerySettingsActivity.getParentActivity(), null);
            c8 c = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 2131232116, jh6.M0(2131751239, null), false, null);
            c8 c2 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 2131232118, jh6.M0(2131751501, null), false, null);
            int i2 = jwb.p7;
            c2.d(jwb.x0(null, i2, false), jwb.x0(null, i2, false));
            o8 N = ck.N(saveToGallerySettingsActivity, actionBarPopupWindow$ActionBarPopupWindowLayout, view, f, f2);
            actionBarPopupWindow$ActionBarPopupWindowLayout.setParentWindow(N);
            c.setOnClickListener(new te(saveToGallerySettingsActivity, N, i, (byte) 14));
            c2.setOnClickListener(new n15(saveToGallerySettingsActivity, N, w0aVar, (byte) 19));
            return true;
        }
        return false;
    }
}

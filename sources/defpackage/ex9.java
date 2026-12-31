package defpackage;

import android.os.Bundle;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.SaveToGallerySettingsActivity;
public final class ex9 implements gb9, ib9, dl3 {
    public final SaveToGallerySettingsActivity a;

    public ex9(SaveToGallerySettingsActivity saveToGallerySettingsActivity) {
        this.a = saveToGallerySettingsActivity;
    }

    @Override
    public final boolean J() {
        return false;
    }

    @Override
    public final void e(float f, float f2, int i, View view) {
        SaveToGallerySettingsActivity saveToGallerySettingsActivity = this.a;
        ArrayList arrayList = saveToGallerySettingsActivity.s;
        if (i == saveToGallerySettingsActivity.e) {
            ix9 j0 = saveToGallerySettingsActivity.j0();
            j0.a = !j0.a;
            saveToGallerySettingsActivity.k0();
            saveToGallerySettingsActivity.l0();
        } else if (i == saveToGallerySettingsActivity.f) {
            ix9 j02 = saveToGallerySettingsActivity.j0();
            j02.b = !j02.b;
            saveToGallerySettingsActivity.k0();
            saveToGallerySettingsActivity.l0();
        } else if (((fx9) arrayList.get(i)).a == 1) {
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
            jl3 jl3Var = new jl3(bundle);
            jl3Var.H2 = new ex9(saveToGallerySettingsActivity);
            saveToGallerySettingsActivity.presentFragment(jl3Var);
        } else if (((fx9) arrayList.get(i)).a == 2) {
            Bundle bundle2 = new Bundle();
            bundle2.putLong("dialog_id", ((fx9) arrayList.get(i)).c.d);
            bundle2.putInt("type", saveToGallerySettingsActivity.a);
            saveToGallerySettingsActivity.presentFragment(new SaveToGallerySettingsActivity(bundle2));
        } else if (((fx9) arrayList.get(i)).a == 4) {
            bf bfVar = sk.L(saveToGallerySettingsActivity.getParentActivity(), rf6.M0(2131747445, null), rf6.M0(2131747446, null), rf6.M0(2131751521, null), new jj9(saveToGallerySettingsActivity, (byte) 18), null).a;
            bfVar.show();
            bfVar.i();
        }
    }

    @Override
    public final boolean t(jl3 jl3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, l6f l6fVar) {
        Bundle bundle = new Bundle();
        bundle.putLong("dialog_id", ((vi7) arrayList.get(0)).a);
        SaveToGallerySettingsActivity saveToGallerySettingsActivity = this.a;
        bundle.putInt("type", saveToGallerySettingsActivity.a);
        saveToGallerySettingsActivity.presentFragment(new SaveToGallerySettingsActivity(bundle), true);
        return true;
    }

    @Override
    public final boolean u(View view) {
        return false;
    }

    @Override
    public final boolean w(jl3 jl3Var) {
        return false;
    }

    @Override
    public final void g() {
    }

    @Override
    public final void h(float f) {
    }

    @Override
    public final void o(View view, float f, float f2) {
    }

    @Override
    public final boolean mo11e(float f, float f2, int i, View view) {
        SaveToGallerySettingsActivity saveToGallerySettingsActivity = this.a;
        ArrayList arrayList = saveToGallerySettingsActivity.s;
        if (((fx9) arrayList.get(i)).a == 2) {
            hx9 hx9Var = ((fx9) arrayList.get(i)).c;
            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(saveToGallerySettingsActivity.getParentActivity(), null);
            c8 c = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 2131232121, rf6.M0(2131751203, null), false, null);
            c8 c2 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 2131232123, rf6.M0(2131751465, null), false, null);
            int i2 = ave.j7;
            c2.d(ave.v0(null, i2, false), ave.v0(null, i2, false));
            o8 N = sk.N(saveToGallerySettingsActivity, actionBarPopupWindow$ActionBarPopupWindowLayout, view, f, f2);
            actionBarPopupWindow$ActionBarPopupWindowLayout.setParentWindow(N);
            c.setOnClickListener(new ag(saveToGallerySettingsActivity, N, i, (byte) 14));
            c2.setOnClickListener(new v05(saveToGallerySettingsActivity, N, hx9Var, (byte) 19));
            return true;
        }
        return false;
    }
}

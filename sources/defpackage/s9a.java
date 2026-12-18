package defpackage;

import android.os.Bundle;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.SaveToGallerySettingsActivity;
public final class s9a implements qm9, sm9, vo3 {
    public final SaveToGallerySettingsActivity a;

    public s9a(SaveToGallerySettingsActivity saveToGallerySettingsActivity) {
        this.a = saveToGallerySettingsActivity;
    }

    @Override
    public final boolean I() {
        return false;
    }

    @Override
    public final boolean J(View view) {
        return false;
    }

    @Override
    public final void f(float f, float f2, int i, View view) {
        SaveToGallerySettingsActivity saveToGallerySettingsActivity = this.a;
        ArrayList arrayList = saveToGallerySettingsActivity.s;
        if (i == saveToGallerySettingsActivity.e) {
            x9a j0 = saveToGallerySettingsActivity.j0();
            j0.a = !j0.a;
            saveToGallerySettingsActivity.k0();
            saveToGallerySettingsActivity.l0();
        } else if (i == saveToGallerySettingsActivity.f) {
            x9a j02 = saveToGallerySettingsActivity.j0();
            j02.b = !j02.b;
            saveToGallerySettingsActivity.k0();
            saveToGallerySettingsActivity.l0();
        } else if (((u9a) arrayList.get(i)).a == 1) {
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
            bp3 bp3Var = new bp3(bundle);
            bp3Var.H2 = new s9a(saveToGallerySettingsActivity);
            saveToGallerySettingsActivity.presentFragment(bp3Var);
        } else if (((u9a) arrayList.get(i)).a == 2) {
            Bundle bundle2 = new Bundle();
            bundle2.putLong("dialog_id", ((u9a) arrayList.get(i)).c.d);
            bundle2.putInt("type", saveToGallerySettingsActivity.a);
            saveToGallerySettingsActivity.presentFragment(new SaveToGallerySettingsActivity(bundle2));
        } else if (((u9a) arrayList.get(i)).a == 4) {
            ee eeVar = ek.L(saveToGallerySettingsActivity.getParentActivity(), on6.M0(2131747519, null), on6.M0(2131747520, null), on6.M0(2131751557, null), new w0a(saveToGallerySettingsActivity, (byte) 11), null).a;
            eeVar.show();
            eeVar.i();
        }
    }

    @Override
    public final boolean t(bp3 bp3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, lic licVar) {
        Bundle bundle = new Bundle();
        bundle.putLong("dialog_id", ((rr7) arrayList.get(0)).a);
        SaveToGallerySettingsActivity saveToGallerySettingsActivity = this.a;
        bundle.putInt("type", saveToGallerySettingsActivity.a);
        saveToGallerySettingsActivity.presentFragment(new SaveToGallerySettingsActivity(bundle), true);
        return true;
    }

    @Override
    public final boolean v(bp3 bp3Var) {
        return false;
    }

    @Override
    public final void e() {
    }

    @Override
    public final void j(float f) {
    }

    @Override
    public final void y(View view, float f, float f2) {
    }

    @Override
    public final boolean mo9f(float f, float f2, int i, View view) {
        SaveToGallerySettingsActivity saveToGallerySettingsActivity = this.a;
        ArrayList arrayList = saveToGallerySettingsActivity.s;
        if (((u9a) arrayList.get(i)).a == 2) {
            w9a w9aVar = ((u9a) arrayList.get(i)).c;
            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(saveToGallerySettingsActivity.getParentActivity(), null);
            c8 c = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 2131232120, on6.M0(2131751239, null), false, null);
            c8 c2 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 2131232122, on6.M0(2131751501, null), false, null);
            int i2 = j6c.j7;
            c2.d(j6c.v0(null, i2, false), j6c.v0(null, i2, false));
            o8 N = ek.N(saveToGallerySettingsActivity, actionBarPopupWindow$ActionBarPopupWindowLayout, view, f, f2);
            actionBarPopupWindow$ActionBarPopupWindowLayout.setParentWindow(N);
            c.setOnClickListener(new ve(saveToGallerySettingsActivity, N, i, (byte) 14));
            c2.setOnClickListener(new i65(saveToGallerySettingsActivity, N, w9aVar, (byte) 19));
            return true;
        }
        return false;
    }
}

package defpackage;

import android.os.Bundle;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.SaveToGallerySettingsActivity;
public final class gaa implements jn9, ln9, yp3 {
    public final SaveToGallerySettingsActivity a;

    public gaa(SaveToGallerySettingsActivity saveToGallerySettingsActivity) {
        this.a = saveToGallerySettingsActivity;
    }

    @Override
    public final boolean G(View view) {
        return false;
    }

    @Override
    public final boolean J() {
        return false;
    }

    @Override
    public final void f(float f, float f2, int i, View view) {
        SaveToGallerySettingsActivity saveToGallerySettingsActivity = this.a;
        ArrayList arrayList = saveToGallerySettingsActivity.s;
        if (i == saveToGallerySettingsActivity.e) {
            laa j0 = saveToGallerySettingsActivity.j0();
            j0.a = !j0.a;
            saveToGallerySettingsActivity.k0();
            saveToGallerySettingsActivity.l0();
        } else if (i == saveToGallerySettingsActivity.f) {
            laa j02 = saveToGallerySettingsActivity.j0();
            j02.b = !j02.b;
            saveToGallerySettingsActivity.k0();
            saveToGallerySettingsActivity.l0();
        } else if (((iaa) arrayList.get(i)).a == 1) {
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
            eq3 eq3Var = new eq3(bundle);
            eq3Var.H2 = new gaa(saveToGallerySettingsActivity);
            saveToGallerySettingsActivity.presentFragment(eq3Var);
        } else if (((iaa) arrayList.get(i)).a == 2) {
            Bundle bundle2 = new Bundle();
            bundle2.putLong("dialog_id", ((iaa) arrayList.get(i)).c.d);
            bundle2.putInt("type", saveToGallerySettingsActivity.a);
            saveToGallerySettingsActivity.presentFragment(new SaveToGallerySettingsActivity(bundle2));
        } else if (((iaa) arrayList.get(i)).a == 4) {
            ef efVar = el.L(saveToGallerySettingsActivity.getParentActivity(), uo6.M0(2131747478, null), uo6.M0(2131747479, null), uo6.M0(2131751521, null), new ov9(saveToGallerySettingsActivity, (byte) 18), null).a;
            efVar.show();
            efVar.i();
        }
    }

    @Override
    public final boolean t(eq3 eq3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, gjc gjcVar) {
        Bundle bundle = new Bundle();
        bundle.putLong("dialog_id", ((ps7) arrayList.get(0)).a);
        SaveToGallerySettingsActivity saveToGallerySettingsActivity = this.a;
        bundle.putInt("type", saveToGallerySettingsActivity.a);
        saveToGallerySettingsActivity.presentFragment(new SaveToGallerySettingsActivity(bundle), true);
        return true;
    }

    @Override
    public final boolean v(eq3 eq3Var) {
        return false;
    }

    @Override
    public final void e() {
    }

    @Override
    public final void j(float f) {
    }

    @Override
    public final void x(View view, float f, float f2) {
    }

    @Override
    public final boolean mo10f(float f, float f2, int i, View view) {
        SaveToGallerySettingsActivity saveToGallerySettingsActivity = this.a;
        ArrayList arrayList = saveToGallerySettingsActivity.s;
        if (((iaa) arrayList.get(i)).a == 2) {
            kaa kaaVar = ((iaa) arrayList.get(i)).c;
            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(saveToGallerySettingsActivity.getParentActivity(), null);
            c8 c = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 2131232121, uo6.M0(2131751203, null), false, null);
            c8 c2 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 2131232123, uo6.M0(2131751465, null), false, null);
            int i2 = d7c.j7;
            c2.d(d7c.v0(null, i2, false), d7c.v0(null, i2, false));
            o8 N = el.N(saveToGallerySettingsActivity, actionBarPopupWindow$ActionBarPopupWindowLayout, view, f, f2);
            actionBarPopupWindow$ActionBarPopupWindowLayout.setParentWindow(N);
            c.setOnClickListener(new wf(saveToGallerySettingsActivity, N, i, (byte) 14));
            c2.setOnClickListener(new o75(saveToGallerySettingsActivity, N, kaaVar, (byte) 19));
            return true;
        }
        return false;
    }
}

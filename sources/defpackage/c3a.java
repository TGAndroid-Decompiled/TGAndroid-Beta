package defpackage;

import android.os.Bundle;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.SaveToGallerySettingsActivity;
public final class c3a implements rg9, tg9, um3 {
    public final SaveToGallerySettingsActivity a;

    public c3a(SaveToGallerySettingsActivity saveToGallerySettingsActivity) {
        this.a = saveToGallerySettingsActivity;
    }

    @Override
    public final boolean K() {
        return false;
    }

    @Override
    public final void e(float f, float f2, int i, View view) {
        SaveToGallerySettingsActivity saveToGallerySettingsActivity = this.a;
        ArrayList arrayList = saveToGallerySettingsActivity.s;
        if (i == saveToGallerySettingsActivity.e) {
            g3a k0 = saveToGallerySettingsActivity.k0();
            k0.a = !k0.a;
            saveToGallerySettingsActivity.l0();
            saveToGallerySettingsActivity.m0();
        } else if (i == saveToGallerySettingsActivity.f) {
            g3a k02 = saveToGallerySettingsActivity.k0();
            k02.b = !k02.b;
            saveToGallerySettingsActivity.l0();
            saveToGallerySettingsActivity.m0();
        } else if (((d3a) arrayList.get(i)).a == 1) {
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
            an3 an3Var = new an3(bundle);
            an3Var.H2 = new c3a(saveToGallerySettingsActivity);
            saveToGallerySettingsActivity.presentFragment(an3Var);
        } else if (((d3a) arrayList.get(i)).a == 2) {
            Bundle bundle2 = new Bundle();
            bundle2.putLong("dialog_id", ((d3a) arrayList.get(i)).c.d);
            bundle2.putInt("type", saveToGallerySettingsActivity.a);
            saveToGallerySettingsActivity.presentFragment(new SaveToGallerySettingsActivity(bundle2));
        } else if (((d3a) arrayList.get(i)).a == 4) {
            ze zeVar = qk.L(saveToGallerySettingsActivity.getParentActivity(), fj6.M0(2131747445, null), fj6.M0(2131747446, null), fj6.M0(2131751521, null), new um9(saveToGallerySettingsActivity, (byte) 21), null).a;
            zeVar.show();
            zeVar.i();
        }
    }

    @Override
    public final boolean t(an3 an3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, xxe xxeVar) {
        Bundle bundle = new Bundle();
        bundle.putLong("dialog_id", ((bn7) arrayList.get(0)).a);
        SaveToGallerySettingsActivity saveToGallerySettingsActivity = this.a;
        bundle.putInt("type", saveToGallerySettingsActivity.a);
        saveToGallerySettingsActivity.presentFragment(new SaveToGallerySettingsActivity(bundle), true);
        return true;
    }

    @Override
    public final boolean w(an3 an3Var) {
        return false;
    }

    @Override
    public final boolean z(View view) {
        return false;
    }

    @Override
    public final void j() {
    }

    @Override
    public final void p(float f) {
    }

    @Override
    public final void r(View view, float f, float f2) {
    }

    @Override
    public final boolean mo5e(float f, float f2, int i, View view) {
        SaveToGallerySettingsActivity saveToGallerySettingsActivity = this.a;
        ArrayList arrayList = saveToGallerySettingsActivity.s;
        if (((d3a) arrayList.get(i)).a == 2) {
            f3a f3aVar = ((d3a) arrayList.get(i)).c;
            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(saveToGallerySettingsActivity.getParentActivity(), null);
            a8 c = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 2131232121, fj6.M0(2131751203, null), false, null);
            a8 c2 = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 2131232123, fj6.M0(2131751465, null), false, null);
            int i2 = yle.j7;
            c2.d(yle.v0(null, i2, false), yle.v0(null, i2, false));
            m8 N = qk.N(saveToGallerySettingsActivity, actionBarPopupWindow$ActionBarPopupWindowLayout, view, f, f2);
            actionBarPopupWindow$ActionBarPopupWindowLayout.setParentWindow(N);
            c.setOnClickListener(new yf(saveToGallerySettingsActivity, N, i, (byte) 14));
            c2.setOnClickListener(new l35(saveToGallerySettingsActivity, N, f3aVar, (byte) 19));
            return true;
        }
        return false;
    }
}

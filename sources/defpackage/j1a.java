package defpackage;

import android.os.Bundle;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.SaveToGallerySettingsActivity;
public final class j1a implements ze9, bf9, tm3 {
    public final SaveToGallerySettingsActivity a;

    public j1a(SaveToGallerySettingsActivity saveToGallerySettingsActivity) {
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
            n1a k0 = saveToGallerySettingsActivity.k0();
            k0.a = !k0.a;
            saveToGallerySettingsActivity.l0();
            saveToGallerySettingsActivity.m0();
        } else if (i == saveToGallerySettingsActivity.f) {
            n1a k02 = saveToGallerySettingsActivity.k0();
            k02.b = !k02.b;
            saveToGallerySettingsActivity.l0();
            saveToGallerySettingsActivity.m0();
        } else if (((k1a) arrayList.get(i)).a == 1) {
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
            zm3 zm3Var = new zm3(bundle);
            zm3Var.H2 = new j1a(saveToGallerySettingsActivity);
            saveToGallerySettingsActivity.presentFragment(zm3Var);
        } else if (((k1a) arrayList.get(i)).a == 2) {
            Bundle bundle2 = new Bundle();
            bundle2.putLong("dialog_id", ((k1a) arrayList.get(i)).c.d);
            bundle2.putInt("type", saveToGallerySettingsActivity.a);
            saveToGallerySettingsActivity.presentFragment(new SaveToGallerySettingsActivity(bundle2));
        } else if (((k1a) arrayList.get(i)).a == 4) {
            ze zeVar = qk.L(saveToGallerySettingsActivity.getParentActivity(), ki6.M0(2131747478, null), ki6.M0(2131747479, null), ki6.M0(2131751521, null), new vm9(saveToGallerySettingsActivity, (byte) 19), null).a;
            zeVar.show();
            zeVar.i();
        }
    }

    @Override
    public final boolean t(zm3 zm3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, uue uueVar) {
        Bundle bundle = new Bundle();
        bundle.putLong("dialog_id", ((wl7) arrayList.get(0)).a);
        SaveToGallerySettingsActivity saveToGallerySettingsActivity = this.a;
        bundle.putInt("type", saveToGallerySettingsActivity.a);
        saveToGallerySettingsActivity.presentFragment(new SaveToGallerySettingsActivity(bundle), true);
        return true;
    }

    @Override
    public final boolean w(zm3 zm3Var) {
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
    public final boolean mo11e(float f, float f2, int i, View view) {
        SaveToGallerySettingsActivity saveToGallerySettingsActivity = this.a;
        ArrayList arrayList = saveToGallerySettingsActivity.s;
        if (((k1a) arrayList.get(i)).a == 2) {
            m1a m1aVar = ((k1a) arrayList.get(i)).c;
            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(saveToGallerySettingsActivity.getParentActivity(), null);
            a8 c = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 2131232121, ki6.M0(2131751203, null), false, null);
            a8 c2 = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 2131232123, ki6.M0(2131751465, null), false, null);
            int i2 = aje.j7;
            c2.d(aje.v0(null, i2, false), aje.v0(null, i2, false));
            m8 N = qk.N(saveToGallerySettingsActivity, actionBarPopupWindow$ActionBarPopupWindowLayout, view, f, f2);
            actionBarPopupWindow$ActionBarPopupWindowLayout.setParentWindow(N);
            c.setOnClickListener(new yf(saveToGallerySettingsActivity, N, i, (byte) 14));
            c2.setOnClickListener(new k35(saveToGallerySettingsActivity, N, m1aVar, (byte) 19));
            return true;
        }
        return false;
    }
}

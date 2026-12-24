package defpackage;

import android.os.Bundle;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.SaveToGallerySettingsActivity;
public final class gba implements jo9, lo9, aq3 {
    public final SaveToGallerySettingsActivity a;

    public gba(SaveToGallerySettingsActivity saveToGallerySettingsActivity) {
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
            lba j0 = saveToGallerySettingsActivity.j0();
            j0.a = !j0.a;
            saveToGallerySettingsActivity.k0();
            saveToGallerySettingsActivity.l0();
        } else if (i == saveToGallerySettingsActivity.f) {
            lba j02 = saveToGallerySettingsActivity.j0();
            j02.b = !j02.b;
            saveToGallerySettingsActivity.k0();
            saveToGallerySettingsActivity.l0();
        } else if (((iba) arrayList.get(i)).a == 1) {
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
            gq3 gq3Var = new gq3(bundle);
            gq3Var.H2 = new gba(saveToGallerySettingsActivity);
            saveToGallerySettingsActivity.presentFragment(gq3Var);
        } else if (((iba) arrayList.get(i)).a == 2) {
            Bundle bundle2 = new Bundle();
            bundle2.putLong("dialog_id", ((iba) arrayList.get(i)).c.d);
            bundle2.putInt("type", saveToGallerySettingsActivity.a);
            saveToGallerySettingsActivity.presentFragment(new SaveToGallerySettingsActivity(bundle2));
        } else if (((iba) arrayList.get(i)).a == 4) {
            ef efVar = el.L(saveToGallerySettingsActivity.getParentActivity(), xo6.M0(2131747475, null), xo6.M0(2131747476, null), xo6.M0(2131751521, null), new hy9(saveToGallerySettingsActivity, (byte) 16), null).a;
            efVar.show();
            efVar.i();
        }
    }

    @Override
    public final boolean t(gq3 gq3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, qkc qkcVar) {
        Bundle bundle = new Bundle();
        bundle.putLong("dialog_id", ((dt7) arrayList.get(0)).a);
        SaveToGallerySettingsActivity saveToGallerySettingsActivity = this.a;
        bundle.putInt("type", saveToGallerySettingsActivity.a);
        saveToGallerySettingsActivity.presentFragment(new SaveToGallerySettingsActivity(bundle), true);
        return true;
    }

    @Override
    public final boolean v(gq3 gq3Var) {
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
    public final boolean mo4f(float f, float f2, int i, View view) {
        SaveToGallerySettingsActivity saveToGallerySettingsActivity = this.a;
        ArrayList arrayList = saveToGallerySettingsActivity.s;
        if (((iba) arrayList.get(i)).a == 2) {
            kba kbaVar = ((iba) arrayList.get(i)).c;
            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(saveToGallerySettingsActivity.getParentActivity(), null);
            c8 c = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 2131232121, xo6.M0(2131751203, null), false, null);
            c8 c2 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 2131232123, xo6.M0(2131751465, null), false, null);
            int i2 = l8c.j7;
            c2.d(l8c.v0(null, i2, false), l8c.v0(null, i2, false));
            o8 N = el.N(saveToGallerySettingsActivity, actionBarPopupWindow$ActionBarPopupWindowLayout, view, f, f2);
            actionBarPopupWindow$ActionBarPopupWindowLayout.setParentWindow(N);
            c.setOnClickListener(new wf(saveToGallerySettingsActivity, N, i, (byte) 14));
            c2.setOnClickListener(new r75(saveToGallerySettingsActivity, N, kbaVar, (byte) 19));
            return true;
        }
        return false;
    }
}

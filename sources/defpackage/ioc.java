package defpackage;

import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.WeakHashMap;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public abstract class ioc extends e {
    public final SparseArray a;
    public z56 b;
    public hoc c;
    public int d;
    public float e;
    public boolean f;
    public boolean h;
    public String n;
    public int r;
    public Runnable s;

    public ioc() {
        super(null);
        this.a = new SparseArray();
        this.d = -1;
        this.e = 0.0f;
    }

    public final void Z() {
        float f;
        boolean z;
        float f2;
        SparseArray sparseArray = this.a;
        int size = sparseArray.size();
        for (int i = 0; i < size; i++) {
            goc gocVar = (goc) sparseArray.valueAt(i);
            int keyAt = sparseArray.keyAt(i);
            if (gocVar != null) {
                e eVar = gocVar.a;
                if (eVar.fragmentView != null) {
                    float o = this.c.o(keyAt);
                    boolean z2 = this.f;
                    if (z2) {
                        f = this.e;
                    } else {
                        f = 0.0f;
                    }
                    boolean z3 = this.h;
                    if (gocVar.g <= 0.0f && o > 0.0f && z2) {
                        ((dn6) eVar).H();
                    }
                    gocVar.g = o;
                    float f3 = gocVar.f;
                    float f4 = f * o;
                    gocVar.f = f4;
                    boolean z4 = true;
                    if (f4 > f3) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (!gocVar.d && o > 0.0f && z2 && eVar.fragmentView != null) {
                        eVar.onResume();
                        gocVar.d = true;
                    }
                    if (!gocVar.e && ((f3 == 0.0f || f3 == 1.0f) && f3 != f4 && Math.abs(f3 - f4) != 1.0f)) {
                        eVar.onTransitionAnimationStart(z, false);
                        gocVar.e = true;
                    }
                    if (gocVar.e && f3 != f4) {
                        if (z) {
                            f2 = f4;
                        } else {
                            f2 = 1.0f - f4;
                        }
                        eVar.onTransitionAnimationProgress(z, f2);
                    }
                    if (gocVar.e && (f4 == 0.0f || f4 == 1.0f)) {
                        eVar.onTransitionAnimationEnd(z, false);
                        gocVar.e = false;
                    }
                    boolean z5 = gocVar.c;
                    if (!z5 && f4 >= 1.0f) {
                        eVar.onBecomeFullyVisible();
                        gocVar.c = true;
                    } else {
                        z4 = z5;
                    }
                    if (z4 && ((f4 == 0.0f && !z3) || o == 0.0f)) {
                        eVar.onBecomeFullyHidden();
                        gocVar.c = false;
                    }
                    if (gocVar.d && ((f4 == 0.0f && !z2) || o == 0.0f)) {
                        eVar.onPause();
                        gocVar.d = false;
                    }
                }
            }
        }
    }

    public abstract e a0(int i);

    @Override
    public void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        SparseArray sparseArray = this.a;
        int size = sparseArray.size();
        for (int i = 0; i < size; i++) {
            goc gocVar = (goc) sparseArray.valueAt(i);
            if (gocVar != null) {
                e eVar = gocVar.a;
                if (eVar.fragmentView != null) {
                    eVar.addThemeColorKeys(hashSet);
                }
            }
        }
    }

    public final void b0(int i) {
        SparseArray sparseArray = this.a;
        goc gocVar = (goc) sparseArray.get(i);
        if (gocVar != null) {
            e eVar = gocVar.a;
            if (gocVar.c) {
                eVar.onBecomeFullyHidden();
            }
            if (gocVar.d) {
                eVar.onPause();
            }
            eVar.onFragmentDestroy();
            eVar.setParentLayout(null);
        }
        sparseArray.remove(i);
    }

    public final e c0() {
        hoc hocVar = this.c;
        if (hocVar == null) {
            return null;
        }
        goc gocVar = (goc) this.a.get(hocVar.getCurrentPosition());
        if (gocVar == null) {
            return null;
        }
        return gocVar.a;
    }

    @Override
    public final void clearViews() {
        hoc hocVar = this.c;
        if (hocVar != null) {
            this.d = hocVar.getCurrentPosition();
        }
        SparseArray sparseArray = this.a;
        int size = sparseArray.size();
        for (int i = 0; i < size; i++) {
            goc gocVar = (goc) sparseArray.valueAt(i);
            if (gocVar != null) {
                e eVar = gocVar.a;
                if (gocVar.d) {
                    eVar.onPause();
                    gocVar.d = false;
                }
                eVar.clearViews();
            }
        }
        super.clearViews();
    }

    @Override
    public final a createActionBar(Context context) {
        return null;
    }

    @Override
    public View createView(Context context) {
        this.hasOwnBackground = true;
        en6 en6Var = (en6) this;
        this.b = new z56((byte) 2, context, en6Var);
        hoc hocVar = new hoc(this, context);
        this.c = hocVar;
        int i = this.d;
        int i2 = i;
        if (i == -1) {
            ?? r2 = en6Var.w;
            this.d = r2;
            i2 = r2;
        }
        hocVar.setPosition(i2);
        this.c.setAdapter(new yn0((byte) 10, context, this));
        this.b.addView(this.c, sye.c(-1.0f, -1));
        z56 z56Var = this.b;
        this.fragmentView = z56Var;
        dzb dzbVar = new dzb(this, (byte) 13);
        WeakHashMap weakHashMap = jnc.a;
        bnc.i(z56Var, dzbVar);
        return this.fragmentView;
    }

    @Override
    public final boolean drawEdgeNavigationBar() {
        return false;
    }

    @Override
    public ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        SparseArray sparseArray = this.a;
        int size = sparseArray.size();
        for (int i = 0; i < size; i++) {
            goc gocVar = (goc) sparseArray.valueAt(i);
            if (gocVar != null) {
                e eVar = gocVar.a;
                if (eVar.fragmentView != null) {
                    arrayList.addAll(eVar.getThemeDescriptions());
                }
            }
        }
        return arrayList;
    }

    @Override
    public final boolean isLightStatusBar() {
        e c0 = c0();
        if (c0 != null && c0.fragmentView != null) {
            return c0.isLightStatusBar();
        }
        return super.isLightStatusBar();
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public boolean onBackPressed(boolean z) {
        ara araVar;
        if (hasShownSheet()) {
            if (z) {
                closeSheet();
                return false;
            }
        } else {
            e c0 = c0();
            if (c0 != null) {
                araVar = c0.getSimpleActionBar();
            } else {
                araVar = null;
            }
            if (araVar != null && (araVar.f0 != null || (!araVar.O && araVar.N))) {
                if (z) {
                    araVar.S();
                    return false;
                }
            } else if (c0 == null || c0.onBackPressed(z)) {
                return super.onBackPressed(z);
            }
        }
        return false;
    }

    @Override
    public final void onBecomeFullyHidden() {
        super.onBecomeFullyHidden();
        this.e = 0.0f;
        this.h = false;
        Z();
    }

    @Override
    public final void onBecomeFullyVisible() {
        super.onBecomeFullyVisible();
        this.e = 1.0f;
        this.h = true;
        Z();
        checkSystemBarColors();
    }

    @Override
    public void onFragmentDestroy() {
        super.onFragmentDestroy();
        SparseArray sparseArray = this.a;
        int size = sparseArray.size();
        for (int i = 0; i < size; i++) {
            goc gocVar = (goc) sparseArray.valueAt(i);
            boolean z = gocVar.b;
            e eVar = gocVar.a;
            if (z) {
                eVar.onFragmentDestroy();
                eVar.setParentLayout(null);
            }
        }
        sparseArray.clear();
    }

    @Override
    public void onPause() {
        super.onPause();
        this.f = false;
        Z();
    }

    @Override
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        e c0 = c0();
        if (c0 != null) {
            c0.onRequestPermissionsResultFragment(i, strArr, iArr);
        }
    }

    @Override
    public void onResume() {
        super.onResume();
        this.f = true;
        checkSystemBarColors();
        Z();
    }

    @Override
    public void onThemeColorsChanged() {
        super.onThemeColorsChanged();
        SparseArray sparseArray = this.a;
        int size = sparseArray.size();
        for (int i = 0; i < size; i++) {
            goc gocVar = (goc) sparseArray.valueAt(i);
            if (gocVar != null) {
                e eVar = gocVar.a;
                if (eVar.fragmentView != null) {
                    try {
                        eVar.onThemeColorsChanged();
                    } catch (Exception e) {
                        ue4.g(e, true);
                    }
                }
            }
        }
    }

    @Override
    public final void onTransitionAnimationProgress(boolean z, float f) {
        super.onTransitionAnimationProgress(z, f);
        if (!z) {
            f = 1.0f - f;
        }
        this.e = f;
        Z();
    }

    @Override
    public final void setTitleOverlayText(String str, int i, Runnable runnable) {
        super.setTitleOverlayText(str, i, runnable);
        this.n = str;
        this.r = i;
        this.s = runnable;
        SparseArray sparseArray = this.a;
        int size = sparseArray.size();
        for (int i2 = 0; i2 < size; i2++) {
            goc gocVar = (goc) sparseArray.valueAt(i2);
            if (gocVar != null) {
                gocVar.a.setTitleOverlayText(str, i, runnable);
            }
        }
    }

    @Override
    public final void setTitleOverlayTextIfActionBarAttached(String str, int i, Runnable runnable) {
        setTitleOverlayText(str, i, runnable);
    }
}

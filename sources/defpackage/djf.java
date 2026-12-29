package defpackage;

import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.WeakHashMap;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public abstract class djf extends e {
    public final SparseArray a;
    public tx5 b;
    public cjf c;
    public int d;
    public float e;
    public boolean f;
    public boolean h;
    public String n;
    public int r;
    public Runnable s;

    public djf() {
        super(null);
        this.a = new SparseArray();
        this.d = -1;
        this.e = 0.0f;
    }

    @Override
    public void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        SparseArray sparseArray = this.a;
        int size = sparseArray.size();
        for (int i = 0; i < size; i++) {
            bjf bjfVar = (bjf) sparseArray.valueAt(i);
            if (bjfVar != null) {
                e eVar = bjfVar.a;
                if (eVar.fragmentView != null) {
                    eVar.addThemeColorKeys(hashSet);
                }
            }
        }
    }

    @Override
    public final void clearViews() {
        cjf cjfVar = this.c;
        if (cjfVar != null) {
            this.d = cjfVar.getCurrentPosition();
        }
        SparseArray sparseArray = this.a;
        int size = sparseArray.size();
        for (int i = 0; i < size; i++) {
            bjf bjfVar = (bjf) sparseArray.valueAt(i);
            if (bjfVar != null) {
                e eVar = bjfVar.a;
                if (bjfVar.d) {
                    eVar.onPause();
                    bjfVar.d = false;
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
        yq6 yq6Var = (yq6) this;
        this.b = new tx5((byte) 5, context, yq6Var);
        cjf cjfVar = new cjf(this, context);
        this.c = cjfVar;
        int i = this.d;
        int i2 = i;
        if (i == -1) {
            ?? r3 = yq6Var.w;
            this.d = r3;
            i2 = r3;
        }
        cjfVar.setPosition(i2);
        this.c.setAdapter(new ap0((byte) 11, context, this));
        this.b.addView(this.c, euh.c(-1.0f, -1));
        tx5 tx5Var = this.b;
        this.fragmentView = tx5Var;
        nhf nhfVar = new nhf(this, (byte) 1);
        WeakHashMap weakHashMap = cif.a;
        uhf.i(tx5Var, nhfVar);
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
            bjf bjfVar = (bjf) sparseArray.valueAt(i);
            if (bjfVar != null) {
                e eVar = bjfVar.a;
                if (eVar.fragmentView != null) {
                    arrayList.addAll(eVar.getThemeDescriptions());
                }
            }
        }
        return arrayList;
    }

    public final void h0() {
        float f;
        boolean z;
        float f2;
        SparseArray sparseArray = this.a;
        int size = sparseArray.size();
        for (int i = 0; i < size; i++) {
            bjf bjfVar = (bjf) sparseArray.valueAt(i);
            int keyAt = sparseArray.keyAt(i);
            if (bjfVar != null) {
                e eVar = bjfVar.a;
                if (eVar.fragmentView != null) {
                    float p = this.c.p(keyAt);
                    boolean z2 = this.f;
                    if (z2) {
                        f = this.e;
                    } else {
                        f = 0.0f;
                    }
                    boolean z3 = this.h;
                    if (bjfVar.g <= 0.0f && p > 0.0f && z2) {
                        ((xq6) eVar).L();
                    }
                    bjfVar.g = p;
                    float f3 = bjfVar.f;
                    float f4 = f * p;
                    bjfVar.f = f4;
                    boolean z4 = true;
                    if (f4 > f3) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (!bjfVar.d && p > 0.0f && z2 && eVar.fragmentView != null) {
                        eVar.onResume();
                        bjfVar.d = true;
                    }
                    if (!bjfVar.e && ((f3 == 0.0f || f3 == 1.0f) && f3 != f4 && Math.abs(f3 - f4) != 1.0f)) {
                        eVar.onTransitionAnimationStart(z, false);
                        bjfVar.e = true;
                    }
                    if (bjfVar.e && f3 != f4) {
                        if (z) {
                            f2 = f4;
                        } else {
                            f2 = 1.0f - f4;
                        }
                        eVar.onTransitionAnimationProgress(z, f2);
                    }
                    if (bjfVar.e && (f4 == 0.0f || f4 == 1.0f)) {
                        eVar.onTransitionAnimationEnd(z, false);
                        bjfVar.e = false;
                    }
                    boolean z5 = bjfVar.c;
                    if (!z5 && f4 >= 1.0f) {
                        eVar.onBecomeFullyVisible();
                        bjfVar.c = true;
                    } else {
                        z4 = z5;
                    }
                    if (z4 && ((f4 == 0.0f && !z3) || p == 0.0f)) {
                        eVar.onBecomeFullyHidden();
                        bjfVar.c = false;
                    }
                    if (bjfVar.d && ((f4 == 0.0f && !z2) || p == 0.0f)) {
                        eVar.onPause();
                        bjfVar.d = false;
                    }
                }
            }
        }
    }

    public abstract e i0(int i);

    @Override
    public final boolean isLightStatusBar() {
        e k0 = k0();
        if (k0 != null && k0.fragmentView != null) {
            return k0.isLightStatusBar();
        }
        return super.isLightStatusBar();
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0(int i) {
        SparseArray sparseArray = this.a;
        bjf bjfVar = (bjf) sparseArray.get(i);
        if (bjfVar != null) {
            e eVar = bjfVar.a;
            if (bjfVar.c) {
                eVar.onBecomeFullyHidden();
            }
            if (bjfVar.d) {
                eVar.onPause();
            }
            eVar.onFragmentDestroy();
            eVar.setParentLayout(null);
        }
        sparseArray.remove(i);
    }

    public final e k0() {
        cjf cjfVar = this.c;
        if (cjfVar == null) {
            return null;
        }
        bjf bjfVar = (bjf) this.a.get(cjfVar.getCurrentPosition());
        if (bjfVar == null) {
            return null;
        }
        return bjfVar.a;
    }

    @Override
    public boolean onBackPressed(boolean z) {
        gva gvaVar;
        if (hasShownSheet()) {
            if (z) {
                closeSheet();
                return false;
            }
        } else {
            e k0 = k0();
            if (k0 != null) {
                gvaVar = k0.getSimpleActionBar();
            } else {
                gvaVar = null;
            }
            if (gvaVar != null && (gvaVar.i0 != null || (!gvaVar.R && gvaVar.Q))) {
                if (z) {
                    gvaVar.S();
                    return false;
                }
            } else if (k0 == null || k0.onBackPressed(z)) {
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
        h0();
    }

    @Override
    public final void onBecomeFullyVisible() {
        super.onBecomeFullyVisible();
        this.e = 1.0f;
        this.h = true;
        h0();
        checkSystemBarColors();
    }

    @Override
    public void onFragmentDestroy() {
        super.onFragmentDestroy();
        SparseArray sparseArray = this.a;
        int size = sparseArray.size();
        for (int i = 0; i < size; i++) {
            bjf bjfVar = (bjf) sparseArray.valueAt(i);
            boolean z = bjfVar.b;
            e eVar = bjfVar.a;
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
        h0();
    }

    @Override
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        e k0 = k0();
        if (k0 != null) {
            k0.onRequestPermissionsResultFragment(i, strArr, iArr);
        }
    }

    @Override
    public void onResume() {
        super.onResume();
        this.f = true;
        checkSystemBarColors();
        h0();
    }

    @Override
    public void onThemeColorsChanged() {
        super.onThemeColorsChanged();
        SparseArray sparseArray = this.a;
        int size = sparseArray.size();
        for (int i = 0; i < size; i++) {
            bjf bjfVar = (bjf) sparseArray.valueAt(i);
            if (bjfVar != null) {
                e eVar = bjfVar.a;
                if (eVar.fragmentView != null) {
                    try {
                        eVar.onThemeColorsChanged();
                    } catch (Exception e) {
                        ug4.g(e, true);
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
        h0();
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
            bjf bjfVar = (bjf) sparseArray.valueAt(i2);
            if (bjfVar != null) {
                bjfVar.a.setTitleOverlayText(str, i, runnable);
            }
        }
    }

    @Override
    public final void setTitleOverlayTextIfActionBarAttached(String str, int i, Runnable runnable) {
        setTitleOverlayText(str, i, runnable);
    }
}

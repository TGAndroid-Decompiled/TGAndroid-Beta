package defpackage;

import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.WeakHashMap;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public abstract class pqc extends e {
    public final SparseArray a;
    public u76 b;
    public oqc c;
    public int d;
    public float e;
    public boolean f;
    public boolean h;
    public String n;
    public int r;
    public Runnable s;

    public pqc() {
        super(null);
        this.a = new SparseArray();
        this.d = -1;
        this.e = 0.0f;
    }

    public final void a0() {
        float f;
        boolean z;
        float f2;
        SparseArray sparseArray = this.a;
        int size = sparseArray.size();
        for (int i = 0; i < size; i++) {
            nqc nqcVar = (nqc) sparseArray.valueAt(i);
            int keyAt = sparseArray.keyAt(i);
            if (nqcVar != null) {
                e eVar = nqcVar.a;
                if (eVar.fragmentView != null) {
                    float n = this.c.n(keyAt);
                    boolean z2 = this.f;
                    if (z2) {
                        f = this.e;
                    } else {
                        f = 0.0f;
                    }
                    boolean z3 = this.h;
                    if (nqcVar.g <= 0.0f && n > 0.0f && z2) {
                        ((ap6) eVar).G();
                    }
                    nqcVar.g = n;
                    float f3 = nqcVar.f;
                    float f4 = f * n;
                    nqcVar.f = f4;
                    boolean z4 = true;
                    if (f4 > f3) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (!nqcVar.d && n > 0.0f && z2 && eVar.fragmentView != null) {
                        eVar.onResume();
                        nqcVar.d = true;
                    }
                    if (!nqcVar.e && ((f3 == 0.0f || f3 == 1.0f) && f3 != f4 && Math.abs(f3 - f4) != 1.0f)) {
                        eVar.onTransitionAnimationStart(z, false);
                        nqcVar.e = true;
                    }
                    if (nqcVar.e && f3 != f4) {
                        if (z) {
                            f2 = f4;
                        } else {
                            f2 = 1.0f - f4;
                        }
                        eVar.onTransitionAnimationProgress(z, f2);
                    }
                    if (nqcVar.e && (f4 == 0.0f || f4 == 1.0f)) {
                        eVar.onTransitionAnimationEnd(z, false);
                        nqcVar.e = false;
                    }
                    boolean z5 = nqcVar.c;
                    if (!z5 && f4 >= 1.0f) {
                        eVar.onBecomeFullyVisible();
                        nqcVar.c = true;
                    } else {
                        z4 = z5;
                    }
                    if (z4 && ((f4 == 0.0f && !z3) || n == 0.0f)) {
                        eVar.onBecomeFullyHidden();
                        nqcVar.c = false;
                    }
                    if (nqcVar.d && ((f4 == 0.0f && !z2) || n == 0.0f)) {
                        eVar.onPause();
                        nqcVar.d = false;
                    }
                }
            }
        }
    }

    @Override
    public void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        SparseArray sparseArray = this.a;
        int size = sparseArray.size();
        for (int i = 0; i < size; i++) {
            nqc nqcVar = (nqc) sparseArray.valueAt(i);
            if (nqcVar != null) {
                e eVar = nqcVar.a;
                if (eVar.fragmentView != null) {
                    eVar.addThemeColorKeys(hashSet);
                }
            }
        }
    }

    public abstract e b0(int i);

    public final void c0(int i) {
        SparseArray sparseArray = this.a;
        nqc nqcVar = (nqc) sparseArray.get(i);
        if (nqcVar != null) {
            e eVar = nqcVar.a;
            if (nqcVar.c) {
                eVar.onBecomeFullyHidden();
            }
            if (nqcVar.d) {
                eVar.onPause();
            }
            eVar.onFragmentDestroy();
            eVar.setParentLayout(null);
        }
        sparseArray.remove(i);
    }

    @Override
    public final void clearViews() {
        oqc oqcVar = this.c;
        if (oqcVar != null) {
            this.d = oqcVar.getCurrentPosition();
        }
        SparseArray sparseArray = this.a;
        int size = sparseArray.size();
        for (int i = 0; i < size; i++) {
            nqc nqcVar = (nqc) sparseArray.valueAt(i);
            if (nqcVar != null) {
                e eVar = nqcVar.a;
                if (nqcVar.d) {
                    eVar.onPause();
                    nqcVar.d = false;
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
        bp6 bp6Var = (bp6) this;
        this.b = new u76((byte) 2, context, bp6Var);
        oqc oqcVar = new oqc(this, context);
        this.c = oqcVar;
        int i = this.d;
        int i2 = i;
        if (i == -1) {
            ?? r2 = bp6Var.w;
            this.d = r2;
            i2 = r2;
        }
        oqcVar.setPosition(i2);
        this.c.setAdapter(new ko0((byte) 10, context, this));
        this.b.addView(this.c, b1f.c(-1.0f, -1));
        u76 u76Var = this.b;
        this.fragmentView = u76Var;
        cyb cybVar = new cyb(this, (byte) 15);
        WeakHashMap weakHashMap = qpc.a;
        ipc.i(u76Var, cybVar);
        return this.fragmentView;
    }

    public final e d0() {
        oqc oqcVar = this.c;
        if (oqcVar == null) {
            return null;
        }
        nqc nqcVar = (nqc) this.a.get(oqcVar.getCurrentPosition());
        if (nqcVar == null) {
            return null;
        }
        return nqcVar.a;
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
            nqc nqcVar = (nqc) sparseArray.valueAt(i);
            if (nqcVar != null) {
                e eVar = nqcVar.a;
                if (eVar.fragmentView != null) {
                    arrayList.addAll(eVar.getThemeDescriptions());
                }
            }
        }
        return arrayList;
    }

    @Override
    public final boolean isLightStatusBar() {
        e d0 = d0();
        if (d0 != null && d0.fragmentView != null) {
            return d0.isLightStatusBar();
        }
        return super.isLightStatusBar();
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public boolean onBackPressed(boolean z) {
        qta qtaVar;
        if (hasShownSheet()) {
            if (z) {
                closeSheet();
                return false;
            }
        } else {
            e d0 = d0();
            if (d0 != null) {
                qtaVar = d0.getSimpleActionBar();
            } else {
                qtaVar = null;
            }
            if (qtaVar != null && (qtaVar.f0 != null || (!qtaVar.O && qtaVar.N))) {
                if (z) {
                    qtaVar.R();
                    return false;
                }
            } else if (d0 == null || d0.onBackPressed(z)) {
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
        a0();
    }

    @Override
    public final void onBecomeFullyVisible() {
        super.onBecomeFullyVisible();
        this.e = 1.0f;
        this.h = true;
        a0();
        checkSystemBarColors();
    }

    @Override
    public void onFragmentDestroy() {
        super.onFragmentDestroy();
        SparseArray sparseArray = this.a;
        int size = sparseArray.size();
        for (int i = 0; i < size; i++) {
            nqc nqcVar = (nqc) sparseArray.valueAt(i);
            boolean z = nqcVar.b;
            e eVar = nqcVar.a;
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
        a0();
    }

    @Override
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        e d0 = d0();
        if (d0 != null) {
            d0.onRequestPermissionsResultFragment(i, strArr, iArr);
        }
    }

    @Override
    public void onResume() {
        super.onResume();
        this.f = true;
        checkSystemBarColors();
        a0();
    }

    @Override
    public void onThemeColorsChanged() {
        super.onThemeColorsChanged();
        SparseArray sparseArray = this.a;
        int size = sparseArray.size();
        for (int i = 0; i < size; i++) {
            nqc nqcVar = (nqc) sparseArray.valueAt(i);
            if (nqcVar != null) {
                e eVar = nqcVar.a;
                if (eVar.fragmentView != null) {
                    try {
                        eVar.onThemeColorsChanged();
                    } catch (Exception e) {
                        lf4.g(e, true);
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
        a0();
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
            nqc nqcVar = (nqc) sparseArray.valueAt(i2);
            if (nqcVar != null) {
                nqcVar.a.setTitleOverlayText(str, i, runnable);
            }
        }
    }

    @Override
    public final void setTitleOverlayTextIfActionBarAttached(String str, int i, Runnable runnable) {
        setTitleOverlayText(str, i, runnable);
    }
}

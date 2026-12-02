package defpackage;

import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.WeakHashMap;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public abstract class joc extends e {
    public final SparseArray a;
    public a66 b;
    public ioc c;
    public int d;
    public float e;
    public boolean f;
    public boolean h;
    public String n;
    public int r;
    public Runnable s;

    public joc() {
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
            hoc hocVar = (hoc) sparseArray.valueAt(i);
            int keyAt = sparseArray.keyAt(i);
            if (hocVar != null) {
                e eVar = hocVar.a;
                if (eVar.fragmentView != null) {
                    float o = this.c.o(keyAt);
                    boolean z2 = this.f;
                    if (z2) {
                        f = this.e;
                    } else {
                        f = 0.0f;
                    }
                    boolean z3 = this.h;
                    if (hocVar.g <= 0.0f && o > 0.0f && z2) {
                        ((en6) eVar).H();
                    }
                    hocVar.g = o;
                    float f3 = hocVar.f;
                    float f4 = f * o;
                    hocVar.f = f4;
                    boolean z4 = true;
                    if (f4 > f3) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (!hocVar.d && o > 0.0f && z2 && eVar.fragmentView != null) {
                        eVar.onResume();
                        hocVar.d = true;
                    }
                    if (!hocVar.e && ((f3 == 0.0f || f3 == 1.0f) && f3 != f4 && Math.abs(f3 - f4) != 1.0f)) {
                        eVar.onTransitionAnimationStart(z, false);
                        hocVar.e = true;
                    }
                    if (hocVar.e && f3 != f4) {
                        if (z) {
                            f2 = f4;
                        } else {
                            f2 = 1.0f - f4;
                        }
                        eVar.onTransitionAnimationProgress(z, f2);
                    }
                    if (hocVar.e && (f4 == 0.0f || f4 == 1.0f)) {
                        eVar.onTransitionAnimationEnd(z, false);
                        hocVar.e = false;
                    }
                    boolean z5 = hocVar.c;
                    if (!z5 && f4 >= 1.0f) {
                        eVar.onBecomeFullyVisible();
                        hocVar.c = true;
                    } else {
                        z4 = z5;
                    }
                    if (z4 && ((f4 == 0.0f && !z3) || o == 0.0f)) {
                        eVar.onBecomeFullyHidden();
                        hocVar.c = false;
                    }
                    if (hocVar.d && ((f4 == 0.0f && !z2) || o == 0.0f)) {
                        eVar.onPause();
                        hocVar.d = false;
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
            hoc hocVar = (hoc) sparseArray.valueAt(i);
            if (hocVar != null) {
                e eVar = hocVar.a;
                if (eVar.fragmentView != null) {
                    eVar.addThemeColorKeys(hashSet);
                }
            }
        }
    }

    public final void b0(int i) {
        SparseArray sparseArray = this.a;
        hoc hocVar = (hoc) sparseArray.get(i);
        if (hocVar != null) {
            e eVar = hocVar.a;
            if (hocVar.c) {
                eVar.onBecomeFullyHidden();
            }
            if (hocVar.d) {
                eVar.onPause();
            }
            eVar.onFragmentDestroy();
            eVar.setParentLayout(null);
        }
        sparseArray.remove(i);
    }

    public final e c0() {
        ioc iocVar = this.c;
        if (iocVar == null) {
            return null;
        }
        hoc hocVar = (hoc) this.a.get(iocVar.getCurrentPosition());
        if (hocVar == null) {
            return null;
        }
        return hocVar.a;
    }

    @Override
    public final void clearViews() {
        ioc iocVar = this.c;
        if (iocVar != null) {
            this.d = iocVar.getCurrentPosition();
        }
        SparseArray sparseArray = this.a;
        int size = sparseArray.size();
        for (int i = 0; i < size; i++) {
            hoc hocVar = (hoc) sparseArray.valueAt(i);
            if (hocVar != null) {
                e eVar = hocVar.a;
                if (hocVar.d) {
                    eVar.onPause();
                    hocVar.d = false;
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
        fn6 fn6Var = (fn6) this;
        this.b = new a66((byte) 2, context, fn6Var);
        ioc iocVar = new ioc(this, context);
        this.c = iocVar;
        int i = this.d;
        int i2 = i;
        if (i == -1) {
            ?? r2 = fn6Var.w;
            this.d = r2;
            i2 = r2;
        }
        iocVar.setPosition(i2);
        this.c.setAdapter(new yn0((byte) 10, context, this));
        this.b.addView(this.c, tye.c(-1.0f, -1));
        a66 a66Var = this.b;
        this.fragmentView = a66Var;
        ezb ezbVar = new ezb(this, (byte) 13);
        WeakHashMap weakHashMap = knc.a;
        cnc.i(a66Var, ezbVar);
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
            hoc hocVar = (hoc) sparseArray.valueAt(i);
            if (hocVar != null) {
                e eVar = hocVar.a;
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
        bra braVar;
        if (hasShownSheet()) {
            if (z) {
                closeSheet();
                return false;
            }
        } else {
            e c0 = c0();
            if (c0 != null) {
                braVar = c0.getSimpleActionBar();
            } else {
                braVar = null;
            }
            if (braVar != null && (braVar.f0 != null || (!braVar.O && braVar.N))) {
                if (z) {
                    braVar.S();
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
            hoc hocVar = (hoc) sparseArray.valueAt(i);
            boolean z = hocVar.b;
            e eVar = hocVar.a;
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
            hoc hocVar = (hoc) sparseArray.valueAt(i);
            if (hocVar != null) {
                e eVar = hocVar.a;
                if (eVar.fragmentView != null) {
                    try {
                        eVar.onThemeColorsChanged();
                    } catch (Exception e) {
                        ve4.g(e, true);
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
            hoc hocVar = (hoc) sparseArray.valueAt(i2);
            if (hocVar != null) {
                hocVar.a.setTitleOverlayText(str, i, runnable);
            }
        }
    }

    @Override
    public final void setTitleOverlayTextIfActionBarAttached(String str, int i, Runnable runnable) {
        setTitleOverlayText(str, i, runnable);
    }
}

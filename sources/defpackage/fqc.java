package defpackage;

import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.WeakHashMap;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public abstract class fqc extends e {
    public final SparseArray a;
    public p66 b;
    public eqc c;
    public int d;
    public float e;
    public boolean f;
    public boolean h;
    public String n;
    public int r;
    public Runnable s;

    public fqc() {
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
            dqc dqcVar = (dqc) sparseArray.valueAt(i);
            int keyAt = sparseArray.keyAt(i);
            if (dqcVar != null) {
                e eVar = dqcVar.a;
                if (eVar.fragmentView != null) {
                    float n = this.c.n(keyAt);
                    boolean z2 = this.f;
                    if (z2) {
                        f = this.e;
                    } else {
                        f = 0.0f;
                    }
                    boolean z3 = this.h;
                    if (dqcVar.g <= 0.0f && n > 0.0f && z2) {
                        ((vn6) eVar).G();
                    }
                    dqcVar.g = n;
                    float f3 = dqcVar.f;
                    float f4 = f * n;
                    dqcVar.f = f4;
                    boolean z4 = true;
                    if (f4 > f3) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (!dqcVar.d && n > 0.0f && z2 && eVar.fragmentView != null) {
                        eVar.onResume();
                        dqcVar.d = true;
                    }
                    if (!dqcVar.e && ((f3 == 0.0f || f3 == 1.0f) && f3 != f4 && Math.abs(f3 - f4) != 1.0f)) {
                        eVar.onTransitionAnimationStart(z, false);
                        dqcVar.e = true;
                    }
                    if (dqcVar.e && f3 != f4) {
                        if (z) {
                            f2 = f4;
                        } else {
                            f2 = 1.0f - f4;
                        }
                        eVar.onTransitionAnimationProgress(z, f2);
                    }
                    if (dqcVar.e && (f4 == 0.0f || f4 == 1.0f)) {
                        eVar.onTransitionAnimationEnd(z, false);
                        dqcVar.e = false;
                    }
                    boolean z5 = dqcVar.c;
                    if (!z5 && f4 >= 1.0f) {
                        eVar.onBecomeFullyVisible();
                        dqcVar.c = true;
                    } else {
                        z4 = z5;
                    }
                    if (z4 && ((f4 == 0.0f && !z3) || n == 0.0f)) {
                        eVar.onBecomeFullyHidden();
                        dqcVar.c = false;
                    }
                    if (dqcVar.d && ((f4 == 0.0f && !z2) || n == 0.0f)) {
                        eVar.onPause();
                        dqcVar.d = false;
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
            dqc dqcVar = (dqc) sparseArray.valueAt(i);
            if (dqcVar != null) {
                e eVar = dqcVar.a;
                if (eVar.fragmentView != null) {
                    eVar.addThemeColorKeys(hashSet);
                }
            }
        }
    }

    public final void b0(int i) {
        SparseArray sparseArray = this.a;
        dqc dqcVar = (dqc) sparseArray.get(i);
        if (dqcVar != null) {
            e eVar = dqcVar.a;
            if (dqcVar.c) {
                eVar.onBecomeFullyHidden();
            }
            if (dqcVar.d) {
                eVar.onPause();
            }
            eVar.onFragmentDestroy();
            eVar.setParentLayout(null);
        }
        sparseArray.remove(i);
    }

    public final e c0() {
        eqc eqcVar = this.c;
        if (eqcVar == null) {
            return null;
        }
        dqc dqcVar = (dqc) this.a.get(eqcVar.getCurrentPosition());
        if (dqcVar == null) {
            return null;
        }
        return dqcVar.a;
    }

    @Override
    public final void clearViews() {
        eqc eqcVar = this.c;
        if (eqcVar != null) {
            this.d = eqcVar.getCurrentPosition();
        }
        SparseArray sparseArray = this.a;
        int size = sparseArray.size();
        for (int i = 0; i < size; i++) {
            dqc dqcVar = (dqc) sparseArray.valueAt(i);
            if (dqcVar != null) {
                e eVar = dqcVar.a;
                if (dqcVar.d) {
                    eVar.onPause();
                    dqcVar.d = false;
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
        wn6 wn6Var = (wn6) this;
        this.b = new p66((byte) 2, context, wn6Var);
        eqc eqcVar = new eqc(this, context);
        this.c = eqcVar;
        int i = this.d;
        int i2 = i;
        if (i == -1) {
            ?? r2 = wn6Var.w;
            this.d = r2;
            i2 = r2;
        }
        eqcVar.setPosition(i2);
        this.c.setAdapter(new eo0((byte) 10, context, this));
        this.b.addView(this.c, n0f.c(-1.0f, -1));
        p66 p66Var = this.b;
        this.fragmentView = p66Var;
        a1c a1cVar = new a1c(this, (byte) 13);
        WeakHashMap weakHashMap = gpc.a;
        yoc.i(p66Var, a1cVar);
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
            dqc dqcVar = (dqc) sparseArray.valueAt(i);
            if (dqcVar != null) {
                e eVar = dqcVar.a;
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
        ata ataVar;
        if (hasShownSheet()) {
            if (z) {
                closeSheet();
                return false;
            }
        } else {
            e c0 = c0();
            if (c0 != null) {
                ataVar = c0.getSimpleActionBar();
            } else {
                ataVar = null;
            }
            if (ataVar != null && (ataVar.f0 != null || (!ataVar.O && ataVar.N))) {
                if (z) {
                    ataVar.R();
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
            dqc dqcVar = (dqc) sparseArray.valueAt(i);
            boolean z = dqcVar.b;
            e eVar = dqcVar.a;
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
            dqc dqcVar = (dqc) sparseArray.valueAt(i);
            if (dqcVar != null) {
                e eVar = dqcVar.a;
                if (eVar.fragmentView != null) {
                    try {
                        eVar.onThemeColorsChanged();
                    } catch (Exception e) {
                        if4.g(e, true);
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
            dqc dqcVar = (dqc) sparseArray.valueAt(i2);
            if (dqcVar != null) {
                dqcVar.a.setTitleOverlayText(str, i, runnable);
            }
        }
    }

    @Override
    public final void setTitleOverlayTextIfActionBarAttached(String str, int i, Runnable runnable) {
        setTitleOverlayText(str, i, runnable);
    }
}

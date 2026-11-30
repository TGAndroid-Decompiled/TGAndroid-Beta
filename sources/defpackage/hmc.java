package defpackage;

import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.WeakHashMap;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public abstract class hmc extends e {
    public final SparseArray a;
    public i46 b;
    public gmc c;
    public int d;
    public float e;
    public boolean f;
    public boolean h;
    public String n;
    public int r;
    public Runnable s;

    public hmc() {
        super(null);
        this.a = new SparseArray();
        this.d = -1;
        this.e = 0.0f;
    }

    public final void Y() {
        float f;
        boolean z;
        float f2;
        SparseArray sparseArray = this.a;
        int size = sparseArray.size();
        for (int i = 0; i < size; i++) {
            fmc fmcVar = (fmc) sparseArray.valueAt(i);
            int keyAt = sparseArray.keyAt(i);
            if (fmcVar != null) {
                e eVar = fmcVar.a;
                if (eVar.fragmentView != null) {
                    float p = this.c.p(keyAt);
                    boolean z2 = this.f;
                    if (z2) {
                        f = this.e;
                    } else {
                        f = 0.0f;
                    }
                    boolean z3 = this.h;
                    float f3 = fmcVar.f;
                    float f4 = f * p;
                    fmcVar.f = f4;
                    boolean z4 = true;
                    if (f4 > f3) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (!fmcVar.d && p > 0.0f && z2 && eVar.fragmentView != null) {
                        eVar.onResume();
                        fmcVar.d = true;
                    }
                    if (!fmcVar.e && ((f3 == 0.0f || f3 == 1.0f) && f3 != f4 && Math.abs(f3 - f4) != 1.0f)) {
                        eVar.onTransitionAnimationStart(z, false);
                        fmcVar.e = true;
                    }
                    if (fmcVar.e && f3 != f4) {
                        if (z) {
                            f2 = f4;
                        } else {
                            f2 = 1.0f - f4;
                        }
                        eVar.onTransitionAnimationProgress(z, f2);
                    }
                    if (fmcVar.e && (f4 == 0.0f || f4 == 1.0f)) {
                        eVar.onTransitionAnimationEnd(z, false);
                        fmcVar.e = false;
                    }
                    boolean z5 = fmcVar.c;
                    if (!z5 && f4 >= 1.0f) {
                        eVar.onBecomeFullyVisible();
                        fmcVar.c = true;
                    } else {
                        z4 = z5;
                    }
                    if (z4 && ((f4 == 0.0f && !z3) || p == 0.0f)) {
                        eVar.onBecomeFullyHidden();
                        fmcVar.c = false;
                    }
                    if (fmcVar.d && ((f4 == 0.0f && !z2) || p == 0.0f)) {
                        eVar.onPause();
                        fmcVar.d = false;
                    }
                }
            }
        }
    }

    public abstract e Z(int i);

    public final void a0(int i) {
        SparseArray sparseArray = this.a;
        fmc fmcVar = (fmc) sparseArray.get(i);
        if (fmcVar != null) {
            e eVar = fmcVar.a;
            if (fmcVar.c) {
                eVar.onBecomeFullyHidden();
            }
            if (fmcVar.d) {
                eVar.onPause();
            }
            eVar.onFragmentDestroy();
            eVar.setParentLayout(null);
        }
        sparseArray.remove(i);
    }

    @Override
    public void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        SparseArray sparseArray = this.a;
        int size = sparseArray.size();
        for (int i = 0; i < size; i++) {
            fmc fmcVar = (fmc) sparseArray.valueAt(i);
            if (fmcVar != null) {
                e eVar = fmcVar.a;
                if (eVar.fragmentView != null) {
                    eVar.addThemeColorKeys(hashSet);
                }
            }
        }
    }

    public final e b0() {
        gmc gmcVar = this.c;
        if (gmcVar == null) {
            return null;
        }
        fmc fmcVar = (fmc) this.a.get(gmcVar.getCurrentPosition());
        if (fmcVar == null) {
            return null;
        }
        return fmcVar.a;
    }

    @Override
    public final void clearViews() {
        gmc gmcVar = this.c;
        if (gmcVar != null) {
            this.d = gmcVar.getCurrentPosition();
        }
        SparseArray sparseArray = this.a;
        int size = sparseArray.size();
        for (int i = 0; i < size; i++) {
            fmc fmcVar = (fmc) sparseArray.valueAt(i);
            if (fmcVar != null) {
                e eVar = fmcVar.a;
                if (fmcVar.d) {
                    eVar.onPause();
                    fmcVar.d = false;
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
        ol6 ol6Var = (ol6) this;
        this.b = new i46((byte) 2, context, ol6Var);
        gmc gmcVar = new gmc(this, context);
        this.c = gmcVar;
        int i = this.d;
        int i2 = i;
        if (i == -1) {
            ?? r2 = ol6Var.w;
            this.d = r2;
            i2 = r2;
        }
        gmcVar.setPosition(i2);
        this.c.setAdapter(new bn0((byte) 10, context, this));
        this.b.addView(this.c, rwe.c(-1.0f, -1));
        i46 i46Var = this.b;
        this.fragmentView = i46Var;
        dxb dxbVar = new dxb(this, (byte) 13);
        WeakHashMap weakHashMap = hlc.a;
        zkc.i(i46Var, dxbVar);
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
            fmc fmcVar = (fmc) sparseArray.valueAt(i);
            if (fmcVar != null) {
                e eVar = fmcVar.a;
                if (eVar.fragmentView != null) {
                    arrayList.addAll(eVar.getThemeDescriptions());
                }
            }
        }
        return arrayList;
    }

    @Override
    public final boolean isLightStatusBar() {
        e b0 = b0();
        if (b0 != null && b0.fragmentView != null) {
            return b0.isLightStatusBar();
        }
        return super.isLightStatusBar();
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public boolean onBackPressed(boolean z) {
        cpa cpaVar;
        if (hasShownSheet()) {
            if (z) {
                closeSheet();
                return false;
            }
        } else {
            e b0 = b0();
            if (b0 != null) {
                cpaVar = b0.getSimpleActionBar();
            } else {
                cpaVar = null;
            }
            if (cpaVar != null && (cpaVar.a0 != null || (!cpaVar.M && cpaVar.L))) {
                if (z) {
                    cpaVar.E();
                    return false;
                }
            } else if (b0 == null || b0.onBackPressed(z)) {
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
        Y();
    }

    @Override
    public final void onBecomeFullyVisible() {
        super.onBecomeFullyVisible();
        this.e = 1.0f;
        this.h = true;
        Y();
        checkSystemBarColors();
    }

    @Override
    public void onFragmentDestroy() {
        super.onFragmentDestroy();
        SparseArray sparseArray = this.a;
        int size = sparseArray.size();
        for (int i = 0; i < size; i++) {
            fmc fmcVar = (fmc) sparseArray.valueAt(i);
            boolean z = fmcVar.b;
            e eVar = fmcVar.a;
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
        Y();
    }

    @Override
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        e b0 = b0();
        if (b0 != null) {
            b0.onRequestPermissionsResultFragment(i, strArr, iArr);
        }
    }

    @Override
    public void onResume() {
        super.onResume();
        this.f = true;
        checkSystemBarColors();
        Y();
    }

    @Override
    public void onThemeColorsChanged() {
        super.onThemeColorsChanged();
        SparseArray sparseArray = this.a;
        int size = sparseArray.size();
        for (int i = 0; i < size; i++) {
            fmc fmcVar = (fmc) sparseArray.valueAt(i);
            if (fmcVar != null) {
                e eVar = fmcVar.a;
                if (eVar.fragmentView != null) {
                    try {
                        eVar.onThemeColorsChanged();
                    } catch (Exception e) {
                        ed4.g(e, true);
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
        Y();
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
            fmc fmcVar = (fmc) sparseArray.valueAt(i2);
            if (fmcVar != null) {
                fmcVar.a.setTitleOverlayText(str, i, runnable);
            }
        }
    }

    @Override
    public final void setTitleOverlayTextIfActionBarAttached(String str, int i, Runnable runnable) {
        setTitleOverlayText(str, i, runnable);
    }
}

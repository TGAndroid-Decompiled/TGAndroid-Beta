package defpackage;

import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.WeakHashMap;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public abstract class b4d extends e {
    public final SparseArray a;
    public ff6 b;
    public a4d c;
    public int d;
    public float e;
    public boolean f;
    public boolean h;
    public String n;
    public int r;
    public Runnable s;

    public b4d() {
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
            z3d z3dVar = (z3d) sparseArray.valueAt(i);
            if (z3dVar != null) {
                e eVar = z3dVar.a;
                if (eVar.fragmentView != null) {
                    eVar.addThemeColorKeys(hashSet);
                }
            }
        }
    }

    @Override
    public final void clearViews() {
        a4d a4dVar = this.c;
        if (a4dVar != null) {
            this.d = a4dVar.getCurrentPosition();
        }
        SparseArray sparseArray = this.a;
        int size = sparseArray.size();
        for (int i = 0; i < size; i++) {
            z3d z3dVar = (z3d) sparseArray.valueAt(i);
            if (z3dVar != null) {
                e eVar = z3dVar.a;
                if (z3dVar.d) {
                    eVar.onPause();
                    z3dVar.d = false;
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
        pw6 pw6Var = (pw6) this;
        this.b = new ff6((byte) 2, context, pw6Var);
        a4d a4dVar = new a4d(this, context);
        this.c = a4dVar;
        int i = this.d;
        int i2 = i;
        if (i == -1) {
            ?? r2 = pw6Var.w;
            this.d = r2;
            i2 = r2;
        }
        a4dVar.setPosition(i2);
        this.c.setAdapter(new zp0((byte) 10, context, this));
        this.b.addView(this.c, eff.c(-1.0f, -1));
        ff6 ff6Var = this.b;
        this.fragmentView = ff6Var;
        p0c p0cVar = new p0c(this, (byte) 26);
        WeakHashMap weakHashMap = b3d.a;
        t2d.i(ff6Var, p0cVar);
        return this.fragmentView;
    }

    @Override
    public final boolean drawEdgeNavigationBar() {
        return false;
    }

    public final void g0() {
        float f;
        boolean z;
        float f2;
        SparseArray sparseArray = this.a;
        int size = sparseArray.size();
        for (int i = 0; i < size; i++) {
            z3d z3dVar = (z3d) sparseArray.valueAt(i);
            int keyAt = sparseArray.keyAt(i);
            if (z3dVar != null) {
                e eVar = z3dVar.a;
                if (eVar.fragmentView != null) {
                    float p = this.c.p(keyAt);
                    boolean z2 = this.f;
                    if (z2) {
                        f = this.e;
                    } else {
                        f = 0.0f;
                    }
                    boolean z3 = this.h;
                    if (z3dVar.g <= 0.0f && p > 0.0f && z2) {
                        ((ow6) eVar).K();
                    }
                    z3dVar.g = p;
                    float f3 = z3dVar.f;
                    float f4 = f * p;
                    z3dVar.f = f4;
                    boolean z4 = true;
                    if (f4 > f3) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (!z3dVar.d && p > 0.0f && z2 && eVar.fragmentView != null) {
                        eVar.onResume();
                        z3dVar.d = true;
                    }
                    if (!z3dVar.e && ((f3 == 0.0f || f3 == 1.0f) && f3 != f4 && Math.abs(f3 - f4) != 1.0f)) {
                        eVar.onTransitionAnimationStart(z, false);
                        z3dVar.e = true;
                    }
                    if (z3dVar.e && f3 != f4) {
                        if (z) {
                            f2 = f4;
                        } else {
                            f2 = 1.0f - f4;
                        }
                        eVar.onTransitionAnimationProgress(z, f2);
                    }
                    if (z3dVar.e && (f4 == 0.0f || f4 == 1.0f)) {
                        eVar.onTransitionAnimationEnd(z, false);
                        z3dVar.e = false;
                    }
                    boolean z5 = z3dVar.c;
                    if (!z5 && f4 >= 1.0f) {
                        eVar.onBecomeFullyVisible();
                        z3dVar.c = true;
                    } else {
                        z4 = z5;
                    }
                    if (z4 && ((f4 == 0.0f && !z3) || p == 0.0f)) {
                        eVar.onBecomeFullyHidden();
                        z3dVar.c = false;
                    }
                    if (z3dVar.d && ((f4 == 0.0f && !z2) || p == 0.0f)) {
                        eVar.onPause();
                        z3dVar.d = false;
                    }
                }
            }
        }
    }

    @Override
    public ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        SparseArray sparseArray = this.a;
        int size = sparseArray.size();
        for (int i = 0; i < size; i++) {
            z3d z3dVar = (z3d) sparseArray.valueAt(i);
            if (z3dVar != null) {
                e eVar = z3dVar.a;
                if (eVar.fragmentView != null) {
                    arrayList.addAll(eVar.getThemeDescriptions());
                }
            }
        }
        return arrayList;
    }

    public abstract e h0(int i);

    public final void i0(int i) {
        SparseArray sparseArray = this.a;
        z3d z3dVar = (z3d) sparseArray.get(i);
        if (z3dVar != null) {
            e eVar = z3dVar.a;
            if (z3dVar.c) {
                eVar.onBecomeFullyHidden();
            }
            if (z3dVar.d) {
                eVar.onPause();
            }
            eVar.onFragmentDestroy();
            eVar.setParentLayout(null);
        }
        sparseArray.remove(i);
    }

    @Override
    public final boolean isLightStatusBar() {
        e j0 = j0();
        if (j0 != null && j0.fragmentView != null) {
            return j0.isLightStatusBar();
        }
        return super.isLightStatusBar();
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final e j0() {
        a4d a4dVar = this.c;
        if (a4dVar == null) {
            return null;
        }
        z3d z3dVar = (z3d) this.a.get(a4dVar.getCurrentPosition());
        if (z3dVar == null) {
            return null;
        }
        return z3dVar.a;
    }

    @Override
    public boolean onBackPressed(boolean z) {
        v3b v3bVar;
        if (hasShownSheet()) {
            if (z) {
                closeSheet();
                return false;
            }
        } else {
            e j0 = j0();
            if (j0 != null) {
                v3bVar = j0.getSimpleActionBar();
            } else {
                v3bVar = null;
            }
            if (v3bVar != null && (v3bVar.i0 != null || (!v3bVar.R && v3bVar.Q))) {
                if (z) {
                    v3bVar.S();
                    return false;
                }
            } else if (j0 == null || j0.onBackPressed(z)) {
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
        g0();
    }

    @Override
    public final void onBecomeFullyVisible() {
        super.onBecomeFullyVisible();
        this.e = 1.0f;
        this.h = true;
        g0();
        checkSystemBarColors();
    }

    @Override
    public void onFragmentDestroy() {
        super.onFragmentDestroy();
        SparseArray sparseArray = this.a;
        int size = sparseArray.size();
        for (int i = 0; i < size; i++) {
            z3d z3dVar = (z3d) sparseArray.valueAt(i);
            boolean z = z3dVar.b;
            e eVar = z3dVar.a;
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
        g0();
    }

    @Override
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        e j0 = j0();
        if (j0 != null) {
            j0.onRequestPermissionsResultFragment(i, strArr, iArr);
        }
    }

    @Override
    public void onResume() {
        super.onResume();
        this.f = true;
        checkSystemBarColors();
        g0();
    }

    @Override
    public void onThemeColorsChanged() {
        super.onThemeColorsChanged();
        SparseArray sparseArray = this.a;
        int size = sparseArray.size();
        for (int i = 0; i < size; i++) {
            z3d z3dVar = (z3d) sparseArray.valueAt(i);
            if (z3dVar != null) {
                e eVar = z3dVar.a;
                if (eVar.fragmentView != null) {
                    try {
                        eVar.onThemeColorsChanged();
                    } catch (Exception e) {
                        rk4.g(e, true);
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
        g0();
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
            z3d z3dVar = (z3d) sparseArray.valueAt(i2);
            if (z3dVar != null) {
                z3dVar.a.setTitleOverlayText(str, i, runnable);
            }
        }
    }

    @Override
    public final void setTitleOverlayTextIfActionBarAttached(String str, int i, Runnable runnable) {
        setTitleOverlayText(str, i, runnable);
    }
}

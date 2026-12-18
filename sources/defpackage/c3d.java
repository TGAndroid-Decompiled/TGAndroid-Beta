package defpackage;

import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.WeakHashMap;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public abstract class c3d extends e {
    public final SparseArray a;
    public la6 b;
    public b3d c;
    public int d;
    public float e;
    public boolean f;
    public boolean h;
    public String n;
    public int r;
    public Runnable s;

    public c3d() {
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
            a3d a3dVar = (a3d) sparseArray.valueAt(i);
            if (a3dVar != null) {
                e eVar = a3dVar.a;
                if (eVar.fragmentView != null) {
                    eVar.addThemeColorKeys(hashSet);
                }
            }
        }
    }

    @Override
    public final void clearViews() {
        b3d b3dVar = this.c;
        if (b3dVar != null) {
            this.d = b3dVar.getCurrentPosition();
        }
        SparseArray sparseArray = this.a;
        int size = sparseArray.size();
        for (int i = 0; i < size; i++) {
            a3d a3dVar = (a3d) sparseArray.valueAt(i);
            if (a3dVar != null) {
                e eVar = a3dVar.a;
                if (a3dVar.d) {
                    eVar.onPause();
                    a3dVar.d = false;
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
        iv6 iv6Var = (iv6) this;
        this.b = new la6((byte) 3, context, iv6Var);
        b3d b3dVar = new b3d(this, context);
        this.c = b3dVar;
        int i = this.d;
        int i2 = i;
        if (i == -1) {
            ?? r2 = iv6Var.w;
            this.d = r2;
            i2 = r2;
        }
        b3dVar.setPosition(i2);
        this.c.setAdapter(new ap0((byte) 10, context, this));
        this.b.addView(this.c, zdf.c(-1.0f, -1));
        la6 la6Var = this.b;
        this.fragmentView = la6Var;
        t6c t6cVar = new t6c(this, (byte) 20);
        WeakHashMap weakHashMap = c2d.a;
        u1d.i(la6Var, t6cVar);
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
            a3d a3dVar = (a3d) sparseArray.valueAt(i);
            int keyAt = sparseArray.keyAt(i);
            if (a3dVar != null) {
                e eVar = a3dVar.a;
                if (eVar.fragmentView != null) {
                    float q = this.c.q(keyAt);
                    boolean z2 = this.f;
                    if (z2) {
                        f = this.e;
                    } else {
                        f = 0.0f;
                    }
                    boolean z3 = this.h;
                    if (a3dVar.g <= 0.0f && q > 0.0f && z2) {
                        ((hv6) eVar).J();
                    }
                    a3dVar.g = q;
                    float f3 = a3dVar.f;
                    float f4 = f * q;
                    a3dVar.f = f4;
                    boolean z4 = true;
                    if (f4 > f3) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (!a3dVar.d && q > 0.0f && z2 && eVar.fragmentView != null) {
                        eVar.onResume();
                        a3dVar.d = true;
                    }
                    if (!a3dVar.e && ((f3 == 0.0f || f3 == 1.0f) && f3 != f4 && Math.abs(f3 - f4) != 1.0f)) {
                        eVar.onTransitionAnimationStart(z, false);
                        a3dVar.e = true;
                    }
                    if (a3dVar.e && f3 != f4) {
                        if (z) {
                            f2 = f4;
                        } else {
                            f2 = 1.0f - f4;
                        }
                        eVar.onTransitionAnimationProgress(z, f2);
                    }
                    if (a3dVar.e && (f4 == 0.0f || f4 == 1.0f)) {
                        eVar.onTransitionAnimationEnd(z, false);
                        a3dVar.e = false;
                    }
                    boolean z5 = a3dVar.c;
                    if (!z5 && f4 >= 1.0f) {
                        eVar.onBecomeFullyVisible();
                        a3dVar.c = true;
                    } else {
                        z4 = z5;
                    }
                    if (z4 && ((f4 == 0.0f && !z3) || q == 0.0f)) {
                        eVar.onBecomeFullyHidden();
                        a3dVar.c = false;
                    }
                    if (a3dVar.d && ((f4 == 0.0f && !z2) || q == 0.0f)) {
                        eVar.onPause();
                        a3dVar.d = false;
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
            a3d a3dVar = (a3d) sparseArray.valueAt(i);
            if (a3dVar != null) {
                e eVar = a3dVar.a;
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
        a3d a3dVar = (a3d) sparseArray.get(i);
        if (a3dVar != null) {
            e eVar = a3dVar.a;
            if (a3dVar.c) {
                eVar.onBecomeFullyHidden();
            }
            if (a3dVar.d) {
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
        b3d b3dVar = this.c;
        if (b3dVar == null) {
            return null;
        }
        a3d a3dVar = (a3d) this.a.get(b3dVar.getCurrentPosition());
        if (a3dVar == null) {
            return null;
        }
        return a3dVar.a;
    }

    @Override
    public boolean onBackPressed(boolean z) {
        z2b z2bVar;
        if (hasShownSheet()) {
            if (z) {
                closeSheet();
                return false;
            }
        } else {
            e j0 = j0();
            if (j0 != null) {
                z2bVar = j0.getSimpleActionBar();
            } else {
                z2bVar = null;
            }
            if (z2bVar != null && (z2bVar.i0 != null || (!z2bVar.R && z2bVar.Q))) {
                if (z) {
                    z2bVar.Q();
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
            a3d a3dVar = (a3d) sparseArray.valueAt(i);
            boolean z = a3dVar.b;
            e eVar = a3dVar.a;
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
            a3d a3dVar = (a3d) sparseArray.valueAt(i);
            if (a3dVar != null) {
                e eVar = a3dVar.a;
                if (eVar.fragmentView != null) {
                    try {
                        eVar.onThemeColorsChanged();
                    } catch (Exception e) {
                        pj4.g(e, true);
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
            a3d a3dVar = (a3d) sparseArray.valueAt(i2);
            if (a3dVar != null) {
                a3dVar.a.setTitleOverlayText(str, i, runnable);
            }
        }
    }

    @Override
    public final void setTitleOverlayTextIfActionBarAttached(String str, int i, Runnable runnable) {
        setTitleOverlayText(str, i, runnable);
    }
}

package defpackage;

import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.WeakHashMap;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public abstract class soe extends e {
    public final SparseArray a;
    public af6 b;
    public roe c;
    public int d;
    public float e;
    public boolean f;
    public boolean h;
    public String n;
    public int r;
    public Runnable s;

    public soe() {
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
            qoe qoeVar = (qoe) sparseArray.valueAt(i);
            if (qoeVar != null) {
                e eVar = qoeVar.a;
                if (eVar.fragmentView != null) {
                    eVar.addThemeColorKeys(hashSet);
                }
            }
        }
    }

    @Override
    public final void clearViews() {
        roe roeVar = this.c;
        if (roeVar != null) {
            this.d = roeVar.getCurrentPosition();
        }
        SparseArray sparseArray = this.a;
        int size = sparseArray.size();
        for (int i = 0; i < size; i++) {
            qoe qoeVar = (qoe) sparseArray.valueAt(i);
            if (qoeVar != null) {
                e eVar = qoeVar.a;
                if (qoeVar.d) {
                    eVar.onPause();
                    qoeVar.d = false;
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
        lw6 lw6Var = (lw6) this;
        this.b = new af6((byte) 2, context, lw6Var);
        roe roeVar = new roe(this, context);
        this.c = roeVar;
        int i = this.d;
        int i2 = i;
        if (i == -1) {
            ?? r2 = lw6Var.w;
            this.d = r2;
            i2 = r2;
        }
        roeVar.setPosition(i2);
        this.c.setAdapter(new wp0((byte) 10, context, this));
        this.b.addView(this.c, tzg.c(-1.0f, -1));
        af6 af6Var = this.b;
        this.fragmentView = af6Var;
        ryb rybVar = new ryb(this, (byte) 28);
        WeakHashMap weakHashMap = sne.a;
        kne.i(af6Var, rybVar);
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
            qoe qoeVar = (qoe) sparseArray.valueAt(i);
            if (qoeVar != null) {
                e eVar = qoeVar.a;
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
            qoe qoeVar = (qoe) sparseArray.valueAt(i);
            int keyAt = sparseArray.keyAt(i);
            if (qoeVar != null) {
                e eVar = qoeVar.a;
                if (eVar.fragmentView != null) {
                    float o = this.c.o(keyAt);
                    boolean z2 = this.f;
                    if (z2) {
                        f = this.e;
                    } else {
                        f = 0.0f;
                    }
                    boolean z3 = this.h;
                    if (qoeVar.g <= 0.0f && o > 0.0f && z2) {
                        ((kw6) eVar).J();
                    }
                    qoeVar.g = o;
                    float f3 = qoeVar.f;
                    float f4 = f * o;
                    qoeVar.f = f4;
                    boolean z4 = true;
                    if (f4 > f3) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (!qoeVar.d && o > 0.0f && z2 && eVar.fragmentView != null) {
                        eVar.onResume();
                        qoeVar.d = true;
                    }
                    if (!qoeVar.e && ((f3 == 0.0f || f3 == 1.0f) && f3 != f4 && Math.abs(f3 - f4) != 1.0f)) {
                        eVar.onTransitionAnimationStart(z, false);
                        qoeVar.e = true;
                    }
                    if (qoeVar.e && f3 != f4) {
                        if (z) {
                            f2 = f4;
                        } else {
                            f2 = 1.0f - f4;
                        }
                        eVar.onTransitionAnimationProgress(z, f2);
                    }
                    if (qoeVar.e && (f4 == 0.0f || f4 == 1.0f)) {
                        eVar.onTransitionAnimationEnd(z, false);
                        qoeVar.e = false;
                    }
                    boolean z5 = qoeVar.c;
                    if (!z5 && f4 >= 1.0f) {
                        eVar.onBecomeFullyVisible();
                        qoeVar.c = true;
                    } else {
                        z4 = z5;
                    }
                    if (z4 && ((f4 == 0.0f && !z3) || o == 0.0f)) {
                        eVar.onBecomeFullyHidden();
                        qoeVar.c = false;
                    }
                    if (qoeVar.d && ((f4 == 0.0f && !z2) || o == 0.0f)) {
                        eVar.onPause();
                        qoeVar.d = false;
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
        qoe qoeVar = (qoe) sparseArray.get(i);
        if (qoeVar != null) {
            e eVar = qoeVar.a;
            if (qoeVar.c) {
                eVar.onBecomeFullyHidden();
            }
            if (qoeVar.d) {
                eVar.onPause();
            }
            eVar.onFragmentDestroy();
            eVar.setParentLayout(null);
        }
        sparseArray.remove(i);
    }

    public final e k0() {
        roe roeVar = this.c;
        if (roeVar == null) {
            return null;
        }
        qoe qoeVar = (qoe) this.a.get(roeVar.getCurrentPosition());
        if (qoeVar == null) {
            return null;
        }
        return qoeVar.a;
    }

    @Override
    public boolean onBackPressed(boolean z) {
        n4b n4bVar;
        if (hasShownSheet()) {
            if (z) {
                closeSheet();
                return false;
            }
        } else {
            e k0 = k0();
            if (k0 != null) {
                n4bVar = k0.getSimpleActionBar();
            } else {
                n4bVar = null;
            }
            if (n4bVar != null && (n4bVar.i0 != null || (!n4bVar.R && n4bVar.Q))) {
                if (z) {
                    n4bVar.S();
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
            qoe qoeVar = (qoe) sparseArray.valueAt(i);
            boolean z = qoeVar.b;
            e eVar = qoeVar.a;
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
            qoe qoeVar = (qoe) sparseArray.valueAt(i);
            if (qoeVar != null) {
                e eVar = qoeVar.a;
                if (eVar.fragmentView != null) {
                    try {
                        eVar.onThemeColorsChanged();
                    } catch (Exception e) {
                        mk4.g(e, true);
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
            qoe qoeVar = (qoe) sparseArray.valueAt(i2);
            if (qoeVar != null) {
                qoeVar.a.setTitleOverlayText(str, i, runnable);
            }
        }
    }

    @Override
    public final void setTitleOverlayTextIfActionBarAttached(String str, int i, Runnable runnable) {
        setTitleOverlayText(str, i, runnable);
    }
}

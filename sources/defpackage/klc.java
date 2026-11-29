package defpackage;

import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.WeakHashMap;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public abstract class klc extends e {
    public final SparseArray a;
    public a46 b;
    public jlc c;
    public int d;
    public float e;
    public boolean f;
    public boolean h;
    public String n;
    public int r;
    public Runnable s;

    public klc() {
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
            ilc ilcVar = (ilc) sparseArray.valueAt(i);
            int keyAt = sparseArray.keyAt(i);
            if (ilcVar != null) {
                e eVar = ilcVar.a;
                if (eVar.fragmentView != null) {
                    float p = this.c.p(keyAt);
                    boolean z2 = this.f;
                    if (z2) {
                        f = this.e;
                    } else {
                        f = 0.0f;
                    }
                    boolean z3 = this.h;
                    if (ilcVar.g <= 0.0f && p > 0.0f && z2) {
                        ((el6) eVar).F();
                    }
                    ilcVar.g = p;
                    float f3 = ilcVar.f;
                    float f4 = f * p;
                    ilcVar.f = f4;
                    boolean z4 = true;
                    if (f4 > f3) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (!ilcVar.d && p > 0.0f && z2 && eVar.fragmentView != null) {
                        eVar.onResume();
                        ilcVar.d = true;
                    }
                    if (!ilcVar.e && ((f3 == 0.0f || f3 == 1.0f) && f3 != f4 && Math.abs(f3 - f4) != 1.0f)) {
                        eVar.onTransitionAnimationStart(z, false);
                        ilcVar.e = true;
                    }
                    if (ilcVar.e && f3 != f4) {
                        if (z) {
                            f2 = f4;
                        } else {
                            f2 = 1.0f - f4;
                        }
                        eVar.onTransitionAnimationProgress(z, f2);
                    }
                    if (ilcVar.e && (f4 == 0.0f || f4 == 1.0f)) {
                        eVar.onTransitionAnimationEnd(z, false);
                        ilcVar.e = false;
                    }
                    boolean z5 = ilcVar.c;
                    if (!z5 && f4 >= 1.0f) {
                        eVar.onBecomeFullyVisible();
                        ilcVar.c = true;
                    } else {
                        z4 = z5;
                    }
                    if (z4 && ((f4 == 0.0f && !z3) || p == 0.0f)) {
                        eVar.onBecomeFullyHidden();
                        ilcVar.c = false;
                    }
                    if (ilcVar.d && ((f4 == 0.0f && !z2) || p == 0.0f)) {
                        eVar.onPause();
                        ilcVar.d = false;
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
            ilc ilcVar = (ilc) sparseArray.valueAt(i);
            if (ilcVar != null) {
                e eVar = ilcVar.a;
                if (eVar.fragmentView != null) {
                    eVar.addThemeColorKeys(hashSet);
                }
            }
        }
    }

    public final void b0(int i) {
        SparseArray sparseArray = this.a;
        ilc ilcVar = (ilc) sparseArray.get(i);
        if (ilcVar != null) {
            e eVar = ilcVar.a;
            if (ilcVar.c) {
                eVar.onBecomeFullyHidden();
            }
            if (ilcVar.d) {
                eVar.onPause();
            }
            eVar.onFragmentDestroy();
            eVar.setParentLayout(null);
        }
        sparseArray.remove(i);
    }

    public final e c0() {
        jlc jlcVar = this.c;
        if (jlcVar == null) {
            return null;
        }
        ilc ilcVar = (ilc) this.a.get(jlcVar.getCurrentPosition());
        if (ilcVar == null) {
            return null;
        }
        return ilcVar.a;
    }

    @Override
    public final void clearViews() {
        jlc jlcVar = this.c;
        if (jlcVar != null) {
            this.d = jlcVar.getCurrentPosition();
        }
        SparseArray sparseArray = this.a;
        int size = sparseArray.size();
        for (int i = 0; i < size; i++) {
            ilc ilcVar = (ilc) sparseArray.valueAt(i);
            if (ilcVar != null) {
                e eVar = ilcVar.a;
                if (ilcVar.d) {
                    eVar.onPause();
                    ilcVar.d = false;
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
        this.b = new a46((byte) 2, context, (fl6) this);
        jlc jlcVar = new jlc(this, context);
        this.c = jlcVar;
        int i = this.d;
        if (i == -1) {
            i = 0;
            this.d = 0;
        }
        jlcVar.setPosition(i);
        this.c.setAdapter(new bo0((byte) 10, context, this));
        this.b.addView(this.c, dve.c(-1.0f, -1));
        a46 a46Var = this.b;
        this.fragmentView = a46Var;
        lrb lrbVar = new lrb(this, (byte) 16);
        WeakHashMap weakHashMap = lkc.a;
        dkc.i(a46Var, lrbVar);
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
            ilc ilcVar = (ilc) sparseArray.valueAt(i);
            if (ilcVar != null) {
                e eVar = ilcVar.a;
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
        eoa eoaVar;
        if (hasShownSheet()) {
            if (z) {
                closeSheet();
                return false;
            }
        } else {
            e c0 = c0();
            if (c0 != null) {
                eoaVar = c0.getSimpleActionBar();
            } else {
                eoaVar = null;
            }
            if (eoaVar != null && (eoaVar.a0 != null || (!eoaVar.M && eoaVar.L))) {
                if (z) {
                    eoaVar.F();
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
            ilc ilcVar = (ilc) sparseArray.valueAt(i);
            boolean z = ilcVar.b;
            e eVar = ilcVar.a;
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
            ilc ilcVar = (ilc) sparseArray.valueAt(i);
            if (ilcVar != null) {
                e eVar = ilcVar.a;
                if (eVar.fragmentView != null) {
                    try {
                        eVar.onThemeColorsChanged();
                    } catch (Exception e) {
                        fd4.g(e, true);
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
            ilc ilcVar = (ilc) sparseArray.valueAt(i2);
            if (ilcVar != null) {
                ilcVar.a.setTitleOverlayText(str, i, runnable);
            }
        }
    }

    @Override
    public final void setTitleOverlayTextIfActionBarAttached(String str, int i, Runnable runnable) {
        setTitleOverlayText(str, i, runnable);
    }
}

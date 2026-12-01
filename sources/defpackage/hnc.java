package defpackage;

import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.WeakHashMap;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public abstract class hnc extends e {
    public final SparseArray a;
    public f56 b;
    public gnc c;
    public int d;
    public float e;
    public boolean f;
    public boolean h;
    public String n;
    public int r;
    public Runnable s;

    public hnc() {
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
            fnc fncVar = (fnc) sparseArray.valueAt(i);
            int keyAt = sparseArray.keyAt(i);
            if (fncVar != null) {
                e eVar = fncVar.a;
                if (eVar.fragmentView != null) {
                    float o = this.c.o(keyAt);
                    boolean z2 = this.f;
                    if (z2) {
                        f = this.e;
                    } else {
                        f = 0.0f;
                    }
                    boolean z3 = this.h;
                    float f3 = fncVar.f;
                    float f4 = f * o;
                    fncVar.f = f4;
                    boolean z4 = true;
                    if (f4 > f3) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (!fncVar.d && o > 0.0f && z2 && eVar.fragmentView != null) {
                        eVar.onResume();
                        fncVar.d = true;
                    }
                    if (!fncVar.e && ((f3 == 0.0f || f3 == 1.0f) && f3 != f4 && Math.abs(f3 - f4) != 1.0f)) {
                        eVar.onTransitionAnimationStart(z, false);
                        fncVar.e = true;
                    }
                    if (fncVar.e && f3 != f4) {
                        if (z) {
                            f2 = f4;
                        } else {
                            f2 = 1.0f - f4;
                        }
                        eVar.onTransitionAnimationProgress(z, f2);
                    }
                    if (fncVar.e && (f4 == 0.0f || f4 == 1.0f)) {
                        eVar.onTransitionAnimationEnd(z, false);
                        fncVar.e = false;
                    }
                    boolean z5 = fncVar.c;
                    if (!z5 && f4 >= 1.0f) {
                        eVar.onBecomeFullyVisible();
                        fncVar.c = true;
                    } else {
                        z4 = z5;
                    }
                    if (z4 && ((f4 == 0.0f && !z3) || o == 0.0f)) {
                        eVar.onBecomeFullyHidden();
                        fncVar.c = false;
                    }
                    if (fncVar.d && ((f4 == 0.0f && !z2) || o == 0.0f)) {
                        eVar.onPause();
                        fncVar.d = false;
                    }
                }
            }
        }
    }

    public abstract e Z(int i);

    public final void a0(int i) {
        SparseArray sparseArray = this.a;
        fnc fncVar = (fnc) sparseArray.get(i);
        if (fncVar != null) {
            e eVar = fncVar.a;
            if (fncVar.c) {
                eVar.onBecomeFullyHidden();
            }
            if (fncVar.d) {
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
            fnc fncVar = (fnc) sparseArray.valueAt(i);
            if (fncVar != null) {
                e eVar = fncVar.a;
                if (eVar.fragmentView != null) {
                    eVar.addThemeColorKeys(hashSet);
                }
            }
        }
    }

    public final e b0() {
        gnc gncVar = this.c;
        if (gncVar == null) {
            return null;
        }
        fnc fncVar = (fnc) this.a.get(gncVar.getCurrentPosition());
        if (fncVar == null) {
            return null;
        }
        return fncVar.a;
    }

    @Override
    public final void clearViews() {
        gnc gncVar = this.c;
        if (gncVar != null) {
            this.d = gncVar.getCurrentPosition();
        }
        SparseArray sparseArray = this.a;
        int size = sparseArray.size();
        for (int i = 0; i < size; i++) {
            fnc fncVar = (fnc) sparseArray.valueAt(i);
            if (fncVar != null) {
                e eVar = fncVar.a;
                if (fncVar.d) {
                    eVar.onPause();
                    fncVar.d = false;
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
        lm6 lm6Var = (lm6) this;
        this.b = new f56((byte) 2, context, lm6Var);
        gnc gncVar = new gnc(this, context);
        this.c = gncVar;
        int i = this.d;
        int i2 = i;
        if (i == -1) {
            ?? r2 = lm6Var.w;
            this.d = r2;
            i2 = r2;
        }
        gncVar.setPosition(i2);
        this.c.setAdapter(new mn0((byte) 10, context, this));
        this.b.addView(this.c, rxe.c(-1.0f, -1));
        f56 f56Var = this.b;
        this.fragmentView = f56Var;
        vxb vxbVar = new vxb(this, (byte) 14);
        WeakHashMap weakHashMap = imc.a;
        amc.i(f56Var, vxbVar);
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
            fnc fncVar = (fnc) sparseArray.valueAt(i);
            if (fncVar != null) {
                e eVar = fncVar.a;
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
        hqa hqaVar;
        if (hasShownSheet()) {
            if (z) {
                closeSheet();
                return false;
            }
        } else {
            e b0 = b0();
            if (b0 != null) {
                hqaVar = b0.getSimpleActionBar();
            } else {
                hqaVar = null;
            }
            if (hqaVar != null && (hqaVar.f0 != null || (!hqaVar.O && hqaVar.N))) {
                if (z) {
                    hqaVar.S();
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
            fnc fncVar = (fnc) sparseArray.valueAt(i);
            boolean z = fncVar.b;
            e eVar = fncVar.a;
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
            fnc fncVar = (fnc) sparseArray.valueAt(i);
            if (fncVar != null) {
                e eVar = fncVar.a;
                if (eVar.fragmentView != null) {
                    try {
                        eVar.onThemeColorsChanged();
                    } catch (Exception e) {
                        zd4.g(e, true);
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
            fnc fncVar = (fnc) sparseArray.valueAt(i2);
            if (fncVar != null) {
                fncVar.a.setTitleOverlayText(str, i, runnable);
            }
        }
    }

    @Override
    public final void setTitleOverlayTextIfActionBarAttached(String str, int i, Runnable runnable) {
        setTitleOverlayText(str, i, runnable);
    }
}

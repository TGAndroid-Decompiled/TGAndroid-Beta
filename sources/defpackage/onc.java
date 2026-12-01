package defpackage;

import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.WeakHashMap;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public abstract class onc extends e {
    public final SparseArray a;
    public f56 b;
    public nnc c;
    public int d;
    public float e;
    public boolean f;
    public boolean h;
    public String n;
    public int r;
    public Runnable s;

    public onc() {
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
            mnc mncVar = (mnc) sparseArray.valueAt(i);
            int keyAt = sparseArray.keyAt(i);
            if (mncVar != null) {
                e eVar = mncVar.a;
                if (eVar.fragmentView != null) {
                    float o = this.c.o(keyAt);
                    boolean z2 = this.f;
                    if (z2) {
                        f = this.e;
                    } else {
                        f = 0.0f;
                    }
                    boolean z3 = this.h;
                    if (mncVar.g <= 0.0f && o > 0.0f && z2) {
                        ((km6) eVar).G();
                    }
                    mncVar.g = o;
                    float f3 = mncVar.f;
                    float f4 = f * o;
                    mncVar.f = f4;
                    boolean z4 = true;
                    if (f4 > f3) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (!mncVar.d && o > 0.0f && z2 && eVar.fragmentView != null) {
                        eVar.onResume();
                        mncVar.d = true;
                    }
                    if (!mncVar.e && ((f3 == 0.0f || f3 == 1.0f) && f3 != f4 && Math.abs(f3 - f4) != 1.0f)) {
                        eVar.onTransitionAnimationStart(z, false);
                        mncVar.e = true;
                    }
                    if (mncVar.e && f3 != f4) {
                        if (z) {
                            f2 = f4;
                        } else {
                            f2 = 1.0f - f4;
                        }
                        eVar.onTransitionAnimationProgress(z, f2);
                    }
                    if (mncVar.e && (f4 == 0.0f || f4 == 1.0f)) {
                        eVar.onTransitionAnimationEnd(z, false);
                        mncVar.e = false;
                    }
                    boolean z5 = mncVar.c;
                    if (!z5 && f4 >= 1.0f) {
                        eVar.onBecomeFullyVisible();
                        mncVar.c = true;
                    } else {
                        z4 = z5;
                    }
                    if (z4 && ((f4 == 0.0f && !z3) || o == 0.0f)) {
                        eVar.onBecomeFullyHidden();
                        mncVar.c = false;
                    }
                    if (mncVar.d && ((f4 == 0.0f && !z2) || o == 0.0f)) {
                        eVar.onPause();
                        mncVar.d = false;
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
            mnc mncVar = (mnc) sparseArray.valueAt(i);
            if (mncVar != null) {
                e eVar = mncVar.a;
                if (eVar.fragmentView != null) {
                    eVar.addThemeColorKeys(hashSet);
                }
            }
        }
    }

    public final void b0(int i) {
        SparseArray sparseArray = this.a;
        mnc mncVar = (mnc) sparseArray.get(i);
        if (mncVar != null) {
            e eVar = mncVar.a;
            if (mncVar.c) {
                eVar.onBecomeFullyHidden();
            }
            if (mncVar.d) {
                eVar.onPause();
            }
            eVar.onFragmentDestroy();
            eVar.setParentLayout(null);
        }
        sparseArray.remove(i);
    }

    public final e c0() {
        nnc nncVar = this.c;
        if (nncVar == null) {
            return null;
        }
        mnc mncVar = (mnc) this.a.get(nncVar.getCurrentPosition());
        if (mncVar == null) {
            return null;
        }
        return mncVar.a;
    }

    @Override
    public final void clearViews() {
        nnc nncVar = this.c;
        if (nncVar != null) {
            this.d = nncVar.getCurrentPosition();
        }
        SparseArray sparseArray = this.a;
        int size = sparseArray.size();
        for (int i = 0; i < size; i++) {
            mnc mncVar = (mnc) sparseArray.valueAt(i);
            if (mncVar != null) {
                e eVar = mncVar.a;
                if (mncVar.d) {
                    eVar.onPause();
                    mncVar.d = false;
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
        nnc nncVar = new nnc(this, context);
        this.c = nncVar;
        int i = this.d;
        int i2 = i;
        if (i == -1) {
            ?? r2 = lm6Var.w;
            this.d = r2;
            i2 = r2;
        }
        nncVar.setPosition(i2);
        this.c.setAdapter(new mn0((byte) 10, context, this));
        this.b.addView(this.c, vxe.c(-1.0f, -1));
        f56 f56Var = this.b;
        this.fragmentView = f56Var;
        lyb lybVar = new lyb(this, (byte) 13);
        WeakHashMap weakHashMap = pmc.a;
        hmc.i(f56Var, lybVar);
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
            mnc mncVar = (mnc) sparseArray.valueAt(i);
            if (mncVar != null) {
                e eVar = mncVar.a;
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
        lqa lqaVar;
        if (hasShownSheet()) {
            if (z) {
                closeSheet();
                return false;
            }
        } else {
            e c0 = c0();
            if (c0 != null) {
                lqaVar = c0.getSimpleActionBar();
            } else {
                lqaVar = null;
            }
            if (lqaVar != null && (lqaVar.f0 != null || (!lqaVar.O && lqaVar.N))) {
                if (z) {
                    lqaVar.S();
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
            mnc mncVar = (mnc) sparseArray.valueAt(i);
            boolean z = mncVar.b;
            e eVar = mncVar.a;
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
            mnc mncVar = (mnc) sparseArray.valueAt(i);
            if (mncVar != null) {
                e eVar = mncVar.a;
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
            mnc mncVar = (mnc) sparseArray.valueAt(i2);
            if (mncVar != null) {
                mncVar.a.setTitleOverlayText(str, i, runnable);
            }
        }
    }

    @Override
    public final void setTitleOverlayTextIfActionBarAttached(String str, int i, Runnable runnable) {
        setTitleOverlayText(str, i, runnable);
    }
}

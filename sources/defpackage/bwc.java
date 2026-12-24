package defpackage;

import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.WeakHashMap;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public abstract class bwc extends e {
    public final SparseArray a;
    public bm6 b;
    public awc c;
    public int d;
    public float e;
    public boolean f;
    public boolean h;
    public String n;
    public int r;
    public Runnable s;

    public bwc() {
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
            zvc zvcVar = (zvc) sparseArray.valueAt(i);
            int keyAt = sparseArray.keyAt(i);
            if (zvcVar != null) {
                e eVar = zvcVar.a;
                if (eVar.fragmentView != null) {
                    float q = this.c.q(keyAt);
                    boolean z2 = this.f;
                    if (z2) {
                        f = this.e;
                    } else {
                        f = 0.0f;
                    }
                    boolean z3 = this.h;
                    if (zvcVar.g <= 0.0f && q > 0.0f && z2) {
                        ((pq6) eVar).F();
                    }
                    zvcVar.g = q;
                    float f3 = zvcVar.f;
                    float f4 = f * q;
                    zvcVar.f = f4;
                    boolean z4 = true;
                    if (f4 > f3) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (!zvcVar.d && q > 0.0f && z2 && eVar.fragmentView != null) {
                        eVar.onResume();
                        zvcVar.d = true;
                    }
                    if (!zvcVar.e && ((f3 == 0.0f || f3 == 1.0f) && f3 != f4 && Math.abs(f3 - f4) != 1.0f)) {
                        eVar.onTransitionAnimationStart(z, false);
                        zvcVar.e = true;
                    }
                    if (zvcVar.e && f3 != f4) {
                        if (z) {
                            f2 = f4;
                        } else {
                            f2 = 1.0f - f4;
                        }
                        eVar.onTransitionAnimationProgress(z, f2);
                    }
                    if (zvcVar.e && (f4 == 0.0f || f4 == 1.0f)) {
                        eVar.onTransitionAnimationEnd(z, false);
                        zvcVar.e = false;
                    }
                    boolean z5 = zvcVar.c;
                    if (!z5 && f4 >= 1.0f) {
                        eVar.onBecomeFullyVisible();
                        zvcVar.c = true;
                    } else {
                        z4 = z5;
                    }
                    if (z4 && ((f4 == 0.0f && !z3) || q == 0.0f)) {
                        eVar.onBecomeFullyHidden();
                        zvcVar.c = false;
                    }
                    if (zvcVar.d && ((f4 == 0.0f && !z2) || q == 0.0f)) {
                        eVar.onPause();
                        zvcVar.d = false;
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
            zvc zvcVar = (zvc) sparseArray.valueAt(i);
            if (zvcVar != null) {
                e eVar = zvcVar.a;
                if (eVar.fragmentView != null) {
                    eVar.addThemeColorKeys(hashSet);
                }
            }
        }
    }

    public final void b0(int i) {
        SparseArray sparseArray = this.a;
        zvc zvcVar = (zvc) sparseArray.get(i);
        if (zvcVar != null) {
            e eVar = zvcVar.a;
            if (zvcVar.c) {
                eVar.onBecomeFullyHidden();
            }
            if (zvcVar.d) {
                eVar.onPause();
            }
            eVar.onFragmentDestroy();
            eVar.setParentLayout(null);
        }
        sparseArray.remove(i);
    }

    public final e c0() {
        awc awcVar = this.c;
        if (awcVar == null) {
            return null;
        }
        zvc zvcVar = (zvc) this.a.get(awcVar.getCurrentPosition());
        if (zvcVar == null) {
            return null;
        }
        return zvcVar.a;
    }

    @Override
    public final void clearViews() {
        awc awcVar = this.c;
        if (awcVar != null) {
            this.d = awcVar.getCurrentPosition();
        }
        SparseArray sparseArray = this.a;
        int size = sparseArray.size();
        for (int i = 0; i < size; i++) {
            zvc zvcVar = (zvc) sparseArray.valueAt(i);
            if (zvcVar != null) {
                e eVar = zvcVar.a;
                if (zvcVar.d) {
                    eVar.onPause();
                    zvcVar.d = false;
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
        qq6 qq6Var = (qq6) this;
        this.b = new bm6((byte) 1, context, qq6Var);
        awc awcVar = new awc(this, context);
        this.c = awcVar;
        int i = this.d;
        int i2 = i;
        if (i == -1) {
            ?? r2 = qq6Var.w;
            this.d = r2;
            i2 = r2;
        }
        awcVar.setPosition(i2);
        this.c.setAdapter(new io0((byte) 10, context, this));
        this.b.addView(this.c, o6f.c(-1.0f, -1));
        bm6 bm6Var = this.b;
        this.fragmentView = bm6Var;
        ztb ztbVar = new ztb(this, (byte) 22);
        WeakHashMap weakHashMap = cvc.a;
        uuc.i(bm6Var, ztbVar);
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
            zvc zvcVar = (zvc) sparseArray.valueAt(i);
            if (zvcVar != null) {
                e eVar = zvcVar.a;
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
        dxa dxaVar;
        if (hasShownSheet()) {
            if (z) {
                closeSheet();
                return false;
            }
        } else {
            e c0 = c0();
            if (c0 != null) {
                dxaVar = c0.getSimpleActionBar();
            } else {
                dxaVar = null;
            }
            if (dxaVar != null && (dxaVar.f0 != null || (!dxaVar.O && dxaVar.N))) {
                if (z) {
                    dxaVar.Q();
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
            zvc zvcVar = (zvc) sparseArray.valueAt(i);
            boolean z = zvcVar.b;
            e eVar = zvcVar.a;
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
            zvc zvcVar = (zvc) sparseArray.valueAt(i);
            if (zvcVar != null) {
                e eVar = zvcVar.a;
                if (eVar.fragmentView != null) {
                    try {
                        eVar.onThemeColorsChanged();
                    } catch (Exception e) {
                        zf4.g(e, true);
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
            zvc zvcVar = (zvc) sparseArray.valueAt(i2);
            if (zvcVar != null) {
                zvcVar.a.setTitleOverlayText(str, i, runnable);
            }
        }
    }

    @Override
    public final void setTitleOverlayTextIfActionBarAttached(String str, int i, Runnable runnable) {
        setTitleOverlayText(str, i, runnable);
    }
}

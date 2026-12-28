package defpackage;

import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.WeakHashMap;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public abstract class gff extends e {
    public final SparseArray a;
    public sx5 b;
    public fff c;
    public int d;
    public float e;
    public boolean f;
    public boolean h;
    public String n;
    public int r;
    public Runnable s;

    public gff() {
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
            eff effVar = (eff) sparseArray.valueAt(i);
            if (effVar != null) {
                e eVar = effVar.a;
                if (eVar.fragmentView != null) {
                    eVar.addThemeColorKeys(hashSet);
                }
            }
        }
    }

    @Override
    public final void clearViews() {
        fff fffVar = this.c;
        if (fffVar != null) {
            this.d = fffVar.getCurrentPosition();
        }
        SparseArray sparseArray = this.a;
        int size = sparseArray.size();
        for (int i = 0; i < size; i++) {
            eff effVar = (eff) sparseArray.valueAt(i);
            if (effVar != null) {
                e eVar = effVar.a;
                if (effVar.d) {
                    eVar.onPause();
                    effVar.d = false;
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
        dq6 dq6Var = (dq6) this;
        this.b = new sx5((byte) 5, context, dq6Var);
        fff fffVar = new fff(this, context);
        this.c = fffVar;
        int i = this.d;
        int i2 = i;
        if (i == -1) {
            ?? r2 = dq6Var.w;
            this.d = r2;
            i2 = r2;
        }
        fffVar.setPosition(i2);
        this.c.setAdapter(new ap0((byte) 11, context, this));
        this.b.addView(this.c, nqh.c(-1.0f, -1));
        sx5 sx5Var = this.b;
        this.fragmentView = sx5Var;
        uce uceVar = new uce(this, (byte) 26);
        WeakHashMap weakHashMap = fef.a;
        xdf.i(sx5Var, uceVar);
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
            eff effVar = (eff) sparseArray.valueAt(i);
            if (effVar != null) {
                e eVar = effVar.a;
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
            eff effVar = (eff) sparseArray.valueAt(i);
            int keyAt = sparseArray.keyAt(i);
            if (effVar != null) {
                e eVar = effVar.a;
                if (eVar.fragmentView != null) {
                    float p = this.c.p(keyAt);
                    boolean z2 = this.f;
                    if (z2) {
                        f = this.e;
                    } else {
                        f = 0.0f;
                    }
                    boolean z3 = this.h;
                    if (effVar.g <= 0.0f && p > 0.0f && z2) {
                        ((cq6) eVar).L();
                    }
                    effVar.g = p;
                    float f3 = effVar.f;
                    float f4 = f * p;
                    effVar.f = f4;
                    boolean z4 = true;
                    if (f4 > f3) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (!effVar.d && p > 0.0f && z2 && eVar.fragmentView != null) {
                        eVar.onResume();
                        effVar.d = true;
                    }
                    if (!effVar.e && ((f3 == 0.0f || f3 == 1.0f) && f3 != f4 && Math.abs(f3 - f4) != 1.0f)) {
                        eVar.onTransitionAnimationStart(z, false);
                        effVar.e = true;
                    }
                    if (effVar.e && f3 != f4) {
                        if (z) {
                            f2 = f4;
                        } else {
                            f2 = 1.0f - f4;
                        }
                        eVar.onTransitionAnimationProgress(z, f2);
                    }
                    if (effVar.e && (f4 == 0.0f || f4 == 1.0f)) {
                        eVar.onTransitionAnimationEnd(z, false);
                        effVar.e = false;
                    }
                    boolean z5 = effVar.c;
                    if (!z5 && f4 >= 1.0f) {
                        eVar.onBecomeFullyVisible();
                        effVar.c = true;
                    } else {
                        z4 = z5;
                    }
                    if (z4 && ((f4 == 0.0f && !z3) || p == 0.0f)) {
                        eVar.onBecomeFullyHidden();
                        effVar.c = false;
                    }
                    if (effVar.d && ((f4 == 0.0f && !z2) || p == 0.0f)) {
                        eVar.onPause();
                        effVar.d = false;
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
        eff effVar = (eff) sparseArray.get(i);
        if (effVar != null) {
            e eVar = effVar.a;
            if (effVar.c) {
                eVar.onBecomeFullyHidden();
            }
            if (effVar.d) {
                eVar.onPause();
            }
            eVar.onFragmentDestroy();
            eVar.setParentLayout(null);
        }
        sparseArray.remove(i);
    }

    public final e k0() {
        fff fffVar = this.c;
        if (fffVar == null) {
            return null;
        }
        eff effVar = (eff) this.a.get(fffVar.getCurrentPosition());
        if (effVar == null) {
            return null;
        }
        return effVar.a;
    }

    @Override
    public boolean onBackPressed(boolean z) {
        mta mtaVar;
        if (hasShownSheet()) {
            if (z) {
                closeSheet();
                return false;
            }
        } else {
            e k0 = k0();
            if (k0 != null) {
                mtaVar = k0.getSimpleActionBar();
            } else {
                mtaVar = null;
            }
            if (mtaVar != null && (mtaVar.i0 != null || (!mtaVar.R && mtaVar.Q))) {
                if (z) {
                    mtaVar.S();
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
            eff effVar = (eff) sparseArray.valueAt(i);
            boolean z = effVar.b;
            e eVar = effVar.a;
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
            eff effVar = (eff) sparseArray.valueAt(i);
            if (effVar != null) {
                e eVar = effVar.a;
                if (eVar.fragmentView != null) {
                    try {
                        eVar.onThemeColorsChanged();
                    } catch (Exception e) {
                        tg4.g(e, true);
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
            eff effVar = (eff) sparseArray.valueAt(i2);
            if (effVar != null) {
                effVar.a.setTitleOverlayText(str, i, runnable);
            }
        }
    }

    @Override
    public final void setTitleOverlayTextIfActionBarAttached(String str, int i, Runnable runnable) {
        setTitleOverlayText(str, i, runnable);
    }
}

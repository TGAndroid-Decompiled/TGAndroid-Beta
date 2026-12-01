package defpackage;

import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.WeakHashMap;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public abstract class knc extends e {
    public final SparseArray a;
    public g56 b;
    public jnc c;
    public int d;
    public float e;
    public boolean f;
    public boolean h;
    public String n;
    public int r;
    public Runnable s;

    public knc() {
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
            inc incVar = (inc) sparseArray.valueAt(i);
            int keyAt = sparseArray.keyAt(i);
            if (incVar != null) {
                e eVar = incVar.a;
                if (eVar.fragmentView != null) {
                    float o = this.c.o(keyAt);
                    boolean z2 = this.f;
                    if (z2) {
                        f = this.e;
                    } else {
                        f = 0.0f;
                    }
                    boolean z3 = this.h;
                    float f3 = incVar.f;
                    float f4 = f * o;
                    incVar.f = f4;
                    boolean z4 = true;
                    if (f4 > f3) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (!incVar.d && o > 0.0f && z2 && eVar.fragmentView != null) {
                        eVar.onResume();
                        incVar.d = true;
                    }
                    if (!incVar.e && ((f3 == 0.0f || f3 == 1.0f) && f3 != f4 && Math.abs(f3 - f4) != 1.0f)) {
                        eVar.onTransitionAnimationStart(z, false);
                        incVar.e = true;
                    }
                    if (incVar.e && f3 != f4) {
                        if (z) {
                            f2 = f4;
                        } else {
                            f2 = 1.0f - f4;
                        }
                        eVar.onTransitionAnimationProgress(z, f2);
                    }
                    if (incVar.e && (f4 == 0.0f || f4 == 1.0f)) {
                        eVar.onTransitionAnimationEnd(z, false);
                        incVar.e = false;
                    }
                    boolean z5 = incVar.c;
                    if (!z5 && f4 >= 1.0f) {
                        eVar.onBecomeFullyVisible();
                        incVar.c = true;
                    } else {
                        z4 = z5;
                    }
                    if (z4 && ((f4 == 0.0f && !z3) || o == 0.0f)) {
                        eVar.onBecomeFullyHidden();
                        incVar.c = false;
                    }
                    if (incVar.d && ((f4 == 0.0f && !z2) || o == 0.0f)) {
                        eVar.onPause();
                        incVar.d = false;
                    }
                }
            }
        }
    }

    public abstract e Z(int i);

    public final void a0(int i) {
        SparseArray sparseArray = this.a;
        inc incVar = (inc) sparseArray.get(i);
        if (incVar != null) {
            e eVar = incVar.a;
            if (incVar.c) {
                eVar.onBecomeFullyHidden();
            }
            if (incVar.d) {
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
            inc incVar = (inc) sparseArray.valueAt(i);
            if (incVar != null) {
                e eVar = incVar.a;
                if (eVar.fragmentView != null) {
                    eVar.addThemeColorKeys(hashSet);
                }
            }
        }
    }

    public final e b0() {
        jnc jncVar = this.c;
        if (jncVar == null) {
            return null;
        }
        inc incVar = (inc) this.a.get(jncVar.getCurrentPosition());
        if (incVar == null) {
            return null;
        }
        return incVar.a;
    }

    @Override
    public final void clearViews() {
        jnc jncVar = this.c;
        if (jncVar != null) {
            this.d = jncVar.getCurrentPosition();
        }
        SparseArray sparseArray = this.a;
        int size = sparseArray.size();
        for (int i = 0; i < size; i++) {
            inc incVar = (inc) sparseArray.valueAt(i);
            if (incVar != null) {
                e eVar = incVar.a;
                if (incVar.d) {
                    eVar.onPause();
                    incVar.d = false;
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
        mm6 mm6Var = (mm6) this;
        this.b = new g56((byte) 2, context, mm6Var);
        jnc jncVar = new jnc(this, context);
        this.c = jncVar;
        int i = this.d;
        int i2 = i;
        if (i == -1) {
            ?? r2 = mm6Var.w;
            this.d = r2;
            i2 = r2;
        }
        jncVar.setPosition(i2);
        this.c.setAdapter(new mn0((byte) 10, context, this));
        this.b.addView(this.c, uxe.c(-1.0f, -1));
        g56 g56Var = this.b;
        this.fragmentView = g56Var;
        yxb yxbVar = new yxb(this, (byte) 14);
        WeakHashMap weakHashMap = lmc.a;
        dmc.i(g56Var, yxbVar);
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
            inc incVar = (inc) sparseArray.valueAt(i);
            if (incVar != null) {
                e eVar = incVar.a;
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
        kqa kqaVar;
        if (hasShownSheet()) {
            if (z) {
                closeSheet();
                return false;
            }
        } else {
            e b0 = b0();
            if (b0 != null) {
                kqaVar = b0.getSimpleActionBar();
            } else {
                kqaVar = null;
            }
            if (kqaVar != null && (kqaVar.f0 != null || (!kqaVar.O && kqaVar.N))) {
                if (z) {
                    kqaVar.S();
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
            inc incVar = (inc) sparseArray.valueAt(i);
            boolean z = incVar.b;
            e eVar = incVar.a;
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
            inc incVar = (inc) sparseArray.valueAt(i);
            if (incVar != null) {
                e eVar = incVar.a;
                if (eVar.fragmentView != null) {
                    try {
                        eVar.onThemeColorsChanged();
                    } catch (Exception e) {
                        ae4.g(e, true);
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
            inc incVar = (inc) sparseArray.valueAt(i2);
            if (incVar != null) {
                incVar.a.setTitleOverlayText(str, i, runnable);
            }
        }
    }

    @Override
    public final void setTitleOverlayTextIfActionBarAttached(String str, int i, Runnable runnable) {
        setTitleOverlayText(str, i, runnable);
    }
}

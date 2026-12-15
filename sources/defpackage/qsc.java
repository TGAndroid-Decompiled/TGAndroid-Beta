package defpackage;

import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.WeakHashMap;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public abstract class qsc extends e {
    public final SparseArray a;
    public s86 b;
    public psc c;
    public int d;
    public float e;
    public boolean f;
    public boolean h;
    public String n;
    public int r;
    public Runnable s;

    public qsc() {
        super(null);
        this.a = new SparseArray();
        this.d = -1;
        this.e = 0.0f;
    }

    public final void a0() {
        float f;
        boolean z;
        float f2;
        SparseArray sparseArray = this.a;
        int size = sparseArray.size();
        for (int i = 0; i < size; i++) {
            osc oscVar = (osc) sparseArray.valueAt(i);
            int keyAt = sparseArray.keyAt(i);
            if (oscVar != null) {
                e eVar = oscVar.a;
                if (eVar.fragmentView != null) {
                    float o = this.c.o(keyAt);
                    boolean z2 = this.f;
                    if (z2) {
                        f = this.e;
                    } else {
                        f = 0.0f;
                    }
                    boolean z3 = this.h;
                    if (oscVar.g <= 0.0f && o > 0.0f && z2) {
                        ((xp6) eVar).H();
                    }
                    oscVar.g = o;
                    float f3 = oscVar.f;
                    float f4 = f * o;
                    oscVar.f = f4;
                    boolean z4 = true;
                    if (f4 > f3) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (!oscVar.d && o > 0.0f && z2 && eVar.fragmentView != null) {
                        eVar.onResume();
                        oscVar.d = true;
                    }
                    if (!oscVar.e && ((f3 == 0.0f || f3 == 1.0f) && f3 != f4 && Math.abs(f3 - f4) != 1.0f)) {
                        eVar.onTransitionAnimationStart(z, false);
                        oscVar.e = true;
                    }
                    if (oscVar.e && f3 != f4) {
                        if (z) {
                            f2 = f4;
                        } else {
                            f2 = 1.0f - f4;
                        }
                        eVar.onTransitionAnimationProgress(z, f2);
                    }
                    if (oscVar.e && (f4 == 0.0f || f4 == 1.0f)) {
                        eVar.onTransitionAnimationEnd(z, false);
                        oscVar.e = false;
                    }
                    boolean z5 = oscVar.c;
                    if (!z5 && f4 >= 1.0f) {
                        eVar.onBecomeFullyVisible();
                        oscVar.c = true;
                    } else {
                        z4 = z5;
                    }
                    if (z4 && ((f4 == 0.0f && !z3) || o == 0.0f)) {
                        eVar.onBecomeFullyHidden();
                        oscVar.c = false;
                    }
                    if (oscVar.d && ((f4 == 0.0f && !z2) || o == 0.0f)) {
                        eVar.onPause();
                        oscVar.d = false;
                    }
                }
            }
        }
    }

    @Override
    public void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        SparseArray sparseArray = this.a;
        int size = sparseArray.size();
        for (int i = 0; i < size; i++) {
            osc oscVar = (osc) sparseArray.valueAt(i);
            if (oscVar != null) {
                e eVar = oscVar.a;
                if (eVar.fragmentView != null) {
                    eVar.addThemeColorKeys(hashSet);
                }
            }
        }
    }

    public abstract e b0(int i);

    public final void c0(int i) {
        SparseArray sparseArray = this.a;
        osc oscVar = (osc) sparseArray.get(i);
        if (oscVar != null) {
            e eVar = oscVar.a;
            if (oscVar.c) {
                eVar.onBecomeFullyHidden();
            }
            if (oscVar.d) {
                eVar.onPause();
            }
            eVar.onFragmentDestroy();
            eVar.setParentLayout(null);
        }
        sparseArray.remove(i);
    }

    @Override
    public final void clearViews() {
        psc pscVar = this.c;
        if (pscVar != null) {
            this.d = pscVar.getCurrentPosition();
        }
        SparseArray sparseArray = this.a;
        int size = sparseArray.size();
        for (int i = 0; i < size; i++) {
            osc oscVar = (osc) sparseArray.valueAt(i);
            if (oscVar != null) {
                e eVar = oscVar.a;
                if (oscVar.d) {
                    eVar.onPause();
                    oscVar.d = false;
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
        yp6 yp6Var = (yp6) this;
        this.b = new s86((byte) 2, context, yp6Var);
        psc pscVar = new psc(this, context);
        this.c = pscVar;
        int i = this.d;
        int i2 = i;
        if (i == -1) {
            ?? r2 = yp6Var.w;
            this.d = r2;
            i2 = r2;
        }
        pscVar.setPosition(i2);
        this.c.setAdapter(new ko0((byte) 10, context, this));
        this.b.addView(this.c, h3f.c(-1.0f, -1));
        s86 s86Var = this.b;
        this.fragmentView = s86Var;
        d3c d3cVar = new d3c(this, (byte) 14);
        WeakHashMap weakHashMap = rrc.a;
        jrc.i(s86Var, d3cVar);
        return this.fragmentView;
    }

    public final e d0() {
        psc pscVar = this.c;
        if (pscVar == null) {
            return null;
        }
        osc oscVar = (osc) this.a.get(pscVar.getCurrentPosition());
        if (oscVar == null) {
            return null;
        }
        return oscVar.a;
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
            osc oscVar = (osc) sparseArray.valueAt(i);
            if (oscVar != null) {
                e eVar = oscVar.a;
                if (eVar.fragmentView != null) {
                    arrayList.addAll(eVar.getThemeDescriptions());
                }
            }
        }
        return arrayList;
    }

    @Override
    public final boolean isLightStatusBar() {
        e d0 = d0();
        if (d0 != null && d0.fragmentView != null) {
            return d0.isLightStatusBar();
        }
        return super.isLightStatusBar();
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public boolean onBackPressed(boolean z) {
        bva bvaVar;
        if (hasShownSheet()) {
            if (z) {
                closeSheet();
                return false;
            }
        } else {
            e d0 = d0();
            if (d0 != null) {
                bvaVar = d0.getSimpleActionBar();
            } else {
                bvaVar = null;
            }
            if (bvaVar != null && (bvaVar.f0 != null || (!bvaVar.O && bvaVar.N))) {
                if (z) {
                    bvaVar.R();
                    return false;
                }
            } else if (d0 == null || d0.onBackPressed(z)) {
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
        a0();
    }

    @Override
    public final void onBecomeFullyVisible() {
        super.onBecomeFullyVisible();
        this.e = 1.0f;
        this.h = true;
        a0();
        checkSystemBarColors();
    }

    @Override
    public void onFragmentDestroy() {
        super.onFragmentDestroy();
        SparseArray sparseArray = this.a;
        int size = sparseArray.size();
        for (int i = 0; i < size; i++) {
            osc oscVar = (osc) sparseArray.valueAt(i);
            boolean z = oscVar.b;
            e eVar = oscVar.a;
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
        a0();
    }

    @Override
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        e d0 = d0();
        if (d0 != null) {
            d0.onRequestPermissionsResultFragment(i, strArr, iArr);
        }
    }

    @Override
    public void onResume() {
        super.onResume();
        this.f = true;
        checkSystemBarColors();
        a0();
    }

    @Override
    public void onThemeColorsChanged() {
        super.onThemeColorsChanged();
        SparseArray sparseArray = this.a;
        int size = sparseArray.size();
        for (int i = 0; i < size; i++) {
            osc oscVar = (osc) sparseArray.valueAt(i);
            if (oscVar != null) {
                e eVar = oscVar.a;
                if (eVar.fragmentView != null) {
                    try {
                        eVar.onThemeColorsChanged();
                    } catch (Exception e) {
                        bg4.g(e, true);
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
        a0();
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
            osc oscVar = (osc) sparseArray.valueAt(i2);
            if (oscVar != null) {
                oscVar.a.setTitleOverlayText(str, i, runnable);
            }
        }
    }

    @Override
    public final void setTitleOverlayTextIfActionBarAttached(String str, int i, Runnable runnable) {
        setTitleOverlayText(str, i, runnable);
    }
}

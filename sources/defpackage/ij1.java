package defpackage;

import android.app.Activity;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
public final class ij1 extends FrameLayout implements rle {
    public final int a;
    public final ule b;
    public final ArrayList c;
    public final ome d;
    public final lp4 e;
    public boolean f;
    public final gj1 h;
    public boolean n;
    public ubf r;
    public String s;
    public m4d w;
    public final HashMap x;
    public final HashMap y;

    public ij1(int i, ule uleVar, Activity activity) {
        super(activity);
        this.c = new ArrayList();
        this.x = new HashMap();
        this.y = new HashMap();
        this.a = i;
        this.b = uleVar;
        lp4 lp4Var = new lp4(getContext(), uleVar);
        this.e = lp4Var;
        lp4Var.setViewType(14);
        lp4Var.setVisibility(0);
        addView(lp4Var, euh.d(-1, 104.0f, 8388611, 16.0f, 13.0f, 16.0f, 6.0f));
        ome omeVar = new ome(activity, uleVar, (byte) 2);
        this.d = omeVar;
        omeVar.setClipToPadding(false);
        omeVar.setPadding(nm.M(16.0f), nm.M(13.0f), nm.M(16.0f), nm.M(6.0f));
        getContext();
        xb6 xb6Var = new xb6();
        xb6Var.i1(0);
        omeVar.setLayoutManager(xb6Var);
        omeVar.setAlpha(0.0f);
        gj1 gj1Var = new gj1(this, i, uleVar);
        this.h = gj1Var;
        omeVar.setAdapter(gj1Var);
        addView(omeVar, euh.c(130.0f, -1));
        omeVar.setOnItemClickListener(new t(this, (byte) 9));
        tg2 e = tg2.e(i);
        e.k(true);
        e.k(false);
        e.j(true);
        e.j(false);
        e.o(new hj1(this, i), true);
        if (!this.n) {
            nm.Y3(lp4Var, true, 1.0f, true, false);
        } else {
            nm.Y3(lp4Var, false, 1.0f, true, false);
        }
    }

    public final void a(String str, boolean z) {
        ArrayList arrayList;
        int U;
        this.s = str;
        int i = -1;
        int i2 = 0;
        while (true) {
            arrayList = this.c;
            boolean z2 = true;
            if (i2 >= arrayList.size()) {
                break;
            }
            hg2 hg2Var = (hg2) arrayList.get(i2);
            if (!TextUtils.equals(this.s, hg2Var.a()) && (!TextUtils.isEmpty(str) || !hg2Var.a.a)) {
                z2 = false;
            }
            hg2Var.d = z2;
            if (z2) {
                i = i2;
            }
            i2++;
        }
        ome omeVar = this.d;
        if (i >= 0 && !z && (omeVar.getLayoutManager() instanceof xb6)) {
            ((xb6) omeVar.getLayoutManager()).g1(i, (nm.q.x - nm.M(83.0f)) / 2);
        }
        for (int i3 = 0; i3 < omeVar.getChildCount(); i3++) {
            View childAt = omeVar.getChildAt(i3);
            if ((childAt instanceof zoe) && (U = RecyclerView.U(childAt)) >= 0 && U < arrayList.size()) {
                ((zoe) childAt).h(((hg2) arrayList.get(U)).d, true);
            }
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), i2);
    }

    public void setGalleryWallpaper(m4d m4dVar) {
        this.w = m4dVar;
        nm.e0(this.d, new ej1(this, (byte) 1));
        if (this.w != null) {
            ArrayList arrayList = this.c;
            if ((arrayList.isEmpty() || ((hg2) arrayList.get(0)).a.a) && this.f) {
                arrayList.add(0, new hg2(y24.a(this.a)));
                this.h.f();
            }
        }
    }

    public void setOnEmoticonSelected(ubf ubfVar) {
        this.r = ubfVar;
    }

    public void setWithRemovedStub(boolean z) {
        this.f = z;
    }

    @Override
    public final void updateColors() {
        ?? r0;
        gj1 gj1Var;
        ule uleVar = this.b;
        if (uleVar != null) {
            r0 = uleVar.a();
        } else {
            r0 = yle.I.o();
        }
        int i = 0;
        boolean z = false;
        while (true) {
            ArrayList arrayList = this.c;
            if (i >= arrayList.size()) {
                break;
            }
            hg2 hg2Var = (hg2) arrayList.get(i);
            if (hg2Var.c != r0) {
                hg2Var.c = r0;
                z = true;
            }
            i++;
        }
        ome omeVar = this.d;
        if (omeVar != null) {
            nm.e0(omeVar, new ej1(this, (byte) 0));
            if (z && (gj1Var = this.h) != null) {
                gj1Var.f();
            }
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}

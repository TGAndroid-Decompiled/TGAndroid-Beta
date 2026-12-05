package defpackage;

import android.app.Activity;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public final class vi1 extends FrameLayout implements evb {
    public final int a;
    public final hvb b;
    public final ArrayList c;
    public final bwb d;
    public final vn4 e;
    public boolean f;
    public final ti1 h;
    public boolean n;
    public fkc r;
    public String s;
    public TLRPC.WallPaper w;
    public final HashMap x;
    public final HashMap y;

    public vi1(int i, hvb hvbVar, Activity activity) {
        super(activity);
        this.c = new ArrayList();
        this.x = new HashMap();
        this.y = new HashMap();
        this.a = i;
        this.b = hvbVar;
        vn4 vn4Var = new vn4(getContext(), hvbVar);
        this.e = vn4Var;
        vn4Var.setViewType(14);
        vn4Var.setVisibility(0);
        addView(vn4Var, j0f.d(-1, 104.0f, 8388611, 16.0f, 13.0f, 16.0f, 6.0f));
        bwb bwbVar = new bwb(activity, hvbVar, (byte) 2);
        this.d = bwbVar;
        bwbVar.setClipToPadding(false);
        bwbVar.setPadding(pl.M(16.0f), pl.M(13.0f), pl.M(16.0f), pl.M(6.0f));
        getContext();
        g96 g96Var = new g96();
        g96Var.i1(0);
        bwbVar.setLayoutManager(g96Var);
        bwbVar.setAlpha(0.0f);
        ti1 ti1Var = new ti1(this, i, hvbVar);
        this.h = ti1Var;
        bwbVar.setAdapter(ti1Var);
        addView(bwbVar, j0f.c(130.0f, -1));
        bwbVar.setOnItemClickListener(new u(this, (byte) 8));
        qg2 e = qg2.e(i);
        e.k(true);
        e.k(false);
        e.j(true);
        e.j(false);
        e.o(new ui1(this, i), true);
        if (!this.n) {
            pl.V3(vn4Var, true, 1.0f, true, false);
        } else {
            pl.V3(vn4Var, false, 1.0f, true, false);
        }
    }

    public final void a(String str, boolean z) {
        ArrayList arrayList;
        int S;
        this.s = str;
        int i = -1;
        int i2 = 0;
        while (true) {
            arrayList = this.c;
            boolean z2 = true;
            if (i2 >= arrayList.size()) {
                break;
            }
            dg2 dg2Var = (dg2) arrayList.get(i2);
            if (!TextUtils.equals(this.s, dg2Var.a()) && (!TextUtils.isEmpty(str) || !dg2Var.a.a)) {
                z2 = false;
            }
            dg2Var.d = z2;
            if (z2) {
                i = i2;
            }
            i2++;
        }
        bwb bwbVar = this.d;
        if (i >= 0 && !z && (bwbVar.getLayoutManager() instanceof g96)) {
            ((g96) bwbVar.getLayoutManager()).g1(i, (pl.q.x - pl.M(83.0f)) / 2);
        }
        for (int i3 = 0; i3 < bwbVar.getChildCount(); i3++) {
            View childAt = bwbVar.getChildAt(i3);
            if ((childAt instanceof nyb) && (S = RecyclerView.S(childAt)) >= 0 && S < arrayList.size()) {
                ((nyb) childAt).h(((dg2) arrayList.get(S)).d, true);
            }
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), i2);
    }

    public void setGalleryWallpaper(TLRPC.WallPaper wallPaper) {
        this.w = wallPaper;
        pl.e0(this.d, new ri1(this, (byte) 1));
        if (this.w != null) {
            ArrayList arrayList = this.c;
            if ((arrayList.isEmpty() || ((dg2) arrayList.get(0)).a.a) && this.f) {
                arrayList.add(0, new dg2(i14.a(this.a)));
                this.h.f();
            }
        }
    }

    public void setOnEmoticonSelected(fkc fkcVar) {
        this.r = fkcVar;
    }

    public void setWithRemovedStub(boolean z) {
        this.f = z;
    }

    @Override
    public final void updateColors() {
        ?? r0;
        ti1 ti1Var;
        hvb hvbVar = this.b;
        if (hvbVar != null) {
            r0 = hvbVar.b();
        } else {
            r0 = lvb.I.o();
        }
        int i = 0;
        boolean z = false;
        while (true) {
            ArrayList arrayList = this.c;
            if (i >= arrayList.size()) {
                break;
            }
            dg2 dg2Var = (dg2) arrayList.get(i);
            if (dg2Var.c != r0) {
                dg2Var.c = r0;
                z = true;
            }
            i++;
        }
        bwb bwbVar = this.d;
        if (bwbVar != null) {
            pl.e0(bwbVar, new ri1(this, (byte) 0));
            if (z && (ti1Var = this.h) != null) {
                ti1Var.f();
            }
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}

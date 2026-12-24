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
public final class dj1 extends FrameLayout implements h0c {
    public final int a;
    public final k0c b;
    public final ArrayList c;
    public final f1c d;
    public final po4 e;
    public boolean f;
    public final bj1 h;
    public boolean n;
    public cqc r;
    public String s;
    public TLRPC.WallPaper w;
    public final HashMap x;
    public final HashMap y;

    public dj1(int i, k0c k0cVar, Activity activity) {
        super(activity);
        this.c = new ArrayList();
        this.x = new HashMap();
        this.y = new HashMap();
        this.a = i;
        this.b = k0cVar;
        po4 po4Var = new po4(getContext(), k0cVar);
        this.e = po4Var;
        po4Var.setViewType(14);
        po4Var.setVisibility(0);
        addView(po4Var, n6f.d(-1, 104.0f, 8388611, 16.0f, 13.0f, 16.0f, 6.0f));
        f1c f1cVar = new f1c(activity, k0cVar, (byte) 2);
        this.d = f1cVar;
        f1cVar.setClipToPadding(false);
        f1cVar.setPadding(bm.M(16.0f), bm.M(13.0f), bm.M(16.0f), bm.M(6.0f));
        getContext();
        cc6 cc6Var = new cc6();
        cc6Var.i1(0);
        f1cVar.setLayoutManager(cc6Var);
        f1cVar.setAlpha(0.0f);
        bj1 bj1Var = new bj1(this, i, k0cVar);
        this.h = bj1Var;
        f1cVar.setAdapter(bj1Var);
        addView(f1cVar, n6f.c(130.0f, -1));
        f1cVar.setOnItemClickListener(new u(this, (byte) 8));
        hh2 e = hh2.e(i);
        e.k(true);
        e.k(false);
        e.j(true);
        e.j(false);
        e.o(new cj1(this, i), true);
        if (!this.n) {
            bm.X3(po4Var, true, 1.0f, true, false);
        } else {
            bm.X3(po4Var, false, 1.0f, true, false);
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
            ug2 ug2Var = (ug2) arrayList.get(i2);
            if (!TextUtils.equals(this.s, ug2Var.a()) && (!TextUtils.isEmpty(str) || !ug2Var.a.a)) {
                z2 = false;
            }
            ug2Var.d = z2;
            if (z2) {
                i = i2;
            }
            i2++;
        }
        f1c f1cVar = this.d;
        if (i >= 0 && !z && (f1cVar.getLayoutManager() instanceof cc6)) {
            ((cc6) f1cVar.getLayoutManager()).g1(i, (bm.q.x - bm.M(83.0f)) / 2);
        }
        for (int i3 = 0; i3 < f1cVar.getChildCount(); i3++) {
            View childAt = f1cVar.getChildAt(i3);
            if ((childAt instanceof v3c) && (U = RecyclerView.U(childAt)) >= 0 && U < arrayList.size()) {
                ((v3c) childAt).h(((ug2) arrayList.get(U)).d, true);
            }
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), i2);
    }

    public void setGalleryWallpaper(TLRPC.WallPaper wallPaper) {
        this.w = wallPaper;
        bm.e0(this.d, new zi1(this, (byte) 1));
        if (this.w != null) {
            ArrayList arrayList = this.c;
            if ((arrayList.isEmpty() || ((ug2) arrayList.get(0)).a.a) && this.f) {
                arrayList.add(0, new ug2(e24.a(this.a)));
                this.h.f();
            }
        }
    }

    public void setOnEmoticonSelected(cqc cqcVar) {
        this.r = cqcVar;
    }

    public void setWithRemovedStub(boolean z) {
        this.f = z;
    }

    @Override
    public final void updateColors() {
        ?? r0;
        bj1 bj1Var;
        k0c k0cVar = this.b;
        if (k0cVar != null) {
            r0 = k0cVar.a();
        } else {
            r0 = p0c.I.o();
        }
        int i = 0;
        boolean z = false;
        while (true) {
            ArrayList arrayList = this.c;
            if (i >= arrayList.size()) {
                break;
            }
            ug2 ug2Var = (ug2) arrayList.get(i);
            if (ug2Var.c != r0) {
                ug2Var.c = r0;
                z = true;
            }
            i++;
        }
        f1c f1cVar = this.d;
        if (f1cVar != null) {
            bm.e0(f1cVar, new zi1(this, (byte) 0));
            if (z && (bj1Var = this.h) != null) {
                bj1Var.f();
            }
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}

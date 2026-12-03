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
public final class vi1 extends FrameLayout implements otb {
    public final int a;
    public final rtb b;
    public final ArrayList c;
    public final mub d;
    public final kn4 e;
    public boolean f;
    public final ti1 h;
    public boolean n;
    public pic r;
    public String s;
    public TLRPC.WallPaper w;
    public final HashMap x;
    public final HashMap y;

    public vi1(int i, rtb rtbVar, Activity activity) {
        super(activity);
        this.c = new ArrayList();
        this.x = new HashMap();
        this.y = new HashMap();
        this.a = i;
        this.b = rtbVar;
        kn4 kn4Var = new kn4(getContext(), rtbVar);
        this.e = kn4Var;
        kn4Var.setViewType(14);
        kn4Var.setVisibility(0);
        addView(kn4Var, sye.d(-1, 104.0f, 8388611, 16.0f, 13.0f, 16.0f, 6.0f));
        mub mubVar = new mub(activity, rtbVar, (byte) 2);
        this.d = mubVar;
        mubVar.setClipToPadding(false);
        mubVar.setPadding(ol.M(16.0f), ol.M(13.0f), ol.M(16.0f), ol.M(6.0f));
        getContext();
        u86 u86Var = new u86();
        u86Var.i1(0);
        mubVar.setLayoutManager(u86Var);
        mubVar.setAlpha(0.0f);
        ti1 ti1Var = new ti1(this, i, rtbVar);
        this.h = ti1Var;
        mubVar.setAdapter(ti1Var);
        addView(mubVar, sye.c(130.0f, -1));
        mubVar.setOnItemClickListener(new u(this, (byte) 8));
        qg2 e = qg2.e(i);
        e.k(true);
        e.k(false);
        e.j(true);
        e.j(false);
        e.o(new ui1(this, i), true);
        if (!this.n) {
            ol.U3(kn4Var, true, 1.0f, true, false);
        } else {
            ol.U3(kn4Var, false, 1.0f, true, false);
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
        mub mubVar = this.d;
        if (i >= 0 && !z && (mubVar.getLayoutManager() instanceof u86)) {
            ((u86) mubVar.getLayoutManager()).g1(i, (ol.q.x - ol.M(83.0f)) / 2);
        }
        for (int i3 = 0; i3 < mubVar.getChildCount(); i3++) {
            View childAt = mubVar.getChildAt(i3);
            if ((childAt instanceof wwb) && (S = RecyclerView.S(childAt)) >= 0 && S < arrayList.size()) {
                ((wwb) childAt).h(((dg2) arrayList.get(S)).d, true);
            }
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), i2);
    }

    public void setGalleryWallpaper(TLRPC.WallPaper wallPaper) {
        this.w = wallPaper;
        ol.e0(this.d, new ri1(this, (byte) 1));
        if (this.w != null) {
            ArrayList arrayList = this.c;
            if ((arrayList.isEmpty() || ((dg2) arrayList.get(0)).a.a) && this.f) {
                arrayList.add(0, new dg2(h14.a(this.a)));
                this.h.f();
            }
        }
    }

    public void setOnEmoticonSelected(pic picVar) {
        this.r = picVar;
    }

    public void setWithRemovedStub(boolean z) {
        this.f = z;
    }

    @Override
    public final void updateColors() {
        ?? r0;
        ti1 ti1Var;
        rtb rtbVar = this.b;
        if (rtbVar != null) {
            r0 = rtbVar.b();
        } else {
            r0 = wtb.I.o();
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
        mub mubVar = this.d;
        if (mubVar != null) {
            ol.e0(mubVar, new ri1(this, (byte) 0));
            if (z && (ti1Var = this.h) != null) {
                ti1Var.f();
            }
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}

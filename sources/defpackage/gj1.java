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
public final class gj1 extends FrameLayout implements xxb {
    public final int a;
    public final ayb b;
    public final ArrayList c;
    public final uyb d;
    public final ro4 e;
    public boolean f;
    public final ej1 h;
    public boolean n;
    public zmc r;
    public String s;
    public TLRPC.WallPaper w;
    public final HashMap x;
    public final HashMap y;

    public gj1(int i, ayb aybVar, Activity activity) {
        super(activity);
        this.c = new ArrayList();
        this.x = new HashMap();
        this.y = new HashMap();
        this.a = i;
        this.b = aybVar;
        ro4 ro4Var = new ro4(getContext(), aybVar);
        this.e = ro4Var;
        ro4Var.setViewType(14);
        ro4Var.setVisibility(0);
        addView(ro4Var, j3f.d(-1, 104.0f, 8388611, 16.0f, 13.0f, 16.0f, 6.0f));
        uyb uybVar = new uyb(activity, aybVar, (byte) 2);
        this.d = uybVar;
        uybVar.setClipToPadding(false);
        uybVar.setPadding(bm.M(16.0f), bm.M(13.0f), bm.M(16.0f), bm.M(6.0f));
        getContext();
        ob6 ob6Var = new ob6();
        ob6Var.i1(0);
        uybVar.setLayoutManager(ob6Var);
        uybVar.setAlpha(0.0f);
        ej1 ej1Var = new ej1(this, i, aybVar);
        this.h = ej1Var;
        uybVar.setAdapter(ej1Var);
        addView(uybVar, j3f.c(130.0f, -1));
        uybVar.setOnItemClickListener(new u(this, (byte) 8));
        hh2 e = hh2.e(i);
        e.k(true);
        e.k(false);
        e.j(true);
        e.j(false);
        e.o(new fj1(this, i), true);
        if (!this.n) {
            bm.W3(ro4Var, true, 1.0f, true, false);
        } else {
            bm.W3(ro4Var, false, 1.0f, true, false);
        }
    }

    public final void a(String str, boolean z) {
        ArrayList arrayList;
        int T;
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
        uyb uybVar = this.d;
        if (i >= 0 && !z && (uybVar.getLayoutManager() instanceof ob6)) {
            ((ob6) uybVar.getLayoutManager()).g1(i, (bm.q.x - bm.M(83.0f)) / 2);
        }
        for (int i3 = 0; i3 < uybVar.getChildCount(); i3++) {
            View childAt = uybVar.getChildAt(i3);
            if ((childAt instanceof j1c) && (T = RecyclerView.T(childAt)) >= 0 && T < arrayList.size()) {
                ((j1c) childAt).h(((ug2) arrayList.get(T)).d, true);
            }
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), i2);
    }

    public void setGalleryWallpaper(TLRPC.WallPaper wallPaper) {
        this.w = wallPaper;
        bm.e0(this.d, new cj1(this, (byte) 1));
        if (this.w != null) {
            ArrayList arrayList = this.c;
            if ((arrayList.isEmpty() || ((ug2) arrayList.get(0)).a.a) && this.f) {
                arrayList.add(0, new ug2(f24.a(this.a)));
                this.h.f();
            }
        }
    }

    public void setOnEmoticonSelected(zmc zmcVar) {
        this.r = zmcVar;
    }

    public void setWithRemovedStub(boolean z) {
        this.f = z;
    }

    @Override
    public final void updateColors() {
        ?? r0;
        ej1 ej1Var;
        ayb aybVar = this.b;
        if (aybVar != null) {
            r0 = aybVar.a();
        } else {
            r0 = eyb.I.o();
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
        uyb uybVar = this.d;
        if (uybVar != null) {
            bm.e0(uybVar, new cj1(this, (byte) 0));
            if (z && (ej1Var = this.h) != null) {
                ej1Var.f();
            }
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}

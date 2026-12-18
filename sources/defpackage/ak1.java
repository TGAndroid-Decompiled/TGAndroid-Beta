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
public final class ak1 extends FrameLayout implements c6c {
    public final int a;
    public final f6c b;
    public final ArrayList c;
    public final a7c d;
    public final js4 e;
    public boolean f;
    public final yj1 h;
    public boolean n;
    public yvc r;
    public String s;
    public TLRPC.WallPaper w;
    public final HashMap x;
    public final HashMap y;

    public ak1(int i, f6c f6cVar, Activity activity) {
        super(activity);
        this.c = new ArrayList();
        this.x = new HashMap();
        this.y = new HashMap();
        this.a = i;
        this.b = f6cVar;
        js4 js4Var = new js4(getContext(), f6cVar);
        this.e = js4Var;
        js4Var.setViewType(14);
        js4Var.setVisibility(0);
        addView(js4Var, zdf.d(-1, 104.0f, 8388611, 16.0f, 13.0f, 16.0f, 6.0f));
        a7c a7cVar = new a7c(activity, f6cVar, (byte) 2);
        this.d = a7cVar;
        a7cVar.setClipToPadding(false);
        a7cVar.setPadding(cm.M(16.0f), cm.M(13.0f), cm.M(16.0f), cm.M(6.0f));
        getContext();
        ug6 ug6Var = new ug6();
        ug6Var.i1(0);
        a7cVar.setLayoutManager(ug6Var);
        a7cVar.setAlpha(0.0f);
        yj1 yj1Var = new yj1(this, i, f6cVar);
        this.h = yj1Var;
        a7cVar.setAdapter(yj1Var);
        addView(a7cVar, zdf.c(130.0f, -1));
        a7cVar.setOnItemClickListener(new t(this, (byte) 8));
        ki2 e = ki2.e(i);
        e.k(true);
        e.k(false);
        e.j(true);
        e.j(false);
        e.o(new zj1(this, i), true);
        if (!this.n) {
            cm.W3(js4Var, true, 1.0f, true, false);
        } else {
            cm.W3(js4Var, false, 1.0f, true, false);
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
            xh2 xh2Var = (xh2) arrayList.get(i2);
            if (!TextUtils.equals(this.s, xh2Var.a()) && (!TextUtils.isEmpty(str) || !xh2Var.a.a)) {
                z2 = false;
            }
            xh2Var.d = z2;
            if (z2) {
                i = i2;
            }
            i2++;
        }
        a7c a7cVar = this.d;
        if (i >= 0 && !z && (a7cVar.getLayoutManager() instanceof ug6)) {
            ((ug6) a7cVar.getLayoutManager()).g1(i, (cm.q.x - cm.M(83.0f)) / 2);
        }
        for (int i3 = 0; i3 < a7cVar.getChildCount(); i3++) {
            View childAt = a7cVar.getChildAt(i3);
            if ((childAt instanceof q9c) && (U = RecyclerView.U(childAt)) >= 0 && U < arrayList.size()) {
                ((q9c) childAt).h(((xh2) arrayList.get(U)).d, true);
            }
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), i2);
    }

    public void setGalleryWallpaper(TLRPC.WallPaper wallPaper) {
        this.w = wallPaper;
        cm.e0(this.d, new wj1(this, (byte) 1));
        if (this.w != null) {
            ArrayList arrayList = this.c;
            if ((arrayList.isEmpty() || ((xh2) arrayList.get(0)).a.a) && this.f) {
                arrayList.add(0, new xh2(a54.a(this.a)));
                this.h.f();
            }
        }
    }

    public void setOnEmoticonSelected(yvc yvcVar) {
        this.r = yvcVar;
    }

    public void setWithRemovedStub(boolean z) {
        this.f = z;
    }

    @Override
    public final void updateColors() {
        ?? r0;
        yj1 yj1Var;
        f6c f6cVar = this.b;
        if (f6cVar != null) {
            r0 = f6cVar.a();
        } else {
            r0 = j6c.I.o();
        }
        int i = 0;
        boolean z = false;
        while (true) {
            ArrayList arrayList = this.c;
            if (i >= arrayList.size()) {
                break;
            }
            xh2 xh2Var = (xh2) arrayList.get(i);
            if (xh2Var.c != r0) {
                xh2Var.c = r0;
                z = true;
            }
            i++;
        }
        a7c a7cVar = this.d;
        if (a7cVar != null) {
            cm.e0(a7cVar, new wj1(this, (byte) 0));
            if (z && (yj1Var = this.h) != null) {
                yj1Var.f();
            }
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}

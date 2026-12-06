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
public final class bj1 extends FrameLayout implements kvb {
    public final int a;
    public final nvb b;
    public final ArrayList c;
    public final iwb d;
    public final wn4 e;
    public boolean f;
    public final zi1 h;
    public boolean n;
    public mkc r;
    public String s;
    public TLRPC.WallPaper w;
    public final HashMap x;
    public final HashMap y;

    public bj1(int i, nvb nvbVar, Activity activity) {
        super(activity);
        this.c = new ArrayList();
        this.x = new HashMap();
        this.y = new HashMap();
        this.a = i;
        this.b = nvbVar;
        wn4 wn4Var = new wn4(getContext(), nvbVar);
        this.e = wn4Var;
        wn4Var.setViewType(14);
        wn4Var.setVisibility(0);
        addView(wn4Var, n0f.d(-1, 104.0f, 8388611, 16.0f, 13.0f, 16.0f, 6.0f));
        iwb iwbVar = new iwb(activity, nvbVar, (byte) 2);
        this.d = iwbVar;
        iwbVar.setClipToPadding(false);
        iwbVar.setPadding(ul.M(16.0f), ul.M(13.0f), ul.M(16.0f), ul.M(6.0f));
        getContext();
        l96 l96Var = new l96();
        l96Var.i1(0);
        iwbVar.setLayoutManager(l96Var);
        iwbVar.setAlpha(0.0f);
        zi1 zi1Var = new zi1(this, i, nvbVar);
        this.h = zi1Var;
        iwbVar.setAdapter(zi1Var);
        addView(iwbVar, n0f.c(130.0f, -1));
        iwbVar.setOnItemClickListener(new u(this, (byte) 8));
        vg2 e = vg2.e(i);
        e.k(true);
        e.k(false);
        e.j(true);
        e.j(false);
        e.o(new aj1(this, i), true);
        if (!this.n) {
            ul.V3(wn4Var, true, 1.0f, true, false);
        } else {
            ul.V3(wn4Var, false, 1.0f, true, false);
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
            ig2 ig2Var = (ig2) arrayList.get(i2);
            if (!TextUtils.equals(this.s, ig2Var.a()) && (!TextUtils.isEmpty(str) || !ig2Var.a.a)) {
                z2 = false;
            }
            ig2Var.d = z2;
            if (z2) {
                i = i2;
            }
            i2++;
        }
        iwb iwbVar = this.d;
        if (i >= 0 && !z && (iwbVar.getLayoutManager() instanceof l96)) {
            ((l96) iwbVar.getLayoutManager()).g1(i, (ul.q.x - ul.M(83.0f)) / 2);
        }
        for (int i3 = 0; i3 < iwbVar.getChildCount(); i3++) {
            View childAt = iwbVar.getChildAt(i3);
            if ((childAt instanceof uyb) && (S = RecyclerView.S(childAt)) >= 0 && S < arrayList.size()) {
                ((uyb) childAt).h(((ig2) arrayList.get(S)).d, true);
            }
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), i2);
    }

    public void setGalleryWallpaper(TLRPC.WallPaper wallPaper) {
        this.w = wallPaper;
        ul.e0(this.d, new xi1(this, (byte) 1));
        if (this.w != null) {
            ArrayList arrayList = this.c;
            if ((arrayList.isEmpty() || ((ig2) arrayList.get(0)).a.a) && this.f) {
                arrayList.add(0, new ig2(m14.a(this.a)));
                this.h.f();
            }
        }
    }

    public void setOnEmoticonSelected(mkc mkcVar) {
        this.r = mkcVar;
    }

    public void setWithRemovedStub(boolean z) {
        this.f = z;
    }

    @Override
    public final void updateColors() {
        ?? r0;
        zi1 zi1Var;
        nvb nvbVar = this.b;
        if (nvbVar != null) {
            r0 = nvbVar.b();
        } else {
            r0 = svb.I.o();
        }
        int i = 0;
        boolean z = false;
        while (true) {
            ArrayList arrayList = this.c;
            if (i >= arrayList.size()) {
                break;
            }
            ig2 ig2Var = (ig2) arrayList.get(i);
            if (ig2Var.c != r0) {
                ig2Var.c = r0;
                z = true;
            }
            i++;
        }
        iwb iwbVar = this.d;
        if (iwbVar != null) {
            ul.e0(iwbVar, new xi1(this, (byte) 0));
            if (z && (zi1Var = this.h) != null) {
                zi1Var.f();
            }
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}

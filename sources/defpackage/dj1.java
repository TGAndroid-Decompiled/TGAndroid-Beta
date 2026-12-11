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
public final class dj1 extends FrameLayout implements bwb {
    public final int a;
    public final ewb b;
    public final ArrayList c;
    public final zwb d;
    public final ao4 e;
    public boolean f;
    public final bj1 h;
    public boolean n;
    public xkc r;
    public String s;
    public TLRPC.WallPaper w;
    public final HashMap x;
    public final HashMap y;

    public dj1(int i, ewb ewbVar, Activity activity) {
        super(activity);
        this.c = new ArrayList();
        this.x = new HashMap();
        this.y = new HashMap();
        this.a = i;
        this.b = ewbVar;
        ao4 ao4Var = new ao4(getContext(), ewbVar);
        this.e = ao4Var;
        ao4Var.setViewType(14);
        ao4Var.setVisibility(0);
        addView(ao4Var, b1f.d(-1, 104.0f, 8388611, 16.0f, 13.0f, 16.0f, 6.0f));
        zwb zwbVar = new zwb(activity, ewbVar, (byte) 2);
        this.d = zwbVar;
        zwbVar.setClipToPadding(false);
        zwbVar.setPadding(am.M(16.0f), am.M(13.0f), am.M(16.0f), am.M(6.0f));
        getContext();
        pa6 pa6Var = new pa6();
        pa6Var.i1(0);
        zwbVar.setLayoutManager(pa6Var);
        zwbVar.setAlpha(0.0f);
        bj1 bj1Var = new bj1(this, i, ewbVar);
        this.h = bj1Var;
        zwbVar.setAdapter(bj1Var);
        addView(zwbVar, b1f.c(130.0f, -1));
        zwbVar.setOnItemClickListener(new u(this, (byte) 8));
        yg2 e = yg2.e(i);
        e.k(true);
        e.k(false);
        e.j(true);
        e.j(false);
        e.o(new cj1(this, i), true);
        if (!this.n) {
            am.W3(ao4Var, true, 1.0f, true, false);
        } else {
            am.W3(ao4Var, false, 1.0f, true, false);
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
            lg2 lg2Var = (lg2) arrayList.get(i2);
            if (!TextUtils.equals(this.s, lg2Var.a()) && (!TextUtils.isEmpty(str) || !lg2Var.a.a)) {
                z2 = false;
            }
            lg2Var.d = z2;
            if (z2) {
                i = i2;
            }
            i2++;
        }
        zwb zwbVar = this.d;
        if (i >= 0 && !z && (zwbVar.getLayoutManager() instanceof pa6)) {
            ((pa6) zwbVar.getLayoutManager()).g1(i, (am.q.x - am.M(83.0f)) / 2);
        }
        for (int i3 = 0; i3 < zwbVar.getChildCount(); i3++) {
            View childAt = zwbVar.getChildAt(i3);
            if ((childAt instanceof jzb) && (S = RecyclerView.S(childAt)) >= 0 && S < arrayList.size()) {
                ((jzb) childAt).h(((lg2) arrayList.get(S)).d, true);
            }
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), i2);
    }

    public void setGalleryWallpaper(TLRPC.WallPaper wallPaper) {
        this.w = wallPaper;
        am.e0(this.d, new zi1(this, (byte) 1));
        if (this.w != null) {
            ArrayList arrayList = this.c;
            if ((arrayList.isEmpty() || ((lg2) arrayList.get(0)).a.a) && this.f) {
                arrayList.add(0, new lg2(p14.a(this.a)));
                this.h.f();
            }
        }
    }

    public void setOnEmoticonSelected(xkc xkcVar) {
        this.r = xkcVar;
    }

    public void setWithRemovedStub(boolean z) {
        this.f = z;
    }

    @Override
    public final void updateColors() {
        ?? r0;
        bj1 bj1Var;
        ewb ewbVar = this.b;
        if (ewbVar != null) {
            r0 = ewbVar.b();
        } else {
            r0 = jwb.I.o();
        }
        int i = 0;
        boolean z = false;
        while (true) {
            ArrayList arrayList = this.c;
            if (i >= arrayList.size()) {
                break;
            }
            lg2 lg2Var = (lg2) arrayList.get(i);
            if (lg2Var.c != r0) {
                lg2Var.c = r0;
                z = true;
            }
            i++;
        }
        zwb zwbVar = this.d;
        if (zwbVar != null) {
            am.e0(zwbVar, new zi1(this, (byte) 0));
            if (z && (bj1Var = this.h) != null) {
                bj1Var.f();
            }
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}

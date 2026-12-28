package defpackage;

import android.app.Activity;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
public final class hj1 extends FrameLayout implements tie {
    public final int a;
    public final wie b;
    public final ArrayList c;
    public final qje d;
    public final kp4 e;
    public boolean f;
    public final fj1 h;
    public boolean n;
    public d8f r;
    public String s;
    public s1d w;
    public final HashMap x;
    public final HashMap y;

    public hj1(int i, wie wieVar, Activity activity) {
        super(activity);
        this.c = new ArrayList();
        this.x = new HashMap();
        this.y = new HashMap();
        this.a = i;
        this.b = wieVar;
        kp4 kp4Var = new kp4(getContext(), wieVar);
        this.e = kp4Var;
        kp4Var.setViewType(14);
        kp4Var.setVisibility(0);
        addView(kp4Var, nqh.d(-1, 104.0f, 8388611, 16.0f, 13.0f, 16.0f, 6.0f));
        qje qjeVar = new qje(activity, wieVar, (byte) 2);
        this.d = qjeVar;
        qjeVar.setClipToPadding(false);
        qjeVar.setPadding(nm.M(16.0f), nm.M(13.0f), nm.M(16.0f), nm.M(6.0f));
        getContext();
        tb6 tb6Var = new tb6();
        tb6Var.i1(0);
        qjeVar.setLayoutManager(tb6Var);
        qjeVar.setAlpha(0.0f);
        fj1 fj1Var = new fj1(this, i, wieVar);
        this.h = fj1Var;
        qjeVar.setAdapter(fj1Var);
        addView(qjeVar, nqh.c(130.0f, -1));
        qjeVar.setOnItemClickListener(new t(this, (byte) 9));
        sg2 e = sg2.e(i);
        e.k(true);
        e.k(false);
        e.j(true);
        e.j(false);
        e.o(new gj1(this, i), true);
        if (!this.n) {
            nm.Y3(kp4Var, true, 1.0f, true, false);
        } else {
            nm.Y3(kp4Var, false, 1.0f, true, false);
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
            gg2 gg2Var = (gg2) arrayList.get(i2);
            if (!TextUtils.equals(this.s, gg2Var.a()) && (!TextUtils.isEmpty(str) || !gg2Var.a.a)) {
                z2 = false;
            }
            gg2Var.d = z2;
            if (z2) {
                i = i2;
            }
            i2++;
        }
        qje qjeVar = this.d;
        if (i >= 0 && !z && (qjeVar.getLayoutManager() instanceof tb6)) {
            ((tb6) qjeVar.getLayoutManager()).g1(i, (nm.q.x - nm.M(83.0f)) / 2);
        }
        for (int i3 = 0; i3 < qjeVar.getChildCount(); i3++) {
            View childAt = qjeVar.getChildAt(i3);
            if ((childAt instanceof bme) && (U = RecyclerView.U(childAt)) >= 0 && U < arrayList.size()) {
                ((bme) childAt).h(((gg2) arrayList.get(U)).d, true);
            }
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), i2);
    }

    public void setGalleryWallpaper(s1d s1dVar) {
        this.w = s1dVar;
        nm.e0(this.d, new dj1(this, (byte) 1));
        if (this.w != null) {
            ArrayList arrayList = this.c;
            if ((arrayList.isEmpty() || ((gg2) arrayList.get(0)).a.a) && this.f) {
                arrayList.add(0, new gg2(x24.a(this.a)));
                this.h.f();
            }
        }
    }

    public void setOnEmoticonSelected(d8f d8fVar) {
        this.r = d8fVar;
    }

    public void setWithRemovedStub(boolean z) {
        this.f = z;
    }

    @Override
    public final void updateColors() {
        ?? r0;
        fj1 fj1Var;
        wie wieVar = this.b;
        if (wieVar != null) {
            r0 = wieVar.a();
        } else {
            r0 = aje.I.o();
        }
        int i = 0;
        boolean z = false;
        while (true) {
            ArrayList arrayList = this.c;
            if (i >= arrayList.size()) {
                break;
            }
            gg2 gg2Var = (gg2) arrayList.get(i);
            if (gg2Var.c != r0) {
                gg2Var.c = r0;
                z = true;
            }
            i++;
        }
        qje qjeVar = this.d;
        if (qjeVar != null) {
            nm.e0(qjeVar, new dj1(this, (byte) 0));
            if (z && (fj1Var = this.h) != null) {
                fj1Var.f();
            }
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}

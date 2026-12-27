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
public final class sk1 extends FrameLayout implements hrd {
    public final int a;
    public final krd b;
    public final ArrayList c;
    public final esd d;
    public final it4 e;
    public boolean f;
    public final qk1 h;
    public boolean n;
    public qhe r;
    public String s;
    public TLRPC.WallPaper w;
    public final HashMap x;
    public final HashMap y;

    public sk1(int i, krd krdVar, Activity activity) {
        super(activity);
        this.c = new ArrayList();
        this.x = new HashMap();
        this.y = new HashMap();
        this.a = i;
        this.b = krdVar;
        it4 it4Var = new it4(getContext(), krdVar);
        this.e = it4Var;
        it4Var.setViewType(14);
        it4Var.setVisibility(0);
        addView(it4Var, tzg.d(-1, 104.0f, 8388611, 16.0f, 13.0f, 16.0f, 6.0f));
        esd esdVar = new esd(activity, krdVar, (byte) 2);
        this.d = esdVar;
        esdVar.setClipToPadding(false);
        esdVar.setPadding(an.M(16.0f), an.M(13.0f), an.M(16.0f), an.M(6.0f));
        getContext();
        xh6 xh6Var = new xh6();
        xh6Var.i1(0);
        esdVar.setLayoutManager(xh6Var);
        esdVar.setAlpha(0.0f);
        qk1 qk1Var = new qk1(this, i, krdVar);
        this.h = qk1Var;
        esdVar.setAdapter(qk1Var);
        addView(esdVar, tzg.c(130.0f, -1));
        esdVar.setOnItemClickListener(new t(this, (byte) 9));
        fj2 e = fj2.e(i);
        e.k(true);
        e.k(false);
        e.j(true);
        e.j(false);
        e.o(new rk1(this, i), true);
        if (!this.n) {
            an.Y3(it4Var, true, 1.0f, true, false);
        } else {
            an.Y3(it4Var, false, 1.0f, true, false);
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
            si2 si2Var = (si2) arrayList.get(i2);
            if (!TextUtils.equals(this.s, si2Var.a()) && (!TextUtils.isEmpty(str) || !si2Var.a.a)) {
                z2 = false;
            }
            si2Var.d = z2;
            if (z2) {
                i = i2;
            }
            i2++;
        }
        esd esdVar = this.d;
        if (i >= 0 && !z && (esdVar.getLayoutManager() instanceof xh6)) {
            ((xh6) esdVar.getLayoutManager()).g1(i, (an.q.x - an.M(83.0f)) / 2);
        }
        for (int i3 = 0; i3 < esdVar.getChildCount(); i3++) {
            View childAt = esdVar.getChildAt(i3);
            if ((childAt instanceof wud) && (U = RecyclerView.U(childAt)) >= 0 && U < arrayList.size()) {
                ((wud) childAt).h(((si2) arrayList.get(U)).d, true);
            }
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), i2);
    }

    public void setGalleryWallpaper(TLRPC.WallPaper wallPaper) {
        this.w = wallPaper;
        an.e0(this.d, new ok1(this, (byte) 1));
        if (this.w != null) {
            ArrayList arrayList = this.c;
            if ((arrayList.isEmpty() || ((si2) arrayList.get(0)).a.a) && this.f) {
                arrayList.add(0, new si2(b64.a(this.a)));
                this.h.f();
            }
        }
    }

    public void setOnEmoticonSelected(qhe qheVar) {
        this.r = qheVar;
    }

    public void setWithRemovedStub(boolean z) {
        this.f = z;
    }

    @Override
    public final void updateColors() {
        ?? r0;
        qk1 qk1Var;
        krd krdVar = this.b;
        if (krdVar != null) {
            r0 = krdVar.a();
        } else {
            r0 = ord.I.o();
        }
        int i = 0;
        boolean z = false;
        while (true) {
            ArrayList arrayList = this.c;
            if (i >= arrayList.size()) {
                break;
            }
            si2 si2Var = (si2) arrayList.get(i);
            if (si2Var.c != r0) {
                si2Var.c = r0;
                z = true;
            }
            i++;
        }
        esd esdVar = this.d;
        if (esdVar != null) {
            an.e0(esdVar, new ok1(this, (byte) 0));
            if (z && (qk1Var = this.h) != null) {
                qk1Var.f();
            }
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}

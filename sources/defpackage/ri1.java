package defpackage;

import android.app.Activity;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
public final class ri1 extends FrameLayout implements tue {
    public final int a;
    public final wue b;
    public final ArrayList c;
    public final pve d;
    public final zm4 e;
    public boolean f;
    public final qi1 h;
    public boolean n;
    public yjf r;
    public String s;
    public ibd w;
    public final HashMap x;
    public final HashMap y;

    public ri1(int i, wue wueVar, Activity activity) {
        super(activity);
        this.c = new ArrayList();
        this.x = new HashMap();
        this.y = new HashMap();
        this.a = i;
        this.b = wueVar;
        zm4 zm4Var = new zm4(getContext(), wueVar);
        this.e = zm4Var;
        zm4Var.setViewType(14);
        zm4Var.setVisibility(0);
        addView(zm4Var, g2i.d(-1, 104.0f, 8388611, 16.0f, 13.0f, 16.0f, 6.0f));
        pve pveVar = new pve(activity, wueVar, (byte) 2);
        this.d = pveVar;
        pveVar.setClipToPadding(false);
        pveVar.setPadding(pm.M(16.0f), pm.M(13.0f), pm.M(16.0f), pm.M(6.0f));
        getContext();
        l86 l86Var = new l86();
        l86Var.i1(0);
        pveVar.setLayoutManager(l86Var);
        pveVar.setAlpha(0.0f);
        qi1 qi1Var = new qi1(this, i, wueVar);
        this.h = qi1Var;
        pveVar.setAdapter(qi1Var);
        addView(pveVar, g2i.c(130.0f, -1));
        pveVar.setOnItemClickListener(new t(this, (byte) 9));
        gf2 e = gf2.e(i);
        e.k(true);
        e.k(false);
        e.j(true);
        e.j(false);
        e.o(new pe(this, i, (byte) 4), true);
        if (!this.n) {
            pm.Y3(zm4Var, true, 1.0f, true, false);
        } else {
            pm.Y3(zm4Var, false, 1.0f, true, false);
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
            ve2 ve2Var = (ve2) arrayList.get(i2);
            if (!TextUtils.equals(this.s, ve2Var.a()) && (!TextUtils.isEmpty(str) || !ve2Var.a.a)) {
                z2 = false;
            }
            ve2Var.d = z2;
            if (z2) {
                i = i2;
            }
            i2++;
        }
        pve pveVar = this.d;
        if (i >= 0 && !z && (pveVar.getLayoutManager() instanceof l86)) {
            ((l86) pveVar.getLayoutManager()).g1(i, (pm.q.x - pm.M(83.0f)) / 2);
        }
        for (int i3 = 0; i3 < pveVar.getChildCount(); i3++) {
            View childAt = pveVar.getChildAt(i3);
            if ((childAt instanceof vxe) && (U = RecyclerView.U(childAt)) >= 0 && U < arrayList.size()) {
                ((vxe) childAt).h(((ve2) arrayList.get(U)).d, true);
            }
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), i2);
    }

    public void setGalleryWallpaper(ibd ibdVar) {
        this.w = ibdVar;
        pm.e0(this.d, new oi1(this, (byte) 1));
        if (this.w != null) {
            ArrayList arrayList = this.c;
            if ((arrayList.isEmpty() || ((ve2) arrayList.get(0)).a.a) && this.f) {
                arrayList.add(0, new ve2(e14.a(this.a)));
                this.h.f();
            }
        }
    }

    public void setOnEmoticonSelected(yjf yjfVar) {
        this.r = yjfVar;
    }

    public void setWithRemovedStub(boolean z) {
        this.f = z;
    }

    @Override
    public final void updateColors() {
        ?? r0;
        qi1 qi1Var;
        wue wueVar = this.b;
        if (wueVar != null) {
            r0 = wueVar.a();
        } else {
            r0 = ave.I.o();
        }
        int i = 0;
        boolean z = false;
        while (true) {
            ArrayList arrayList = this.c;
            if (i >= arrayList.size()) {
                break;
            }
            ve2 ve2Var = (ve2) arrayList.get(i);
            if (ve2Var.c != r0) {
                ve2Var.c = r0;
                z = true;
            }
            i++;
        }
        pve pveVar = this.d;
        if (pveVar != null) {
            pm.e0(pveVar, new oi1(this, (byte) 0));
            if (z && (qi1Var = this.h) != null) {
                qi1Var.f();
            }
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}

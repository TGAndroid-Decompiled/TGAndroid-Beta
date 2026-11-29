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
public final class ui1 extends FrameLayout implements tqb {
    public final int a;
    public final wqb b;
    public final ArrayList c;
    public final srb d;
    public final xl4 e;
    public boolean f;
    public final si1 h;
    public boolean n;
    public rfc r;
    public String s;
    public TLRPC.WallPaper w;
    public final HashMap x;
    public final HashMap y;

    public ui1(int i, wqb wqbVar, Activity activity) {
        super(activity);
        this.c = new ArrayList();
        this.x = new HashMap();
        this.y = new HashMap();
        this.a = i;
        this.b = wqbVar;
        xl4 xl4Var = new xl4(getContext(), wqbVar);
        this.e = xl4Var;
        xl4Var.setViewType(14);
        xl4Var.setVisibility(0);
        addView(xl4Var, dve.d(-1, 104.0f, 8388611, 16.0f, 13.0f, 16.0f, 6.0f));
        srb srbVar = new srb(activity, wqbVar, (byte) 2);
        this.d = srbVar;
        srbVar.setClipToPadding(false);
        srbVar.setPadding(hm.L(16.0f), hm.L(13.0f), hm.L(16.0f), hm.L(6.0f));
        getContext();
        v66 v66Var = new v66();
        v66Var.i1(0);
        srbVar.setLayoutManager(v66Var);
        srbVar.setAlpha(0.0f);
        si1 si1Var = new si1(this, i, wqbVar);
        this.h = si1Var;
        srbVar.setAdapter(si1Var);
        addView(srbVar, dve.c(130.0f, -1));
        srbVar.setOnItemClickListener(new u(this, (byte) 9));
        gg2 e = gg2.e(i);
        e.k(true);
        e.k(false);
        e.j(true);
        e.j(false);
        e.o(new ti1(this, i), true);
        if (!this.n) {
            hm.T3(xl4Var, true, 1.0f, true, false);
        } else {
            hm.T3(xl4Var, false, 1.0f, true, false);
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
            tf2 tf2Var = (tf2) arrayList.get(i2);
            if (!TextUtils.equals(this.s, tf2Var.a()) && (!TextUtils.isEmpty(str) || !tf2Var.a.a)) {
                z2 = false;
            }
            tf2Var.d = z2;
            if (z2) {
                i = i2;
            }
            i2++;
        }
        srb srbVar = this.d;
        if (i >= 0 && !z && (srbVar.getLayoutManager() instanceof v66)) {
            ((v66) srbVar.getLayoutManager()).g1(i, (hm.q.x - hm.L(83.0f)) / 2);
        }
        for (int i3 = 0; i3 < srbVar.getChildCount(); i3++) {
            View childAt = srbVar.getChildAt(i3);
            if ((childAt instanceof cub) && (S = RecyclerView.S(childAt)) >= 0 && S < arrayList.size()) {
                ((cub) childAt).h(((tf2) arrayList.get(S)).d, true);
            }
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), i2);
    }

    public void setGalleryWallpaper(TLRPC.WallPaper wallPaper) {
        this.w = wallPaper;
        hm.d0(this.d, new qi1(this, (byte) 1));
        if (this.w != null) {
            ArrayList arrayList = this.c;
            if ((arrayList.isEmpty() || ((tf2) arrayList.get(0)).a.a) && this.f) {
                arrayList.add(0, new tf2(j04.a(this.a)));
                this.h.f();
            }
        }
    }

    public void setOnEmoticonSelected(rfc rfcVar) {
        this.r = rfcVar;
    }

    public void setWithRemovedStub(boolean z) {
        this.f = z;
    }

    @Override
    public final void updateColors() {
        ?? r0;
        si1 si1Var;
        wqb wqbVar = this.b;
        if (wqbVar != null) {
            r0 = wqbVar.a();
        } else {
            r0 = brb.I.o();
        }
        int i = 0;
        boolean z = false;
        while (true) {
            ArrayList arrayList = this.c;
            if (i >= arrayList.size()) {
                break;
            }
            tf2 tf2Var = (tf2) arrayList.get(i);
            if (tf2Var.c != r0) {
                tf2Var.c = r0;
                z = true;
            }
            i++;
        }
        srb srbVar = this.d;
        if (srbVar != null) {
            hm.d0(srbVar, new qi1(this, (byte) 0));
            if (z && (si1Var = this.h) != null) {
                si1Var.f();
            }
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}

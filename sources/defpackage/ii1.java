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
public final class ii1 extends FrameLayout implements xsb {
    public final int a;
    public final atb b;
    public final ArrayList c;
    public final utb d;
    public final rm4 e;
    public boolean f;
    public final gi1 h;
    public boolean n;
    public vhc r;
    public String s;
    public TLRPC.WallPaper w;
    public final HashMap x;
    public final HashMap y;

    public ii1(int i, atb atbVar, Activity activity) {
        super(activity);
        this.c = new ArrayList();
        this.x = new HashMap();
        this.y = new HashMap();
        this.a = i;
        this.b = atbVar;
        rm4 rm4Var = new rm4(getContext(), atbVar);
        this.e = rm4Var;
        rm4Var.setViewType(14);
        rm4Var.setVisibility(0);
        addView(rm4Var, vxe.d(-1, 104.0f, 8388611, 16.0f, 13.0f, 16.0f, 6.0f));
        utb utbVar = new utb(activity, atbVar, (byte) 2);
        this.d = utbVar;
        utbVar.setClipToPadding(false);
        utbVar.setPadding(gl.M(16.0f), gl.M(13.0f), gl.M(16.0f), gl.M(6.0f));
        getContext();
        a86 a86Var = new a86();
        a86Var.i1(0);
        utbVar.setLayoutManager(a86Var);
        utbVar.setAlpha(0.0f);
        gi1 gi1Var = new gi1(this, i, atbVar);
        this.h = gi1Var;
        utbVar.setAdapter(gi1Var);
        addView(utbVar, vxe.c(130.0f, -1));
        utbVar.setOnItemClickListener(new u(this, (byte) 8));
        dg2 e = dg2.e(i);
        e.k(true);
        e.k(false);
        e.j(true);
        e.j(false);
        e.o(new hi1(this, i), true);
        if (!this.n) {
            gl.U3(rm4Var, true, 1.0f, true, false);
        } else {
            gl.U3(rm4Var, false, 1.0f, true, false);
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
            qf2 qf2Var = (qf2) arrayList.get(i2);
            if (!TextUtils.equals(this.s, qf2Var.a()) && (!TextUtils.isEmpty(str) || !qf2Var.a.a)) {
                z2 = false;
            }
            qf2Var.d = z2;
            if (z2) {
                i = i2;
            }
            i2++;
        }
        utb utbVar = this.d;
        if (i >= 0 && !z && (utbVar.getLayoutManager() instanceof a86)) {
            ((a86) utbVar.getLayoutManager()).g1(i, (gl.q.x - gl.M(83.0f)) / 2);
        }
        for (int i3 = 0; i3 < utbVar.getChildCount(); i3++) {
            View childAt = utbVar.getChildAt(i3);
            if ((childAt instanceof ewb) && (S = RecyclerView.S(childAt)) >= 0 && S < arrayList.size()) {
                ((ewb) childAt).h(((qf2) arrayList.get(S)).d, true);
            }
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), i2);
    }

    public void setGalleryWallpaper(TLRPC.WallPaper wallPaper) {
        this.w = wallPaper;
        gl.e0(this.d, new ei1(this, (byte) 1));
        if (this.w != null) {
            ArrayList arrayList = this.c;
            if ((arrayList.isEmpty() || ((qf2) arrayList.get(0)).a.a) && this.f) {
                arrayList.add(0, new qf2(m04.a(this.a)));
                this.h.f();
            }
        }
    }

    public void setOnEmoticonSelected(vhc vhcVar) {
        this.r = vhcVar;
    }

    public void setWithRemovedStub(boolean z) {
        this.f = z;
    }

    @Override
    public final void updateColors() {
        ?? r0;
        gi1 gi1Var;
        atb atbVar = this.b;
        if (atbVar != null) {
            r0 = atbVar.b();
        } else {
            r0 = etb.I.o();
        }
        int i = 0;
        boolean z = false;
        while (true) {
            ArrayList arrayList = this.c;
            if (i >= arrayList.size()) {
                break;
            }
            qf2 qf2Var = (qf2) arrayList.get(i);
            if (qf2Var.c != r0) {
                qf2Var.c = r0;
                z = true;
            }
            i++;
        }
        utb utbVar = this.d;
        if (utbVar != null) {
            gl.e0(utbVar, new ei1(this, (byte) 0));
            if (z && (gi1Var = this.h) != null) {
                gi1Var.f();
            }
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}

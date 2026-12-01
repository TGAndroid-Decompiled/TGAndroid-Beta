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
public final class ii1 extends FrameLayout implements ssb {
    public final int a;
    public final vsb b;
    public final ArrayList c;
    public final ptb d;
    public final rm4 e;
    public boolean f;
    public final gi1 h;
    public boolean n;
    public phc r;
    public String s;
    public TLRPC.WallPaper w;
    public final HashMap x;
    public final HashMap y;

    public ii1(int i, vsb vsbVar, Activity activity) {
        super(activity);
        this.c = new ArrayList();
        this.x = new HashMap();
        this.y = new HashMap();
        this.a = i;
        this.b = vsbVar;
        rm4 rm4Var = new rm4(getContext(), vsbVar);
        this.e = rm4Var;
        rm4Var.setViewType(14);
        rm4Var.setVisibility(0);
        addView(rm4Var, rxe.d(-1, 104.0f, 8388611, 16.0f, 13.0f, 16.0f, 6.0f));
        ptb ptbVar = new ptb(activity, vsbVar, (byte) 2);
        this.d = ptbVar;
        ptbVar.setClipToPadding(false);
        ptbVar.setPadding(gl.M(16.0f), gl.M(13.0f), gl.M(16.0f), gl.M(6.0f));
        getContext();
        a86 a86Var = new a86();
        a86Var.i1(0);
        ptbVar.setLayoutManager(a86Var);
        ptbVar.setAlpha(0.0f);
        gi1 gi1Var = new gi1(this, i, vsbVar);
        this.h = gi1Var;
        ptbVar.setAdapter(gi1Var);
        addView(ptbVar, rxe.c(130.0f, -1));
        ptbVar.setOnItemClickListener(new u(this, (byte) 8));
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
        ptb ptbVar = this.d;
        if (i >= 0 && !z && (ptbVar.getLayoutManager() instanceof a86)) {
            ((a86) ptbVar.getLayoutManager()).g1(i, (gl.q.x - gl.M(83.0f)) / 2);
        }
        for (int i3 = 0; i3 < ptbVar.getChildCount(); i3++) {
            View childAt = ptbVar.getChildAt(i3);
            if ((childAt instanceof zvb) && (S = RecyclerView.S(childAt)) >= 0 && S < arrayList.size()) {
                ((zvb) childAt).h(((qf2) arrayList.get(S)).d, true);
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

    public void setOnEmoticonSelected(phc phcVar) {
        this.r = phcVar;
    }

    public void setWithRemovedStub(boolean z) {
        this.f = z;
    }

    @Override
    public final void updateColors() {
        ?? r0;
        gi1 gi1Var;
        vsb vsbVar = this.b;
        if (vsbVar != null) {
            r0 = vsbVar.b();
        } else {
            r0 = zsb.I.o();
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
        ptb ptbVar = this.d;
        if (ptbVar != null) {
            gl.e0(ptbVar, new ei1(this, (byte) 0));
            if (z && (gi1Var = this.h) != null) {
                gi1Var.f();
            }
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}

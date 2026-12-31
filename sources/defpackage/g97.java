package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
public final class g97 extends FrameLayout implements tue {
    public final ArrayList a;
    public final ArrayList b;
    public final ArrayList c;
    public final de0 d;
    public final kpa e;
    public final int f;
    public final boolean h;
    public final zm4 n;
    public boolean r;
    public pve s;
    public int w;

    public g97(Context context, int i, z77 z77Var, iqb iqbVar) {
        super(context);
        boolean z;
        int i2;
        long j;
        this.a = new ArrayList();
        this.b = new ArrayList();
        this.c = new ArrayList();
        this.f = i;
        if (!z77Var.u4() && !z77.f5(z77Var.k)) {
            z = false;
        } else {
            z = true;
        }
        this.h = z;
        zm4 zm4Var = new zm4(context, null);
        this.n = zm4Var;
        zm4Var.e(ave.A8, ave.c6, -1);
        zm4Var.setViewType(13);
        zm4Var.setIsSingleCell(false);
        addView(zm4Var, g2i.c(-1.0f, -2));
        kpa kpaVar = new kpa(context);
        this.e = kpaVar;
        kpaVar.setTextSize(16);
        kpaVar.setEllipsizeByGradient(true);
        kpaVar.setRightPadding(pm.M(62.0f));
        addView(kpaVar, g2i.d(0, -2.0f, 19, 40.0f, 0.0f, 0.0f, 0.0f));
        de0 de0Var = new de0(context, false);
        this.d = de0Var;
        de0Var.setStyle(11);
        de0Var.setAvatarsTextSize(pm.M(22.0f));
        addView(de0Var, g2i.d(56, -1.0f, 21, 0.0f, 0.0f, 0.0f, 0.0f));
        bwe.W(kpaVar, ave.y8, null);
        ?? tLMethod = new TLMethod();
        tLMethod.msg_id = z77Var.j1();
        tLMethod.peer = gg7.w1(i).n1(z77.E0(z77Var.k));
        ImageView imageView = new ImageView(context);
        addView(imageView, g2i.d(24, 24.0f, 19, 11.0f, 0.0f, 0.0f, 0.0f));
        if (z) {
            i2 = 2131232313;
        } else {
            i2 = 2131232371;
        }
        Drawable mutate = context.getDrawable(i2).mutate();
        bwe.x(this, mutate, ave.z8, null, PorterDuff.Mode.MULTIPLY);
        imageView.setImageDrawable(mutate);
        de0Var.setAlpha(0.0f);
        kpaVar.setAlpha(0.0f);
        bnc bncVar = z77Var.k.from_id;
        if (bncVar != null) {
            j = bncVar.user_id;
        } else {
            j = 0;
        }
        ConnectionsManager.getInstance(i).sendRequest(tLMethod, new ai(this, j, i, iqbVar));
        int v0 = ave.v0(null, ave.C5, false);
        this.w = v0;
        setBackground(ave.W(v0, 6, 0));
        setEnabled(false);
    }

    public final rb9 a() {
        pve pveVar = this.s;
        if (pveVar != null) {
            return pveVar;
        }
        pve pveVar2 = new pve(getContext(), null, (byte) 9);
        this.s = pveVar2;
        getContext();
        pveVar2.setLayoutManager(new l86());
        this.s.i(new ys(this, (byte) 11));
        this.s.setAdapter(new xc(this, (byte) 14));
        return this.s;
    }

    public final void b() {
        boolean z;
        de0 de0Var;
        String str;
        ArrayList arrayList = this.c;
        if (arrayList.size() > 0) {
            z = true;
        } else {
            z = false;
        }
        setEnabled(z);
        int i = 0;
        while (true) {
            de0Var = this.d;
            if (i >= 3) {
                break;
            }
            int size = arrayList.size();
            int i2 = this.f;
            if (i < size) {
                de0Var.b(i, i2, (TLObject) arrayList.get(i));
            } else {
                de0Var.b(i, i2, null);
            }
            i++;
        }
        if (arrayList.size() == 1) {
            de0Var.setTranslationX(pm.M(24.0f));
        } else if (arrayList.size() == 2) {
            de0Var.setTranslationX(pm.M(12.0f));
        } else {
            de0Var.setTranslationX(0.0f);
        }
        int M = pm.M((Math.min(2, arrayList.size() - 1) * 12) + 38);
        kpa kpaVar = this.e;
        kpaVar.setRightPadding(M);
        de0Var.a(false);
        ArrayList arrayList2 = this.a;
        if (arrayList2.size() == 1 && arrayList.get(0) != null) {
            kpaVar.l(uv2.p((TLObject) arrayList.get(0)), false);
        } else if (arrayList2.size() == 0) {
            kpaVar.l(rf6.M0(2131747660, null), false);
        } else {
            if (this.h) {
                str = "MessagePlayed";
            } else {
                str = "MessageSeen";
            }
            kpaVar.l(rf6.G(arrayList2.size(), str, new Object[0]), false);
        }
        kpaVar.animate().alpha(1.0f).setDuration(220L).start();
        de0Var.animate().alpha(1.0f).setDuration(220L).start();
        zm4 zm4Var = this.n;
        zm4Var.animate().alpha(0.0f).setDuration(220L).setListener(new ij4(zm4Var)).start();
        pve pveVar = this.s;
        if (pveVar != null) {
            pveVar.getAdapter();
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        View view = (View) getParent();
        if (view != null && view.getWidth() > 0) {
            i = View.MeasureSpec.makeMeasureSpec(view.getWidth(), 1073741824);
        }
        boolean z = true;
        this.r = true;
        zm4 zm4Var = this.n;
        if (zm4Var.getVisibility() != 0) {
            z = false;
        }
        kpa kpaVar = this.e;
        kpaVar.setVisibility(8);
        if (z) {
            zm4Var.setVisibility(8);
        }
        super.onMeasure(i, i2);
        if (z) {
            zm4Var.getLayoutParams().width = getMeasuredWidth();
            zm4Var.setVisibility(0);
        }
        kpaVar.setVisibility(0);
        kpaVar.getLayoutParams().width = getMeasuredWidth() - pm.M(40.0f);
        this.r = false;
        super.onMeasure(i, i2);
    }

    @Override
    public final void requestLayout() {
        if (this.r) {
            return;
        }
        super.requestLayout();
    }

    @Override
    public final void updateColors() {
        try {
            int v0 = ave.v0(null, ave.C5, false);
            if (getBackground() != null && v0 != this.w) {
                this.w = v0;
                ave.G1(getBackground(), v0, true);
            }
            invalidate();
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}

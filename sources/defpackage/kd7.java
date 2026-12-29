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
public final class kd7 extends FrameLayout implements rle {
    public final ArrayList a;
    public final ArrayList b;
    public final ArrayList c;
    public final ie0 d;
    public final bwa e;
    public final int f;
    public final boolean h;
    public final lp4 n;
    public boolean r;
    public ome s;
    public int w;

    public kd7(Context context, int i, dc7 dc7Var, bxb bxbVar) {
        super(context);
        boolean z;
        int i2;
        long j;
        this.a = new ArrayList();
        this.b = new ArrayList();
        this.c = new ArrayList();
        this.f = i;
        if (!dc7Var.u4() && !dc7.f5(dc7Var.k)) {
            z = false;
        } else {
            z = true;
        }
        this.h = z;
        lp4 lp4Var = new lp4(context, null);
        this.n = lp4Var;
        lp4Var.e(yle.A8, yle.c6, -1);
        lp4Var.setViewType(13);
        lp4Var.setIsSingleCell(false);
        addView(lp4Var, euh.c(-1.0f, -2));
        bwa bwaVar = new bwa(context);
        this.e = bwaVar;
        bwaVar.setTextSize(16);
        bwaVar.setEllipsizeByGradient(true);
        bwaVar.setRightPadding(nm.M(62.0f));
        addView(bwaVar, euh.d(0, -2.0f, 19, 40.0f, 0.0f, 0.0f, 0.0f));
        ie0 ie0Var = new ie0(context, false);
        this.d = ie0Var;
        ie0Var.setStyle(11);
        ie0Var.setAvatarsTextSize(nm.M(22.0f));
        addView(ie0Var, euh.d(56, -1.0f, 21, 0.0f, 0.0f, 0.0f, 0.0f));
        ane.W(bwaVar, yle.y8, null);
        ?? tLMethod = new TLMethod();
        tLMethod.msg_id = dc7Var.j1();
        tLMethod.peer = mk7.w1(i).n1(dc7.E0(dc7Var.k));
        ImageView imageView = new ImageView(context);
        addView(imageView, euh.d(24, 24.0f, 19, 11.0f, 0.0f, 0.0f, 0.0f));
        if (z) {
            i2 = 2131232313;
        } else {
            i2 = 2131232371;
        }
        Drawable mutate = context.getDrawable(i2).mutate();
        ane.x(this, mutate, yle.z8, null, PorterDuff.Mode.MULTIPLY);
        imageView.setImageDrawable(mutate);
        ie0Var.setAlpha(0.0f);
        bwaVar.setAlpha(0.0f);
        ukc ukcVar = dc7Var.k.from_id;
        if (ukcVar != null) {
            j = ukcVar.user_id;
        } else {
            j = 0;
        }
        ConnectionsManager.getInstance(i).sendRequest(tLMethod, new yh(this, j, i, bxbVar));
        int v0 = yle.v0(null, yle.C5, false);
        this.w = v0;
        setBackground(yle.W(v0, 6, 0));
        setEnabled(false);
    }

    public final ch9 a() {
        ome omeVar = this.s;
        if (omeVar != null) {
            return omeVar;
        }
        ome omeVar2 = new ome(getContext(), null, (byte) 9);
        this.s = omeVar2;
        getContext();
        omeVar2.setLayoutManager(new xb6());
        this.s.i(new ws(this, (byte) 10));
        this.s.setAdapter(new vc(this, (byte) 12));
        return this.s;
    }

    public final void b() {
        boolean z;
        ie0 ie0Var;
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
            ie0Var = this.d;
            if (i >= 3) {
                break;
            }
            int size = arrayList.size();
            int i2 = this.f;
            if (i < size) {
                ie0Var.b(i, i2, (TLObject) arrayList.get(i));
            } else {
                ie0Var.b(i, i2, null);
            }
            i++;
        }
        if (arrayList.size() == 1) {
            ie0Var.setTranslationX(nm.M(24.0f));
        } else if (arrayList.size() == 2) {
            ie0Var.setTranslationX(nm.M(12.0f));
        } else {
            ie0Var.setTranslationX(0.0f);
        }
        int M = nm.M((Math.min(2, arrayList.size() - 1) * 12) + 38);
        bwa bwaVar = this.e;
        bwaVar.setRightPadding(M);
        ie0Var.a(false);
        ArrayList arrayList2 = this.a;
        if (arrayList2.size() == 1 && arrayList.get(0) != null) {
            bwaVar.l(jx2.p((TLObject) arrayList.get(0)), false);
        } else if (arrayList2.size() == 0) {
            bwaVar.l(fj6.M0(2131747660, null), false);
        } else {
            if (this.h) {
                str = "MessagePlayed";
            } else {
                str = "MessageSeen";
            }
            bwaVar.l(fj6.G(arrayList2.size(), str, new Object[0]), false);
        }
        bwaVar.animate().alpha(1.0f).setDuration(220L).start();
        ie0Var.animate().alpha(1.0f).setDuration(220L).start();
        lp4 lp4Var = this.n;
        lp4Var.animate().alpha(0.0f).setDuration(220L).setListener(new wl4(lp4Var)).start();
        ome omeVar = this.s;
        if (omeVar != null) {
            omeVar.getAdapter();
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
        lp4 lp4Var = this.n;
        if (lp4Var.getVisibility() != 0) {
            z = false;
        }
        bwa bwaVar = this.e;
        bwaVar.setVisibility(8);
        if (z) {
            lp4Var.setVisibility(8);
        }
        super.onMeasure(i, i2);
        if (z) {
            lp4Var.getLayoutParams().width = getMeasuredWidth();
            lp4Var.setVisibility(0);
        }
        bwaVar.setVisibility(0);
        bwaVar.getLayoutParams().width = getMeasuredWidth() - nm.M(40.0f);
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
            int v0 = yle.v0(null, yle.C5, false);
            if (getBackground() != null && v0 != this.w) {
                this.w = v0;
                yle.G1(getBackground(), v0, true);
            }
            invalidate();
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}

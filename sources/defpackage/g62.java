package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class g62 extends h42 implements hrd, a38, ag4 {
    public final bp0 M;
    public final FrameLayout N;
    public final cw O;
    public final v52 P;
    public final HashMap Q;
    public final ArrayList R;
    public boolean S;
    public final a62 T;
    public final c62 U;
    public final w94 V;
    public final r42 W;
    public final l42 a0;
    public x52 b0;
    public boolean c0;

    public g62(t42 t42Var, krd krdVar, Context context) {
        super(t42Var, krdVar, context);
        this.M = new bp0(0, this, d93.h, 380L, false);
        this.Q = new HashMap();
        this.R = new ArrayList();
        this.S = false;
        this.U = new c62(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.N = frameLayout;
        l42 l42Var = new l42(this.d, krdVar, context);
        this.a0 = l42Var;
        r42 r42Var = new r42(context, this.d, new ue1(l42Var, (byte) 21));
        this.W = r42Var;
        l42Var.setPadding(an.M(4.0f), an.M(4.0f), an.M(4.0f), an.M(4.0f));
        String M0 = qo6.M0(2131745329, null);
        n7 n7Var = l42Var.r;
        n7Var.setHint(M0);
        n7Var.addTextChangedListener(new d7(this, (byte) 8));
        frameLayout.addView(r42Var, tzg.g());
        FrameLayout.LayoutParams d = tzg.d(-1, 48.0f, 51, 7.0f, 8.0f, 7.0f, 4.0f);
        ((ViewGroup.MarginLayoutParams) d).topMargin += this.d.W.c;
        frameLayout.addView(l42Var, d);
        w94 w94Var = new w94(context, krdVar);
        this.V = w94Var;
        w94Var.c();
        w94Var.setText(qo6.M0(2131747792, null));
        addView(w94Var, tzg.d(-1, -1.0f, 51, 0.0f, 52.0f, 0.0f, 0.0f));
        cw cwVar = new cw(this, context, krdVar, (byte) 8);
        this.O = cwVar;
        setBlur3Capture(cwVar);
        this.r = true;
        this.n = true;
        cwVar.z1();
        cwVar.setClipToPadding(false);
        getContext();
        v52 v52Var = new v52(this, an.M(9.0f), cwVar, (byte) 0);
        this.P = v52Var;
        cwVar.setLayoutManager(v52Var);
        v52Var.P = false;
        cwVar.setHorizontalScrollBarEnabled(false);
        cwVar.setVerticalScrollBarEnabled(false);
        cwVar.setClipToPadding(false);
        addView(cwVar, tzg.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        a62 a62Var = new a62(this, context);
        this.T = a62Var;
        cwVar.setAdapter(a62Var);
        qsd.l(cwVar, 21, ord.u5, krdVar);
        cwVar.setOnItemClickListener(new k0(this, krdVar, (byte) 9));
        cwVar.setOnScrollListener(new x(this, (byte) 20));
        cwVar.setOnItemLongClickListener(new s52(this));
        FrameLayout.LayoutParams e = tzg.e(-1, 60, 51);
        ((ViewGroup.MarginLayoutParams) e).height += this.d.W.c;
        addView(frameLayout, e);
        e38.f(this.d.Q2).b(this, e38.N);
        g0();
    }

    public int getCurrentTop() {
        cw cwVar = this.O;
        if (cwVar.getChildCount() != 0) {
            int i = 0;
            View childAt = cwVar.getChildAt(0);
            yn9 yn9Var = (yn9) cwVar.J(childAt);
            if (yn9Var != null) {
                int paddingTop = cwVar.getPaddingTop();
                if (yn9Var.b() == 0 && childAt.getTop() >= 0) {
                    i = childAt.getTop();
                }
                return paddingTop - i;
            }
            return -1000;
        }
        return -1000;
    }

    @Override
    public final void L(int i, int i2) {
        int i3;
        t42 t42Var = this.d;
        if (t42Var.B2.J() > an.M(20.0f)) {
            i3 = an.M(8.0f);
            t42Var.M = false;
        } else {
            if (t42Var.l()) {
                i3 = (int) (i2 / 3.5f);
            } else {
                i3 = (i2 / 5) << 1;
            }
            t42Var.M = true;
        }
        this.O.y1(0, i3 + t42Var.W.c, 0, this.f);
    }

    @Override
    public final void P(int i, float f, float f2, bg4 bg4Var) {
        if (i == 0) {
            this.W.setFadeAlpha(f);
        }
    }

    @Override
    public final void T(h42 h42Var) {
        this.P.g1(0, 0);
    }

    @Override
    public final void V() {
        this.O.E0(0);
    }

    @Override
    public final boolean W(final boolean z, final int i, int i2, final long j, final boolean z2) {
        HashMap hashMap = this.Q;
        int i3 = 0;
        if ((hashMap.size() == 0 && this.b0 == null) || this.S) {
            return false;
        }
        this.S = true;
        final ArrayList arrayList = new ArrayList(hashMap.size());
        ArrayList arrayList2 = this.R;
        int size = arrayList2.size();
        while (i3 < size) {
            Object obj = arrayList2.get(i3);
            i3++;
            arrayList.add(f0(hashMap.get((w52) obj)));
        }
        t42 t42Var = this.d;
        return dl.Y(t42Var.Q2, t42Var.k0(), t42Var.f0() + arrayList.size(), new qhe() {
            @Override
            public final void a(Object obj2) {
                g62 g62Var = g62.this;
                x52 x52Var = g62Var.b0;
                t42 t42Var2 = g62Var.d;
                String obj3 = t42Var2.j0().getText().toString();
                ((Long) obj2).getClass();
                x52Var.a(arrayList, obj3, z, i, j, z2);
                t42Var2.dismiss();
            }
        }, 0L);
    }

    @Override
    public final boolean Z() {
        return false;
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ord.O7));
        hashSet.add(Integer.valueOf(ord.N7));
        hashSet.add(Integer.valueOf(ord.M7));
        hashSet.add(Integer.valueOf(ord.L7));
        hashSet.add(Integer.valueOf(ord.K7));
        hashSet.add(Integer.valueOf(ord.J7));
        hashSet.add(Integer.valueOf(ord.I7));
        hashSet.add(Integer.valueOf(ord.D7));
        hashSet.add(Integer.valueOf(ord.k5));
        hashSet.add(Integer.valueOf(ord.X6));
        hashSet.add(Integer.valueOf(ord.c6));
    }

    public final void d0(f62 f62Var, Object obj) {
        boolean z;
        HashMap hashMap = this.Q;
        if (hashMap.isEmpty() && !this.c0) {
            String a0 = qo6.a0("AttachContactsSlowMode", null, 2131753931, new Object[0]);
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.c, getContext());
            String M0 = qo6.M0(2131689472, null);
            df dfVar = alertDialog$Builder.a;
            dfVar.V = M0;
            dfVar.X = a0;
            w50.v(null, 2131747396, alertDialog$Builder, null);
            return;
        }
        w52 a = w52.a(obj);
        boolean containsKey = hashMap.containsKey(a);
        ArrayList arrayList = this.R;
        int i = 1;
        if (containsKey) {
            hashMap.remove(a);
            arrayList.remove(a);
            z = false;
        } else {
            hashMap.put(a, obj);
            arrayList.add(a);
            z = true;
        }
        wk2 wk2Var = f62Var.d;
        if (wk2Var.getVisibility() != 0) {
            wk2Var.setVisibility(0);
        }
        wk2Var.a(z, true);
        if (!z) {
            i = 2;
        }
        this.d.m1(i);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        a62 a62Var;
        if (i == e38.N && (a62Var = this.T) != null) {
            a62Var.f();
        }
    }

    public final org.telegram.tgnet.TLRPC.TL_userContact_old2 f0(java.lang.Object r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.g62.f0(java.lang.Object):org.telegram.tgnet.TLRPC$TL_userContact_old2");
    }

    public final void g0() {
        boolean z;
        int i = 0;
        if (this.O.getAdapter().b() == 2) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            i = 8;
        }
        this.V.setVisibility(i);
        h0();
    }

    @Override
    public int getCurrentItemTop() {
        int i;
        cw cwVar = this.O;
        if (cwVar.getChildCount() <= 0) {
            return Integer.MAX_VALUE;
        }
        View childAt = cwVar.getChildAt(0);
        yn9 yn9Var = (yn9) cwVar.J(childAt);
        int top = (childAt.getTop() - this.d.W.c) - an.M(8.0f);
        if (top > 0 && yn9Var != null && yn9Var.b() == 0) {
            i = top;
        } else {
            i = 0;
        }
        bp0 bp0Var = this.M;
        if (top >= 0 && yn9Var != null && yn9Var.b() == 0) {
            bp0Var.a(false, true);
        } else {
            bp0Var.a(true, true);
            top = i;
        }
        this.N.setTranslationY(top);
        return an.M(12.0f) + top;
    }

    @Override
    public int getFirstOffset() {
        return an.M(4.0f) + getListTopPadding();
    }

    @Override
    public int getListTopPadding() {
        return this.O.getPaddingTop();
    }

    public ArrayList<TLRPC.User> getSelected() {
        HashMap hashMap = this.Q;
        ArrayList<TLRPC.User> arrayList = new ArrayList<>(hashMap.size());
        ArrayList arrayList2 = this.R;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            arrayList.add(f0(hashMap.get((w52) obj)));
        }
        return arrayList;
    }

    @Override
    public int getSelectedItemsCount() {
        return this.Q.size();
    }

    @Override
    public ArrayList<ssd> getThemeDescriptions() {
        ArrayList<ssd> arrayList = new ArrayList<>();
        arrayList.add(new ssd(this.V, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.W6));
        arrayList.add(new ssd(this.V, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.b6));
        int i = ord.k5;
        arrayList.add(new ssd(this.O, 0, new Class[]{f62.class}, new String[]{"nameTextView"}, (Drawable[]) null, (rsd) null, i));
        return arrayList;
    }

    public final void h0() {
        View childAt;
        w94 w94Var = this.V;
        if (w94Var.getVisibility() != 0 || (childAt = this.O.getChildAt(0)) == null) {
            return;
        }
        w94Var.setTranslationY((childAt.getTop() + (w94Var.getMeasuredHeight() - getMeasuredHeight())) / 2);
    }

    @Override
    public final void j(ArrayList arrayList) {
        arrayList.add(this.V);
        super.j(arrayList);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        h0();
    }

    @Override
    public final boolean s() {
        if (this.a0.h()) {
            return true;
        }
        return false;
    }

    public void setDelegate(x52 x52Var) {
        this.b0 = x52Var;
    }

    public void setMultipleSelectionAllowed(boolean z) {
        this.c0 = z;
    }

    @Override
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        this.d.d.invalidate();
    }

    public void setupBlurredSearchField(go0 go0Var) {
        l42 l42Var = this.a0;
        if (l42Var != null) {
            l42Var.setupBlurredBackground(go0Var.c(l42Var, r1g.a(this.c), false));
        }
    }

    @Override
    public final void updateColors() {
        try {
            l42 l42Var = this.a0;
            if (l42Var != null) {
                l42Var.updateColors();
            }
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    @Override
    public final void w() {
        e38.f(this.d.Q2).n(this, e38.N);
    }

    @Override
    public final void e0(float f, int i) {
    }
}

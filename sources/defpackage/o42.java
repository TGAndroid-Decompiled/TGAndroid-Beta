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
public final class o42 extends p22 implements kvb, ut7, wa4 {
    public final in0 J;
    public final FrameLayout K;
    public final xu L;
    public final d42 M;
    public final HashMap N;
    public final ArrayList O;
    public boolean P;
    public final i42 Q;
    public final k42 R;
    public final j54 S;
    public final z22 T;
    public final t22 U;
    public f42 V;
    public boolean W;

    public o42(b32 b32Var, nvb nvbVar, Context context) {
        super(b32Var, nvbVar, context);
        this.J = new in0(0, this, n63.h, 380L, false);
        this.N = new HashMap();
        this.O = new ArrayList();
        this.P = false;
        this.R = new k42(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.K = frameLayout;
        t22 t22Var = new t22(this.d, nvbVar, context);
        this.U = t22Var;
        z22 z22Var = new z22(context, this.d, new gf1(t22Var, (byte) 19));
        this.T = z22Var;
        t22Var.setPadding(ul.M(4.0f), ul.M(4.0f), ul.M(4.0f), ul.M(4.0f));
        String M0 = fg6.M0(2131745440, null);
        n7 n7Var = t22Var.r;
        n7Var.setHint(M0);
        n7Var.addTextChangedListener(new d7(this, (byte) 8));
        frameLayout.addView(z22Var, n0f.g());
        FrameLayout.LayoutParams d = n0f.d(-1, 48.0f, 51, 7.0f, 8.0f, 7.0f, 4.0f);
        ((ViewGroup.MarginLayoutParams) d).topMargin += this.d.T.c;
        frameLayout.addView(t22Var, d);
        j54 j54Var = new j54(context, nvbVar);
        this.S = j54Var;
        j54Var.c();
        j54Var.setText(fg6.M0(2131747902, null));
        addView(j54Var, n0f.d(-1, -1.0f, 51, 0.0f, 52.0f, 0.0f, 0.0f));
        xu xuVar = new xu(this, context, nvbVar, (byte) 8);
        this.L = xuVar;
        setBlur3Capture(xuVar);
        this.r = true;
        this.n = true;
        xuVar.y1();
        xuVar.setClipToPadding(false);
        getContext();
        d42 d42Var = new d42(this, ul.M(9.0f), xuVar, (byte) 0);
        this.M = d42Var;
        xuVar.setLayoutManager(d42Var);
        d42Var.P = false;
        xuVar.setHorizontalScrollBarEnabled(false);
        xuVar.setVerticalScrollBarEnabled(false);
        xuVar.setClipToPadding(false);
        addView(xuVar, n0f.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        i42 i42Var = new i42(this, context);
        this.Q = i42Var;
        xuVar.setAdapter(i42Var);
        qwb.l(xuVar, 21, svb.A5, nvbVar);
        xuVar.setOnItemClickListener(new l0(this, nvbVar, (byte) 9));
        xuVar.setOnScrollListener(new y(this, (byte) 19));
        xuVar.setOnItemLongClickListener(new a42(this));
        FrameLayout.LayoutParams e = n0f.e(-1, 60, 51);
        ((ViewGroup.MarginLayoutParams) e).height += this.d.T.c;
        addView(frameLayout, e);
        yt7.f(this.d.N2).b(this, yt7.N);
        f0();
    }

    public int getCurrentTop() {
        xu xuVar = this.L;
        if (xuVar.getChildCount() != 0) {
            int i = 0;
            View childAt = xuVar.getChildAt(0);
            md9 md9Var = (md9) xuVar.H(childAt);
            if (md9Var != null) {
                int paddingTop = xuVar.getPaddingTop();
                if (md9Var.b() == 0 && childAt.getTop() >= 0) {
                    i = childAt.getTop();
                }
                return paddingTop - i;
            }
            return -1000;
        }
        return -1000;
    }

    @Override
    public final void N(int i, int i2) {
        int i3;
        b32 b32Var = this.d;
        if (b32Var.y2.J() > ul.M(20.0f)) {
            i3 = ul.M(8.0f);
            b32Var.J = false;
        } else {
            if (b32Var.l()) {
                i3 = (int) (i2 / 3.5f);
            } else {
                i3 = (i2 / 5) << 1;
            }
            b32Var.J = true;
        }
        this.L.x1(0, i3 + b32Var.T.c, 0, this.f);
    }

    @Override
    public final void T(p22 p22Var) {
        this.M.g1(0, 0);
    }

    @Override
    public final void V() {
        this.L.C0(0);
    }

    @Override
    public final boolean W(final boolean z, final int i, int i2, final long j, final boolean z2) {
        HashMap hashMap = this.N;
        int i3 = 0;
        if ((hashMap.size() == 0 && this.V == null) || this.P) {
            return false;
        }
        this.P = true;
        final ArrayList arrayList = new ArrayList(hashMap.size());
        ArrayList arrayList2 = this.O;
        int size = arrayList2.size();
        while (i3 < size) {
            Object obj = arrayList2.get(i3);
            i3++;
            arrayList.add(e0(hashMap.get((e42) obj)));
        }
        b32 b32Var = this.d;
        return xj.Y(b32Var.N2, b32Var.k0(), b32Var.f0() + arrayList.size(), new mkc() {
            @Override
            public final void a(Object obj2) {
                o42 o42Var = o42.this;
                f42 f42Var = o42Var.V;
                b32 b32Var2 = o42Var.d;
                String obj3 = b32Var2.j0().getText().toString();
                ((Long) obj2).getClass();
                f42Var.a(arrayList, obj3, z, i, j, z2);
                b32Var2.dismiss();
            }
        }, 0L);
    }

    @Override
    public final boolean Z() {
        return false;
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(svb.U7));
        hashSet.add(Integer.valueOf(svb.T7));
        hashSet.add(Integer.valueOf(svb.S7));
        hashSet.add(Integer.valueOf(svb.R7));
        hashSet.add(Integer.valueOf(svb.Q7));
        hashSet.add(Integer.valueOf(svb.P7));
        hashSet.add(Integer.valueOf(svb.O7));
        hashSet.add(Integer.valueOf(svb.J7));
        hashSet.add(Integer.valueOf(svb.q5));
        hashSet.add(Integer.valueOf(svb.d7));
        hashSet.add(Integer.valueOf(svb.i6));
    }

    public final void d0(n42 n42Var, Object obj) {
        boolean z;
        HashMap hashMap = this.N;
        if (hashMap.isEmpty() && !this.W) {
            String a0 = fg6.a0("AttachContactsSlowMode", null, 2131753963, new Object[0]);
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.c, getContext());
            String M0 = fg6.M0(2131689472, null);
            wd wdVar = alertDialog$Builder.a;
            wdVar.S = M0;
            wdVar.U = a0;
            f10.u(null, 2131747506, alertDialog$Builder, null);
            return;
        }
        e42 a = e42.a(obj);
        boolean containsKey = hashMap.containsKey(a);
        ArrayList arrayList = this.O;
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
        ii2 ii2Var = n42Var.d;
        if (ii2Var.getVisibility() != 0) {
            ii2Var.setVisibility(0);
        }
        ii2Var.a(z, true);
        if (!z) {
            i = 2;
        }
        this.d.m1(i);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        i42 i42Var;
        if (i == yt7.N && (i42Var = this.Q) != null) {
            i42Var.f();
        }
    }

    public final org.telegram.tgnet.TLRPC.TL_userContact_old2 e0(java.lang.Object r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o42.e0(java.lang.Object):org.telegram.tgnet.TLRPC$TL_userContact_old2");
    }

    public final void f0() {
        boolean z;
        int i = 0;
        if (this.L.getAdapter().b() == 2) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            i = 8;
        }
        this.S.setVisibility(i);
        g0();
    }

    public final void g0() {
        View childAt;
        j54 j54Var = this.S;
        if (j54Var.getVisibility() != 0 || (childAt = this.L.getChildAt(0)) == null) {
            return;
        }
        j54Var.setTranslationY((childAt.getTop() + (j54Var.getMeasuredHeight() - getMeasuredHeight())) / 2);
    }

    @Override
    public int getCurrentItemTop() {
        int i;
        xu xuVar = this.L;
        if (xuVar.getChildCount() <= 0) {
            return Integer.MAX_VALUE;
        }
        View childAt = xuVar.getChildAt(0);
        md9 md9Var = (md9) xuVar.H(childAt);
        int top = (childAt.getTop() - this.d.T.c) - ul.M(8.0f);
        if (top > 0 && md9Var != null && md9Var.b() == 0) {
            i = top;
        } else {
            i = 0;
        }
        in0 in0Var = this.J;
        if (top >= 0 && md9Var != null && md9Var.b() == 0) {
            in0Var.a(false, true);
        } else {
            in0Var.a(true, true);
            top = i;
        }
        this.K.setTranslationY(top);
        return ul.M(12.0f) + top;
    }

    @Override
    public int getFirstOffset() {
        return ul.M(4.0f) + getListTopPadding();
    }

    @Override
    public int getListTopPadding() {
        return this.L.getPaddingTop();
    }

    public ArrayList<TLRPC.User> getSelected() {
        HashMap hashMap = this.N;
        ArrayList<TLRPC.User> arrayList = new ArrayList<>(hashMap.size());
        ArrayList arrayList2 = this.O;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            arrayList.add(e0(hashMap.get((e42) obj)));
        }
        return arrayList;
    }

    @Override
    public int getSelectedItemsCount() {
        return this.N.size();
    }

    @Override
    public ArrayList<swb> getThemeDescriptions() {
        ArrayList<swb> arrayList = new ArrayList<>();
        arrayList.add(new swb(this.S, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.c7));
        arrayList.add(new swb(this.S, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.h6));
        int i = svb.q5;
        arrayList.add(new swb(this.L, 0, new Class[]{n42.class}, new String[]{"nameTextView"}, (Drawable[]) null, (rwb) null, i));
        return arrayList;
    }

    @Override
    public final void j(ArrayList arrayList) {
        arrayList.add(this.S);
        super.j(arrayList);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        g0();
    }

    @Override
    public final void q(int i, float f, float f2, xa4 xa4Var) {
        if (i == 0) {
            this.T.setFadeAlpha(f);
        }
    }

    @Override
    public final boolean s() {
        if (this.U.h()) {
            return true;
        }
        return false;
    }

    public void setDelegate(f42 f42Var) {
        this.V = f42Var;
    }

    public void setMultipleSelectionAllowed(boolean z) {
        this.W = z;
    }

    @Override
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        this.d.d.invalidate();
    }

    public void setupBlurredSearchField(nm0 nm0Var) {
        t22 t22Var = this.U;
        if (t22Var != null) {
            t22Var.setupBlurredBackground(nm0Var.c(t22Var, c2e.a(this.c), false));
        }
    }

    @Override
    public final void updateColors() {
        try {
            t22 t22Var = this.U;
            if (t22Var != null) {
                t22Var.updateColors();
            }
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    @Override
    public final void w() {
        yt7.f(this.d.N2).n(this, yt7.N);
    }

    @Override
    public final void J(float f, int i) {
    }
}

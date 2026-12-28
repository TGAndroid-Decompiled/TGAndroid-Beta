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
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class i42 extends j22 implements tie, uv7, kc4 {
    public final fo0 M;
    public final FrameLayout N;
    public final ov O;
    public final x32 P;
    public final HashMap Q;
    public final ArrayList R;
    public boolean S;
    public final c42 T;
    public final e42 U;
    public final g64 V;
    public final t22 W;
    public final n22 a0;
    public z32 b0;
    public boolean c0;

    public i42(v22 v22Var, wie wieVar, Context context) {
        super(v22Var, wieVar, context);
        this.M = new fo0(0, this, h63.h, 380L, false);
        this.Q = new HashMap();
        this.R = new ArrayList();
        this.S = false;
        this.U = new e42(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.N = frameLayout;
        n22 n22Var = new n22(this.d, wieVar, context);
        this.a0 = n22Var;
        t22 t22Var = new t22(context, this.d, new ld1(n22Var, (byte) 21));
        this.W = t22Var;
        n22Var.setPadding(nm.M(4.0f), nm.M(4.0f), nm.M(4.0f), nm.M(4.0f));
        String M0 = ki6.M0(2131745329, null);
        l7 l7Var = n22Var.r;
        l7Var.setHint(M0);
        l7Var.addTextChangedListener(new u(this, (byte) 10));
        frameLayout.addView(t22Var, nqh.g());
        FrameLayout.LayoutParams d = nqh.d(-1, 48.0f, 51, 7.0f, 8.0f, 7.0f, 4.0f);
        ((ViewGroup.MarginLayoutParams) d).topMargin += this.d.W.c;
        frameLayout.addView(n22Var, d);
        g64 g64Var = new g64(context, wieVar);
        this.V = g64Var;
        g64Var.c();
        g64Var.setText(ki6.M0(2131747792, null));
        addView(g64Var, nqh.d(-1, -1.0f, 51, 0.0f, 52.0f, 0.0f, 0.0f));
        ov ovVar = new ov(this, context, wieVar, (byte) 8);
        this.O = ovVar;
        setBlur3Capture(ovVar);
        this.r = true;
        this.n = true;
        ovVar.z1();
        ovVar.setClipToPadding(false);
        getContext();
        x32 x32Var = new x32(this, nm.M(9.0f), ovVar, (byte) 0);
        this.P = x32Var;
        ovVar.setLayoutManager(x32Var);
        x32Var.P = false;
        ovVar.setHorizontalScrollBarEnabled(false);
        ovVar.setVerticalScrollBarEnabled(false);
        ovVar.setClipToPadding(false);
        addView(ovVar, nqh.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        c42 c42Var = new c42(this, context);
        this.T = c42Var;
        ovVar.setAdapter(c42Var);
        cke.l(ovVar, 21, aje.u5, wieVar);
        ovVar.setOnItemClickListener(new k0(this, wieVar, (byte) 9));
        ovVar.setOnScrollListener(new x(this, (byte) 20));
        ovVar.setOnItemLongClickListener(new u32(this));
        FrameLayout.LayoutParams e = nqh.e(-1, 60, 51);
        ((ViewGroup.MarginLayoutParams) e).height += this.d.W.c;
        addView(frameLayout, e);
        yv7.f(this.d.Q2).b(this, yv7.N);
        g0();
    }

    public int getCurrentTop() {
        ov ovVar = this.O;
        if (ovVar.getChildCount() != 0) {
            int i = 0;
            View childAt = ovVar.getChildAt(0);
            ue9 ue9Var = (ue9) ovVar.J(childAt);
            if (ue9Var != null) {
                int paddingTop = ovVar.getPaddingTop();
                if (ue9Var.b() == 0 && childAt.getTop() >= 0) {
                    i = childAt.getTop();
                }
                return paddingTop - i;
            }
            return -1000;
        }
        return -1000;
    }

    @Override
    public final void G(int i, float f, float f2, lc4 lc4Var) {
        if (i == 0) {
            this.W.setFadeAlpha(f);
        }
    }

    @Override
    public final void M(int i, int i2) {
        int i3;
        v22 v22Var = this.d;
        if (v22Var.B2.J() > nm.M(20.0f)) {
            i3 = nm.M(8.0f);
            v22Var.M = false;
        } else {
            if (v22Var.l()) {
                i3 = (int) (i2 / 3.5f);
            } else {
                i3 = (i2 / 5) << 1;
            }
            v22Var.M = true;
        }
        this.O.y1(0, i3 + v22Var.W.c, 0, this.f);
    }

    @Override
    public final void T(j22 j22Var) {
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
            arrayList.add(f0(hashMap.get((y32) obj)));
        }
        v22 v22Var = this.d;
        return qk.Y(v22Var.Q2, v22Var.k0(), v22Var.f0() + arrayList.size(), new d8f() {
            @Override
            public final void a(Object obj2) {
                i42 i42Var = i42.this;
                z32 z32Var = i42Var.b0;
                v22 v22Var2 = i42Var.d;
                String obj3 = v22Var2.j0().getText().toString();
                ((Long) obj2).getClass();
                z32Var.p0(arrayList, obj3, z, i, j, z2);
                v22Var2.dismiss();
            }
        }, 0L);
    }

    @Override
    public final boolean Z() {
        return false;
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(aje.O7));
        hashSet.add(Integer.valueOf(aje.N7));
        hashSet.add(Integer.valueOf(aje.M7));
        hashSet.add(Integer.valueOf(aje.L7));
        hashSet.add(Integer.valueOf(aje.K7));
        hashSet.add(Integer.valueOf(aje.J7));
        hashSet.add(Integer.valueOf(aje.I7));
        hashSet.add(Integer.valueOf(aje.D7));
        hashSet.add(Integer.valueOf(aje.k5));
        hashSet.add(Integer.valueOf(aje.X6));
        hashSet.add(Integer.valueOf(aje.c6));
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        c42 c42Var;
        if (i == yv7.N && (c42Var = this.T) != null) {
            c42Var.f();
        }
    }

    public final void e0(h42 h42Var, Object obj) {
        boolean z;
        HashMap hashMap = this.Q;
        if (hashMap.isEmpty() && !this.c0) {
            String a0 = ki6.a0("AttachContactsSlowMode", null, 2131753931, new Object[0]);
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.c, getContext());
            String M0 = ki6.M0(2131689472, null);
            ze zeVar = alertDialog$Builder.a;
            zeVar.V = M0;
            zeVar.X = a0;
            h50.v(null, 2131747396, alertDialog$Builder, null);
            return;
        }
        y32 a = y32.a(obj);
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
        ji2 ji2Var = h42Var.d;
        if (ji2Var.getVisibility() != 0) {
            ji2Var.setVisibility(0);
        }
        ji2Var.a(z, true);
        if (!z) {
            i = 2;
        }
        this.d.m1(i);
    }

    public final org.telegram.tgnet.TLRPC.TL_userContact_old2 f0(java.lang.Object r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i42.f0(java.lang.Object):org.telegram.tgnet.TLRPC$TL_userContact_old2");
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
        ov ovVar = this.O;
        if (ovVar.getChildCount() <= 0) {
            return Integer.MAX_VALUE;
        }
        View childAt = ovVar.getChildAt(0);
        ue9 ue9Var = (ue9) ovVar.J(childAt);
        int top = (childAt.getTop() - this.d.W.c) - nm.M(8.0f);
        if (top > 0 && ue9Var != null && ue9Var.b() == 0) {
            i = top;
        } else {
            i = 0;
        }
        fo0 fo0Var = this.M;
        if (top >= 0 && ue9Var != null && ue9Var.b() == 0) {
            fo0Var.a(false, true);
        } else {
            fo0Var.a(true, true);
            top = i;
        }
        this.N.setTranslationY(top);
        return nm.M(12.0f) + top;
    }

    @Override
    public int getFirstOffset() {
        return nm.M(4.0f) + getListTopPadding();
    }

    @Override
    public int getListTopPadding() {
        return this.O.getPaddingTop();
    }

    public ArrayList<qzc> getSelected() {
        HashMap hashMap = this.Q;
        ArrayList<qzc> arrayList = new ArrayList<>(hashMap.size());
        ArrayList arrayList2 = this.R;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            arrayList.add(f0(hashMap.get((y32) obj)));
        }
        return arrayList;
    }

    @Override
    public int getSelectedItemsCount() {
        return this.Q.size();
    }

    @Override
    public ArrayList<eke> getThemeDescriptions() {
        ArrayList<eke> arrayList = new ArrayList<>();
        arrayList.add(new eke(this.V, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.W6));
        arrayList.add(new eke(this.V, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.b6));
        int i = aje.k5;
        arrayList.add(new eke(this.O, 0, new Class[]{h42.class}, new String[]{"nameTextView"}, (Drawable[]) null, (dke) null, i));
        return arrayList;
    }

    public final void h0() {
        View childAt;
        g64 g64Var = this.V;
        if (g64Var.getVisibility() != 0 || (childAt = this.O.getChildAt(0)) == null) {
            return;
        }
        g64Var.setTranslationY((childAt.getTop() + (g64Var.getMeasuredHeight() - getMeasuredHeight())) / 2);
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

    public void setDelegate(z32 z32Var) {
        this.b0 = z32Var;
    }

    public void setMultipleSelectionAllowed(boolean z) {
        this.c0 = z;
    }

    @Override
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        this.d.d.invalidate();
    }

    public void setupBlurredSearchField(kn0 kn0Var) {
        n22 n22Var = this.a0;
        if (n22Var != null) {
            n22Var.setupBlurredBackground(kn0Var.c(n22Var, ksg.a(this.c), false));
        }
    }

    @Override
    public final void updateColors() {
        try {
            n22 n22Var = this.a0;
            if (n22Var != null) {
                n22Var.updateColors();
            }
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    @Override
    public final void w() {
        yv7.f(this.d.Q2).n(this, yv7.N);
    }

    @Override
    public final void a0(float f, int i) {
    }
}

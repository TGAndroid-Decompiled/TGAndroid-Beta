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
public final class i42 extends i22 implements h0c, tw7, nb4 {
    public final mn0 J;
    public final FrameLayout K;
    public final cv L;
    public final x32 M;
    public final HashMap N;
    public final ArrayList O;
    public boolean P;
    public final c42 Q;
    public final e42 R;
    public final a64 S;
    public final s22 T;
    public final m22 U;
    public z32 V;
    public boolean W;

    public i42(u22 u22Var, k0c k0cVar, Context context) {
        super(u22Var, k0cVar, context);
        this.J = new mn0(0, this, a73.h, 380L, false);
        this.N = new HashMap();
        this.O = new ArrayList();
        this.P = false;
        this.R = new e42(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.K = frameLayout;
        m22 m22Var = new m22(this.d, k0cVar, context);
        this.U = m22Var;
        s22 s22Var = new s22(context, this.d, new bf1(m22Var, (byte) 19));
        this.T = s22Var;
        m22Var.setPadding(bm.M(4.0f), bm.M(4.0f), bm.M(4.0f), bm.M(4.0f));
        String M0 = wi6.M0(2131745357, null);
        n7 n7Var = m22Var.r;
        n7Var.setHint(M0);
        n7Var.addTextChangedListener(new d7(this, (byte) 7));
        frameLayout.addView(s22Var, o6f.g());
        FrameLayout.LayoutParams d = o6f.d(-1, 48.0f, 51, 7.0f, 8.0f, 7.0f, 4.0f);
        ((ViewGroup.MarginLayoutParams) d).topMargin += this.d.T.c;
        frameLayout.addView(m22Var, d);
        a64 a64Var = new a64(context, k0cVar);
        this.S = a64Var;
        a64Var.c();
        a64Var.setText(wi6.M0(2131747820, null));
        addView(a64Var, o6f.d(-1, -1.0f, 51, 0.0f, 52.0f, 0.0f, 0.0f));
        cv cvVar = new cv(this, context, k0cVar, (byte) 8);
        this.L = cvVar;
        setBlur3Capture(cvVar);
        this.r = true;
        this.n = true;
        cvVar.z1();
        cvVar.setClipToPadding(false);
        getContext();
        x32 x32Var = new x32(this, bm.M(9.0f), cvVar, (byte) 0);
        this.M = x32Var;
        cvVar.setLayoutManager(x32Var);
        x32Var.P = false;
        cvVar.setHorizontalScrollBarEnabled(false);
        cvVar.setVerticalScrollBarEnabled(false);
        cvVar.setClipToPadding(false);
        addView(cvVar, o6f.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        c42 c42Var = new c42(this, context);
        this.Q = c42Var;
        cvVar.setAdapter(c42Var);
        r1c.l(cvVar, 21, p0c.u5, k0cVar);
        cvVar.setOnItemClickListener(new l0(this, k0cVar, (byte) 9));
        cvVar.setOnScrollListener(new y(this, (byte) 19));
        cvVar.setOnItemLongClickListener(new u32(this));
        FrameLayout.LayoutParams e = o6f.e(-1, 60, 51);
        ((ViewGroup.MarginLayoutParams) e).height += this.d.T.c;
        addView(frameLayout, e);
        xw7.f(this.d.N2).b(this, xw7.N);
        f0();
    }

    public int getCurrentTop() {
        cv cvVar = this.L;
        if (cvVar.getChildCount() != 0) {
            int i = 0;
            View childAt = cvVar.getChildAt(0);
            lh9 lh9Var = (lh9) cvVar.J(childAt);
            if (lh9Var != null) {
                int paddingTop = cvVar.getPaddingTop();
                if (lh9Var.b() == 0 && childAt.getTop() >= 0) {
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
        u22 u22Var = this.d;
        if (u22Var.y2.J() > bm.M(20.0f)) {
            i3 = bm.M(8.0f);
            u22Var.J = false;
        } else {
            if (u22Var.l()) {
                i3 = (int) (i2 / 3.5f);
            } else {
                i3 = (i2 / 5) << 1;
            }
            u22Var.J = true;
        }
        this.L.y1(0, i3 + u22Var.T.c, 0, this.f);
    }

    @Override
    public final void T(i22 i22Var) {
        this.M.g1(0, 0);
    }

    @Override
    public final void V() {
        this.L.E0(0);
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
            arrayList.add(e0(hashMap.get((y32) obj)));
        }
        u22 u22Var = this.d;
        return dk.Y(u22Var.N2, u22Var.j0(), u22Var.e0() + arrayList.size(), new cqc() {
            @Override
            public final void a(Object obj2) {
                i42 i42Var = i42.this;
                z32 z32Var = i42Var.V;
                u22 u22Var2 = i42Var.d;
                String obj3 = u22Var2.i0().getText().toString();
                ((Long) obj2).getClass();
                z32Var.a(arrayList, obj3, z, i, j, z2);
                u22Var2.dismiss();
            }
        }, 0L);
    }

    @Override
    public final boolean Z() {
        return false;
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(p0c.O7));
        hashSet.add(Integer.valueOf(p0c.N7));
        hashSet.add(Integer.valueOf(p0c.M7));
        hashSet.add(Integer.valueOf(p0c.L7));
        hashSet.add(Integer.valueOf(p0c.K7));
        hashSet.add(Integer.valueOf(p0c.J7));
        hashSet.add(Integer.valueOf(p0c.I7));
        hashSet.add(Integer.valueOf(p0c.D7));
        hashSet.add(Integer.valueOf(p0c.k5));
        hashSet.add(Integer.valueOf(p0c.X6));
        hashSet.add(Integer.valueOf(p0c.c6));
    }

    public final void d0(h42 h42Var, Object obj) {
        boolean z;
        HashMap hashMap = this.N;
        if (hashMap.isEmpty() && !this.W) {
            String a0 = wi6.a0("AttachContactsSlowMode", null, 2131753963, new Object[0]);
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.c, getContext());
            String M0 = wi6.M0(2131689472, null);
            de deVar = alertDialog$Builder.a;
            deVar.S = M0;
            deVar.U = a0;
            o40.v(null, 2131747424, alertDialog$Builder, null);
            return;
        }
        y32 a = y32.a(obj);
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
        yi2 yi2Var = h42Var.d;
        if (yi2Var.getVisibility() != 0) {
            yi2Var.setVisibility(0);
        }
        yi2Var.a(z, true);
        if (!z) {
            i = 2;
        }
        this.d.m1(i);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        c42 c42Var;
        if (i == xw7.N && (c42Var = this.Q) != null) {
            c42Var.f();
        }
    }

    public final org.telegram.tgnet.TLRPC.TL_userContact_old2 e0(java.lang.Object r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i42.e0(java.lang.Object):org.telegram.tgnet.TLRPC$TL_userContact_old2");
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
        a64 a64Var = this.S;
        if (a64Var.getVisibility() != 0 || (childAt = this.L.getChildAt(0)) == null) {
            return;
        }
        a64Var.setTranslationY((childAt.getTop() + (a64Var.getMeasuredHeight() - getMeasuredHeight())) / 2);
    }

    @Override
    public int getCurrentItemTop() {
        int i;
        cv cvVar = this.L;
        if (cvVar.getChildCount() <= 0) {
            return Integer.MAX_VALUE;
        }
        View childAt = cvVar.getChildAt(0);
        lh9 lh9Var = (lh9) cvVar.J(childAt);
        int top = (childAt.getTop() - this.d.T.c) - bm.M(8.0f);
        if (top > 0 && lh9Var != null && lh9Var.b() == 0) {
            i = top;
        } else {
            i = 0;
        }
        mn0 mn0Var = this.J;
        if (top >= 0 && lh9Var != null && lh9Var.b() == 0) {
            mn0Var.a(false, true);
        } else {
            mn0Var.a(true, true);
            top = i;
        }
        this.K.setTranslationY(top);
        return bm.M(12.0f) + top;
    }

    @Override
    public int getFirstOffset() {
        return bm.M(4.0f) + getListTopPadding();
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
            arrayList.add(e0(hashMap.get((y32) obj)));
        }
        return arrayList;
    }

    @Override
    public int getSelectedItemsCount() {
        return this.N.size();
    }

    @Override
    public ArrayList<t1c> getThemeDescriptions() {
        ArrayList<t1c> arrayList = new ArrayList<>();
        arrayList.add(new t1c(this.S, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.W6));
        arrayList.add(new t1c(this.S, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.b6));
        int i = p0c.k5;
        arrayList.add(new t1c(this.L, 0, new Class[]{h42.class}, new String[]{"nameTextView"}, (Drawable[]) null, (s1c) null, i));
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
    public final boolean s() {
        if (this.U.h()) {
            return true;
        }
        return false;
    }

    public void setDelegate(z32 z32Var) {
        this.V = z32Var;
    }

    public void setMultipleSelectionAllowed(boolean z) {
        this.W = z;
    }

    @Override
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        this.d.d.invalidate();
    }

    public void setupBlurredSearchField(sm0 sm0Var) {
        m22 m22Var = this.U;
        if (m22Var != null) {
            m22Var.setupBlurredBackground(sm0Var.c(m22Var, v7e.a(this.c), false));
        }
    }

    @Override
    public final void updateColors() {
        try {
            m22 m22Var = this.U;
            if (m22Var != null) {
                m22Var.updateColors();
            }
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override
    public final void w() {
        xw7.f(this.d.N2).n(this, xw7.N);
    }

    @Override
    public final void y(int i, float f, float f2, ob4 ob4Var) {
        if (i == 0) {
            this.T.setFadeAlpha(f);
        }
    }

    @Override
    public final void o0(float f, int i) {
    }
}

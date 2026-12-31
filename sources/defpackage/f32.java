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
public final class f32 extends g12 implements tue, ss7, ka4 {
    public final zn0 M;
    public final FrameLayout N;
    public final pv O;
    public final u22 P;
    public final HashMap Q;
    public final ArrayList R;
    public boolean S;
    public final z22 T;
    public final b32 U;
    public final j44 V;
    public final q12 W;
    public final k12 a0;
    public w22 b0;
    public boolean c0;

    public f32(s12 s12Var, wue wueVar, Context context) {
        super(s12Var, wueVar, context);
        this.M = new zn0(0, this, t43.h, 380L, false);
        this.Q = new HashMap();
        this.R = new ArrayList();
        this.S = false;
        this.U = new b32(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.N = frameLayout;
        k12 k12Var = new k12(this.d, wueVar, context);
        this.a0 = k12Var;
        q12 q12Var = new q12(context, this.d, new xc1(k12Var, (byte) 21));
        this.W = q12Var;
        k12Var.setPadding(pm.M(4.0f), pm.M(4.0f), pm.M(4.0f), pm.M(4.0f));
        String M0 = rf6.M0(2131745296, null);
        n7 n7Var = k12Var.r;
        n7Var.setHint(M0);
        n7Var.addTextChangedListener(new u(this, (byte) 11));
        frameLayout.addView(q12Var, g2i.g());
        FrameLayout.LayoutParams d = g2i.d(-1, 48.0f, 51, 7.0f, 8.0f, 7.0f, 4.0f);
        ((ViewGroup.MarginLayoutParams) d).topMargin += this.d.W.c;
        frameLayout.addView(k12Var, d);
        j44 j44Var = new j44(context, wueVar);
        this.V = j44Var;
        j44Var.c();
        j44Var.setText(rf6.M0(2131747759, null));
        addView(j44Var, g2i.d(-1, -1.0f, 51, 0.0f, 52.0f, 0.0f, 0.0f));
        pv pvVar = new pv(this, context, wueVar, (byte) 8);
        this.O = pvVar;
        setBlur3Capture(pvVar);
        this.r = true;
        this.n = true;
        pvVar.z1();
        pvVar.setClipToPadding(false);
        getContext();
        u22 u22Var = new u22(this, pm.M(9.0f), pvVar, (byte) 0);
        this.P = u22Var;
        pvVar.setLayoutManager(u22Var);
        u22Var.P = false;
        pvVar.setHorizontalScrollBarEnabled(false);
        pvVar.setVerticalScrollBarEnabled(false);
        pvVar.setClipToPadding(false);
        addView(pvVar, g2i.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        z22 z22Var = new z22(this, context);
        this.T = z22Var;
        pvVar.setAdapter(z22Var);
        bwe.l(pvVar, 21, ave.u5, wueVar);
        pvVar.setOnItemClickListener(new k0(this, wueVar, (byte) 9));
        pvVar.setOnScrollListener(new x(this, (byte) 20));
        pvVar.setOnItemLongClickListener(new r22(this));
        FrameLayout.LayoutParams e = g2i.e(-1, 60, 51);
        ((ViewGroup.MarginLayoutParams) e).height += this.d.W.c;
        addView(frameLayout, e);
        ws7.f(this.d.Q2).b(this, ws7.N);
        f0();
    }

    public int getCurrentTop() {
        pv pvVar = this.O;
        if (pvVar.getChildCount() != 0) {
            int i = 0;
            View childAt = pvVar.getChildAt(0);
            bb9 bb9Var = (bb9) pvVar.J(childAt);
            if (bb9Var != null) {
                int paddingTop = pvVar.getPaddingTop();
                if (bb9Var.b() == 0 && childAt.getTop() >= 0) {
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
        s12 s12Var = this.d;
        if (s12Var.B2.J() > pm.M(20.0f)) {
            i3 = pm.M(8.0f);
            s12Var.M = false;
        } else {
            if (s12Var.l()) {
                i3 = (int) (i2 / 3.5f);
            } else {
                i3 = (i2 / 5) << 1;
            }
            s12Var.M = true;
        }
        this.O.y1(0, i3 + s12Var.W.c, 0, this.f);
    }

    @Override
    public final void Q(int i, float f, float f2, la4 la4Var) {
        if (i == 0) {
            this.W.setFadeAlpha(f);
        }
    }

    @Override
    public final void T(g12 g12Var) {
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
            arrayList.add(e0(hashMap.get((v22) obj)));
        }
        s12 s12Var = this.d;
        return sk.Y(s12Var.Q2, s12Var.j0(), s12Var.e0() + arrayList.size(), new yjf() {
            @Override
            public final void a(Object obj2) {
                f32 f32Var = f32.this;
                w22 w22Var = f32Var.b0;
                s12 s12Var2 = f32Var.d;
                String obj3 = s12Var2.i0().getText().toString();
                ((Long) obj2).getClass();
                w22Var.a(arrayList, obj3, z, i, j, z2);
                s12Var2.dismiss();
            }
        }, 0L);
    }

    @Override
    public final boolean Z() {
        return false;
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ave.O7));
        hashSet.add(Integer.valueOf(ave.N7));
        hashSet.add(Integer.valueOf(ave.M7));
        hashSet.add(Integer.valueOf(ave.L7));
        hashSet.add(Integer.valueOf(ave.K7));
        hashSet.add(Integer.valueOf(ave.J7));
        hashSet.add(Integer.valueOf(ave.I7));
        hashSet.add(Integer.valueOf(ave.D7));
        hashSet.add(Integer.valueOf(ave.k5));
        hashSet.add(Integer.valueOf(ave.X6));
        hashSet.add(Integer.valueOf(ave.c6));
    }

    public final void d0(e32 e32Var, Object obj) {
        boolean z;
        HashMap hashMap = this.Q;
        if (hashMap.isEmpty() && !this.c0) {
            String a0 = rf6.a0("AttachContactsSlowMode", null, 2131753931, new Object[0]);
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.c, getContext());
            String M0 = rf6.M0(2131689472, null);
            bf bfVar = alertDialog$Builder.a;
            bfVar.V = M0;
            bfVar.X = a0;
            c50.v(null, 2131747363, alertDialog$Builder, null);
            return;
        }
        v22 a = v22.a(obj);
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
        xg2 xg2Var = e32Var.d;
        if (xg2Var.getVisibility() != 0) {
            xg2Var.setVisibility(0);
        }
        xg2Var.a(z, true);
        if (!z) {
            i = 2;
        }
        this.d.m1(i);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        z22 z22Var;
        if (i == ws7.N && (z22Var = this.T) != null) {
            z22Var.f();
        }
    }

    public final org.telegram.tgnet.TLRPC.TL_userContact_old2 e0(java.lang.Object r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f32.e0(java.lang.Object):org.telegram.tgnet.TLRPC$TL_userContact_old2");
    }

    public final void f0() {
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
        g0();
    }

    public final void g0() {
        View childAt;
        j44 j44Var = this.V;
        if (j44Var.getVisibility() != 0 || (childAt = this.O.getChildAt(0)) == null) {
            return;
        }
        j44Var.setTranslationY((childAt.getTop() + (j44Var.getMeasuredHeight() - getMeasuredHeight())) / 2);
    }

    @Override
    public int getCurrentItemTop() {
        int i;
        pv pvVar = this.O;
        if (pvVar.getChildCount() <= 0) {
            return Integer.MAX_VALUE;
        }
        View childAt = pvVar.getChildAt(0);
        bb9 bb9Var = (bb9) pvVar.J(childAt);
        int top = (childAt.getTop() - this.d.W.c) - pm.M(8.0f);
        if (top > 0 && bb9Var != null && bb9Var.b() == 0) {
            i = top;
        } else {
            i = 0;
        }
        zn0 zn0Var = this.M;
        if (top >= 0 && bb9Var != null && bb9Var.b() == 0) {
            zn0Var.a(false, true);
        } else {
            zn0Var.a(true, true);
            top = i;
        }
        this.N.setTranslationY(top);
        return pm.M(12.0f) + top;
    }

    @Override
    public int getFirstOffset() {
        return pm.M(4.0f) + getListTopPadding();
    }

    @Override
    public int getListTopPadding() {
        return this.O.getPaddingTop();
    }

    public ArrayList<s8d> getSelected() {
        HashMap hashMap = this.Q;
        ArrayList<s8d> arrayList = new ArrayList<>(hashMap.size());
        ArrayList arrayList2 = this.R;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            arrayList.add(e0(hashMap.get((v22) obj)));
        }
        return arrayList;
    }

    @Override
    public int getSelectedItemsCount() {
        return this.Q.size();
    }

    @Override
    public ArrayList<dwe> getThemeDescriptions() {
        ArrayList<dwe> arrayList = new ArrayList<>();
        arrayList.add(new dwe(this.V, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.W6));
        arrayList.add(new dwe(this.V, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.b6));
        int i = ave.k5;
        arrayList.add(new dwe(this.O, 0, new Class[]{e32.class}, new String[]{"nameTextView"}, (Drawable[]) null, (cwe) null, i));
        return arrayList;
    }

    @Override
    public final void j(ArrayList arrayList) {
        arrayList.add(this.V);
        super.j(arrayList);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        g0();
    }

    @Override
    public final boolean s() {
        if (this.a0.h()) {
            return true;
        }
        return false;
    }

    public void setDelegate(w22 w22Var) {
        this.b0 = w22Var;
    }

    public void setMultipleSelectionAllowed(boolean z) {
        this.c0 = z;
    }

    @Override
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        this.d.d.invalidate();
    }

    public void setupBlurredSearchField(en0 en0Var) {
        k12 k12Var = this.a0;
        if (k12Var != null) {
            k12Var.setupBlurredBackground(en0Var.c(k12Var, u3h.a(this.c), false));
        }
    }

    @Override
    public final void updateColors() {
        try {
            k12 k12Var = this.a0;
            if (k12Var != null) {
                k12Var.updateColors();
            }
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    @Override
    public final void w() {
        ws7.f(this.d.Q2).n(this, ws7.N);
    }

    @Override
    public final void G0(float f, int i) {
    }
}

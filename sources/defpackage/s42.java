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
public final class s42 extends t22 implements fwb, zu7, ab4 {
    public final nn0 J;
    public final FrameLayout K;
    public final cv L;
    public final h42 M;
    public final HashMap N;
    public final ArrayList O;
    public boolean P;
    public final m42 Q;
    public final o42 R;
    public final n54 S;
    public final d32 T;
    public final x22 U;
    public j42 V;
    public boolean W;

    public s42(f32 f32Var, iwb iwbVar, Context context) {
        super(f32Var, iwbVar, context);
        this.J = new nn0(0, this, t63.h, 380L, false);
        this.N = new HashMap();
        this.O = new ArrayList();
        this.P = false;
        this.R = new o42(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.K = frameLayout;
        x22 x22Var = new x22(this.d, iwbVar, context);
        this.U = x22Var;
        d32 d32Var = new d32(context, this.d, new cf1(x22Var, (byte) 20));
        this.T = d32Var;
        x22Var.setPadding(bm.M(4.0f), bm.M(4.0f), bm.M(4.0f), bm.M(4.0f));
        String M0 = kh6.M0(2131745431, null);
        n7 n7Var = x22Var.r;
        n7Var.setHint(M0);
        n7Var.addTextChangedListener(new d7(this, (byte) 8));
        frameLayout.addView(d32Var, k1f.g());
        FrameLayout.LayoutParams d = k1f.d(-1, 48.0f, 51, 7.0f, 8.0f, 7.0f, 4.0f);
        ((ViewGroup.MarginLayoutParams) d).topMargin += this.d.T.c;
        frameLayout.addView(x22Var, d);
        n54 n54Var = new n54(context, iwbVar);
        this.S = n54Var;
        n54Var.c();
        n54Var.setText(kh6.M0(2131747893, null));
        addView(n54Var, k1f.d(-1, -1.0f, 51, 0.0f, 52.0f, 0.0f, 0.0f));
        cv cvVar = new cv(this, context, iwbVar, (byte) 8);
        this.L = cvVar;
        setBlur3Capture(cvVar);
        this.r = true;
        this.n = true;
        cvVar.y1();
        cvVar.setClipToPadding(false);
        getContext();
        h42 h42Var = new h42(this, bm.M(9.0f), cvVar, (byte) 0);
        this.M = h42Var;
        cvVar.setLayoutManager(h42Var);
        h42Var.P = false;
        cvVar.setHorizontalScrollBarEnabled(false);
        cvVar.setVerticalScrollBarEnabled(false);
        cvVar.setClipToPadding(false);
        addView(cvVar, k1f.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        m42 m42Var = new m42(this, context);
        this.Q = m42Var;
        cvVar.setAdapter(m42Var);
        lxb.l(cvVar, 21, nwb.A5, iwbVar);
        cvVar.setOnItemClickListener(new l0(this, iwbVar, (byte) 9));
        cvVar.setOnScrollListener(new y(this, (byte) 19));
        cvVar.setOnItemLongClickListener(new e42(this));
        FrameLayout.LayoutParams e = k1f.e(-1, 60, 51);
        ((ViewGroup.MarginLayoutParams) e).height += this.d.T.c;
        addView(frameLayout, e);
        dv7.f(this.d.N2).b(this, dv7.N);
        f0();
    }

    public int getCurrentTop() {
        cv cvVar = this.L;
        if (cvVar.getChildCount() != 0) {
            int i = 0;
            View childAt = cvVar.getChildAt(0);
            re9 re9Var = (re9) cvVar.H(childAt);
            if (re9Var != null) {
                int paddingTop = cvVar.getPaddingTop();
                if (re9Var.b() == 0 && childAt.getTop() >= 0) {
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
        f32 f32Var = this.d;
        if (f32Var.y2.J() > bm.M(20.0f)) {
            i3 = bm.M(8.0f);
            f32Var.J = false;
        } else {
            if (f32Var.l()) {
                i3 = (int) (i2 / 3.5f);
            } else {
                i3 = (i2 / 5) << 1;
            }
            f32Var.J = true;
        }
        this.L.x1(0, i3 + f32Var.T.c, 0, this.f);
    }

    @Override
    public final void T(t22 t22Var) {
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
            arrayList.add(e0(hashMap.get((i42) obj)));
        }
        f32 f32Var = this.d;
        return dk.Y(f32Var.N2, f32Var.k0(), f32Var.f0() + arrayList.size(), new glc() {
            @Override
            public final void a(Object obj2) {
                s42 s42Var = s42.this;
                j42 j42Var = s42Var.V;
                f32 f32Var2 = s42Var.d;
                String obj3 = f32Var2.j0().getText().toString();
                ((Long) obj2).getClass();
                j42Var.a(arrayList, obj3, z, i, j, z2);
                f32Var2.dismiss();
            }
        }, 0L);
    }

    @Override
    public final boolean Z() {
        return false;
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(nwb.U7));
        hashSet.add(Integer.valueOf(nwb.T7));
        hashSet.add(Integer.valueOf(nwb.S7));
        hashSet.add(Integer.valueOf(nwb.R7));
        hashSet.add(Integer.valueOf(nwb.Q7));
        hashSet.add(Integer.valueOf(nwb.P7));
        hashSet.add(Integer.valueOf(nwb.O7));
        hashSet.add(Integer.valueOf(nwb.J7));
        hashSet.add(Integer.valueOf(nwb.q5));
        hashSet.add(Integer.valueOf(nwb.d7));
        hashSet.add(Integer.valueOf(nwb.i6));
    }

    public final void d0(r42 r42Var, Object obj) {
        boolean z;
        HashMap hashMap = this.N;
        if (hashMap.isEmpty() && !this.W) {
            String a0 = kh6.a0("AttachContactsSlowMode", null, 2131753963, new Object[0]);
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.c, getContext());
            String M0 = kh6.M0(2131689472, null);
            de deVar = alertDialog$Builder.a;
            deVar.S = M0;
            deVar.U = a0;
            k10.u(null, 2131747497, alertDialog$Builder, null);
            return;
        }
        i42 a = i42.a(obj);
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
        mi2 mi2Var = r42Var.d;
        if (mi2Var.getVisibility() != 0) {
            mi2Var.setVisibility(0);
        }
        mi2Var.a(z, true);
        if (!z) {
            i = 2;
        }
        this.d.m1(i);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        m42 m42Var;
        if (i == dv7.N && (m42Var = this.Q) != null) {
            m42Var.f();
        }
    }

    public final org.telegram.tgnet.TLRPC.TL_userContact_old2 e0(java.lang.Object r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.s42.e0(java.lang.Object):org.telegram.tgnet.TLRPC$TL_userContact_old2");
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
        n54 n54Var = this.S;
        if (n54Var.getVisibility() != 0 || (childAt = this.L.getChildAt(0)) == null) {
            return;
        }
        n54Var.setTranslationY((childAt.getTop() + (n54Var.getMeasuredHeight() - getMeasuredHeight())) / 2);
    }

    @Override
    public int getCurrentItemTop() {
        int i;
        cv cvVar = this.L;
        if (cvVar.getChildCount() <= 0) {
            return Integer.MAX_VALUE;
        }
        View childAt = cvVar.getChildAt(0);
        re9 re9Var = (re9) cvVar.H(childAt);
        int top = (childAt.getTop() - this.d.T.c) - bm.M(8.0f);
        if (top > 0 && re9Var != null && re9Var.b() == 0) {
            i = top;
        } else {
            i = 0;
        }
        nn0 nn0Var = this.J;
        if (top >= 0 && re9Var != null && re9Var.b() == 0) {
            nn0Var.a(false, true);
        } else {
            nn0Var.a(true, true);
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
            arrayList.add(e0(hashMap.get((i42) obj)));
        }
        return arrayList;
    }

    @Override
    public int getSelectedItemsCount() {
        return this.N.size();
    }

    @Override
    public ArrayList<nxb> getThemeDescriptions() {
        ArrayList<nxb> arrayList = new ArrayList<>();
        arrayList.add(new nxb(this.S, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.c7));
        arrayList.add(new nxb(this.S, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.h6));
        int i = nwb.q5;
        arrayList.add(new nxb(this.L, 0, new Class[]{r42.class}, new String[]{"nameTextView"}, (Drawable[]) null, (mxb) null, i));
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
    public final boolean r() {
        if (this.U.h()) {
            return true;
        }
        return false;
    }

    public void setDelegate(j42 j42Var) {
        this.V = j42Var;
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
        x22 x22Var = this.U;
        if (x22Var != null) {
            x22Var.setupBlurredBackground(sm0Var.c(x22Var, v2e.a(this.c), false));
        }
    }

    @Override
    public final void t(int i, float f, float f2, bb4 bb4Var) {
        if (i == 0) {
            this.T.setFadeAlpha(f);
        }
    }

    @Override
    public final void updateColors() {
        try {
            x22 x22Var = this.U;
            if (x22Var != null) {
                x22Var.updateColors();
            }
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }

    @Override
    public final void w() {
        dv7.f(this.d.N2).n(this, dv7.N);
    }

    @Override
    public final void D(float f, int i) {
    }
}

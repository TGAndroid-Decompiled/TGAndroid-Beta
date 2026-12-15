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
public final class o42 extends p22 implements zxb, qv7, qb4 {
    public final on0 J;
    public final FrameLayout K;
    public final cv L;
    public final d42 M;
    public final HashMap N;
    public final ArrayList O;
    public boolean P;
    public final i42 Q;
    public final k42 R;
    public final c64 S;
    public final z22 T;
    public final t22 U;
    public f42 V;
    public boolean W;

    public o42(b32 b32Var, cyb cybVar, Context context) {
        super(b32Var, cybVar, context);
        this.J = new on0(0, this, f73.h, 380L, false);
        this.N = new HashMap();
        this.O = new ArrayList();
        this.P = false;
        this.R = new k42(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.K = frameLayout;
        t22 t22Var = new t22(this.d, cybVar, context);
        this.U = t22Var;
        z22 z22Var = new z22(context, this.d, new ff1(t22Var, (byte) 19));
        this.T = z22Var;
        t22Var.setPadding(bm.M(4.0f), bm.M(4.0f), bm.M(4.0f), bm.M(4.0f));
        String M0 = ki6.M0(2131745407, null);
        n7 n7Var = t22Var.r;
        n7Var.setHint(M0);
        n7Var.addTextChangedListener(new d7(this, (byte) 7));
        frameLayout.addView(z22Var, l3f.g());
        FrameLayout.LayoutParams d = l3f.d(-1, 48.0f, 51, 7.0f, 8.0f, 7.0f, 4.0f);
        ((ViewGroup.MarginLayoutParams) d).topMargin += this.d.T.c;
        frameLayout.addView(t22Var, d);
        c64 c64Var = new c64(context, cybVar);
        this.S = c64Var;
        c64Var.c();
        c64Var.setText(ki6.M0(2131747869, null));
        addView(c64Var, l3f.d(-1, -1.0f, 51, 0.0f, 52.0f, 0.0f, 0.0f));
        cv cvVar = new cv(this, context, cybVar, (byte) 8);
        this.L = cvVar;
        setBlur3Capture(cvVar);
        this.r = true;
        this.n = true;
        cvVar.y1();
        cvVar.setClipToPadding(false);
        getContext();
        d42 d42Var = new d42(this, bm.M(9.0f), cvVar, (byte) 0);
        this.M = d42Var;
        cvVar.setLayoutManager(d42Var);
        d42Var.P = false;
        cvVar.setHorizontalScrollBarEnabled(false);
        cvVar.setVerticalScrollBarEnabled(false);
        cvVar.setClipToPadding(false);
        addView(cvVar, l3f.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        i42 i42Var = new i42(this, context);
        this.Q = i42Var;
        cvVar.setAdapter(i42Var);
        izb.l(cvVar, 21, gyb.u5, cybVar);
        cvVar.setOnItemClickListener(new l0(this, cybVar, (byte) 9));
        cvVar.setOnScrollListener(new y(this, (byte) 19));
        cvVar.setOnItemLongClickListener(new a42(this));
        FrameLayout.LayoutParams e = l3f.e(-1, 60, 51);
        ((ViewGroup.MarginLayoutParams) e).height += this.d.T.c;
        addView(frameLayout, e);
        uv7.f(this.d.N2).b(this, uv7.N);
        g0();
    }

    public int getCurrentTop() {
        cv cvVar = this.L;
        if (cvVar.getChildCount() != 0) {
            int i = 0;
            View childAt = cvVar.getChildAt(0);
            qf9 qf9Var = (qf9) cvVar.I(childAt);
            if (qf9Var != null) {
                int paddingTop = cvVar.getPaddingTop();
                if (qf9Var.b() == 0 && childAt.getTop() >= 0) {
                    i = childAt.getTop();
                }
                return paddingTop - i;
            }
            return -1000;
        }
        return -1000;
    }

    @Override
    public final void O(int i, int i2) {
        int i3;
        b32 b32Var = this.d;
        if (b32Var.y2.J() > bm.M(20.0f)) {
            i3 = bm.M(8.0f);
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
    public final void U(p22 p22Var) {
        this.M.g1(0, 0);
    }

    @Override
    public final void W() {
        this.L.D0(0);
    }

    @Override
    public final boolean X(final boolean z, final int i, int i2, final long j, final boolean z2) {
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
            arrayList.add(f0(hashMap.get((e42) obj)));
        }
        b32 b32Var = this.d;
        return dk.Y(b32Var.N2, b32Var.k0(), b32Var.f0() + arrayList.size(), new cnc() {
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
    public final boolean a0() {
        return false;
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(gyb.O7));
        hashSet.add(Integer.valueOf(gyb.N7));
        hashSet.add(Integer.valueOf(gyb.M7));
        hashSet.add(Integer.valueOf(gyb.L7));
        hashSet.add(Integer.valueOf(gyb.K7));
        hashSet.add(Integer.valueOf(gyb.J7));
        hashSet.add(Integer.valueOf(gyb.I7));
        hashSet.add(Integer.valueOf(gyb.D7));
        hashSet.add(Integer.valueOf(gyb.k5));
        hashSet.add(Integer.valueOf(gyb.X6));
        hashSet.add(Integer.valueOf(gyb.c6));
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        i42 i42Var;
        if (i == uv7.N && (i42Var = this.Q) != null) {
            i42Var.f();
        }
    }

    public final void e0(n42 n42Var, Object obj) {
        boolean z;
        HashMap hashMap = this.N;
        if (hashMap.isEmpty() && !this.W) {
            String a0 = ki6.a0("AttachContactsSlowMode", null, 2131753963, new Object[0]);
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.c, getContext());
            String M0 = ki6.M0(2131689472, null);
            de deVar = alertDialog$Builder.a;
            deVar.S = M0;
            deVar.U = a0;
            o40.v(null, 2131747473, alertDialog$Builder, null);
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
        yi2 yi2Var = n42Var.d;
        if (yi2Var.getVisibility() != 0) {
            yi2Var.setVisibility(0);
        }
        yi2Var.a(z, true);
        if (!z) {
            i = 2;
        }
        this.d.m1(i);
    }

    public final org.telegram.tgnet.TLRPC.TL_userContact_old2 f0(java.lang.Object r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o42.f0(java.lang.Object):org.telegram.tgnet.TLRPC$TL_userContact_old2");
    }

    public final void g0() {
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
        h0();
    }

    @Override
    public int getCurrentItemTop() {
        int i;
        cv cvVar = this.L;
        if (cvVar.getChildCount() <= 0) {
            return Integer.MAX_VALUE;
        }
        View childAt = cvVar.getChildAt(0);
        qf9 qf9Var = (qf9) cvVar.I(childAt);
        int top = (childAt.getTop() - this.d.T.c) - bm.M(8.0f);
        if (top > 0 && qf9Var != null && qf9Var.b() == 0) {
            i = top;
        } else {
            i = 0;
        }
        on0 on0Var = this.J;
        if (top >= 0 && qf9Var != null && qf9Var.b() == 0) {
            on0Var.a(false, true);
        } else {
            on0Var.a(true, true);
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
            arrayList.add(f0(hashMap.get((e42) obj)));
        }
        return arrayList;
    }

    @Override
    public int getSelectedItemsCount() {
        return this.N.size();
    }

    @Override
    public ArrayList<kzb> getThemeDescriptions() {
        ArrayList<kzb> arrayList = new ArrayList<>();
        arrayList.add(new kzb(this.S, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (jzb) null, gyb.W6));
        arrayList.add(new kzb(this.S, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (jzb) null, gyb.b6));
        int i = gyb.k5;
        arrayList.add(new kzb(this.L, 0, new Class[]{n42.class}, new String[]{"nameTextView"}, (Drawable[]) null, (jzb) null, i));
        return arrayList;
    }

    public final void h0() {
        View childAt;
        c64 c64Var = this.S;
        if (c64Var.getVisibility() != 0 || (childAt = this.L.getChildAt(0)) == null) {
            return;
        }
        c64Var.setTranslationY((childAt.getTop() + (c64Var.getMeasuredHeight() - getMeasuredHeight())) / 2);
    }

    @Override
    public final void j(ArrayList arrayList) {
        arrayList.add(this.S);
        super.j(arrayList);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        h0();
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

    public void setupBlurredSearchField(tm0 tm0Var) {
        t22 t22Var = this.U;
        if (t22Var != null) {
            t22Var.setupBlurredBackground(tm0Var.c(t22Var, u4e.a(this.c), false));
        }
    }

    @Override
    public final void u(int i, float f, float f2, rb4 rb4Var) {
        if (i == 0) {
            this.T.setFadeAlpha(f);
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
            cg4.g(e, true);
        }
    }

    @Override
    public final void x() {
        uv7.f(this.d.N2).n(this, uv7.N);
    }

    @Override
    public final void E(float f, int i) {
    }
}

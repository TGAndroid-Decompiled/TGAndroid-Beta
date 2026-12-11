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
public final class o42 extends p22 implements bwb, nu7, za4 {
    public final on0 J;
    public final FrameLayout K;
    public final bv L;
    public final d42 M;
    public final HashMap N;
    public final ArrayList O;
    public boolean P;
    public final i42 Q;
    public final k42 R;
    public final l54 S;
    public final z22 T;
    public final t22 U;
    public f42 V;
    public boolean W;

    public o42(b32 b32Var, ewb ewbVar, Context context) {
        super(b32Var, ewbVar, context);
        this.J = new on0(0, this, r63.h, 380L, false);
        this.N = new HashMap();
        this.O = new ArrayList();
        this.P = false;
        this.R = new k42(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.K = frameLayout;
        t22 t22Var = new t22(this.d, ewbVar, context);
        this.U = t22Var;
        z22 z22Var = new z22(context, this.d, new bf1(t22Var, (byte) 20));
        this.T = z22Var;
        t22Var.setPadding(am.M(4.0f), am.M(4.0f), am.M(4.0f), am.M(4.0f));
        String M0 = jh6.M0(2131745423, null);
        n7 n7Var = t22Var.r;
        n7Var.setHint(M0);
        n7Var.addTextChangedListener(new d7(this, (byte) 7));
        frameLayout.addView(z22Var, b1f.g());
        FrameLayout.LayoutParams d = b1f.d(-1, 48.0f, 51, 7.0f, 8.0f, 7.0f, 4.0f);
        ((ViewGroup.MarginLayoutParams) d).topMargin += this.d.T.c;
        frameLayout.addView(t22Var, d);
        l54 l54Var = new l54(context, ewbVar);
        this.S = l54Var;
        l54Var.c();
        l54Var.setText(jh6.M0(2131747885, null));
        addView(l54Var, b1f.d(-1, -1.0f, 51, 0.0f, 52.0f, 0.0f, 0.0f));
        bv bvVar = new bv(this, context, ewbVar, (byte) 8);
        this.L = bvVar;
        setBlur3Capture(bvVar);
        this.r = true;
        this.n = true;
        bvVar.y1();
        bvVar.setClipToPadding(false);
        getContext();
        d42 d42Var = new d42(this, am.M(9.0f), bvVar, (byte) 0);
        this.M = d42Var;
        bvVar.setLayoutManager(d42Var);
        d42Var.P = false;
        bvVar.setHorizontalScrollBarEnabled(false);
        bvVar.setVerticalScrollBarEnabled(false);
        bvVar.setClipToPadding(false);
        addView(bvVar, b1f.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        i42 i42Var = new i42(this, context);
        this.Q = i42Var;
        bvVar.setAdapter(i42Var);
        hxb.l(bvVar, 21, jwb.A5, ewbVar);
        bvVar.setOnItemClickListener(new l0(this, ewbVar, (byte) 9));
        bvVar.setOnScrollListener(new y(this, (byte) 19));
        bvVar.setOnItemLongClickListener(new a42(this));
        FrameLayout.LayoutParams e = b1f.e(-1, 60, 51);
        ((ViewGroup.MarginLayoutParams) e).height += this.d.T.c;
        addView(frameLayout, e);
        ru7.f(this.d.N2).b(this, ru7.N);
        f0();
    }

    public int getCurrentTop() {
        bv bvVar = this.L;
        if (bvVar.getChildCount() != 0) {
            int i = 0;
            View childAt = bvVar.getChildAt(0);
            ie9 ie9Var = (ie9) bvVar.H(childAt);
            if (ie9Var != null) {
                int paddingTop = bvVar.getPaddingTop();
                if (ie9Var.b() == 0 && childAt.getTop() >= 0) {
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
        if (b32Var.y2.J() > am.M(20.0f)) {
            i3 = am.M(8.0f);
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
        return ck.Y(b32Var.N2, b32Var.k0(), b32Var.f0() + arrayList.size(), new xkc() {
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
        hashSet.add(Integer.valueOf(jwb.U7));
        hashSet.add(Integer.valueOf(jwb.T7));
        hashSet.add(Integer.valueOf(jwb.S7));
        hashSet.add(Integer.valueOf(jwb.R7));
        hashSet.add(Integer.valueOf(jwb.Q7));
        hashSet.add(Integer.valueOf(jwb.P7));
        hashSet.add(Integer.valueOf(jwb.O7));
        hashSet.add(Integer.valueOf(jwb.J7));
        hashSet.add(Integer.valueOf(jwb.q5));
        hashSet.add(Integer.valueOf(jwb.d7));
        hashSet.add(Integer.valueOf(jwb.i6));
    }

    public final void d0(n42 n42Var, Object obj) {
        boolean z;
        HashMap hashMap = this.N;
        if (hashMap.isEmpty() && !this.W) {
            String a0 = jh6.a0("AttachContactsSlowMode", null, 2131753963, new Object[0]);
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.c, getContext());
            String M0 = jh6.M0(2131689472, null);
            ce ceVar = alertDialog$Builder.a;
            ceVar.S = M0;
            ceVar.U = a0;
            j10.u(null, 2131747489, alertDialog$Builder, null);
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
        mi2 mi2Var = n42Var.d;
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
        i42 i42Var;
        if (i == ru7.N && (i42Var = this.Q) != null) {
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
        l54 l54Var = this.S;
        if (l54Var.getVisibility() != 0 || (childAt = this.L.getChildAt(0)) == null) {
            return;
        }
        l54Var.setTranslationY((childAt.getTop() + (l54Var.getMeasuredHeight() - getMeasuredHeight())) / 2);
    }

    @Override
    public int getCurrentItemTop() {
        int i;
        bv bvVar = this.L;
        if (bvVar.getChildCount() <= 0) {
            return Integer.MAX_VALUE;
        }
        View childAt = bvVar.getChildAt(0);
        ie9 ie9Var = (ie9) bvVar.H(childAt);
        int top = (childAt.getTop() - this.d.T.c) - am.M(8.0f);
        if (top > 0 && ie9Var != null && ie9Var.b() == 0) {
            i = top;
        } else {
            i = 0;
        }
        on0 on0Var = this.J;
        if (top >= 0 && ie9Var != null && ie9Var.b() == 0) {
            on0Var.a(false, true);
        } else {
            on0Var.a(true, true);
            top = i;
        }
        this.K.setTranslationY(top);
        return am.M(12.0f) + top;
    }

    @Override
    public int getFirstOffset() {
        return am.M(4.0f) + getListTopPadding();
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
    public ArrayList<jxb> getThemeDescriptions() {
        ArrayList<jxb> arrayList = new ArrayList<>();
        arrayList.add(new jxb(this.S, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.c7));
        arrayList.add(new jxb(this.S, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.h6));
        int i = jwb.q5;
        arrayList.add(new jxb(this.L, 0, new Class[]{n42.class}, new String[]{"nameTextView"}, (Drawable[]) null, (ixb) null, i));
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
    public final void q(int i, float f, float f2, ab4 ab4Var) {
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

    public void setupBlurredSearchField(tm0 tm0Var) {
        t22 t22Var = this.U;
        if (t22Var != null) {
            t22Var.setupBlurredBackground(tm0Var.c(t22Var, o2e.a(this.c), false));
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
            lf4.g(e, true);
        }
    }

    @Override
    public final void w() {
        ru7.f(this.d.N2).n(this, ru7.N);
    }

    @Override
    public final void I(float f, int i) {
    }
}

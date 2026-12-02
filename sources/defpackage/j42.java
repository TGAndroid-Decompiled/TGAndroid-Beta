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
public final class j42 extends k22 implements ptb, as7, ta4 {
    public final cn0 J;
    public final FrameLayout K;
    public final ru L;
    public final y32 M;
    public final HashMap N;
    public final ArrayList O;
    public boolean P;
    public final d42 Q;
    public final f42 R;
    public final e54 S;
    public final u22 T;
    public final o22 U;
    public a42 V;
    public boolean W;

    public j42(w22 w22Var, stb stbVar, Context context) {
        super(w22Var, stbVar, context);
        this.J = new cn0(0, this, j63.h, 380L, false);
        this.N = new HashMap();
        this.O = new ArrayList();
        this.P = false;
        this.R = new f42(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.K = frameLayout;
        o22 o22Var = new o22(this.d, stbVar, context);
        this.U = o22Var;
        u22 u22Var = new u22(context, this.d, new re1(o22Var, (byte) 20));
        this.T = u22Var;
        o22Var.setPadding(ol.M(4.0f), ol.M(4.0f), ol.M(4.0f), ol.M(4.0f));
        String M0 = pf6.M0(2131745482, null);
        l7 l7Var = o22Var.r;
        l7Var.setHint(M0);
        l7Var.addTextChangedListener(new b7(this, (byte) 8));
        frameLayout.addView(u22Var, tye.g());
        FrameLayout.LayoutParams d = tye.d(-1, 48.0f, 51, 7.0f, 8.0f, 7.0f, 4.0f);
        ((ViewGroup.MarginLayoutParams) d).topMargin += this.d.T.c;
        frameLayout.addView(o22Var, d);
        e54 e54Var = new e54(context, stbVar);
        this.S = e54Var;
        e54Var.c();
        e54Var.setText(pf6.M0(2131747941, null));
        addView(e54Var, tye.d(-1, -1.0f, 51, 0.0f, 52.0f, 0.0f, 0.0f));
        ru ruVar = new ru(this, context, stbVar, (byte) 8);
        this.L = ruVar;
        setBlur3Capture(ruVar);
        this.r = true;
        this.n = true;
        ruVar.y1();
        ruVar.setClipToPadding(false);
        getContext();
        y32 y32Var = new y32(this, ol.M(9.0f), ruVar, (byte) 0);
        this.M = y32Var;
        ruVar.setLayoutManager(y32Var);
        y32Var.P = false;
        ruVar.setHorizontalScrollBarEnabled(false);
        ruVar.setVerticalScrollBarEnabled(false);
        ruVar.setClipToPadding(false);
        addView(ruVar, tye.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        d42 d42Var = new d42(this, context);
        this.Q = d42Var;
        ruVar.setAdapter(d42Var);
        vub.l(ruVar, 21, xtb.A5, stbVar);
        ruVar.setOnItemClickListener(new l0(this, stbVar, (byte) 9));
        ruVar.setOnScrollListener(new y(this, (byte) 19));
        ruVar.setOnItemLongClickListener(new v32(this));
        FrameLayout.LayoutParams e = tye.e(-1, 60, 51);
        ((ViewGroup.MarginLayoutParams) e).height += this.d.T.c;
        addView(frameLayout, e);
        es7.f(this.d.N2).b(this, es7.N);
        f0();
    }

    public int getCurrentTop() {
        ru ruVar = this.L;
        if (ruVar.getChildCount() != 0) {
            int i = 0;
            View childAt = ruVar.getChildAt(0);
            wb9 wb9Var = (wb9) ruVar.H(childAt);
            if (wb9Var != null) {
                int paddingTop = ruVar.getPaddingTop();
                if (wb9Var.b() == 0 && childAt.getTop() >= 0) {
                    i = childAt.getTop();
                }
                return paddingTop - i;
            }
            return -1000;
        }
        return -1000;
    }

    @Override
    public final void D(int i, float f, float f2, ua4 ua4Var) {
        if (i == 0) {
            this.T.setFadeAlpha(f);
        }
    }

    @Override
    public final void N(int i, int i2) {
        int i3;
        w22 w22Var = this.d;
        if (w22Var.y2.R() > ol.M(20.0f)) {
            i3 = ol.M(8.0f);
            w22Var.J = false;
        } else {
            if (w22Var.l()) {
                i3 = (int) (i2 / 3.5f);
            } else {
                i3 = (i2 / 5) << 1;
            }
            w22Var.J = true;
        }
        this.L.x1(0, i3 + w22Var.T.c, 0, this.f);
    }

    @Override
    public final void T(k22 k22Var) {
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
            arrayList.add(e0(hashMap.get((z32) obj)));
        }
        w22 w22Var = this.d;
        return qj.Y(w22Var.N2, w22Var.k0(), w22Var.f0() + arrayList.size(), new qic() {
            @Override
            public final void a(Object obj2) {
                j42 j42Var = j42.this;
                a42 a42Var = j42Var.V;
                w22 w22Var2 = j42Var.d;
                String obj3 = w22Var2.j0().getText().toString();
                ((Long) obj2).getClass();
                a42Var.a(arrayList, obj3, z, i, j, z2);
                w22Var2.dismiss();
            }
        }, 0L);
    }

    @Override
    public final boolean Z() {
        return false;
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(xtb.U7));
        hashSet.add(Integer.valueOf(xtb.T7));
        hashSet.add(Integer.valueOf(xtb.S7));
        hashSet.add(Integer.valueOf(xtb.R7));
        hashSet.add(Integer.valueOf(xtb.Q7));
        hashSet.add(Integer.valueOf(xtb.P7));
        hashSet.add(Integer.valueOf(xtb.O7));
        hashSet.add(Integer.valueOf(xtb.J7));
        hashSet.add(Integer.valueOf(xtb.q5));
        hashSet.add(Integer.valueOf(xtb.d7));
        hashSet.add(Integer.valueOf(xtb.i6));
    }

    public final void d0(i42 i42Var, Object obj) {
        boolean z;
        HashMap hashMap = this.N;
        if (hashMap.isEmpty() && !this.W) {
            String a0 = pf6.a0("AttachContactsSlowMode", null, 2131753963, new Object[0]);
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.c, getContext());
            String M0 = pf6.M0(2131689472, null);
            pd pdVar = alertDialog$Builder.a;
            pdVar.S = M0;
            pdVar.U = a0;
            z00.u(null, 2131747545, alertDialog$Builder, null);
            return;
        }
        z32 a = z32.a(obj);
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
        di2 di2Var = i42Var.d;
        if (di2Var.getVisibility() != 0) {
            di2Var.setVisibility(0);
        }
        di2Var.a(z, true);
        if (!z) {
            i = 2;
        }
        this.d.m1(i);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        d42 d42Var;
        if (i == es7.N && (d42Var = this.Q) != null) {
            d42Var.f();
        }
    }

    public final org.telegram.tgnet.TLRPC.TL_userContact_old2 e0(java.lang.Object r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.j42.e0(java.lang.Object):org.telegram.tgnet.TLRPC$TL_userContact_old2");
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
        e54 e54Var = this.S;
        if (e54Var.getVisibility() != 0 || (childAt = this.L.getChildAt(0)) == null) {
            return;
        }
        e54Var.setTranslationY((childAt.getTop() + (e54Var.getMeasuredHeight() - getMeasuredHeight())) / 2);
    }

    @Override
    public int getCurrentItemTop() {
        int i;
        ru ruVar = this.L;
        if (ruVar.getChildCount() <= 0) {
            return Integer.MAX_VALUE;
        }
        View childAt = ruVar.getChildAt(0);
        wb9 wb9Var = (wb9) ruVar.H(childAt);
        int top = (childAt.getTop() - this.d.T.c) - ol.M(8.0f);
        if (top > 0 && wb9Var != null && wb9Var.b() == 0) {
            i = top;
        } else {
            i = 0;
        }
        cn0 cn0Var = this.J;
        if (top >= 0 && wb9Var != null && wb9Var.b() == 0) {
            cn0Var.a(false, true);
        } else {
            cn0Var.a(true, true);
            top = i;
        }
        this.K.setTranslationY(top);
        return ol.M(12.0f) + top;
    }

    @Override
    public int getFirstOffset() {
        return ol.M(4.0f) + getListTopPadding();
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
            arrayList.add(e0(hashMap.get((z32) obj)));
        }
        return arrayList;
    }

    @Override
    public int getSelectedItemsCount() {
        return this.N.size();
    }

    @Override
    public ArrayList<xub> getThemeDescriptions() {
        ArrayList<xub> arrayList = new ArrayList<>();
        arrayList.add(new xub(this.S, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (wub) null, xtb.c7));
        arrayList.add(new xub(this.S, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (wub) null, xtb.h6));
        int i = xtb.q5;
        arrayList.add(new xub(this.L, 0, new Class[]{i42.class}, new String[]{"nameTextView"}, (Drawable[]) null, (wub) null, i));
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

    public void setDelegate(a42 a42Var) {
        this.V = a42Var;
    }

    public void setMultipleSelectionAllowed(boolean z) {
        this.W = z;
    }

    @Override
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        this.d.d.invalidate();
    }

    public void setupBlurredSearchField(im0 im0Var) {
        o22 o22Var = this.U;
        if (o22Var != null) {
            o22Var.setupBlurredBackground(im0Var.c(o22Var, i0e.a(this.c), false));
        }
    }

    @Override
    public final void updateColors() {
        try {
            o22 o22Var = this.U;
            if (o22Var != null) {
                o22Var.updateColors();
            }
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    @Override
    public final void v() {
        es7.f(this.d.N2).n(this, es7.N);
    }

    @Override
    public final void G(float f, int i) {
    }
}

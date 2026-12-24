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
public final class n62 extends o42 implements e8c, f38, hg4 {
    public final fp0 M;
    public final FrameLayout N;
    public final ew O;
    public final c62 P;
    public final HashMap Q;
    public final ArrayList R;
    public boolean S;
    public final h62 T;
    public final j62 U;
    public final ca4 V;
    public final y42 W;
    public final s42 a0;
    public e62 b0;
    public boolean c0;

    public n62(a52 a52Var, h8c h8cVar, Context context) {
        super(a52Var, h8cVar, context);
        this.M = new fp0(0, this, m93.h, 380L, false);
        this.Q = new HashMap();
        this.R = new ArrayList();
        this.S = false;
        this.U = new j62(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.N = frameLayout;
        s42 s42Var = new s42(this.d, h8cVar, context);
        this.a0 = s42Var;
        y42 y42Var = new y42(context, this.d, new af1(s42Var, (byte) 21));
        this.W = y42Var;
        s42Var.setPadding(cn.M(4.0f), cn.M(4.0f), cn.M(4.0f), cn.M(4.0f));
        String M0 = xo6.M0(2131745326, null);
        n7 n7Var = s42Var.r;
        n7Var.setHint(M0);
        n7Var.addTextChangedListener(new d7(this, (byte) 8));
        frameLayout.addView(y42Var, mgf.g());
        FrameLayout.LayoutParams d = mgf.d(-1, 48.0f, 51, 7.0f, 8.0f, 7.0f, 4.0f);
        ((ViewGroup.MarginLayoutParams) d).topMargin += this.d.W.c;
        frameLayout.addView(s42Var, d);
        ca4 ca4Var = new ca4(context, h8cVar);
        this.V = ca4Var;
        ca4Var.c();
        ca4Var.setText(xo6.M0(2131747789, null));
        addView(ca4Var, mgf.d(-1, -1.0f, 51, 0.0f, 52.0f, 0.0f, 0.0f));
        ew ewVar = new ew(this, context, h8cVar, (byte) 8);
        this.O = ewVar;
        setBlur3Capture(ewVar);
        this.r = true;
        this.n = true;
        ewVar.z1();
        ewVar.setClipToPadding(false);
        getContext();
        c62 c62Var = new c62(this, cn.M(9.0f), ewVar, (byte) 0);
        this.P = c62Var;
        ewVar.setLayoutManager(c62Var);
        c62Var.P = false;
        ewVar.setHorizontalScrollBarEnabled(false);
        ewVar.setVerticalScrollBarEnabled(false);
        ewVar.setClipToPadding(false);
        addView(ewVar, mgf.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        h62 h62Var = new h62(this, context);
        this.T = h62Var;
        ewVar.setAdapter(h62Var);
        n9c.l(ewVar, 21, l8c.u5, h8cVar);
        ewVar.setOnItemClickListener(new k0(this, h8cVar, (byte) 9));
        ewVar.setOnScrollListener(new x(this, (byte) 20));
        ewVar.setOnItemLongClickListener(new z52(this));
        FrameLayout.LayoutParams e = mgf.e(-1, 60, 51);
        ((ViewGroup.MarginLayoutParams) e).height += this.d.W.c;
        addView(frameLayout, e);
        j38.f(this.d.Q2).b(this, j38.N);
        f0();
    }

    public int getCurrentTop() {
        ew ewVar = this.O;
        if (ewVar.getChildCount() != 0) {
            int i = 0;
            View childAt = ewVar.getChildAt(0);
            eo9 eo9Var = (eo9) ewVar.J(childAt);
            if (eo9Var != null) {
                int paddingTop = ewVar.getPaddingTop();
                if (eo9Var.b() == 0 && childAt.getTop() >= 0) {
                    i = childAt.getTop();
                }
                return paddingTop - i;
            }
            return -1000;
        }
        return -1000;
    }

    @Override
    public final void M(int i, int i2) {
        int i3;
        a52 a52Var = this.d;
        if (a52Var.B2.J() > cn.M(20.0f)) {
            i3 = cn.M(8.0f);
            a52Var.M = false;
        } else {
            if (a52Var.l()) {
                i3 = (int) (i2 / 3.5f);
            } else {
                i3 = (i2 / 5) << 1;
            }
            a52Var.M = true;
        }
        this.O.y1(0, i3 + a52Var.W.c, 0, this.f);
    }

    @Override
    public final void T(o42 o42Var) {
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
            arrayList.add(e0(hashMap.get((d62) obj)));
        }
        a52 a52Var = this.d;
        return el.Y(a52Var.Q2, a52Var.j0(), a52Var.e0() + arrayList.size(), new kyc() {
            @Override
            public final void a(Object obj2) {
                n62 n62Var = n62.this;
                e62 e62Var = n62Var.b0;
                a52 a52Var2 = n62Var.d;
                String obj3 = a52Var2.i0().getText().toString();
                ((Long) obj2).getClass();
                e62Var.a(arrayList, obj3, z, i, j, z2);
                a52Var2.dismiss();
            }
        }, 0L);
    }

    @Override
    public final boolean Z() {
        return false;
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(l8c.O7));
        hashSet.add(Integer.valueOf(l8c.N7));
        hashSet.add(Integer.valueOf(l8c.M7));
        hashSet.add(Integer.valueOf(l8c.L7));
        hashSet.add(Integer.valueOf(l8c.K7));
        hashSet.add(Integer.valueOf(l8c.J7));
        hashSet.add(Integer.valueOf(l8c.I7));
        hashSet.add(Integer.valueOf(l8c.D7));
        hashSet.add(Integer.valueOf(l8c.k5));
        hashSet.add(Integer.valueOf(l8c.X6));
        hashSet.add(Integer.valueOf(l8c.c6));
    }

    public final void d0(m62 m62Var, Object obj) {
        boolean z;
        HashMap hashMap = this.Q;
        if (hashMap.isEmpty() && !this.c0) {
            String a0 = xo6.a0("AttachContactsSlowMode", null, 2131753931, new Object[0]);
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.c, getContext());
            String M0 = xo6.M0(2131689472, null);
            ef efVar = alertDialog$Builder.a;
            efVar.V = M0;
            efVar.X = a0;
            y50.v(null, 2131747393, alertDialog$Builder, null);
            return;
        }
        d62 a = d62.a(obj);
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
        fl2 fl2Var = m62Var.d;
        if (fl2Var.getVisibility() != 0) {
            fl2Var.setVisibility(0);
        }
        fl2Var.a(z, true);
        if (!z) {
            i = 2;
        }
        this.d.m1(i);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        h62 h62Var;
        if (i == j38.N && (h62Var = this.T) != null) {
            h62Var.f();
        }
    }

    public final org.telegram.tgnet.TLRPC.TL_userContact_old2 e0(java.lang.Object r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.n62.e0(java.lang.Object):org.telegram.tgnet.TLRPC$TL_userContact_old2");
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
        ca4 ca4Var = this.V;
        if (ca4Var.getVisibility() != 0 || (childAt = this.O.getChildAt(0)) == null) {
            return;
        }
        ca4Var.setTranslationY((childAt.getTop() + (ca4Var.getMeasuredHeight() - getMeasuredHeight())) / 2);
    }

    @Override
    public int getCurrentItemTop() {
        int i;
        ew ewVar = this.O;
        if (ewVar.getChildCount() <= 0) {
            return Integer.MAX_VALUE;
        }
        View childAt = ewVar.getChildAt(0);
        eo9 eo9Var = (eo9) ewVar.J(childAt);
        int top = (childAt.getTop() - this.d.W.c) - cn.M(8.0f);
        if (top > 0 && eo9Var != null && eo9Var.b() == 0) {
            i = top;
        } else {
            i = 0;
        }
        fp0 fp0Var = this.M;
        if (top >= 0 && eo9Var != null && eo9Var.b() == 0) {
            fp0Var.a(false, true);
        } else {
            fp0Var.a(true, true);
            top = i;
        }
        this.N.setTranslationY(top);
        return cn.M(12.0f) + top;
    }

    @Override
    public int getFirstOffset() {
        return cn.M(4.0f) + getListTopPadding();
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
            arrayList.add(e0(hashMap.get((d62) obj)));
        }
        return arrayList;
    }

    @Override
    public int getSelectedItemsCount() {
        return this.Q.size();
    }

    @Override
    public ArrayList<p9c> getThemeDescriptions() {
        ArrayList<p9c> arrayList = new ArrayList<>();
        arrayList.add(new p9c(this.V, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.W6));
        arrayList.add(new p9c(this.V, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.b6));
        int i = l8c.k5;
        arrayList.add(new p9c(this.O, 0, new Class[]{m62.class}, new String[]{"nameTextView"}, (Drawable[]) null, (o9c) null, i));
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

    public void setDelegate(e62 e62Var) {
        this.b0 = e62Var;
    }

    public void setMultipleSelectionAllowed(boolean z) {
        this.c0 = z;
    }

    @Override
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        this.d.d.invalidate();
    }

    public void setupBlurredSearchField(ko0 ko0Var) {
        s42 s42Var = this.a0;
        if (s42Var != null) {
            s42Var.setupBlurredBackground(ko0Var.c(s42Var, fie.a(this.c), false));
        }
    }

    @Override
    public final void updateColors() {
        try {
            s42 s42Var = this.a0;
            if (s42Var != null) {
                s42Var.updateColors();
            }
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }

    @Override
    public final void w(int i, float f, float f2, ig4 ig4Var) {
        if (i == 0) {
            this.W.setFadeAlpha(f);
        }
    }

    @Override
    public final void x() {
        j38.f(this.d.Q2).n(this, j38.N);
    }

    @Override
    public final void v0(float f, int i) {
    }
}

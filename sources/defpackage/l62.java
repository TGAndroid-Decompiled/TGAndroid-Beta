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
public final class l62 extends m42 implements w6c, r28, fg4 {
    public final ep0 M;
    public final FrameLayout N;
    public final ew O;
    public final a62 P;
    public final HashMap Q;
    public final ArrayList R;
    public boolean S;
    public final f62 T;
    public final h62 U;
    public final aa4 V;
    public final w42 W;
    public final q42 a0;
    public c62 b0;
    public boolean c0;

    public l62(y42 y42Var, z6c z6cVar, Context context) {
        super(y42Var, z6cVar, context);
        this.M = new ep0(0, this, k93.h, 380L, false);
        this.Q = new HashMap();
        this.R = new ArrayList();
        this.S = false;
        this.U = new h62(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.N = frameLayout;
        q42 q42Var = new q42(this.d, z6cVar, context);
        this.a0 = q42Var;
        w42 w42Var = new w42(context, this.d, new ye1(q42Var, (byte) 21));
        this.W = w42Var;
        q42Var.setPadding(cn.M(4.0f), cn.M(4.0f), cn.M(4.0f), cn.M(4.0f));
        String M0 = uo6.M0(2131745329, null);
        n7 n7Var = q42Var.r;
        n7Var.setHint(M0);
        n7Var.addTextChangedListener(new d7(this, (byte) 8));
        frameLayout.addView(w42Var, eff.g());
        FrameLayout.LayoutParams d = eff.d(-1, 48.0f, 51, 7.0f, 8.0f, 7.0f, 4.0f);
        ((ViewGroup.MarginLayoutParams) d).topMargin += this.d.W.c;
        frameLayout.addView(q42Var, d);
        aa4 aa4Var = new aa4(context, z6cVar);
        this.V = aa4Var;
        aa4Var.c();
        aa4Var.setText(uo6.M0(2131747792, null));
        addView(aa4Var, eff.d(-1, -1.0f, 51, 0.0f, 52.0f, 0.0f, 0.0f));
        ew ewVar = new ew(this, context, z6cVar, (byte) 8);
        this.O = ewVar;
        setBlur3Capture(ewVar);
        this.r = true;
        this.n = true;
        ewVar.z1();
        ewVar.setClipToPadding(false);
        getContext();
        a62 a62Var = new a62(this, cn.M(9.0f), ewVar, (byte) 0);
        this.P = a62Var;
        ewVar.setLayoutManager(a62Var);
        a62Var.P = false;
        ewVar.setHorizontalScrollBarEnabled(false);
        ewVar.setVerticalScrollBarEnabled(false);
        ewVar.setClipToPadding(false);
        addView(ewVar, eff.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        f62 f62Var = new f62(this, context);
        this.T = f62Var;
        ewVar.setAdapter(f62Var);
        f8c.l(ewVar, 21, d7c.u5, z6cVar);
        ewVar.setOnItemClickListener(new k0(this, z6cVar, (byte) 9));
        ewVar.setOnScrollListener(new x(this, (byte) 20));
        ewVar.setOnItemLongClickListener(new x52(this));
        FrameLayout.LayoutParams e = eff.e(-1, 60, 51);
        ((ViewGroup.MarginLayoutParams) e).height += this.d.W.c;
        addView(frameLayout, e);
        v28.f(this.d.Q2).b(this, v28.N);
        f0();
    }

    public int getCurrentTop() {
        ew ewVar = this.O;
        if (ewVar.getChildCount() != 0) {
            int i = 0;
            View childAt = ewVar.getChildAt(0);
            en9 en9Var = (en9) ewVar.J(childAt);
            if (en9Var != null) {
                int paddingTop = ewVar.getPaddingTop();
                if (en9Var.b() == 0 && childAt.getTop() >= 0) {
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
        y42 y42Var = this.d;
        if (y42Var.B2.J() > cn.M(20.0f)) {
            i3 = cn.M(8.0f);
            y42Var.M = false;
        } else {
            if (y42Var.l()) {
                i3 = (int) (i2 / 3.5f);
            } else {
                i3 = (i2 / 5) << 1;
            }
            y42Var.M = true;
        }
        this.O.y1(0, i3 + y42Var.W.c, 0, this.f);
    }

    @Override
    public final void T(m42 m42Var) {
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
            arrayList.add(e0(hashMap.get((b62) obj)));
        }
        y42 y42Var = this.d;
        return el.Y(y42Var.Q2, y42Var.j0(), y42Var.e0() + arrayList.size(), new cxc() {
            @Override
            public final void a(Object obj2) {
                l62 l62Var = l62.this;
                c62 c62Var = l62Var.b0;
                y42 y42Var2 = l62Var.d;
                String obj3 = y42Var2.i0().getText().toString();
                ((Long) obj2).getClass();
                c62Var.a(arrayList, obj3, z, i, j, z2);
                y42Var2.dismiss();
            }
        }, 0L);
    }

    @Override
    public final boolean Z() {
        return false;
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(d7c.O7));
        hashSet.add(Integer.valueOf(d7c.N7));
        hashSet.add(Integer.valueOf(d7c.M7));
        hashSet.add(Integer.valueOf(d7c.L7));
        hashSet.add(Integer.valueOf(d7c.K7));
        hashSet.add(Integer.valueOf(d7c.J7));
        hashSet.add(Integer.valueOf(d7c.I7));
        hashSet.add(Integer.valueOf(d7c.D7));
        hashSet.add(Integer.valueOf(d7c.k5));
        hashSet.add(Integer.valueOf(d7c.X6));
        hashSet.add(Integer.valueOf(d7c.c6));
    }

    public final void d0(k62 k62Var, Object obj) {
        boolean z;
        HashMap hashMap = this.Q;
        if (hashMap.isEmpty() && !this.c0) {
            String a0 = uo6.a0("AttachContactsSlowMode", null, 2131753931, new Object[0]);
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.c, getContext());
            String M0 = uo6.M0(2131689472, null);
            ef efVar = alertDialog$Builder.a;
            efVar.V = M0;
            efVar.X = a0;
            y50.v(null, 2131747396, alertDialog$Builder, null);
            return;
        }
        b62 a = b62.a(obj);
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
        dl2 dl2Var = k62Var.d;
        if (dl2Var.getVisibility() != 0) {
            dl2Var.setVisibility(0);
        }
        dl2Var.a(z, true);
        if (!z) {
            i = 2;
        }
        this.d.m1(i);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        f62 f62Var;
        if (i == v28.N && (f62Var = this.T) != null) {
            f62Var.f();
        }
    }

    public final org.telegram.tgnet.TLRPC.TL_userContact_old2 e0(java.lang.Object r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l62.e0(java.lang.Object):org.telegram.tgnet.TLRPC$TL_userContact_old2");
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
        aa4 aa4Var = this.V;
        if (aa4Var.getVisibility() != 0 || (childAt = this.O.getChildAt(0)) == null) {
            return;
        }
        aa4Var.setTranslationY((childAt.getTop() + (aa4Var.getMeasuredHeight() - getMeasuredHeight())) / 2);
    }

    @Override
    public int getCurrentItemTop() {
        int i;
        ew ewVar = this.O;
        if (ewVar.getChildCount() <= 0) {
            return Integer.MAX_VALUE;
        }
        View childAt = ewVar.getChildAt(0);
        en9 en9Var = (en9) ewVar.J(childAt);
        int top = (childAt.getTop() - this.d.W.c) - cn.M(8.0f);
        if (top > 0 && en9Var != null && en9Var.b() == 0) {
            i = top;
        } else {
            i = 0;
        }
        ep0 ep0Var = this.M;
        if (top >= 0 && en9Var != null && en9Var.b() == 0) {
            ep0Var.a(false, true);
        } else {
            ep0Var.a(true, true);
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
            arrayList.add(e0(hashMap.get((b62) obj)));
        }
        return arrayList;
    }

    @Override
    public int getSelectedItemsCount() {
        return this.Q.size();
    }

    @Override
    public ArrayList<h8c> getThemeDescriptions() {
        ArrayList<h8c> arrayList = new ArrayList<>();
        arrayList.add(new h8c(this.V, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.W6));
        arrayList.add(new h8c(this.V, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.b6));
        int i = d7c.k5;
        arrayList.add(new h8c(this.O, 0, new Class[]{k62.class}, new String[]{"nameTextView"}, (Drawable[]) null, (g8c) null, i));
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

    public void setDelegate(c62 c62Var) {
        this.b0 = c62Var;
    }

    public void setMultipleSelectionAllowed(boolean z) {
        this.c0 = z;
    }

    @Override
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        this.d.d.invalidate();
    }

    public void setupBlurredSearchField(jo0 jo0Var) {
        q42 q42Var = this.a0;
        if (q42Var != null) {
            q42Var.setupBlurredBackground(jo0Var.c(q42Var, che.a(this.c), false));
        }
    }

    @Override
    public final void updateColors() {
        try {
            q42 q42Var = this.a0;
            if (q42Var != null) {
                q42Var.updateColors();
            }
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    @Override
    public final void w(int i, float f, float f2, gg4 gg4Var) {
        if (i == 0) {
            this.W.setFadeAlpha(f);
        }
    }

    @Override
    public final void x() {
        v28.f(this.d.Q2).n(this, v28.N);
    }

    @Override
    public final void u0(float f, int i) {
    }
}

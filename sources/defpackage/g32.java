package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class g32 extends k12 implements hqb, ap7, b94 {
    public boolean E;
    public final a32 F;
    public final c32 G;
    public final k34 H;
    public final r12 I;
    public final o12 J;
    public x22 K;
    public boolean L;
    public final fm0 n;
    public final FrameLayout r;
    public final fu s;
    public final v22 w;
    public final HashMap x;
    public final ArrayList y;

    public g32(s12 s12Var, kqb kqbVar, Context context) {
        super(s12Var, kqbVar, context);
        this.n = new fm0(0, this, t43.h, 380L, false);
        this.x = new HashMap();
        this.y = new ArrayList();
        this.E = false;
        this.G = new c32(this, context);
        r12 r12Var = new r12(pqb.d6, kqbVar, context);
        this.I = r12Var;
        r12Var.setVisibility(4);
        FrameLayout frameLayout = new FrameLayout(context);
        this.r = frameLayout;
        o12 o12Var = new o12(this.b, kqbVar, context);
        this.J = o12Var;
        o12Var.setPadding(gl.M(4.0f), gl.M(4.0f), gl.M(4.0f), gl.M(4.0f));
        String M0 = sc6.M0(2131745487, null);
        l7 l7Var = o12Var.r;
        l7Var.setHint(M0);
        l7Var.addTextChangedListener(new b7(this, (byte) 8));
        frameLayout.addView(r12Var, que.g());
        FrameLayout.LayoutParams d = que.d(-1, 48.0f, 51, 7.0f, 8.0f, 7.0f, 4.0f);
        ((ViewGroup.MarginLayoutParams) d).topMargin += gl.m;
        frameLayout.addView(o12Var, d);
        k34 k34Var = new k34(context, kqbVar);
        this.H = k34Var;
        k34Var.c();
        k34Var.setText(sc6.M0(2131747946, null));
        addView(k34Var, que.d(-1, -1.0f, 51, 0.0f, 52.0f, 0.0f, 0.0f));
        fu fuVar = new fu(this, context, kqbVar, (byte) 8);
        this.s = fuVar;
        setBlur3Capture(fuVar);
        this.d = fuVar;
        this.h = true;
        this.f = true;
        fuVar.u1();
        fuVar.setClipToPadding(false);
        getContext();
        v22 v22Var = new v22(this, gl.M(9.0f), fuVar, (byte) 0);
        this.w = v22Var;
        fuVar.setLayoutManager(v22Var);
        v22Var.P = false;
        fuVar.setHorizontalScrollBarEnabled(false);
        fuVar.setVerticalScrollBarEnabled(false);
        fuVar.setClipToPadding(false);
        addView(fuVar, que.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        a32 a32Var = new a32(this, context);
        this.F = a32Var;
        fuVar.setAdapter(a32Var);
        nrb.l(fuVar, 21, pqb.A5, kqbVar);
        fuVar.setOnItemClickListener(new l0(this, kqbVar, (byte) 9));
        fuVar.setOnScrollListener(new y(this, (byte) 18));
        fuVar.setOnItemLongClickListener(new s22(this));
        FrameLayout.LayoutParams e = que.e(-1, 60, 51);
        ((ViewGroup.MarginLayoutParams) e).height += gl.m;
        addView(frameLayout, e);
        ep7.f(this.b.G3).b(this, ep7.N);
        R();
    }

    public int getCurrentTop() {
        fu fuVar = this.s;
        if (fuVar.getChildCount() != 0) {
            int i = 0;
            View childAt = fuVar.getChildAt(0);
            v89 v89Var = (v89) fuVar.H(childAt);
            if (v89Var != null) {
                int paddingTop = fuVar.getPaddingTop();
                if (v89Var.b() == 0 && childAt.getTop() >= 0) {
                    i = childAt.getTop();
                }
                return paddingTop - i;
            }
            return -1000;
        }
        return -1000;
    }

    @Override
    public final void C(int i, int i2) {
        int i3;
        s12 s12Var = this.b;
        if (s12Var.o3.Q() > gl.M(20.0f)) {
            i3 = gl.M(8.0f);
            s12Var.r0 = false;
        } else {
            if (!gl.P1()) {
                Point point = gl.q;
                if (point.x > point.y) {
                    i3 = (int) (i2 / 3.5f);
                    s12Var.r0 = true;
                }
            }
            i3 = (i2 / 5) << 1;
            s12Var.r0 = true;
        }
        this.s.t1(0, i3 + gl.m, 0, this.e);
    }

    @Override
    public final void H(k12 k12Var) {
        this.w.g1(0, 0);
    }

    @Override
    public final void J() {
        this.s.B0(0);
    }

    @Override
    public final boolean L(final boolean z, final int i, int i2, final long j, final boolean z2) {
        HashMap hashMap = this.x;
        int i3 = 0;
        if ((hashMap.size() == 0 && this.K == null) || this.E) {
            return false;
        }
        this.E = true;
        final ArrayList arrayList = new ArrayList(hashMap.size());
        ArrayList arrayList2 = this.y;
        int size = arrayList2.size();
        while (i3 < size) {
            Object obj = arrayList2.get(i3);
            i3++;
            arrayList.add(Q(hashMap.get((w22) obj)));
        }
        s12 s12Var = this.b;
        return ij.Y(s12Var.G3, s12Var.W0(), s12Var.S0() + arrayList.size(), new gfc() {
            @Override
            public final void a(Object obj2) {
                g32 g32Var = g32.this;
                x22 x22Var = g32Var.K;
                s12 s12Var2 = g32Var.b;
                String obj3 = s12Var2.V0().getText().toString();
                ((Long) obj2).getClass();
                x22Var.a(arrayList, obj3, z, i, j, z2);
                s12Var2.dismiss();
            }
        }, 0L);
    }

    public final void P(f32 f32Var, Object obj) {
        boolean z;
        HashMap hashMap = this.x;
        if (hashMap.isEmpty() && !this.L) {
            String a0 = sc6.a0("AttachContactsSlowMode", null, 2131753963, new Object[0]);
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.a, getContext());
            String M0 = sc6.M0(2131689472, null);
            hd hdVar = alertDialog$Builder.a;
            hdVar.S = M0;
            hdVar.U = a0;
            b00.u(null, 2131747550, alertDialog$Builder, null);
            return;
        }
        w22 a = w22.a(obj);
        boolean containsKey = hashMap.containsKey(a);
        ArrayList arrayList = this.y;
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
        xg2 xg2Var = f32Var.d;
        if (xg2Var.getVisibility() != 0) {
            xg2Var.setVisibility(0);
        }
        xg2Var.a(z, true);
        if (!z) {
            i = 2;
        }
        this.b.G1(i);
    }

    public final org.telegram.tgnet.TLRPC.TL_userContact_old2 Q(java.lang.Object r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.g32.Q(java.lang.Object):org.telegram.tgnet.TLRPC$TL_userContact_old2");
    }

    public final void R() {
        boolean z;
        int i = 0;
        if (this.s.getAdapter().b() == 2) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            i = 8;
        }
        this.H.setVisibility(i);
        S();
    }

    public final void S() {
        View childAt;
        k34 k34Var = this.H;
        if (k34Var.getVisibility() != 0 || (childAt = this.s.getChildAt(0)) == null) {
            return;
        }
        k34Var.setTranslationY((childAt.getTop() + (k34Var.getMeasuredHeight() - getMeasuredHeight())) / 2);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(pqb.U7));
        hashSet.add(Integer.valueOf(pqb.T7));
        hashSet.add(Integer.valueOf(pqb.S7));
        hashSet.add(Integer.valueOf(pqb.R7));
        hashSet.add(Integer.valueOf(pqb.Q7));
        hashSet.add(Integer.valueOf(pqb.P7));
        hashSet.add(Integer.valueOf(pqb.O7));
        hashSet.add(Integer.valueOf(pqb.J7));
        hashSet.add(Integer.valueOf(pqb.q5));
        hashSet.add(Integer.valueOf(pqb.d7));
        hashSet.add(Integer.valueOf(pqb.i6));
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        a32 a32Var;
        if (i == ep7.N && (a32Var = this.F) != null) {
            a32Var.f();
        }
    }

    @Override
    public int getCurrentItemTop() {
        int i;
        fu fuVar = this.s;
        if (fuVar.getChildCount() <= 0) {
            return Integer.MAX_VALUE;
        }
        View childAt = fuVar.getChildAt(0);
        v89 v89Var = (v89) fuVar.H(childAt);
        int top = (childAt.getTop() - gl.m) - gl.M(8.0f);
        if (top > 0 && v89Var != null && v89Var.b() == 0) {
            i = top;
        } else {
            i = 0;
        }
        fm0 fm0Var = this.n;
        if (top >= 0 && v89Var != null && v89Var.b() == 0) {
            fm0Var.a(false, true);
        } else {
            fm0Var.a(true, true);
            top = i;
        }
        this.r.setTranslationY(top);
        return gl.M(12.0f) + top;
    }

    @Override
    public int getFirstOffset() {
        return gl.M(4.0f) + getListTopPadding();
    }

    @Override
    public int getListTopPadding() {
        return this.s.getPaddingTop();
    }

    public ArrayList<TLRPC.User> getSelected() {
        HashMap hashMap = this.x;
        ArrayList<TLRPC.User> arrayList = new ArrayList<>(hashMap.size());
        ArrayList arrayList2 = this.y;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            arrayList.add(Q(hashMap.get((w22) obj)));
        }
        return arrayList;
    }

    @Override
    public int getSelectedItemsCount() {
        return this.x.size();
    }

    @Override
    public ArrayList<prb> getThemeDescriptions() {
        ArrayList<prb> arrayList = new ArrayList<>();
        arrayList.add(new prb(this.H, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.c7));
        arrayList.add(new prb(this.H, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.h6));
        int i = pqb.q5;
        arrayList.add(new prb(this.s, 0, new Class[]{f32.class}, new String[]{"nameTextView"}, (Drawable[]) null, (orb) null, i));
        return arrayList;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        S();
    }

    @Override
    public final void p() {
        ep7.f(this.b.G3).n(this, ep7.N);
    }

    public void setDelegate(x22 x22Var) {
        this.K = x22Var;
    }

    public void setMultipleSelectionAllowed(boolean z) {
        this.L = z;
    }

    @Override
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        this.b.b.invalidate();
    }

    public void setupBlurredSearchField(ll0 ll0Var) {
        o12 o12Var = this.J;
        if (o12Var != null) {
            o12Var.setupBlurredBackground(ll0Var.c(o12Var, awd.a(this.a), false));
        }
    }

    @Override
    public final void t(int i, float f, float f2, c94 c94Var) {
        int i2;
        if (i == 0) {
            r12 r12Var = this.I;
            r12Var.setAlpha(f);
            if (f > 0.0f) {
                i2 = 0;
            } else {
                i2 = 4;
            }
            r12Var.setVisibility(i2);
        }
    }

    @Override
    public final void updateColors() {
        try {
            o12 o12Var = this.J;
            if (o12Var != null) {
                o12Var.updateColors();
            }
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }

    @Override
    public final void v0(float f, int i) {
    }
}

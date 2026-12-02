package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.Intent;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.view.View;
import android.widget.ScrollView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class dw5 extends e implements as7, View.OnClickListener, ta4, b8d {
    public final HashMap E;
    public final ArrayList F;
    public ug5 G;
    public int H;
    public int I;
    public int J;
    public final ua4 a;
    public rs4 b;
    public ira c;
    public bw5 d;
    public ScrollView e;
    public cw5 f;
    public mc9 h;
    public v86 n;
    public t8b r;
    public aw5 s;
    public ArrayList w;
    public int x;
    public boolean y;

    public dw5() {
        super(null);
        this.a = new ua4(3, this, j63.h, 350L, 0.0f);
        this.E = new HashMap();
        this.F = new ArrayList();
    }

    public static bra Z(dw5 dw5Var) {
        return dw5Var.simpleActionBar;
    }

    public static bra a0(dw5 dw5Var) {
        return dw5Var.simpleActionBar;
    }

    @Override
    public final void D(int i, float f, float f2, ua4 ua4Var) {
        if (i == 3) {
            int paddingTop = this.h.getPaddingTop();
            this.d.invalidate();
            b0();
            int paddingTop2 = this.h.getPaddingTop();
            if (paddingTop2 != paddingTop) {
                this.h.scrollBy(0, paddingTop - paddingTop2);
            }
        }
    }

    @Override
    public final View S() {
        return this.fragmentView;
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(xtb.T7));
        hashSet.add(Integer.valueOf(xtb.Si));
        hashSet.add(Integer.valueOf(xtb.U7));
        hashSet.add(Integer.valueOf(xtb.S7));
        hashSet.add(Integer.valueOf(xtb.R7));
        hashSet.add(Integer.valueOf(xtb.Q7));
        hashSet.add(Integer.valueOf(xtb.P7));
        hashSet.add(Integer.valueOf(xtb.O7));
        hashSet.add(Integer.valueOf(xtb.J7));
        hashSet.add(Integer.valueOf(xtb.y6));
        hashSet.add(Integer.valueOf(xtb.G6));
        hashSet.add(Integer.valueOf(xtb.Ri));
        hashSet.add(Integer.valueOf(xtb.d7));
        hashSet.add(Integer.valueOf(xtb.i6));
    }

    public final void b0() {
        int i;
        if (this.h == null) {
            return;
        }
        float f = this.a.f;
        int currentActionBarHeight = a.getCurrentActionBarHeight();
        if (f > 0.0f) {
            i = ol.M(4.0f) + ((int) f);
        } else {
            i = 0;
        }
        ch0.i(this.h, this.H, this.I, currentActionBarHeight + i, 0);
        this.r.setPadding(0, a.getCurrentActionBarHeight() + this.H, 0, this.I);
    }

    public final void c0() {
        this.y = false;
        aw5 aw5Var = this.s;
        if (aw5Var.h) {
            aw5Var.h = false;
            aw5Var.f();
        }
        this.s.E(null);
        this.h.setFastScrollVisible(true);
        this.h.setVerticalScrollBarEnabled(false);
        this.r.e(false, true);
        this.r.setStickerType(0);
        this.r.d.setText(pf6.M0(2131747941, null));
        this.r.e.setText("");
    }

    @Override
    public final View createView(Context context) {
        int i = 1;
        setHasOwnBackground(true);
        int i2 = 0;
        this.y = false;
        this.F.clear();
        this.E.clear();
        this.G = null;
        this.simpleActionBar.setBackButtonImage(2131231246);
        this.simpleActionBar.setTitle(pf6.M0(2131748897, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new yv5(this, (byte) 0));
        ira a = this.simpleActionBar.E().a(1, 2131232506);
        this.c = a;
        a.setContentDescription(pf6.M0(2131745551, null));
        ira iraVar = this.c;
        iraVar.N();
        iraVar.E0 = new o20(this, (byte) 13);
        this.c.setSearchFieldHint(pf6.M0(2131745551, null));
        gd gdVar = new gd((byte) 28, context, this);
        this.fragmentView = gdVar;
        ScrollView scrollView = new ScrollView(context);
        this.e = scrollView;
        scrollView.setVerticalScrollBarEnabled(false);
        this.e.setClipToPadding(false);
        cw5 cw5Var = new cw5(this, context);
        this.f = cw5Var;
        this.e.addView(cw5Var, tye.c(-2.0f, -1));
        this.d = new bw5(this, context);
        ln4 ln4Var = new ln4(context, null);
        ln4Var.setViewType(6);
        ln4Var.x = false;
        t8b t8bVar = new t8b(context, ln4Var, 0, null);
        this.r = t8bVar;
        t8bVar.addView(ln4Var, 0);
        this.r.setAnimateLayoutChange(true);
        this.r.d.setText(pf6.M0(2131747941, null));
        this.r.e.setText("");
        this.r.e(ix2.r(this.currentAccount).y(), true);
        this.n = new v86(1, false);
        this.s = new aw5(this, context);
        mc9 mc9Var = new mc9(context, null);
        this.h = mc9Var;
        mc9Var.y1();
        this.h.setSectionsDrawBackground(true);
        this.h.setEmptyView(this.r);
        this.h.setAdapter(this.s);
        this.h.setLayoutManager(this.n);
        this.h.setVerticalScrollBarEnabled(false);
        mc9 mc9Var2 = this.h;
        if (!pf6.a0) {
            i = 2;
        }
        mc9Var2.setVerticalScrollbarPosition(i);
        gdVar.addView(this.h, tye.c(-1.0f, -1));
        gdVar.addView(this.r);
        this.h.setOnItemClickListener(new vj4(this, (byte) 6));
        this.h.setOnScrollListener(new gq2(this, (byte) 22));
        de0 de0Var = new de0(false);
        de0Var.l = (short) 180;
        de0Var.invalidateSelf();
        rs4 rs4Var = new rs4(this.resourceProvider, context, false);
        this.b = rs4Var;
        rs4Var.c.setImageDrawable(de0Var);
        this.b.e(false, false);
        this.b.setContentDescription(pf6.M0(2131747968, null));
        this.b.setOnClickListener(new ne5(this, (byte) 10));
        aw5 aw5Var = this.s;
        if (aw5Var != null && !this.y) {
            int b = aw5Var.b();
            t8b t8bVar2 = this.r;
            if (b != 2) {
                i2 = 4;
            }
            t8bVar2.setVisibility(i2);
        }
        gdVar.addView(this.d, tye.d(-1, -2.0f, 48, 6.0f, 0.0f, 6.0f, 0.0f));
        gdVar.addView(this.b, rs4.b());
        LaunchActivity launchActivity = LaunchActivity.H1;
        if (launchActivity != null) {
            launchActivity.g1.d.add(this);
        }
        return this.fragmentView;
    }

    public final void d0() {
        ArrayList arrayList = new ArrayList(ix2.r(this.currentAccount).b0);
        this.w = arrayList;
        Collections.sort(arrayList, new b23((byte) 26));
        t8b t8bVar = this.r;
        if (t8bVar != null) {
            t8bVar.e(false, true);
        }
        aw5 aw5Var = this.s;
        if (aw5Var != null) {
            aw5Var.f();
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        t8b t8bVar;
        if (i == es7.O) {
            d0();
        } else if (i == es7.N && (t8bVar = this.r) != null) {
            t8bVar.e(false, true);
        }
    }

    public final void e0(int i, View view) {
        ix5 ix5Var;
        fx2 contact;
        boolean z = false;
        if (i == 0 && !this.y) {
            try {
                Intent intent = new Intent("android.intent.action.SEND");
                intent.setType("text/plain");
                String s = ix2.r(this.currentAccount).s(0);
                intent.putExtra("android.intent.extra.TEXT", s);
                getParentActivity().startActivityForResult(Intent.createChooser(intent, s), 500);
            } catch (Exception e) {
                ve4.g(e, true);
            }
        } else if ((view instanceof ix5) && (contact = (ix5Var = (ix5) view).getContact()) != null) {
            ug5 ug5Var = (ug5) this.E.get(contact.b);
            if (ug5Var != null) {
                this.f.a(ug5Var);
            } else {
                ug5 ug5Var2 = new ug5(getParentActivity(), null, contact, true, this.resourceProvider);
                cw5 cw5Var = this.f;
                ArrayList arrayList = cw5Var.c;
                dw5 dw5Var = cw5Var.f;
                dw5Var.F.add(ug5Var2);
                dw5Var.E.put(ug5Var2.getKey(), ug5Var2);
                AnimatorSet animatorSet = cw5Var.a;
                if (animatorSet != null) {
                    animatorSet.setupEndValues();
                    cw5Var.a.cancel();
                }
                cw5Var.b = false;
                AnimatorSet animatorSet2 = new AnimatorSet();
                cw5Var.a = animatorSet2;
                animatorSet2.addListener(new ae5(cw5Var, (byte) 6));
                cw5Var.a.setInterpolator(j63.h);
                cw5Var.a.setDuration(320L);
                arrayList.clear();
                arrayList.add(ObjectAnimator.ofFloat(ug5Var2, View.SCALE_X, 0.75f, 1.0f));
                arrayList.add(ObjectAnimator.ofFloat(ug5Var2, View.SCALE_Y, 0.75f, 1.0f));
                arrayList.add(ObjectAnimator.ofFloat(ug5Var2, View.ALPHA, 0.0f, 1.0f));
                cw5Var.addView(ug5Var2);
                dw5Var.e.post(new rc5(cw5Var, (byte) 21));
                ug5Var2.setOnClickListener(this);
            }
            this.b.e(!this.F.isEmpty(), true);
            if (ug5Var == null) {
                z = true;
            }
            di2 di2Var = ix5Var.e;
            if (di2Var != null) {
                di2Var.a(z, true);
            }
        }
    }

    public final void f0() {
        ArrayList arrayList = this.F;
        try {
            StringBuilder sb = new StringBuilder();
            int i = 0;
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                fx2 contact = ((ug5) arrayList.get(i2)).getContact();
                if (sb.length() != 0) {
                    sb.append(';');
                }
                sb.append((String) contact.e.get(0));
                if (i2 == 0 && arrayList.size() == 1) {
                    i = contact.l;
                }
            }
            Intent intent = new Intent("android.intent.action.SENDTO", Uri.parse("smsto:" + sb.toString()));
            intent.putExtra("sms_body", ix2.r(this.currentAccount).s(i));
            getParentActivity().startActivityForResult(intent, 500);
        } catch (Exception e) {
            ve4.g(e, true);
        }
        finishFragment();
    }

    @Override
    public final mc9 getListViewForSimpleGlass() {
        return this.h;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new xub(this.h, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (wub) null, xtb.l7));
        arrayList.add(new xub(this.h, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (wub) null, xtb.m7));
        arrayList.add(new xub(this.h, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (wub) null, xtb.n7));
        arrayList.add(new xub(this.h, 4, new Class[]{ix5.class}, new String[]{"textView"}, (Drawable[]) null, (wub) null, xtb.Ri));
        arrayList.add(new xub(this.h, 4, new Class[]{ix5.class}, new String[]{"checkBox"}, (Drawable[]) null, (wub) null, xtb.i7));
        arrayList.add(new xub(this.h, 4, new Class[]{ix5.class}, new String[]{"checkBox"}, (Drawable[]) null, (wub) null, xtb.k7));
        arrayList.add(new xub(this.h, 262148, new Class[]{ix5.class}, new String[]{"statusTextView"}, (Drawable[]) null, (wub) null, xtb.n6));
        arrayList.add(new xub(this.f, 0, new Class[]{ug5.class}, (Paint) null, (Drawable[]) null, (wub) null, xtb.Ti));
        arrayList.add(new xub(this.f, 0, new Class[]{ug5.class}, (Paint) null, (Drawable[]) null, (wub) null, xtb.Ui));
        return arrayList;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final void onClick(View view) {
        ix5 ix5Var;
        fx2 contact;
        ug5 ug5Var = (ug5) view;
        if (ug5Var.E) {
            this.G = null;
            this.f.a(ug5Var);
            this.b.e(!this.F.isEmpty(), true);
            int childCount = this.h.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = this.h.getChildAt(i);
                if ((childAt instanceof ix5) && (contact = (ix5Var = (ix5) childAt).getContact()) != null) {
                    boolean containsKey = this.E.containsKey(contact.b);
                    di2 di2Var = ix5Var.e;
                    if (di2Var != null) {
                        di2Var.a(containsKey, true);
                    }
                }
            }
            return;
        }
        ug5 ug5Var2 = this.G;
        if (ug5Var2 != null) {
            ug5Var2.a();
        }
        this.G = ug5Var;
        ug5Var.b();
    }

    @Override
    public final boolean onFragmentCreate() {
        es7.f(this.currentAccount).b(this, es7.O);
        es7.f(this.currentAccount).b(this, es7.N);
        d0();
        if (!ygc.h(this.currentAccount).I) {
            ix2.r(this.currentAccount).l();
            ygc.h(this.currentAccount).I = true;
            ygc.h(this.currentAccount).u(false);
        }
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        es7.f(this.currentAccount).n(this, es7.O);
        es7.f(this.currentAccount).n(this, es7.N);
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.H = i2;
        this.I = i4;
        b0();
        bw5 bw5Var = this.d;
        if (bw5Var != null) {
            bw5Var.setTranslationY(ol.M(4.0f) + a.getCurrentActionBarHeight() + this.H);
        }
        rs4 rs4Var = this.b;
        if (rs4Var != null) {
            rs4Var.setTranslationY(-Math.max(this.I, this.J));
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            mc9 mc9Var = this.h;
            if (mc9Var != null) {
                mc9Var.E1();
            }
            if (this.f != null) {
                for (int i = 0; i < this.f.getChildCount(); i++) {
                    View childAt = this.f.getChildAt(i);
                    if (childAt instanceof ug5) {
                        childAt.invalidate();
                    }
                }
            }
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    @Override
    public final void p(e9d e9dVar) {
        int i = e9dVar.a.f(8).d;
        this.J = i;
        rs4 rs4Var = this.b;
        if (rs4Var != null) {
            rs4Var.setTranslationY(-Math.max(this.I, i));
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }

    @Override
    public final void Q() {
    }

    @Override
    public final void w() {
    }

    @Override
    public final void G(float f, int i) {
    }
}

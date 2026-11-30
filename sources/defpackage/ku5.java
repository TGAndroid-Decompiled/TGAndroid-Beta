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
public final class ku5 extends e implements hq7, View.OnClickListener, d94, x5d {
    public final HashMap E;
    public final ArrayList F;
    public bf5 G;
    public int H;
    public int I;
    public int J;
    public final e94 a;
    public br4 b;
    public kpa c;
    public iu5 d;
    public ScrollView e;
    public ju5 f;
    public ra9 h;
    public e76 n;
    public u6b r;
    public hu5 s;
    public ArrayList w;
    public int x;
    public boolean y;

    public ku5() {
        super(null);
        this.a = new e94(3, this, v43.h, 350L, 0.0f);
        this.E = new HashMap();
        this.F = new ArrayList();
    }

    public static cpa Y(ku5 ku5Var) {
        return ku5Var.simpleActionBar;
    }

    public static cpa Z(ku5 ku5Var) {
        return ku5Var.simpleActionBar;
    }

    @Override
    public final void B(int i, float f, float f2, e94 e94Var) {
        if (i == 3) {
            int paddingTop = this.h.getPaddingTop();
            this.d.invalidate();
            a0();
            int paddingTop2 = this.h.getPaddingTop();
            if (paddingTop2 != paddingTop) {
                this.h.scrollBy(0, paddingTop - paddingTop2);
            }
        }
    }

    @Override
    public final View Q() {
        return this.fragmentView;
    }

    public final void a0() {
        int i;
        if (this.h == null) {
            return;
        }
        float f = this.a.f;
        int currentActionBarHeight = a.getCurrentActionBarHeight();
        if (f > 0.0f) {
            i = hl.M(4.0f) + ((int) f);
        } else {
            i = 0;
        }
        eg0.g(this.h, this.H, this.I, currentActionBarHeight + i, 0);
        this.r.setPadding(0, a.getCurrentActionBarHeight() + this.H, 0, this.I);
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(xrb.T7));
        hashSet.add(Integer.valueOf(xrb.Si));
        hashSet.add(Integer.valueOf(xrb.U7));
        hashSet.add(Integer.valueOf(xrb.S7));
        hashSet.add(Integer.valueOf(xrb.R7));
        hashSet.add(Integer.valueOf(xrb.Q7));
        hashSet.add(Integer.valueOf(xrb.P7));
        hashSet.add(Integer.valueOf(xrb.O7));
        hashSet.add(Integer.valueOf(xrb.J7));
        hashSet.add(Integer.valueOf(xrb.y6));
        hashSet.add(Integer.valueOf(xrb.G6));
        hashSet.add(Integer.valueOf(xrb.Ri));
        hashSet.add(Integer.valueOf(xrb.d7));
        hashSet.add(Integer.valueOf(xrb.i6));
    }

    public final void b0() {
        this.y = false;
        hu5 hu5Var = this.s;
        if (hu5Var.h) {
            hu5Var.h = false;
            hu5Var.f();
        }
        this.s.E(null);
        this.h.setFastScrollVisible(true);
        this.h.setVerticalScrollBarEnabled(false);
        this.r.e(false, true);
        this.r.setStickerType(0);
        this.r.d.setText(xd6.M0(2131747946, null));
        this.r.e.setText("");
    }

    public final void c0() {
        ArrayList arrayList = new ArrayList(wv2.r(this.currentAccount).b0);
        this.w = arrayList;
        Collections.sort(arrayList, new p03((byte) 26));
        u6b u6bVar = this.r;
        if (u6bVar != null) {
            u6bVar.e(false, true);
        }
        hu5 hu5Var = this.s;
        if (hu5Var != null) {
            hu5Var.f();
        }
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
        this.simpleActionBar.setTitle(xd6.M0(2131748897, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new co5(this, (byte) 1));
        kpa a = this.simpleActionBar.u().a(1, 2131232505);
        this.c = a;
        a.setContentDescription(xd6.M0(2131745556, null));
        kpa kpaVar = this.c;
        kpaVar.N();
        kpaVar.C0 = new q10(this, (byte) 13);
        this.c.setSearchFieldHint(xd6.M0(2131745556, null));
        zc zcVar = new zc((byte) 28, context, this);
        this.fragmentView = zcVar;
        ScrollView scrollView = new ScrollView(context);
        this.e = scrollView;
        scrollView.setVerticalScrollBarEnabled(false);
        this.e.setClipToPadding(false);
        ju5 ju5Var = new ju5(this, context);
        this.f = ju5Var;
        this.e.addView(ju5Var, rwe.c(-2.0f, -1));
        this.d = new iu5(this, context);
        ul4 ul4Var = new ul4(context, null);
        ul4Var.setViewType(6);
        ul4Var.x = false;
        u6b u6bVar = new u6b(context, ul4Var, 0, null);
        this.r = u6bVar;
        u6bVar.addView(ul4Var, 0);
        this.r.setAnimateLayoutChange(true);
        this.r.d.setText(xd6.M0(2131747946, null));
        this.r.e.setText("");
        this.r.e(wv2.r(this.currentAccount).y(), true);
        this.n = new e76(1, false);
        this.s = new hu5(this, context);
        ra9 ra9Var = new ra9(context, null);
        this.h = ra9Var;
        ra9Var.u1();
        this.h.setSectionsDrawBackground(true);
        this.h.setEmptyView(this.r);
        this.h.setAdapter(this.s);
        this.h.setLayoutManager(this.n);
        this.h.setVerticalScrollBarEnabled(false);
        ra9 ra9Var2 = this.h;
        if (!xd6.a0) {
            i = 2;
        }
        ra9Var2.setVerticalScrollbarPosition(i);
        zcVar.addView(this.h, rwe.c(-1.0f, -1));
        zcVar.addView(this.r);
        this.h.setOnItemClickListener(new di4(this, (byte) 6));
        this.h.setOnScrollListener(new dp2(this, (byte) 21));
        gd0 gd0Var = new gd0(false);
        gd0Var.l = (short) 180;
        gd0Var.invalidateSelf();
        br4 br4Var = new br4(this.resourceProvider, context, false);
        this.b = br4Var;
        br4Var.c.setImageDrawable(gd0Var);
        this.b.e(false, false);
        this.b.setContentDescription(xd6.M0(2131747973, null));
        this.b.setOnClickListener(new uc5(this, (byte) 10));
        hu5 hu5Var = this.s;
        if (hu5Var != null && !this.y) {
            int b = hu5Var.b();
            u6b u6bVar2 = this.r;
            if (b != 2) {
                i2 = 4;
            }
            u6bVar2.setVisibility(i2);
        }
        zcVar.addView(this.d, rwe.d(-1, -2.0f, 48, 6.0f, 0.0f, 6.0f, 0.0f));
        zcVar.addView(this.b, br4.b());
        LaunchActivity launchActivity = LaunchActivity.H1;
        if (launchActivity != null) {
            launchActivity.g1.d.add(this);
        }
        return this.fragmentView;
    }

    public final void d0(int i, View view) {
        pv5 pv5Var;
        tv2 contact;
        boolean z = false;
        if (i == 0 && !this.y) {
            try {
                Intent intent = new Intent("android.intent.action.SEND");
                intent.setType("text/plain");
                String s = wv2.r(this.currentAccount).s(0);
                intent.putExtra("android.intent.extra.TEXT", s);
                getParentActivity().startActivityForResult(Intent.createChooser(intent, s), 500);
            } catch (Exception e) {
                ed4.g(e, true);
            }
        } else if ((view instanceof pv5) && (contact = (pv5Var = (pv5) view).getContact()) != null) {
            bf5 bf5Var = (bf5) this.E.get(contact.b);
            if (bf5Var != null) {
                this.f.a(bf5Var);
            } else {
                bf5 bf5Var2 = new bf5(getParentActivity(), null, contact, true, this.resourceProvider);
                ju5 ju5Var = this.f;
                ArrayList arrayList = ju5Var.c;
                ku5 ku5Var = ju5Var.f;
                ku5Var.F.add(bf5Var2);
                ku5Var.E.put(bf5Var2.getKey(), bf5Var2);
                AnimatorSet animatorSet = ju5Var.a;
                if (animatorSet != null) {
                    animatorSet.setupEndValues();
                    ju5Var.a.cancel();
                }
                ju5Var.b = false;
                AnimatorSet animatorSet2 = new AnimatorSet();
                ju5Var.a = animatorSet2;
                animatorSet2.addListener(new cf5(ju5Var, (byte) 4));
                ju5Var.a.setInterpolator(v43.h);
                ju5Var.a.setDuration(320L);
                arrayList.clear();
                arrayList.add(ObjectAnimator.ofFloat(bf5Var2, View.SCALE_X, 0.75f, 1.0f));
                arrayList.add(ObjectAnimator.ofFloat(bf5Var2, View.SCALE_Y, 0.75f, 1.0f));
                arrayList.add(ObjectAnimator.ofFloat(bf5Var2, View.ALPHA, 0.0f, 1.0f));
                ju5Var.addView(bf5Var2);
                ku5Var.e.post(new ub5(ju5Var, (byte) 19));
                bf5Var2.setOnClickListener(this);
            }
            this.b.e(!this.F.isEmpty(), true);
            if (bf5Var == null) {
                z = true;
            }
            yg2 yg2Var = pv5Var.e;
            if (yg2Var != null) {
                yg2Var.a(z, true);
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        u6b u6bVar;
        if (i == lq7.O) {
            c0();
        } else if (i == lq7.N && (u6bVar = this.r) != null) {
            u6bVar.e(false, true);
        }
    }

    public final void e0() {
        ArrayList arrayList = this.F;
        try {
            StringBuilder sb = new StringBuilder();
            int i = 0;
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                tv2 contact = ((bf5) arrayList.get(i2)).getContact();
                if (sb.length() != 0) {
                    sb.append(';');
                }
                sb.append((String) contact.e.get(0));
                if (i2 == 0 && arrayList.size() == 1) {
                    i = contact.l;
                }
            }
            Intent intent = new Intent("android.intent.action.SENDTO", Uri.parse("smsto:" + sb.toString()));
            intent.putExtra("sms_body", wv2.r(this.currentAccount).s(i));
            getParentActivity().startActivityForResult(intent, 500);
        } catch (Exception e) {
            ed4.g(e, true);
        }
        finishFragment();
    }

    @Override
    public final ra9 getListViewForSimpleGlass() {
        return this.h;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new xsb(this.h, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.l7));
        arrayList.add(new xsb(this.h, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.m7));
        arrayList.add(new xsb(this.h, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.n7));
        arrayList.add(new xsb(this.h, 4, new Class[]{pv5.class}, new String[]{"textView"}, (Drawable[]) null, (wsb) null, xrb.Ri));
        arrayList.add(new xsb(this.h, 4, new Class[]{pv5.class}, new String[]{"checkBox"}, (Drawable[]) null, (wsb) null, xrb.i7));
        arrayList.add(new xsb(this.h, 4, new Class[]{pv5.class}, new String[]{"checkBox"}, (Drawable[]) null, (wsb) null, xrb.k7));
        arrayList.add(new xsb(this.h, 262148, new Class[]{pv5.class}, new String[]{"statusTextView"}, (Drawable[]) null, (wsb) null, xrb.n6));
        arrayList.add(new xsb(this.f, 0, new Class[]{bf5.class}, (Paint) null, (Drawable[]) null, (wsb) null, xrb.Ti));
        arrayList.add(new xsb(this.f, 0, new Class[]{bf5.class}, (Paint) null, (Drawable[]) null, (wsb) null, xrb.Ui));
        return arrayList;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final void o(a7d a7dVar) {
        int i = a7dVar.a.f(8).d;
        this.J = i;
        br4 br4Var = this.b;
        if (br4Var != null) {
            br4Var.setTranslationY(-Math.max(this.I, i));
        }
    }

    @Override
    public final void onClick(View view) {
        pv5 pv5Var;
        tv2 contact;
        bf5 bf5Var = (bf5) view;
        if (bf5Var.E) {
            this.G = null;
            this.f.a(bf5Var);
            this.b.e(!this.F.isEmpty(), true);
            int childCount = this.h.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = this.h.getChildAt(i);
                if ((childAt instanceof pv5) && (contact = (pv5Var = (pv5) childAt).getContact()) != null) {
                    boolean containsKey = this.E.containsKey(contact.b);
                    yg2 yg2Var = pv5Var.e;
                    if (yg2Var != null) {
                        yg2Var.a(containsKey, true);
                    }
                }
            }
            return;
        }
        bf5 bf5Var2 = this.G;
        if (bf5Var2 != null) {
            bf5Var2.a();
        }
        this.G = bf5Var;
        bf5Var.b();
    }

    @Override
    public final boolean onFragmentCreate() {
        lq7.f(this.currentAccount).b(this, lq7.O);
        lq7.f(this.currentAccount).b(this, lq7.N);
        c0();
        if (!wec.h(this.currentAccount).I) {
            wv2.r(this.currentAccount).l();
            wec.h(this.currentAccount).I = true;
            wec.h(this.currentAccount).u(false);
        }
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        lq7.f(this.currentAccount).n(this, lq7.O);
        lq7.f(this.currentAccount).n(this, lq7.N);
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.H = i2;
        this.I = i4;
        a0();
        iu5 iu5Var = this.d;
        if (iu5Var != null) {
            iu5Var.setTranslationY(hl.M(4.0f) + a.getCurrentActionBarHeight() + this.H);
        }
        br4 br4Var = this.b;
        if (br4Var != null) {
            br4Var.setTranslationY(-Math.max(this.I, this.J));
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            ra9 ra9Var = this.h;
            if (ra9Var != null) {
                ra9Var.A1();
            }
            if (this.f != null) {
                for (int i = 0; i < this.f.getChildCount(); i++) {
                    View childAt = this.f.getChildAt(i);
                    if (childAt instanceof bf5) {
                        childAt.invalidate();
                    }
                }
            }
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }

    @Override
    public final void O() {
    }

    @Override
    public final void v() {
    }

    @Override
    public final void X(float f, int i) {
    }
}

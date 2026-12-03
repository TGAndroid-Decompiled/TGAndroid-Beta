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
public final class cw5 extends e implements zr7, View.OnClickListener, sa4, a8d {
    public final HashMap E;
    public final ArrayList F;
    public tg5 G;
    public int H;
    public int I;
    public int J;
    public final ta4 a;
    public qs4 b;
    public hra c;
    public aw5 d;
    public ScrollView e;
    public bw5 f;
    public lc9 h;
    public u86 n;
    public s8b r;
    public zv5 s;
    public ArrayList w;
    public int x;
    public boolean y;

    public cw5() {
        super(null);
        this.a = new ta4(3, this, j63.h, 350L, 0.0f);
        this.E = new HashMap();
        this.F = new ArrayList();
    }

    public static ara Z(cw5 cw5Var) {
        return cw5Var.simpleActionBar;
    }

    public static ara a0(cw5 cw5Var) {
        return cw5Var.simpleActionBar;
    }

    @Override
    public final void D(int i, float f, float f2, ta4 ta4Var) {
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
        hashSet.add(Integer.valueOf(wtb.T7));
        hashSet.add(Integer.valueOf(wtb.Si));
        hashSet.add(Integer.valueOf(wtb.U7));
        hashSet.add(Integer.valueOf(wtb.S7));
        hashSet.add(Integer.valueOf(wtb.R7));
        hashSet.add(Integer.valueOf(wtb.Q7));
        hashSet.add(Integer.valueOf(wtb.P7));
        hashSet.add(Integer.valueOf(wtb.O7));
        hashSet.add(Integer.valueOf(wtb.J7));
        hashSet.add(Integer.valueOf(wtb.y6));
        hashSet.add(Integer.valueOf(wtb.G6));
        hashSet.add(Integer.valueOf(wtb.Ri));
        hashSet.add(Integer.valueOf(wtb.d7));
        hashSet.add(Integer.valueOf(wtb.i6));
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
        zv5 zv5Var = this.s;
        if (zv5Var.h) {
            zv5Var.h = false;
            zv5Var.f();
        }
        this.s.E(null);
        this.h.setFastScrollVisible(true);
        this.h.setVerticalScrollBarEnabled(false);
        this.r.e(false, true);
        this.r.setStickerType(0);
        this.r.d.setText(of6.M0(2131747941, null));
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
        this.simpleActionBar.setTitle(of6.M0(2131748897, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new xv5(this, (byte) 0));
        hra a = this.simpleActionBar.E().a(1, 2131232506);
        this.c = a;
        a.setContentDescription(of6.M0(2131745551, null));
        hra hraVar = this.c;
        hraVar.N();
        hraVar.E0 = new o20(this, (byte) 13);
        this.c.setSearchFieldHint(of6.M0(2131745551, null));
        gd gdVar = new gd((byte) 28, context, this);
        this.fragmentView = gdVar;
        ScrollView scrollView = new ScrollView(context);
        this.e = scrollView;
        scrollView.setVerticalScrollBarEnabled(false);
        this.e.setClipToPadding(false);
        bw5 bw5Var = new bw5(this, context);
        this.f = bw5Var;
        this.e.addView(bw5Var, sye.c(-2.0f, -1));
        this.d = new aw5(this, context);
        kn4 kn4Var = new kn4(context, null);
        kn4Var.setViewType(6);
        kn4Var.x = false;
        s8b s8bVar = new s8b(context, kn4Var, 0, null);
        this.r = s8bVar;
        s8bVar.addView(kn4Var, 0);
        this.r.setAnimateLayoutChange(true);
        this.r.d.setText(of6.M0(2131747941, null));
        this.r.e.setText("");
        this.r.e(ix2.r(this.currentAccount).y(), true);
        this.n = new u86(1, false);
        this.s = new zv5(this, context);
        lc9 lc9Var = new lc9(context, null);
        this.h = lc9Var;
        lc9Var.y1();
        this.h.setSectionsDrawBackground(true);
        this.h.setEmptyView(this.r);
        this.h.setAdapter(this.s);
        this.h.setLayoutManager(this.n);
        this.h.setVerticalScrollBarEnabled(false);
        lc9 lc9Var2 = this.h;
        if (!of6.a0) {
            i = 2;
        }
        lc9Var2.setVerticalScrollbarPosition(i);
        gdVar.addView(this.h, sye.c(-1.0f, -1));
        gdVar.addView(this.r);
        this.h.setOnItemClickListener(new uj4(this, (byte) 6));
        this.h.setOnScrollListener(new gq2(this, (byte) 22));
        de0 de0Var = new de0(false);
        de0Var.l = (short) 180;
        de0Var.invalidateSelf();
        qs4 qs4Var = new qs4(this.resourceProvider, context, false);
        this.b = qs4Var;
        qs4Var.c.setImageDrawable(de0Var);
        this.b.e(false, false);
        this.b.setContentDescription(of6.M0(2131747968, null));
        this.b.setOnClickListener(new me5(this, (byte) 10));
        zv5 zv5Var = this.s;
        if (zv5Var != null && !this.y) {
            int b = zv5Var.b();
            s8b s8bVar2 = this.r;
            if (b != 2) {
                i2 = 4;
            }
            s8bVar2.setVisibility(i2);
        }
        gdVar.addView(this.d, sye.d(-1, -2.0f, 48, 6.0f, 0.0f, 6.0f, 0.0f));
        gdVar.addView(this.b, qs4.b());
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
        s8b s8bVar = this.r;
        if (s8bVar != null) {
            s8bVar.e(false, true);
        }
        zv5 zv5Var = this.s;
        if (zv5Var != null) {
            zv5Var.f();
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        s8b s8bVar;
        if (i == ds7.O) {
            d0();
        } else if (i == ds7.N && (s8bVar = this.r) != null) {
            s8bVar.e(false, true);
        }
    }

    public final void e0(int i, View view) {
        hx5 hx5Var;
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
                ue4.g(e, true);
            }
        } else if ((view instanceof hx5) && (contact = (hx5Var = (hx5) view).getContact()) != null) {
            tg5 tg5Var = (tg5) this.E.get(contact.b);
            if (tg5Var != null) {
                this.f.a(tg5Var);
            } else {
                tg5 tg5Var2 = new tg5(getParentActivity(), null, contact, true, this.resourceProvider);
                bw5 bw5Var = this.f;
                ArrayList arrayList = bw5Var.c;
                cw5 cw5Var = bw5Var.f;
                cw5Var.F.add(tg5Var2);
                cw5Var.E.put(tg5Var2.getKey(), tg5Var2);
                AnimatorSet animatorSet = bw5Var.a;
                if (animatorSet != null) {
                    animatorSet.setupEndValues();
                    bw5Var.a.cancel();
                }
                bw5Var.b = false;
                AnimatorSet animatorSet2 = new AnimatorSet();
                bw5Var.a = animatorSet2;
                animatorSet2.addListener(new zd5(bw5Var, (byte) 6));
                bw5Var.a.setInterpolator(j63.h);
                bw5Var.a.setDuration(320L);
                arrayList.clear();
                arrayList.add(ObjectAnimator.ofFloat(tg5Var2, View.SCALE_X, 0.75f, 1.0f));
                arrayList.add(ObjectAnimator.ofFloat(tg5Var2, View.SCALE_Y, 0.75f, 1.0f));
                arrayList.add(ObjectAnimator.ofFloat(tg5Var2, View.ALPHA, 0.0f, 1.0f));
                bw5Var.addView(tg5Var2);
                cw5Var.e.post(new qc5(bw5Var, (byte) 21));
                tg5Var2.setOnClickListener(this);
            }
            this.b.e(!this.F.isEmpty(), true);
            if (tg5Var == null) {
                z = true;
            }
            di2 di2Var = hx5Var.e;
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
                fx2 contact = ((tg5) arrayList.get(i2)).getContact();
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
            ue4.g(e, true);
        }
        finishFragment();
    }

    @Override
    public final lc9 getListViewForSimpleGlass() {
        return this.h;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new wub(this.h, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.l7));
        arrayList.add(new wub(this.h, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.m7));
        arrayList.add(new wub(this.h, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.n7));
        arrayList.add(new wub(this.h, 4, new Class[]{hx5.class}, new String[]{"textView"}, (Drawable[]) null, (vub) null, wtb.Ri));
        arrayList.add(new wub(this.h, 4, new Class[]{hx5.class}, new String[]{"checkBox"}, (Drawable[]) null, (vub) null, wtb.i7));
        arrayList.add(new wub(this.h, 4, new Class[]{hx5.class}, new String[]{"checkBox"}, (Drawable[]) null, (vub) null, wtb.k7));
        arrayList.add(new wub(this.h, 262148, new Class[]{hx5.class}, new String[]{"statusTextView"}, (Drawable[]) null, (vub) null, wtb.n6));
        arrayList.add(new wub(this.f, 0, new Class[]{tg5.class}, (Paint) null, (Drawable[]) null, (vub) null, wtb.Ti));
        arrayList.add(new wub(this.f, 0, new Class[]{tg5.class}, (Paint) null, (Drawable[]) null, (vub) null, wtb.Ui));
        return arrayList;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final void onClick(View view) {
        hx5 hx5Var;
        fx2 contact;
        tg5 tg5Var = (tg5) view;
        if (tg5Var.E) {
            this.G = null;
            this.f.a(tg5Var);
            this.b.e(!this.F.isEmpty(), true);
            int childCount = this.h.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = this.h.getChildAt(i);
                if ((childAt instanceof hx5) && (contact = (hx5Var = (hx5) childAt).getContact()) != null) {
                    boolean containsKey = this.E.containsKey(contact.b);
                    di2 di2Var = hx5Var.e;
                    if (di2Var != null) {
                        di2Var.a(containsKey, true);
                    }
                }
            }
            return;
        }
        tg5 tg5Var2 = this.G;
        if (tg5Var2 != null) {
            tg5Var2.a();
        }
        this.G = tg5Var;
        tg5Var.b();
    }

    @Override
    public final boolean onFragmentCreate() {
        ds7.f(this.currentAccount).b(this, ds7.O);
        ds7.f(this.currentAccount).b(this, ds7.N);
        d0();
        if (!xgc.h(this.currentAccount).I) {
            ix2.r(this.currentAccount).l();
            xgc.h(this.currentAccount).I = true;
            xgc.h(this.currentAccount).u(false);
        }
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        ds7.f(this.currentAccount).n(this, ds7.O);
        ds7.f(this.currentAccount).n(this, ds7.N);
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.H = i2;
        this.I = i4;
        b0();
        aw5 aw5Var = this.d;
        if (aw5Var != null) {
            aw5Var.setTranslationY(ol.M(4.0f) + a.getCurrentActionBarHeight() + this.H);
        }
        qs4 qs4Var = this.b;
        if (qs4Var != null) {
            qs4Var.setTranslationY(-Math.max(this.I, this.J));
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            lc9 lc9Var = this.h;
            if (lc9Var != null) {
                lc9Var.E1();
            }
            if (this.f != null) {
                for (int i = 0; i < this.f.getChildCount(); i++) {
                    View childAt = this.f.getChildAt(i);
                    if (childAt instanceof tg5) {
                        childAt.invalidate();
                    }
                }
            }
        } catch (Exception e) {
            ue4.g(e, true);
        }
    }

    @Override
    public final void p(d9d d9dVar) {
        int i = d9dVar.a.f(8).d;
        this.J = i;
        qs4 qs4Var = this.b;
        if (qs4Var != null) {
            qs4Var.setTranslationY(-Math.max(this.I, i));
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

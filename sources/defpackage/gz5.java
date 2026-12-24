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
public final class gz5 extends e implements tw7, View.OnClickListener, nb4, xfd {
    public final HashMap E;
    public final ArrayList F;
    public wj5 G;
    public int H;
    public int I;
    public int J;
    public final ob4 a;
    public wt4 b;
    public kxa c;
    public ez5 d;
    public ScrollView e;
    public fz5 f;
    public bi9 h;
    public cc6 n;
    public teb r;
    public dz5 s;
    public ArrayList w;
    public int x;
    public boolean y;

    public gz5() {
        super(null);
        this.a = new ob4(3, this, a73.h, 350L, 0.0f);
        this.E = new HashMap();
        this.F = new ArrayList();
    }

    public static dxa Z(gz5 gz5Var) {
        return gz5Var.simpleActionBar;
    }

    public static dxa a0(gz5 gz5Var) {
        return gz5Var.simpleActionBar;
    }

    @Override
    public final View R() {
        return this.fragmentView;
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(p0c.N7));
        hashSet.add(Integer.valueOf(p0c.Ki));
        hashSet.add(Integer.valueOf(p0c.O7));
        hashSet.add(Integer.valueOf(p0c.M7));
        hashSet.add(Integer.valueOf(p0c.L7));
        hashSet.add(Integer.valueOf(p0c.K7));
        hashSet.add(Integer.valueOf(p0c.J7));
        hashSet.add(Integer.valueOf(p0c.I7));
        hashSet.add(Integer.valueOf(p0c.D7));
        hashSet.add(Integer.valueOf(p0c.s6));
        hashSet.add(Integer.valueOf(p0c.A6));
        hashSet.add(Integer.valueOf(p0c.Ji));
        hashSet.add(Integer.valueOf(p0c.X6));
        hashSet.add(Integer.valueOf(p0c.c6));
    }

    public final void b0() {
        int i;
        if (this.h == null) {
            return;
        }
        float f = this.a.f;
        int currentActionBarHeight = a.getCurrentActionBarHeight();
        if (f > 0.0f) {
            i = bm.M(4.0f) + ((int) f);
        } else {
            i = 0;
        }
        oh0.i(this.h, this.H, this.I, currentActionBarHeight + i, 0);
        this.r.setPadding(0, a.getCurrentActionBarHeight() + this.H, 0, this.I);
    }

    public final void c0() {
        this.y = false;
        dz5 dz5Var = this.s;
        if (dz5Var.h) {
            dz5Var.h = false;
            dz5Var.f();
        }
        this.s.E(null);
        this.h.setFastScrollVisible(true);
        this.h.setVerticalScrollBarEnabled(false);
        this.r.e(false, true);
        this.r.setStickerType(0);
        this.r.d.setText(wi6.M0(2131747820, null));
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
        this.simpleActionBar.setBackButtonImage(2131231248);
        this.simpleActionBar.setTitle(wi6.M0(2131748823, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new bz5(this, (byte) 0));
        kxa a = this.simpleActionBar.D().a(1, 2131232516);
        this.c = a;
        a.setContentDescription(wi6.M0(2131745426, null));
        kxa kxaVar = this.c;
        kxaVar.N();
        kxaVar.E0 = new y20(this, (byte) 13);
        this.c.setSearchFieldHint(wi6.M0(2131745426, null));
        kd kdVar = new kd((byte) 28, context, this);
        this.fragmentView = kdVar;
        ScrollView scrollView = new ScrollView(context);
        this.e = scrollView;
        scrollView.setVerticalScrollBarEnabled(false);
        this.e.setClipToPadding(false);
        fz5 fz5Var = new fz5(this, context);
        this.f = fz5Var;
        this.e.addView(fz5Var, n6f.c(-2.0f, -1));
        this.d = new ez5(this, context);
        po4 po4Var = new po4(context, null);
        po4Var.setViewType(6);
        po4Var.x = false;
        teb tebVar = new teb(context, po4Var, 0, null);
        this.r = tebVar;
        tebVar.addView(po4Var, 0);
        this.r.setAnimateLayoutChange(true);
        this.r.d.setText(wi6.M0(2131747820, null));
        this.r.e.setText("");
        this.r.e(yx2.r(this.currentAccount).y(), true);
        this.n = new cc6(1, false);
        this.s = new dz5(this, context);
        bi9 bi9Var = new bi9(context, null);
        this.h = bi9Var;
        bi9Var.z1();
        this.h.setSectionsDrawBackground(true);
        this.h.setEmptyView(this.r);
        this.h.setAdapter(this.s);
        this.h.setLayoutManager(this.n);
        this.h.setVerticalScrollBarEnabled(false);
        bi9 bi9Var2 = this.h;
        if (!wi6.a0) {
            i = 2;
        }
        bi9Var2.setVerticalScrollbarPosition(i);
        kdVar.addView(this.h, n6f.c(-1.0f, -1));
        kdVar.addView(this.r);
        this.h.setOnItemClickListener(new wk4(this, (byte) 7));
        this.h.setOnScrollListener(new zq2(this, (byte) 23));
        pe0 pe0Var = new pe0(false);
        pe0Var.l = (short) 180;
        pe0Var.invalidateSelf();
        wt4 wt4Var = new wt4(this.resourceProvider, context, false);
        this.b = wt4Var;
        wt4Var.c.setImageDrawable(pe0Var);
        this.b.e(false, false);
        this.b.setContentDescription(wi6.M0(2131747847, null));
        this.b.setOnClickListener(new uf5(this, (byte) 14));
        dz5 dz5Var = this.s;
        if (dz5Var != null && !this.y) {
            int b = dz5Var.b();
            teb tebVar2 = this.r;
            if (b != 2) {
                i2 = 4;
            }
            tebVar2.setVisibility(i2);
        }
        kdVar.addView(this.d, n6f.d(-1, -2.0f, 48, 6.0f, 0.0f, 6.0f, 0.0f));
        kdVar.addView(this.b, wt4.b());
        LaunchActivity launchActivity = LaunchActivity.L1;
        if (launchActivity != null) {
            launchActivity.g1.d.add(this);
        }
        return this.fragmentView;
    }

    public final void d0() {
        ArrayList arrayList = new ArrayList(yx2.r(this.currentAccount).b0);
        this.w = arrayList;
        Collections.sort(arrayList, new t23((byte) 27));
        teb tebVar = this.r;
        if (tebVar != null) {
            tebVar.e(false, true);
        }
        dz5 dz5Var = this.s;
        if (dz5Var != null) {
            dz5Var.f();
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        teb tebVar;
        if (i == xw7.O) {
            d0();
        } else if (i == xw7.N && (tebVar = this.r) != null) {
            tebVar.e(false, true);
        }
    }

    public final void e0(int i, View view) {
        l06 l06Var;
        vx2 contact;
        boolean z = false;
        if (i == 0 && !this.y) {
            try {
                Intent intent = new Intent("android.intent.action.SEND");
                intent.setType("text/plain");
                String s = yx2.r(this.currentAccount).s(0);
                intent.putExtra("android.intent.extra.TEXT", s);
                getParentActivity().startActivityForResult(Intent.createChooser(intent, s), 500);
            } catch (Exception e) {
                zf4.g(e, true);
            }
        } else if ((view instanceof l06) && (contact = (l06Var = (l06) view).getContact()) != null) {
            wj5 wj5Var = (wj5) this.E.get(contact.b);
            if (wj5Var != null) {
                this.f.a(wj5Var);
            } else {
                wj5 wj5Var2 = new wj5(getParentActivity(), null, contact, true, this.resourceProvider);
                fz5 fz5Var = this.f;
                ArrayList arrayList = fz5Var.c;
                gz5 gz5Var = fz5Var.f;
                gz5Var.F.add(wj5Var2);
                gz5Var.E.put(wj5Var2.getKey(), wj5Var2);
                AnimatorSet animatorSet = fz5Var.a;
                if (animatorSet != null) {
                    animatorSet.setupEndValues();
                    fz5Var.a.cancel();
                }
                fz5Var.b = false;
                AnimatorSet animatorSet2 = new AnimatorSet();
                fz5Var.a = animatorSet2;
                animatorSet2.addListener(new xx4(fz5Var, (byte) 13));
                fz5Var.a.setInterpolator(a73.h);
                fz5Var.a.setDuration(320L);
                arrayList.clear();
                arrayList.add(ObjectAnimator.ofFloat(wj5Var2, View.SCALE_X, 0.75f, 1.0f));
                arrayList.add(ObjectAnimator.ofFloat(wj5Var2, View.SCALE_Y, 0.75f, 1.0f));
                arrayList.add(ObjectAnimator.ofFloat(wj5Var2, View.ALPHA, 0.0f, 1.0f));
                fz5Var.addView(wj5Var2);
                gz5Var.e.post(new ya5(fz5Var, (byte) 25));
                wj5Var2.setOnClickListener(this);
            }
            this.b.e(!this.F.isEmpty(), true);
            if (wj5Var == null) {
                z = true;
            }
            yi2 yi2Var = l06Var.e;
            if (yi2Var != null) {
                yi2Var.a(z, true);
            }
        }
    }

    public final void f0() {
        ArrayList arrayList = this.F;
        try {
            StringBuilder sb = new StringBuilder();
            int i = 0;
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                vx2 contact = ((wj5) arrayList.get(i2)).getContact();
                if (sb.length() != 0) {
                    sb.append(';');
                }
                sb.append((String) contact.e.get(0));
                if (i2 == 0 && arrayList.size() == 1) {
                    i = contact.l;
                }
            }
            Intent intent = new Intent("android.intent.action.SENDTO", Uri.parse("smsto:" + sb.toString()));
            intent.putExtra("sms_body", yx2.r(this.currentAccount).s(i));
            getParentActivity().startActivityForResult(intent, 500);
        } catch (Exception e) {
            zf4.g(e, true);
        }
        finishFragment();
    }

    @Override
    public final bi9 getListViewForSimpleGlass() {
        return this.h;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new t1c(this.h, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.f7));
        arrayList.add(new t1c(this.h, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.g7));
        arrayList.add(new t1c(this.h, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.h7));
        arrayList.add(new t1c(this.h, 4, new Class[]{l06.class}, new String[]{"textView"}, (Drawable[]) null, (s1c) null, p0c.Ji));
        arrayList.add(new t1c(this.h, 4, new Class[]{l06.class}, new String[]{"checkBox"}, (Drawable[]) null, (s1c) null, p0c.c7));
        arrayList.add(new t1c(this.h, 4, new Class[]{l06.class}, new String[]{"checkBox"}, (Drawable[]) null, (s1c) null, p0c.e7));
        arrayList.add(new t1c(this.h, 262148, new Class[]{l06.class}, new String[]{"statusTextView"}, (Drawable[]) null, (s1c) null, p0c.h6));
        arrayList.add(new t1c(this.f, 0, new Class[]{wj5.class}, (Paint) null, (Drawable[]) null, (s1c) null, p0c.Li));
        arrayList.add(new t1c(this.f, 0, new Class[]{wj5.class}, (Paint) null, (Drawable[]) null, (s1c) null, p0c.Mi));
        return arrayList;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final void onClick(View view) {
        l06 l06Var;
        vx2 contact;
        wj5 wj5Var = (wj5) view;
        if (wj5Var.E) {
            this.G = null;
            this.f.a(wj5Var);
            this.b.e(!this.F.isEmpty(), true);
            int childCount = this.h.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = this.h.getChildAt(i);
                if ((childAt instanceof l06) && (contact = (l06Var = (l06) childAt).getContact()) != null) {
                    boolean containsKey = this.E.containsKey(contact.b);
                    yi2 yi2Var = l06Var.e;
                    if (yi2Var != null) {
                        yi2Var.a(containsKey, true);
                    }
                }
            }
            return;
        }
        wj5 wj5Var2 = this.G;
        if (wj5Var2 != null) {
            wj5Var2.a();
        }
        this.G = wj5Var;
        wj5Var.b();
    }

    @Override
    public final boolean onFragmentCreate() {
        xw7.f(this.currentAccount).b(this, xw7.O);
        xw7.f(this.currentAccount).b(this, xw7.N);
        d0();
        if (!znc.h(this.currentAccount).I) {
            yx2.r(this.currentAccount).l();
            znc.h(this.currentAccount).I = true;
            znc.h(this.currentAccount).u(false);
        }
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        xw7.f(this.currentAccount).n(this, xw7.O);
        xw7.f(this.currentAccount).n(this, xw7.N);
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.H = i2;
        this.I = i4;
        b0();
        ez5 ez5Var = this.d;
        if (ez5Var != null) {
            ez5Var.setTranslationY(bm.M(4.0f) + a.getCurrentActionBarHeight() + this.H);
        }
        wt4 wt4Var = this.b;
        if (wt4Var != null) {
            wt4Var.setTranslationY(-Math.max(this.I, this.J));
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            bi9 bi9Var = this.h;
            if (bi9Var != null) {
                bi9Var.F1();
            }
            if (this.f != null) {
                for (int i = 0; i < this.f.getChildCount(); i++) {
                    View childAt = this.f.getChildAt(i);
                    if (childAt instanceof wj5) {
                        childAt.invalidate();
                    }
                }
            }
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override
    public final void p(bhd bhdVar) {
        int i = bhdVar.a.f(8).d;
        this.J = i;
        wt4 wt4Var = this.b;
        if (wt4Var != null) {
            wt4Var.setTranslationY(-Math.max(this.I, i));
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }

    @Override
    public final void y(int i, float f, float f2, ob4 ob4Var) {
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
    public final void P() {
    }

    @Override
    public final void w() {
    }

    @Override
    public final void o0(float f, int i) {
    }
}

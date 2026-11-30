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
public final class ht5 extends e implements ap7, View.OnClickListener, b94, f4d {
    public final HashMap E;
    public final ArrayList F;
    public xd5 G;
    public int H;
    public int I;
    public int J;
    public final c94 a;
    public wq4 b;
    public doa c;
    public ft5 d;
    public ScrollView e;
    public gt5 f;
    public l99 h;
    public a66 n;
    public o5b r;
    public et5 s;
    public ArrayList w;
    public int x;
    public boolean y;

    public ht5() {
        super(null);
        this.a = new c94(3, this, t43.h, 350L, 0.0f);
        this.E = new HashMap();
        this.F = new ArrayList();
    }

    public static vna X(ht5 ht5Var) {
        return ht5Var.simpleActionBar;
    }

    public static vna Y(ht5 ht5Var) {
        return ht5Var.simpleActionBar;
    }

    @Override
    public final View Q() {
        return this.fragmentView;
    }

    public final void Z() {
        int i;
        if (this.h == null) {
            return;
        }
        float f = this.a.f;
        int currentActionBarHeight = a.getCurrentActionBarHeight();
        if (f > 0.0f) {
            i = gl.M(4.0f) + ((int) f);
        } else {
            i = 0;
        }
        eg0.g(this.h, this.H, this.I, currentActionBarHeight + i, 0);
        this.r.setPadding(0, a.getCurrentActionBarHeight() + this.H, 0, this.I);
    }

    public final void a0() {
        this.y = false;
        et5 et5Var = this.s;
        if (et5Var.h) {
            et5Var.h = false;
            et5Var.f();
        }
        this.s.E(null);
        this.h.setFastScrollVisible(true);
        this.h.setVerticalScrollBarEnabled(false);
        this.r.e(false, true);
        this.r.setStickerType(0);
        this.r.d.setText(sc6.M0(2131747946, null));
        this.r.e.setText("");
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(pqb.T7));
        hashSet.add(Integer.valueOf(pqb.Si));
        hashSet.add(Integer.valueOf(pqb.U7));
        hashSet.add(Integer.valueOf(pqb.S7));
        hashSet.add(Integer.valueOf(pqb.R7));
        hashSet.add(Integer.valueOf(pqb.Q7));
        hashSet.add(Integer.valueOf(pqb.P7));
        hashSet.add(Integer.valueOf(pqb.O7));
        hashSet.add(Integer.valueOf(pqb.J7));
        hashSet.add(Integer.valueOf(pqb.y6));
        hashSet.add(Integer.valueOf(pqb.G6));
        hashSet.add(Integer.valueOf(pqb.Ri));
        hashSet.add(Integer.valueOf(pqb.d7));
        hashSet.add(Integer.valueOf(pqb.i6));
    }

    public final void b0() {
        ArrayList arrayList = new ArrayList(uv2.r(this.currentAccount).b0);
        this.w = arrayList;
        Collections.sort(arrayList, new o03((byte) 24));
        o5b o5bVar = this.r;
        if (o5bVar != null) {
            o5bVar.e(false, true);
        }
        et5 et5Var = this.s;
        if (et5Var != null) {
            et5Var.f();
        }
    }

    public final void c0(int i, View view) {
        mu5 mu5Var;
        rv2 contact;
        boolean z = false;
        if (i == 0 && !this.y) {
            try {
                Intent intent = new Intent("android.intent.action.SEND");
                intent.setType("text/plain");
                String s = uv2.r(this.currentAccount).s(0);
                intent.putExtra("android.intent.extra.TEXT", s);
                getParentActivity().startActivityForResult(Intent.createChooser(intent, s), 500);
            } catch (Exception e) {
                yc4.g(e, true);
            }
        } else if ((view instanceof mu5) && (contact = (mu5Var = (mu5) view).getContact()) != null) {
            xd5 xd5Var = (xd5) this.E.get(contact.b);
            if (xd5Var != null) {
                this.f.a(xd5Var);
            } else {
                xd5 xd5Var2 = new xd5(getParentActivity(), null, contact, true, this.resourceProvider);
                gt5 gt5Var = this.f;
                ArrayList arrayList = gt5Var.c;
                ht5 ht5Var = gt5Var.f;
                ht5Var.F.add(xd5Var2);
                ht5Var.E.put(xd5Var2.getKey(), xd5Var2);
                AnimatorSet animatorSet = gt5Var.a;
                if (animatorSet != null) {
                    animatorSet.setupEndValues();
                    gt5Var.a.cancel();
                }
                gt5Var.b = false;
                AnimatorSet animatorSet2 = new AnimatorSet();
                gt5Var.a = animatorSet2;
                animatorSet2.addListener(new yd5(gt5Var, (byte) 4));
                gt5Var.a.setInterpolator(t43.h);
                gt5Var.a.setDuration(320L);
                arrayList.clear();
                arrayList.add(ObjectAnimator.ofFloat(xd5Var2, View.SCALE_X, 0.75f, 1.0f));
                arrayList.add(ObjectAnimator.ofFloat(xd5Var2, View.SCALE_Y, 0.75f, 1.0f));
                arrayList.add(ObjectAnimator.ofFloat(xd5Var2, View.ALPHA, 0.0f, 1.0f));
                gt5Var.addView(xd5Var2);
                ht5Var.e.post(new ib5(gt5Var, (byte) 17));
                xd5Var2.setOnClickListener(this);
            }
            this.b.e(!this.F.isEmpty(), true);
            if (xd5Var == null) {
                z = true;
            }
            xg2 xg2Var = mu5Var.e;
            if (xg2Var != null) {
                xg2Var.a(z, true);
            }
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
        this.simpleActionBar.setTitle(sc6.M0(2131748897, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new ym5(this, (byte) 1));
        doa a = this.simpleActionBar.v().a(1, 2131232505);
        this.c = a;
        a.setContentDescription(sc6.M0(2131745556, null));
        doa doaVar = this.c;
        doaVar.N();
        doaVar.C0 = new q10(this, (byte) 13);
        this.c.setSearchFieldHint(sc6.M0(2131745556, null));
        yc ycVar = new yc((byte) 28, context, this);
        this.fragmentView = ycVar;
        ScrollView scrollView = new ScrollView(context);
        this.e = scrollView;
        scrollView.setVerticalScrollBarEnabled(false);
        this.e.setClipToPadding(false);
        gt5 gt5Var = new gt5(this, context);
        this.f = gt5Var;
        this.e.addView(gt5Var, que.c(-2.0f, -1));
        this.d = new ft5(this, context);
        pl4 pl4Var = new pl4(context, null);
        pl4Var.setViewType(6);
        pl4Var.x = false;
        o5b o5bVar = new o5b(context, pl4Var, 0, null);
        this.r = o5bVar;
        o5bVar.addView(pl4Var, 0);
        this.r.setAnimateLayoutChange(true);
        this.r.d.setText(sc6.M0(2131747946, null));
        this.r.e.setText("");
        this.r.e(uv2.r(this.currentAccount).y(), true);
        this.n = new a66(1, false);
        this.s = new et5(this, context);
        l99 l99Var = new l99(context, null);
        this.h = l99Var;
        l99Var.u1();
        this.h.setSectionsDrawBackground(true);
        this.h.setEmptyView(this.r);
        this.h.setAdapter(this.s);
        this.h.setLayoutManager(this.n);
        this.h.setVerticalScrollBarEnabled(false);
        l99 l99Var2 = this.h;
        if (!sc6.a0) {
            i = 2;
        }
        l99Var2.setVerticalScrollbarPosition(i);
        ycVar.addView(this.h, que.c(-1.0f, -1));
        ycVar.addView(this.r);
        this.h.setOnItemClickListener(new wh4(this, (byte) 6));
        this.h.setOnScrollListener(new cp2(this, (byte) 21));
        gd0 gd0Var = new gd0(false);
        gd0Var.l = (short) 180;
        gd0Var.invalidateSelf();
        wq4 wq4Var = new wq4(this.resourceProvider, context, false);
        this.b = wq4Var;
        wq4Var.c.setImageDrawable(gd0Var);
        this.b.e(false, false);
        this.b.setContentDescription(sc6.M0(2131747973, null));
        this.b.setOnClickListener(new qb5(this, (byte) 10));
        et5 et5Var = this.s;
        if (et5Var != null && !this.y) {
            int b = et5Var.b();
            o5b o5bVar2 = this.r;
            if (b != 2) {
                i2 = 4;
            }
            o5bVar2.setVisibility(i2);
        }
        ycVar.addView(this.d, que.d(-1, -2.0f, 48, 6.0f, 0.0f, 6.0f, 0.0f));
        ycVar.addView(this.b, wq4.b());
        LaunchActivity launchActivity = LaunchActivity.H1;
        if (launchActivity != null) {
            launchActivity.g1.d.add(this);
        }
        return this.fragmentView;
    }

    public final void d0() {
        ArrayList arrayList = this.F;
        try {
            StringBuilder sb = new StringBuilder();
            int i = 0;
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                rv2 contact = ((xd5) arrayList.get(i2)).getContact();
                if (sb.length() != 0) {
                    sb.append(';');
                }
                sb.append((String) contact.e.get(0));
                if (i2 == 0 && arrayList.size() == 1) {
                    i = contact.l;
                }
            }
            Intent intent = new Intent("android.intent.action.SENDTO", Uri.parse("smsto:" + sb.toString()));
            intent.putExtra("sms_body", uv2.r(this.currentAccount).s(i));
            getParentActivity().startActivityForResult(intent, 500);
        } catch (Exception e) {
            yc4.g(e, true);
        }
        finishFragment();
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        o5b o5bVar;
        if (i == ep7.O) {
            b0();
        } else if (i == ep7.N && (o5bVar = this.r) != null) {
            o5bVar.e(false, true);
        }
    }

    @Override
    public final l99 getListViewForSimpleGlass() {
        return this.h;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new prb(this.h, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.l7));
        arrayList.add(new prb(this.h, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.m7));
        arrayList.add(new prb(this.h, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.n7));
        arrayList.add(new prb(this.h, 4, new Class[]{mu5.class}, new String[]{"textView"}, (Drawable[]) null, (orb) null, pqb.Ri));
        arrayList.add(new prb(this.h, 4, new Class[]{mu5.class}, new String[]{"checkBox"}, (Drawable[]) null, (orb) null, pqb.i7));
        arrayList.add(new prb(this.h, 4, new Class[]{mu5.class}, new String[]{"checkBox"}, (Drawable[]) null, (orb) null, pqb.k7));
        arrayList.add(new prb(this.h, 262148, new Class[]{mu5.class}, new String[]{"statusTextView"}, (Drawable[]) null, (orb) null, pqb.n6));
        arrayList.add(new prb(this.f, 0, new Class[]{xd5.class}, (Paint) null, (Drawable[]) null, (orb) null, pqb.Ti));
        arrayList.add(new prb(this.f, 0, new Class[]{xd5.class}, (Paint) null, (Drawable[]) null, (orb) null, pqb.Ui));
        return arrayList;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final void o(i5d i5dVar) {
        int i = i5dVar.a.f(8).d;
        this.J = i;
        wq4 wq4Var = this.b;
        if (wq4Var != null) {
            wq4Var.setTranslationY(-Math.max(this.I, i));
        }
    }

    @Override
    public final void onClick(View view) {
        mu5 mu5Var;
        rv2 contact;
        xd5 xd5Var = (xd5) view;
        if (xd5Var.E) {
            this.G = null;
            this.f.a(xd5Var);
            this.b.e(!this.F.isEmpty(), true);
            int childCount = this.h.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = this.h.getChildAt(i);
                if ((childAt instanceof mu5) && (contact = (mu5Var = (mu5) childAt).getContact()) != null) {
                    boolean containsKey = this.E.containsKey(contact.b);
                    xg2 xg2Var = mu5Var.e;
                    if (xg2Var != null) {
                        xg2Var.a(containsKey, true);
                    }
                }
            }
            return;
        }
        xd5 xd5Var2 = this.G;
        if (xd5Var2 != null) {
            xd5Var2.a();
        }
        this.G = xd5Var;
        xd5Var.b();
    }

    @Override
    public final boolean onFragmentCreate() {
        ep7.f(this.currentAccount).b(this, ep7.O);
        ep7.f(this.currentAccount).b(this, ep7.N);
        b0();
        if (!pdc.h(this.currentAccount).I) {
            uv2.r(this.currentAccount).l();
            pdc.h(this.currentAccount).I = true;
            pdc.h(this.currentAccount).u(false);
        }
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        ep7.f(this.currentAccount).n(this, ep7.O);
        ep7.f(this.currentAccount).n(this, ep7.N);
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.H = i2;
        this.I = i4;
        Z();
        ft5 ft5Var = this.d;
        if (ft5Var != null) {
            ft5Var.setTranslationY(gl.M(4.0f) + a.getCurrentActionBarHeight() + this.H);
        }
        wq4 wq4Var = this.b;
        if (wq4Var != null) {
            wq4Var.setTranslationY(-Math.max(this.I, this.J));
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            l99 l99Var = this.h;
            if (l99Var != null) {
                l99Var.A1();
            }
            if (this.f != null) {
                for (int i = 0; i < this.f.getChildCount(); i++) {
                    View childAt = this.f.getChildAt(i);
                    if (childAt instanceof xd5) {
                        childAt.invalidate();
                    }
                }
            }
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }

    @Override
    public final void t(int i, float f, float f2, c94 c94Var) {
        if (i == 3) {
            int paddingTop = this.h.getPaddingTop();
            this.d.invalidate();
            Z();
            int paddingTop2 = this.h.getPaddingTop();
            if (paddingTop2 != paddingTop) {
                this.h.scrollBy(0, paddingTop - paddingTop2);
            }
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
    public final void w() {
    }

    @Override
    public final void v0(float f, int i) {
    }
}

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
public final class ew5 extends e implements as7, View.OnClickListener, ta4, a8d {
    public final HashMap E;
    public final ArrayList F;
    public vg5 G;
    public int H;
    public int I;
    public int J;
    public final ua4 a;
    public ss4 b;
    public ira c;
    public cw5 d;
    public ScrollView e;
    public dw5 f;
    public mc9 h;
    public w86 n;
    public t8b r;
    public bw5 s;
    public ArrayList w;
    public int x;
    public boolean y;

    public ew5() {
        super(null);
        this.a = new ua4(3, this, k63.h, 350L, 0.0f);
        this.E = new HashMap();
        this.F = new ArrayList();
    }

    public static bra Z(ew5 ew5Var) {
        return ew5Var.simpleActionBar;
    }

    public static bra a0(ew5 ew5Var) {
        return ew5Var.simpleActionBar;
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
            i = pl.M(4.0f) + ((int) f);
        } else {
            i = 0;
        }
        dh0.i(this.h, this.H, this.I, currentActionBarHeight + i, 0);
        this.r.setPadding(0, a.getCurrentActionBarHeight() + this.H, 0, this.I);
    }

    public final void c0() {
        this.y = false;
        bw5 bw5Var = this.s;
        if (bw5Var.h) {
            bw5Var.h = false;
            bw5Var.f();
        }
        this.s.E(null);
        this.h.setFastScrollVisible(true);
        this.h.setVerticalScrollBarEnabled(false);
        this.r.e(false, true);
        this.r.setStickerType(0);
        this.r.d.setText(qf6.M0(2131747941, null));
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
        this.simpleActionBar.setTitle(qf6.M0(2131748897, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new zv5(this, (byte) 0));
        ira a = this.simpleActionBar.C().a(1, 2131232506);
        this.c = a;
        a.setContentDescription(qf6.M0(2131745548, null));
        ira iraVar = this.c;
        iraVar.N();
        iraVar.E0 = new p20(this, (byte) 13);
        this.c.setSearchFieldHint(qf6.M0(2131745548, null));
        hd hdVar = new hd((byte) 28, context, this);
        this.fragmentView = hdVar;
        ScrollView scrollView = new ScrollView(context);
        this.e = scrollView;
        scrollView.setVerticalScrollBarEnabled(false);
        this.e.setClipToPadding(false);
        dw5 dw5Var = new dw5(this, context);
        this.f = dw5Var;
        this.e.addView(dw5Var, sye.c(-2.0f, -1));
        this.d = new cw5(this, context);
        mn4 mn4Var = new mn4(context, null);
        mn4Var.setViewType(6);
        mn4Var.x = false;
        t8b t8bVar = new t8b(context, mn4Var, 0, null);
        this.r = t8bVar;
        t8bVar.addView(mn4Var, 0);
        this.r.setAnimateLayoutChange(true);
        this.r.d.setText(qf6.M0(2131747941, null));
        this.r.e.setText("");
        this.r.e(jx2.r(this.currentAccount).y(), true);
        this.n = new w86(1, false);
        this.s = new bw5(this, context);
        mc9 mc9Var = new mc9(context, null);
        this.h = mc9Var;
        mc9Var.y1();
        this.h.setSectionsDrawBackground(true);
        this.h.setEmptyView(this.r);
        this.h.setAdapter(this.s);
        this.h.setLayoutManager(this.n);
        this.h.setVerticalScrollBarEnabled(false);
        mc9 mc9Var2 = this.h;
        if (!qf6.a0) {
            i = 2;
        }
        mc9Var2.setVerticalScrollbarPosition(i);
        hdVar.addView(this.h, sye.c(-1.0f, -1));
        hdVar.addView(this.r);
        this.h.setOnItemClickListener(new vj4(this, (byte) 6));
        this.h.setOnScrollListener(new hq2(this, (byte) 22));
        ee0 ee0Var = new ee0(false);
        ee0Var.l = (short) 180;
        ee0Var.invalidateSelf();
        ss4 ss4Var = new ss4(this.resourceProvider, context, false);
        this.b = ss4Var;
        ss4Var.c.setImageDrawable(ee0Var);
        this.b.e(false, false);
        this.b.setContentDescription(qf6.M0(2131747968, null));
        this.b.setOnClickListener(new oe5(this, (byte) 10));
        bw5 bw5Var = this.s;
        if (bw5Var != null && !this.y) {
            int b = bw5Var.b();
            t8b t8bVar2 = this.r;
            if (b != 2) {
                i2 = 4;
            }
            t8bVar2.setVisibility(i2);
        }
        hdVar.addView(this.d, sye.d(-1, -2.0f, 48, 6.0f, 0.0f, 6.0f, 0.0f));
        hdVar.addView(this.b, ss4.b());
        LaunchActivity launchActivity = LaunchActivity.H1;
        if (launchActivity != null) {
            launchActivity.g1.d.add(this);
        }
        return this.fragmentView;
    }

    public final void d0() {
        ArrayList arrayList = new ArrayList(jx2.r(this.currentAccount).b0);
        this.w = arrayList;
        Collections.sort(arrayList, new c23((byte) 26));
        t8b t8bVar = this.r;
        if (t8bVar != null) {
            t8bVar.e(false, true);
        }
        bw5 bw5Var = this.s;
        if (bw5Var != null) {
            bw5Var.f();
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
        jx5 jx5Var;
        gx2 contact;
        boolean z = false;
        if (i == 0 && !this.y) {
            try {
                Intent intent = new Intent("android.intent.action.SEND");
                intent.setType("text/plain");
                String s = jx2.r(this.currentAccount).s(0);
                intent.putExtra("android.intent.extra.TEXT", s);
                getParentActivity().startActivityForResult(Intent.createChooser(intent, s), 500);
            } catch (Exception e) {
                ve4.g(e, true);
            }
        } else if ((view instanceof jx5) && (contact = (jx5Var = (jx5) view).getContact()) != null) {
            vg5 vg5Var = (vg5) this.E.get(contact.b);
            if (vg5Var != null) {
                this.f.a(vg5Var);
            } else {
                vg5 vg5Var2 = new vg5(getParentActivity(), null, contact, true, this.resourceProvider);
                dw5 dw5Var = this.f;
                ArrayList arrayList = dw5Var.c;
                ew5 ew5Var = dw5Var.f;
                ew5Var.F.add(vg5Var2);
                ew5Var.E.put(vg5Var2.getKey(), vg5Var2);
                AnimatorSet animatorSet = dw5Var.a;
                if (animatorSet != null) {
                    animatorSet.setupEndValues();
                    dw5Var.a.cancel();
                }
                dw5Var.b = false;
                AnimatorSet animatorSet2 = new AnimatorSet();
                dw5Var.a = animatorSet2;
                animatorSet2.addListener(new be5(dw5Var, (byte) 6));
                dw5Var.a.setInterpolator(k63.h);
                dw5Var.a.setDuration(320L);
                arrayList.clear();
                arrayList.add(ObjectAnimator.ofFloat(vg5Var2, View.SCALE_X, 0.75f, 1.0f));
                arrayList.add(ObjectAnimator.ofFloat(vg5Var2, View.SCALE_Y, 0.75f, 1.0f));
                arrayList.add(ObjectAnimator.ofFloat(vg5Var2, View.ALPHA, 0.0f, 1.0f));
                dw5Var.addView(vg5Var2);
                ew5Var.e.post(new sc5(dw5Var, (byte) 21));
                vg5Var2.setOnClickListener(this);
            }
            this.b.e(!this.F.isEmpty(), true);
            if (vg5Var == null) {
                z = true;
            }
            ei2 ei2Var = jx5Var.e;
            if (ei2Var != null) {
                ei2Var.a(z, true);
            }
        }
    }

    public final void f0() {
        ArrayList arrayList = this.F;
        try {
            StringBuilder sb = new StringBuilder();
            int i = 0;
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                gx2 contact = ((vg5) arrayList.get(i2)).getContact();
                if (sb.length() != 0) {
                    sb.append(';');
                }
                sb.append((String) contact.e.get(0));
                if (i2 == 0 && arrayList.size() == 1) {
                    i = contact.l;
                }
            }
            Intent intent = new Intent("android.intent.action.SENDTO", Uri.parse("smsto:" + sb.toString()));
            intent.putExtra("sms_body", jx2.r(this.currentAccount).s(i));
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
        arrayList.add(new wub(this.h, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.l7));
        arrayList.add(new wub(this.h, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.m7));
        arrayList.add(new wub(this.h, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.n7));
        arrayList.add(new wub(this.h, 4, new Class[]{jx5.class}, new String[]{"textView"}, (Drawable[]) null, (vub) null, wtb.Ri));
        arrayList.add(new wub(this.h, 4, new Class[]{jx5.class}, new String[]{"checkBox"}, (Drawable[]) null, (vub) null, wtb.i7));
        arrayList.add(new wub(this.h, 4, new Class[]{jx5.class}, new String[]{"checkBox"}, (Drawable[]) null, (vub) null, wtb.k7));
        arrayList.add(new wub(this.h, 262148, new Class[]{jx5.class}, new String[]{"statusTextView"}, (Drawable[]) null, (vub) null, wtb.n6));
        arrayList.add(new wub(this.f, 0, new Class[]{vg5.class}, (Paint) null, (Drawable[]) null, (vub) null, wtb.Ti));
        arrayList.add(new wub(this.f, 0, new Class[]{vg5.class}, (Paint) null, (Drawable[]) null, (vub) null, wtb.Ui));
        return arrayList;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final void onClick(View view) {
        jx5 jx5Var;
        gx2 contact;
        vg5 vg5Var = (vg5) view;
        if (vg5Var.E) {
            this.G = null;
            this.f.a(vg5Var);
            this.b.e(!this.F.isEmpty(), true);
            int childCount = this.h.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = this.h.getChildAt(i);
                if ((childAt instanceof jx5) && (contact = (jx5Var = (jx5) childAt).getContact()) != null) {
                    boolean containsKey = this.E.containsKey(contact.b);
                    ei2 ei2Var = jx5Var.e;
                    if (ei2Var != null) {
                        ei2Var.a(containsKey, true);
                    }
                }
            }
            return;
        }
        vg5 vg5Var2 = this.G;
        if (vg5Var2 != null) {
            vg5Var2.a();
        }
        this.G = vg5Var;
        vg5Var.b();
    }

    @Override
    public final boolean onFragmentCreate() {
        es7.f(this.currentAccount).b(this, es7.O);
        es7.f(this.currentAccount).b(this, es7.N);
        d0();
        if (!ygc.h(this.currentAccount).I) {
            jx2.r(this.currentAccount).l();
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
        cw5 cw5Var = this.d;
        if (cw5Var != null) {
            cw5Var.setTranslationY(pl.M(4.0f) + a.getCurrentActionBarHeight() + this.H);
        }
        ss4 ss4Var = this.b;
        if (ss4Var != null) {
            ss4Var.setTranslationY(-Math.max(this.I, this.J));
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
                    if (childAt instanceof vg5) {
                        childAt.invalidate();
                    }
                }
            }
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    @Override
    public final void p(d9d d9dVar) {
        int i = d9dVar.a.f(8).d;
        this.J = i;
        ss4 ss4Var = this.b;
        if (ss4Var != null) {
            ss4Var.setTranslationY(-Math.max(this.I, i));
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

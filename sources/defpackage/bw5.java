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
public final class bw5 extends e implements ss7, View.OnClickListener, ka4, nag {
    public final HashMap H;
    public final ArrayList I;
    public sg5 J;
    public int K;
    public int L;
    public int M;
    public final la4 a;
    public ds4 b;
    public woa c;
    public yv5 d;
    public ScrollView e;
    public aw5 f;
    public rb9 h;
    public l86 n;
    public r5b r;
    public xv5 s;
    public ArrayList w;
    public int x;
    public boolean y;

    public bw5() {
        super(null);
        this.a = new la4(3, this, t43.h, 350L, 0.0f);
        this.H = new HashMap();
        this.I = new ArrayList();
    }

    public static poa e0(bw5 bw5Var) {
        return bw5Var.simpleActionBar;
    }

    public static poa f0(bw5 bw5Var) {
        return bw5Var.simpleActionBar;
    }

    @Override
    public final void Q(int i, float f, float f2, la4 la4Var) {
        if (i == 3) {
            int paddingTop = this.h.getPaddingTop();
            this.d.invalidate();
            i0();
            int paddingTop2 = this.h.getPaddingTop();
            if (paddingTop2 != paddingTop) {
                this.h.scrollBy(0, paddingTop - paddingTop2);
            }
        }
    }

    @Override
    public final View Y() {
        return this.fragmentView;
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(ave.N7));
        hashSet.add(Integer.valueOf(ave.Ki));
        hashSet.add(Integer.valueOf(ave.O7));
        hashSet.add(Integer.valueOf(ave.M7));
        hashSet.add(Integer.valueOf(ave.L7));
        hashSet.add(Integer.valueOf(ave.K7));
        hashSet.add(Integer.valueOf(ave.J7));
        hashSet.add(Integer.valueOf(ave.I7));
        hashSet.add(Integer.valueOf(ave.D7));
        hashSet.add(Integer.valueOf(ave.s6));
        hashSet.add(Integer.valueOf(ave.A6));
        hashSet.add(Integer.valueOf(ave.Ji));
        hashSet.add(Integer.valueOf(ave.X6));
        hashSet.add(Integer.valueOf(ave.c6));
    }

    @Override
    public final View createView(Context context) {
        int i = 1;
        setHasOwnBackground(true);
        int i2 = 0;
        this.y = false;
        this.I.clear();
        this.H.clear();
        this.J = null;
        this.simpleActionBar.setBackButtonImage(2131231249);
        this.simpleActionBar.setTitle(rf6.M0(2131748793, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new uv5(this, (byte) 0));
        woa a = this.simpleActionBar.E().a(1, 2131232517);
        this.c = a;
        a.setContentDescription(rf6.M0(2131745365, null));
        woa woaVar = this.c;
        woaVar.O();
        woaVar.H0 = new n30(this, (byte) 13);
        this.c.setSearchFieldHint(rf6.M0(2131745365, null));
        ju5 ju5Var = new ju5((byte) 1, context, this);
        this.fragmentView = ju5Var;
        ScrollView scrollView = new ScrollView(context);
        this.e = scrollView;
        scrollView.setVerticalScrollBarEnabled(false);
        this.e.setClipToPadding(false);
        aw5 aw5Var = new aw5(this, context);
        this.f = aw5Var;
        this.e.addView(aw5Var, g2i.c(-2.0f, -1));
        this.d = new yv5(this, context);
        zm4 zm4Var = new zm4(context, null);
        zm4Var.setViewType(6);
        zm4Var.x = false;
        r5b r5bVar = new r5b(context, zm4Var, 0, null);
        this.r = r5bVar;
        r5bVar.addView(zm4Var, 0);
        this.r.setAnimateLayoutChange(true);
        this.r.d.setText(rf6.M0(2131747759, null));
        this.r.e.setText("");
        this.r.e(uv2.r(this.currentAccount).y(), true);
        this.n = new l86(1, false);
        this.s = new xv5(this, context);
        rb9 rb9Var = new rb9(context, null);
        this.h = rb9Var;
        rb9Var.z1();
        this.h.setSectionsDrawBackground(true);
        this.h.setEmptyView(this.r);
        this.h.setAdapter(this.s);
        this.h.setLayoutManager(this.n);
        this.h.setVerticalScrollBarEnabled(false);
        rb9 rb9Var2 = this.h;
        if (!rf6.a0) {
            i = 2;
        }
        rb9Var2.setVerticalScrollbarPosition(i);
        ju5Var.addView(this.h, g2i.c(-1.0f, -1));
        ju5Var.addView(this.r);
        this.h.setOnItemClickListener(new si4(this, (byte) 8));
        this.h.setOnScrollListener(new qo2(this, (byte) 25));
        ze0 ze0Var = new ze0(false);
        ze0Var.l = (short) 180;
        ze0Var.invalidateSelf();
        ds4 ds4Var = new ds4(this.resourceProvider, context, false);
        this.b = ds4Var;
        ds4Var.c.setImageDrawable(ze0Var);
        this.b.e(false, false);
        this.b.setContentDescription(rf6.M0(2131747786, null));
        this.b.setOnClickListener(new c15(this, (byte) 16));
        xv5 xv5Var = this.s;
        if (xv5Var != null && !this.y) {
            int b = xv5Var.b();
            r5b r5bVar2 = this.r;
            if (b != 2) {
                i2 = 4;
            }
            r5bVar2.setVisibility(i2);
        }
        ju5Var.addView(this.d, g2i.d(-1, -2.0f, 48, 6.0f, 0.0f, 6.0f, 0.0f));
        ju5Var.addView(this.b, ds4.b());
        LaunchActivity launchActivity = LaunchActivity.N1;
        if (launchActivity != null) {
            launchActivity.j1.d.add(this);
        }
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        r5b r5bVar;
        if (i == ws7.O) {
            k0();
        } else if (i == ws7.N && (r5bVar = this.r) != null) {
            r5bVar.e(false, true);
        }
    }

    @Override
    public final rb9 getListViewForSimpleGlass() {
        return this.h;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new dwe(this.h, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.f7));
        arrayList.add(new dwe(this.h, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.g7));
        arrayList.add(new dwe(this.h, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.h7));
        arrayList.add(new dwe(this.h, 4, new Class[]{ax5.class}, new String[]{"textView"}, (Drawable[]) null, (cwe) null, ave.Ji));
        arrayList.add(new dwe(this.h, 4, new Class[]{ax5.class}, new String[]{"checkBox"}, (Drawable[]) null, (cwe) null, ave.c7));
        arrayList.add(new dwe(this.h, 4, new Class[]{ax5.class}, new String[]{"checkBox"}, (Drawable[]) null, (cwe) null, ave.e7));
        arrayList.add(new dwe(this.h, 262148, new Class[]{ax5.class}, new String[]{"statusTextView"}, (Drawable[]) null, (cwe) null, ave.h6));
        arrayList.add(new dwe(this.f, 0, new Class[]{sg5.class}, (Paint) null, (Drawable[]) null, (cwe) null, ave.Li));
        arrayList.add(new dwe(this.f, 0, new Class[]{sg5.class}, (Paint) null, (Drawable[]) null, (cwe) null, ave.Mi));
        return arrayList;
    }

    public final void i0() {
        int i;
        if (this.h == null) {
            return;
        }
        float f = this.a.f;
        int currentActionBarHeight = a.getCurrentActionBarHeight();
        if (f > 0.0f) {
            i = pm.M(4.0f) + ((int) f);
        } else {
            i = 0;
        }
        xh0.i(this.h, this.K, this.L, currentActionBarHeight + i, 0);
        this.r.setPadding(0, a.getCurrentActionBarHeight() + this.K, 0, this.L);
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0() {
        this.y = false;
        xv5 xv5Var = this.s;
        if (xv5Var.h) {
            xv5Var.h = false;
            xv5Var.f();
        }
        this.s.E(null);
        this.h.setFastScrollVisible(true);
        this.h.setVerticalScrollBarEnabled(false);
        this.r.e(false, true);
        this.r.setStickerType(0);
        this.r.d.setText(rf6.M0(2131747759, null));
        this.r.e.setText("");
    }

    public final void k0() {
        ArrayList arrayList = new ArrayList(uv2.r(this.currentAccount).e0);
        this.w = arrayList;
        Collections.sort(arrayList, new m03((byte) 28));
        r5b r5bVar = this.r;
        if (r5bVar != null) {
            r5bVar.e(false, true);
        }
        xv5 xv5Var = this.s;
        if (xv5Var != null) {
            xv5Var.f();
        }
    }

    public final void l0(int i, View view) {
        ax5 ax5Var;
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
                qe4.g(e, true);
            }
        } else if ((view instanceof ax5) && (contact = (ax5Var = (ax5) view).getContact()) != null) {
            sg5 sg5Var = (sg5) this.H.get(contact.b);
            if (sg5Var != null) {
                this.f.a(sg5Var);
            } else {
                sg5 sg5Var2 = new sg5(getParentActivity(), null, contact, true, this.resourceProvider);
                aw5 aw5Var = this.f;
                ArrayList arrayList = aw5Var.c;
                bw5 bw5Var = aw5Var.f;
                bw5Var.I.add(sg5Var2);
                bw5Var.H.put(sg5Var2.getKey(), sg5Var2);
                AnimatorSet animatorSet = aw5Var.a;
                if (animatorSet != null) {
                    animatorSet.setupEndValues();
                    aw5Var.a.cancel();
                }
                aw5Var.b = false;
                AnimatorSet animatorSet2 = new AnimatorSet();
                aw5Var.a = animatorSet2;
                animatorSet2.addListener(new qg4(aw5Var, (byte) 16));
                aw5Var.a.setInterpolator(t43.h);
                aw5Var.a.setDuration(320L);
                arrayList.clear();
                arrayList.add(ObjectAnimator.ofFloat(sg5Var2, View.SCALE_X, 0.75f, 1.0f));
                arrayList.add(ObjectAnimator.ofFloat(sg5Var2, View.SCALE_Y, 0.75f, 1.0f));
                arrayList.add(ObjectAnimator.ofFloat(sg5Var2, View.ALPHA, 0.0f, 1.0f));
                aw5Var.addView(sg5Var2);
                bw5Var.e.post(new zv5(aw5Var, (byte) 0));
                sg5Var2.setOnClickListener(this);
            }
            this.b.e(!this.I.isEmpty(), true);
            if (sg5Var == null) {
                z = true;
            }
            xg2 xg2Var = ax5Var.e;
            if (xg2Var != null) {
                xg2Var.a(z, true);
            }
        }
    }

    public final void m0() {
        ArrayList arrayList = this.I;
        try {
            StringBuilder sb = new StringBuilder();
            int i = 0;
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                rv2 contact = ((sg5) arrayList.get(i2)).getContact();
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
            qe4.g(e, true);
        }
        finishFragment();
    }

    @Override
    public final void onClick(View view) {
        ax5 ax5Var;
        rv2 contact;
        sg5 sg5Var = (sg5) view;
        if (sg5Var.H) {
            this.J = null;
            this.f.a(sg5Var);
            this.b.e(!this.I.isEmpty(), true);
            int childCount = this.h.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = this.h.getChildAt(i);
                if ((childAt instanceof ax5) && (contact = (ax5Var = (ax5) childAt).getContact()) != null) {
                    boolean containsKey = this.H.containsKey(contact.b);
                    xg2 xg2Var = ax5Var.e;
                    if (xg2Var != null) {
                        xg2Var.a(containsKey, true);
                    }
                }
            }
            return;
        }
        sg5 sg5Var2 = this.J;
        if (sg5Var2 != null) {
            sg5Var2.a();
        }
        this.J = sg5Var;
        sg5Var.b();
    }

    @Override
    public final boolean onFragmentCreate() {
        ws7.f(this.currentAccount).b(this, ws7.O);
        ws7.f(this.currentAccount).b(this, ws7.N);
        k0();
        if (!zhf.h(this.currentAccount).L) {
            uv2.r(this.currentAccount).l();
            zhf.h(this.currentAccount).L = true;
            zhf.h(this.currentAccount).u(false);
        }
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        ws7.f(this.currentAccount).n(this, ws7.O);
        ws7.f(this.currentAccount).n(this, ws7.N);
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.K = i2;
        this.L = i4;
        i0();
        yv5 yv5Var = this.d;
        if (yv5Var != null) {
            yv5Var.setTranslationY(pm.M(4.0f) + a.getCurrentActionBarHeight() + this.K);
        }
        ds4 ds4Var = this.b;
        if (ds4Var != null) {
            ds4Var.setTranslationY(-Math.max(this.L, this.M));
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            rb9 rb9Var = this.h;
            if (rb9Var != null) {
                rb9Var.F1();
            }
            if (this.f != null) {
                for (int i = 0; i < this.f.getChildCount(); i++) {
                    View childAt = this.f.getChildAt(i);
                    if (childAt instanceof sg5) {
                        childAt.invalidate();
                    }
                }
            }
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    @Override
    public final void q(qbg qbgVar) {
        int i = qbgVar.a.f(8).d;
        this.M = i;
        ds4 ds4Var = this.b;
        if (ds4Var != null) {
            ds4Var.setTranslationY(-Math.max(this.L, i));
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }

    @Override
    public final void W() {
    }

    @Override
    public final void y() {
    }

    @Override
    public final void G0(float f, int i) {
    }
}

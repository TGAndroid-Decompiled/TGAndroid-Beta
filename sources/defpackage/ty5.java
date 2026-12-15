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
public final class ty5 extends e implements ov7, View.OnClickListener, qb4, mcd {
    public final HashMap E;
    public final ArrayList F;
    public jj5 G;
    public int H;
    public int I;
    public int J;
    public final rb4 a;
    public wt4 b;
    public jva c;
    public ry5 d;
    public ScrollView e;
    public sy5 f;
    public eg9 h;
    public ob6 n;
    public xcb r;
    public qy5 s;
    public ArrayList w;
    public int x;
    public boolean y;

    public ty5() {
        super(null);
        this.a = new rb4(3, this, f73.h, 350L, 0.0f);
        this.E = new HashMap();
        this.F = new ArrayList();
    }

    public static cva a0(ty5 ty5Var) {
        return ty5Var.simpleActionBar;
    }

    public static cva b0(ty5 ty5Var) {
        return ty5Var.simpleActionBar;
    }

    @Override
    public final View S() {
        return this.fragmentView;
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(eyb.N7));
        hashSet.add(Integer.valueOf(eyb.Ki));
        hashSet.add(Integer.valueOf(eyb.O7));
        hashSet.add(Integer.valueOf(eyb.M7));
        hashSet.add(Integer.valueOf(eyb.L7));
        hashSet.add(Integer.valueOf(eyb.K7));
        hashSet.add(Integer.valueOf(eyb.J7));
        hashSet.add(Integer.valueOf(eyb.I7));
        hashSet.add(Integer.valueOf(eyb.D7));
        hashSet.add(Integer.valueOf(eyb.s6));
        hashSet.add(Integer.valueOf(eyb.A6));
        hashSet.add(Integer.valueOf(eyb.Ji));
        hashSet.add(Integer.valueOf(eyb.X6));
        hashSet.add(Integer.valueOf(eyb.c6));
    }

    public final void c0() {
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
        this.simpleActionBar.setTitle(ii6.M0(2131748872, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new oy5(this, (byte) 0));
        jva a = this.simpleActionBar.D().a(1, 2131232512);
        this.c = a;
        a.setContentDescription(ii6.M0(2131745476, null));
        jva jvaVar = this.c;
        jvaVar.N();
        jvaVar.E0 = new y20(this, (byte) 13);
        this.c.setSearchFieldHint(ii6.M0(2131745476, null));
        kd kdVar = new kd((byte) 28, context, this);
        this.fragmentView = kdVar;
        ScrollView scrollView = new ScrollView(context);
        this.e = scrollView;
        scrollView.setVerticalScrollBarEnabled(false);
        this.e.setClipToPadding(false);
        sy5 sy5Var = new sy5(this, context);
        this.f = sy5Var;
        this.e.addView(sy5Var, j3f.c(-2.0f, -1));
        this.d = new ry5(this, context);
        ro4 ro4Var = new ro4(context, null);
        ro4Var.setViewType(6);
        ro4Var.x = false;
        xcb xcbVar = new xcb(context, ro4Var, 0, null);
        this.r = xcbVar;
        xcbVar.addView(ro4Var, 0);
        this.r.setAnimateLayoutChange(true);
        this.r.d.setText(ii6.M0(2131747869, null));
        this.r.e.setText("");
        this.r.e(by2.r(this.currentAccount).y(), true);
        this.n = new ob6(1, false);
        this.s = new qy5(this, context);
        eg9 eg9Var = new eg9(context, null);
        this.h = eg9Var;
        eg9Var.y1();
        this.h.setSectionsDrawBackground(true);
        this.h.setEmptyView(this.r);
        this.h.setAdapter(this.s);
        this.h.setLayoutManager(this.n);
        this.h.setVerticalScrollBarEnabled(false);
        eg9 eg9Var2 = this.h;
        if (!ii6.a0) {
            i = 2;
        }
        eg9Var2.setVerticalScrollbarPosition(i);
        kdVar.addView(this.h, j3f.c(-1.0f, -1));
        kdVar.addView(this.r);
        this.h.setOnItemClickListener(new al4(this, (byte) 7));
        this.h.setOnScrollListener(new br2(this, (byte) 23));
        pe0 pe0Var = new pe0(false);
        pe0Var.l = (short) 180;
        pe0Var.invalidateSelf();
        wt4 wt4Var = new wt4(this.resourceProvider, context, false);
        this.b = wt4Var;
        wt4Var.c.setImageDrawable(pe0Var);
        this.b.e(false, false);
        this.b.setContentDescription(ii6.M0(2131747896, null));
        this.b.setOnClickListener(new rg5(this, (byte) 13));
        qy5 qy5Var = this.s;
        if (qy5Var != null && !this.y) {
            int b = qy5Var.b();
            xcb xcbVar2 = this.r;
            if (b != 2) {
                i2 = 4;
            }
            xcbVar2.setVisibility(i2);
        }
        kdVar.addView(this.d, j3f.d(-1, -2.0f, 48, 6.0f, 0.0f, 6.0f, 0.0f));
        kdVar.addView(this.b, wt4.b());
        LaunchActivity launchActivity = LaunchActivity.I1;
        if (launchActivity != null) {
            launchActivity.g1.d.add(this);
        }
        return this.fragmentView;
    }

    public final void d0() {
        this.y = false;
        qy5 qy5Var = this.s;
        if (qy5Var.h) {
            qy5Var.h = false;
            qy5Var.f();
        }
        this.s.E(null);
        this.h.setFastScrollVisible(true);
        this.h.setVerticalScrollBarEnabled(false);
        this.r.e(false, true);
        this.r.setStickerType(0);
        this.r.d.setText(ii6.M0(2131747869, null));
        this.r.e.setText("");
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        xcb xcbVar;
        if (i == sv7.O) {
            e0();
        } else if (i == sv7.N && (xcbVar = this.r) != null) {
            xcbVar.e(false, true);
        }
    }

    public final void e0() {
        ArrayList arrayList = new ArrayList(by2.r(this.currentAccount).b0);
        this.w = arrayList;
        Collections.sort(arrayList, new v23((byte) 27));
        xcb xcbVar = this.r;
        if (xcbVar != null) {
            xcbVar.e(false, true);
        }
        qy5 qy5Var = this.s;
        if (qy5Var != null) {
            qy5Var.f();
        }
    }

    public final void f0(int i, View view) {
        yz5 yz5Var;
        yx2 contact;
        boolean z = false;
        if (i == 0 && !this.y) {
            try {
                Intent intent = new Intent("android.intent.action.SEND");
                intent.setType("text/plain");
                String s = by2.r(this.currentAccount).s(0);
                intent.putExtra("android.intent.extra.TEXT", s);
                getParentActivity().startActivityForResult(Intent.createChooser(intent, s), 500);
            } catch (Exception e) {
                cg4.g(e, true);
            }
        } else if ((view instanceof yz5) && (contact = (yz5Var = (yz5) view).getContact()) != null) {
            jj5 jj5Var = (jj5) this.E.get(contact.b);
            if (jj5Var != null) {
                this.f.a(jj5Var);
            } else {
                jj5 jj5Var2 = new jj5(getParentActivity(), null, contact, true, this.resourceProvider);
                sy5 sy5Var = this.f;
                ArrayList arrayList = sy5Var.c;
                ty5 ty5Var = sy5Var.f;
                ty5Var.F.add(jj5Var2);
                ty5Var.E.put(jj5Var2.getKey(), jj5Var2);
                AnimatorSet animatorSet = sy5Var.a;
                if (animatorSet != null) {
                    animatorSet.setupEndValues();
                    sy5Var.a.cancel();
                }
                sy5Var.b = false;
                AnimatorSet animatorSet2 = new AnimatorSet();
                sy5Var.a = animatorSet2;
                animatorSet2.addListener(new qx4(sy5Var, (byte) 13));
                sy5Var.a.setInterpolator(f73.h);
                sy5Var.a.setDuration(320L);
                arrayList.clear();
                arrayList.add(ObjectAnimator.ofFloat(jj5Var2, View.SCALE_X, 0.75f, 1.0f));
                arrayList.add(ObjectAnimator.ofFloat(jj5Var2, View.SCALE_Y, 0.75f, 1.0f));
                arrayList.add(ObjectAnimator.ofFloat(jj5Var2, View.ALPHA, 0.0f, 1.0f));
                sy5Var.addView(jj5Var2);
                ty5Var.e.post(new xb5(sy5Var, (byte) 25));
                jj5Var2.setOnClickListener(this);
            }
            this.b.e(!this.F.isEmpty(), true);
            if (jj5Var == null) {
                z = true;
            }
            yi2 yi2Var = yz5Var.e;
            if (yi2Var != null) {
                yi2Var.a(z, true);
            }
        }
    }

    public final void g0() {
        ArrayList arrayList = this.F;
        try {
            StringBuilder sb = new StringBuilder();
            int i = 0;
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                yx2 contact = ((jj5) arrayList.get(i2)).getContact();
                if (sb.length() != 0) {
                    sb.append(';');
                }
                sb.append((String) contact.e.get(0));
                if (i2 == 0 && arrayList.size() == 1) {
                    i = contact.l;
                }
            }
            Intent intent = new Intent("android.intent.action.SENDTO", Uri.parse("smsto:" + sb.toString()));
            intent.putExtra("sms_body", by2.r(this.currentAccount).s(i));
            getParentActivity().startActivityForResult(intent, 500);
        } catch (Exception e) {
            cg4.g(e, true);
        }
        finishFragment();
    }

    @Override
    public final eg9 getListViewForSimpleGlass() {
        return this.h;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new izb(this.h, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (hzb) null, eyb.f7));
        arrayList.add(new izb(this.h, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (hzb) null, eyb.g7));
        arrayList.add(new izb(this.h, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (hzb) null, eyb.h7));
        arrayList.add(new izb(this.h, 4, new Class[]{yz5.class}, new String[]{"textView"}, (Drawable[]) null, (hzb) null, eyb.Ji));
        arrayList.add(new izb(this.h, 4, new Class[]{yz5.class}, new String[]{"checkBox"}, (Drawable[]) null, (hzb) null, eyb.c7));
        arrayList.add(new izb(this.h, 4, new Class[]{yz5.class}, new String[]{"checkBox"}, (Drawable[]) null, (hzb) null, eyb.e7));
        arrayList.add(new izb(this.h, 262148, new Class[]{yz5.class}, new String[]{"statusTextView"}, (Drawable[]) null, (hzb) null, eyb.h6));
        arrayList.add(new izb(this.f, 0, new Class[]{jj5.class}, (Paint) null, (Drawable[]) null, (hzb) null, eyb.Li));
        arrayList.add(new izb(this.f, 0, new Class[]{jj5.class}, (Paint) null, (Drawable[]) null, (hzb) null, eyb.Mi));
        return arrayList;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final void onClick(View view) {
        yz5 yz5Var;
        yx2 contact;
        jj5 jj5Var = (jj5) view;
        if (jj5Var.E) {
            this.G = null;
            this.f.a(jj5Var);
            this.b.e(!this.F.isEmpty(), true);
            int childCount = this.h.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = this.h.getChildAt(i);
                if ((childAt instanceof yz5) && (contact = (yz5Var = (yz5) childAt).getContact()) != null) {
                    boolean containsKey = this.E.containsKey(contact.b);
                    yi2 yi2Var = yz5Var.e;
                    if (yi2Var != null) {
                        yi2Var.a(containsKey, true);
                    }
                }
            }
            return;
        }
        jj5 jj5Var2 = this.G;
        if (jj5Var2 != null) {
            jj5Var2.a();
        }
        this.G = jj5Var;
        jj5Var.b();
    }

    @Override
    public final boolean onFragmentCreate() {
        sv7.f(this.currentAccount).b(this, sv7.O);
        sv7.f(this.currentAccount).b(this, sv7.N);
        e0();
        if (!glc.h(this.currentAccount).I) {
            by2.r(this.currentAccount).l();
            glc.h(this.currentAccount).I = true;
            glc.h(this.currentAccount).u(false);
        }
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        sv7.f(this.currentAccount).n(this, sv7.O);
        sv7.f(this.currentAccount).n(this, sv7.N);
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.H = i2;
        this.I = i4;
        c0();
        ry5 ry5Var = this.d;
        if (ry5Var != null) {
            ry5Var.setTranslationY(bm.M(4.0f) + a.getCurrentActionBarHeight() + this.H);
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
            eg9 eg9Var = this.h;
            if (eg9Var != null) {
                eg9Var.E1();
            }
            if (this.f != null) {
                for (int i = 0; i < this.f.getChildCount(); i++) {
                    View childAt = this.f.getChildAt(i);
                    if (childAt instanceof jj5) {
                        childAt.invalidate();
                    }
                }
            }
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }

    @Override
    public final void p(pdd pddVar) {
        int i = pddVar.a.f(8).d;
        this.J = i;
        wt4 wt4Var = this.b;
        if (wt4Var != null) {
            wt4Var.setTranslationY(-Math.max(this.I, i));
        }
    }

    @Override
    public final void u(int i, float f, float f2, rb4 rb4Var) {
        if (i == 3) {
            int paddingTop = this.h.getPaddingTop();
            this.d.invalidate();
            c0();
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
    public final void Q() {
    }

    @Override
    public final void x() {
    }

    @Override
    public final void E(float f, int i) {
    }
}

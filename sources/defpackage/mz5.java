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
public final class mz5 extends e implements ax7, View.OnClickListener, lc4, x2g {
    public final HashMap H;
    public final ArrayList I;
    public rj5 J;
    public int K;
    public int L;
    public int M;
    public final mc4 a;
    public ru4 b;
    public nva c;
    public kz5 d;
    public ScrollView e;
    public lz5 f;
    public ch9 h;
    public xb6 n;
    public scb r;
    public jz5 s;
    public ArrayList w;
    public int x;
    public boolean y;

    public mz5() {
        super(null);
        this.a = new mc4(3, this, i63.h, 350L, 0.0f);
        this.H = new HashMap();
        this.I = new ArrayList();
    }

    public static gva h0(mz5 mz5Var) {
        return mz5Var.simpleActionBar;
    }

    public static gva i0(mz5 mz5Var) {
        return mz5Var.simpleActionBar;
    }

    @Override
    public final void G(int i, float f, float f2, mc4 mc4Var) {
        if (i == 3) {
            int paddingTop = this.h.getPaddingTop();
            this.d.invalidate();
            j0();
            int paddingTop2 = this.h.getPaddingTop();
            if (paddingTop2 != paddingTop) {
                this.h.scrollBy(0, paddingTop - paddingTop2);
            }
        }
    }

    @Override
    public final View Z() {
        return this.fragmentView;
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(yle.N7));
        hashSet.add(Integer.valueOf(yle.Ki));
        hashSet.add(Integer.valueOf(yle.O7));
        hashSet.add(Integer.valueOf(yle.M7));
        hashSet.add(Integer.valueOf(yle.L7));
        hashSet.add(Integer.valueOf(yle.K7));
        hashSet.add(Integer.valueOf(yle.J7));
        hashSet.add(Integer.valueOf(yle.I7));
        hashSet.add(Integer.valueOf(yle.D7));
        hashSet.add(Integer.valueOf(yle.s6));
        hashSet.add(Integer.valueOf(yle.A6));
        hashSet.add(Integer.valueOf(yle.Ji));
        hashSet.add(Integer.valueOf(yle.X6));
        hashSet.add(Integer.valueOf(yle.c6));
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
        this.simpleActionBar.setTitle(fj6.M0(2131748793, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new gz5(this, (byte) 0));
        nva a = this.simpleActionBar.E().a(1, 2131232517);
        this.c = a;
        a.setContentDescription(fj6.M0(2131745365, null));
        nva nvaVar = this.c;
        nvaVar.O();
        nvaVar.H0 = new s30(this, (byte) 13);
        this.c.setSearchFieldHint(fj6.M0(2131745365, null));
        tx5 tx5Var = new tx5((byte) 1, context, this);
        this.fragmentView = tx5Var;
        ScrollView scrollView = new ScrollView(context);
        this.e = scrollView;
        scrollView.setVerticalScrollBarEnabled(false);
        this.e.setClipToPadding(false);
        lz5 lz5Var = new lz5(this, context);
        this.f = lz5Var;
        this.e.addView(lz5Var, euh.c(-2.0f, -1));
        this.d = new kz5(this, context);
        lp4 lp4Var = new lp4(context, null);
        lp4Var.setViewType(6);
        lp4Var.x = false;
        scb scbVar = new scb(context, lp4Var, 0, null);
        this.r = scbVar;
        scbVar.addView(lp4Var, 0);
        this.r.setAnimateLayoutChange(true);
        this.r.d.setText(fj6.M0(2131747759, null));
        this.r.e.setText("");
        this.r.e(jx2.r(this.currentAccount).y(), true);
        this.n = new xb6(1, false);
        this.s = new jz5(this, context);
        ch9 ch9Var = new ch9(context, null);
        this.h = ch9Var;
        ch9Var.z1();
        this.h.setSectionsDrawBackground(true);
        this.h.setEmptyView(this.r);
        this.h.setAdapter(this.s);
        this.h.setLayoutManager(this.n);
        this.h.setVerticalScrollBarEnabled(false);
        ch9 ch9Var2 = this.h;
        if (!fj6.a0) {
            i = 2;
        }
        ch9Var2.setVerticalScrollbarPosition(i);
        tx5Var.addView(this.h, euh.c(-1.0f, -1));
        tx5Var.addView(this.r);
        this.h.setOnItemClickListener(new el4(this, (byte) 8));
        this.h.setOnScrollListener(new fq2(this, (byte) 24));
        ff0 ff0Var = new ff0(false);
        ff0Var.l = (short) 180;
        ff0Var.invalidateSelf();
        ru4 ru4Var = new ru4(this.resourceProvider, context, false);
        this.b = ru4Var;
        ru4Var.c.setImageDrawable(ff0Var);
        this.b.e(false, false);
        this.b.setContentDescription(fj6.M0(2131747786, null));
        this.b.setOnClickListener(new t35(this, (byte) 16));
        jz5 jz5Var = this.s;
        if (jz5Var != null && !this.y) {
            int b = jz5Var.b();
            scb scbVar2 = this.r;
            if (b != 2) {
                i2 = 4;
            }
            scbVar2.setVisibility(i2);
        }
        tx5Var.addView(this.d, euh.d(-1, -2.0f, 48, 6.0f, 0.0f, 6.0f, 0.0f));
        tx5Var.addView(this.b, ru4.b());
        LaunchActivity launchActivity = LaunchActivity.N1;
        if (launchActivity != null) {
            launchActivity.j1.d.add(this);
        }
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        scb scbVar;
        if (i == ex7.O) {
            l0();
        } else if (i == ex7.N && (scbVar = this.r) != null) {
            scbVar.e(false, true);
        }
    }

    @Override
    public final ch9 getListViewForSimpleGlass() {
        return this.h;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new cne(this.h, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.f7));
        arrayList.add(new cne(this.h, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.g7));
        arrayList.add(new cne(this.h, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.h7));
        arrayList.add(new cne(this.h, 4, new Class[]{m06.class}, new String[]{"textView"}, (Drawable[]) null, (bne) null, yle.Ji));
        arrayList.add(new cne(this.h, 4, new Class[]{m06.class}, new String[]{"checkBox"}, (Drawable[]) null, (bne) null, yle.c7));
        arrayList.add(new cne(this.h, 4, new Class[]{m06.class}, new String[]{"checkBox"}, (Drawable[]) null, (bne) null, yle.e7));
        arrayList.add(new cne(this.h, 262148, new Class[]{m06.class}, new String[]{"statusTextView"}, (Drawable[]) null, (bne) null, yle.h6));
        arrayList.add(new cne(this.f, 0, new Class[]{rj5.class}, (Paint) null, (Drawable[]) null, (bne) null, yle.Li));
        arrayList.add(new cne(this.f, 0, new Class[]{rj5.class}, (Paint) null, (Drawable[]) null, (bne) null, yle.Mi));
        return arrayList;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0() {
        int i;
        if (this.h == null) {
            return;
        }
        float f = this.a.f;
        int currentActionBarHeight = a.getCurrentActionBarHeight();
        if (f > 0.0f) {
            i = nm.M(4.0f) + ((int) f);
        } else {
            i = 0;
        }
        di0.i(this.h, this.K, this.L, currentActionBarHeight + i, 0);
        this.r.setPadding(0, a.getCurrentActionBarHeight() + this.K, 0, this.L);
    }

    public final void k0() {
        this.y = false;
        jz5 jz5Var = this.s;
        if (jz5Var.h) {
            jz5Var.h = false;
            jz5Var.f();
        }
        this.s.E(null);
        this.h.setFastScrollVisible(true);
        this.h.setVerticalScrollBarEnabled(false);
        this.r.e(false, true);
        this.r.setStickerType(0);
        this.r.d.setText(fj6.M0(2131747759, null));
        this.r.e.setText("");
    }

    public final void l0() {
        ArrayList arrayList = new ArrayList(jx2.r(this.currentAccount).e0);
        this.w = arrayList;
        Collections.sort(arrayList, new b23((byte) 28));
        scb scbVar = this.r;
        if (scbVar != null) {
            scbVar.e(false, true);
        }
        jz5 jz5Var = this.s;
        if (jz5Var != null) {
            jz5Var.f();
        }
    }

    public final void m0(int i, View view) {
        m06 m06Var;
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
                ug4.g(e, true);
            }
        } else if ((view instanceof m06) && (contact = (m06Var = (m06) view).getContact()) != null) {
            rj5 rj5Var = (rj5) this.H.get(contact.b);
            if (rj5Var != null) {
                this.f.a(rj5Var);
            } else {
                rj5 rj5Var2 = new rj5(getParentActivity(), null, contact, true, this.resourceProvider);
                lz5 lz5Var = this.f;
                ArrayList arrayList = lz5Var.c;
                mz5 mz5Var = lz5Var.f;
                mz5Var.I.add(rj5Var2);
                mz5Var.H.put(rj5Var2.getKey(), rj5Var2);
                AnimatorSet animatorSet = lz5Var.a;
                if (animatorSet != null) {
                    animatorSet.setupEndValues();
                    lz5Var.a.cancel();
                }
                lz5Var.b = false;
                AnimatorSet animatorSet2 = new AnimatorSet();
                lz5Var.a = animatorSet2;
                animatorSet2.addListener(new ui4(lz5Var, (byte) 16));
                lz5Var.a.setInterpolator(i63.h);
                lz5Var.a.setDuration(320L);
                arrayList.clear();
                arrayList.add(ObjectAnimator.ofFloat(rj5Var2, View.SCALE_X, 0.75f, 1.0f));
                arrayList.add(ObjectAnimator.ofFloat(rj5Var2, View.SCALE_Y, 0.75f, 1.0f));
                arrayList.add(ObjectAnimator.ofFloat(rj5Var2, View.ALPHA, 0.0f, 1.0f));
                lz5Var.addView(rj5Var2);
                mz5Var.e.post(new yy5(lz5Var, (byte) 3));
                rj5Var2.setOnClickListener(this);
            }
            this.b.e(!this.I.isEmpty(), true);
            if (rj5Var == null) {
                z = true;
            }
            ki2 ki2Var = m06Var.e;
            if (ki2Var != null) {
                ki2Var.a(z, true);
            }
        }
    }

    public final void n0() {
        ArrayList arrayList = this.I;
        try {
            StringBuilder sb = new StringBuilder();
            int i = 0;
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                gx2 contact = ((rj5) arrayList.get(i2)).getContact();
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
            ug4.g(e, true);
        }
        finishFragment();
    }

    @Override
    public final void onClick(View view) {
        m06 m06Var;
        gx2 contact;
        rj5 rj5Var = (rj5) view;
        if (rj5Var.H) {
            this.J = null;
            this.f.a(rj5Var);
            this.b.e(!this.I.isEmpty(), true);
            int childCount = this.h.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = this.h.getChildAt(i);
                if ((childAt instanceof m06) && (contact = (m06Var = (m06) childAt).getContact()) != null) {
                    boolean containsKey = this.H.containsKey(contact.b);
                    ki2 ki2Var = m06Var.e;
                    if (ki2Var != null) {
                        ki2Var.a(containsKey, true);
                    }
                }
            }
            return;
        }
        rj5 rj5Var2 = this.J;
        if (rj5Var2 != null) {
            rj5Var2.a();
        }
        this.J = rj5Var;
        rj5Var.b();
    }

    @Override
    public final boolean onFragmentCreate() {
        ex7.f(this.currentAccount).b(this, ex7.O);
        ex7.f(this.currentAccount).b(this, ex7.N);
        l0();
        if (!t9f.h(this.currentAccount).L) {
            jx2.r(this.currentAccount).l();
            t9f.h(this.currentAccount).L = true;
            t9f.h(this.currentAccount).u(false);
        }
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        ex7.f(this.currentAccount).n(this, ex7.O);
        ex7.f(this.currentAccount).n(this, ex7.N);
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.K = i2;
        this.L = i4;
        j0();
        kz5 kz5Var = this.d;
        if (kz5Var != null) {
            kz5Var.setTranslationY(nm.M(4.0f) + a.getCurrentActionBarHeight() + this.K);
        }
        ru4 ru4Var = this.b;
        if (ru4Var != null) {
            ru4Var.setTranslationY(-Math.max(this.L, this.M));
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            ch9 ch9Var = this.h;
            if (ch9Var != null) {
                ch9Var.F1();
            }
            if (this.f != null) {
                for (int i = 0; i < this.f.getChildCount(); i++) {
                    View childAt = this.f.getChildAt(i);
                    if (childAt instanceof rj5) {
                        childAt.invalidate();
                    }
                }
            }
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    @Override
    public final void r(b4g b4gVar) {
        int i = b4gVar.a.f(8).d;
        this.M = i;
        ru4 ru4Var = this.b;
        if (ru4Var != null) {
            ru4Var.setTranslationY(-Math.max(this.L, i));
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }

    @Override
    public final void X() {
    }

    @Override
    public final void z() {
    }

    @Override
    public final void V(float f, int i) {
    }
}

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
public final class kz5 extends e implements uv7, View.OnClickListener, kc4, dzf {
    public final HashMap H;
    public final ArrayList I;
    public pj5 J;
    public int K;
    public int L;
    public int M;
    public final lc4 a;
    public qu4 b;
    public tta c;
    public iz5 d;
    public ScrollView e;
    public jz5 f;
    public kf9 h;
    public tb6 n;
    public zab r;
    public hz5 s;
    public ArrayList w;
    public int x;
    public boolean y;

    public kz5() {
        super(null);
        this.a = new lc4(3, this, h63.h, 350L, 0.0f);
        this.H = new HashMap();
        this.I = new ArrayList();
    }

    public static mta h0(kz5 kz5Var) {
        return kz5Var.simpleActionBar;
    }

    public static mta i0(kz5 kz5Var) {
        return kz5Var.simpleActionBar;
    }

    @Override
    public final void G(int i, float f, float f2, lc4 lc4Var) {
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
    public final View Y() {
        return this.fragmentView;
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(aje.N7));
        hashSet.add(Integer.valueOf(aje.Ki));
        hashSet.add(Integer.valueOf(aje.O7));
        hashSet.add(Integer.valueOf(aje.M7));
        hashSet.add(Integer.valueOf(aje.L7));
        hashSet.add(Integer.valueOf(aje.K7));
        hashSet.add(Integer.valueOf(aje.J7));
        hashSet.add(Integer.valueOf(aje.I7));
        hashSet.add(Integer.valueOf(aje.D7));
        hashSet.add(Integer.valueOf(aje.s6));
        hashSet.add(Integer.valueOf(aje.A6));
        hashSet.add(Integer.valueOf(aje.Ji));
        hashSet.add(Integer.valueOf(aje.X6));
        hashSet.add(Integer.valueOf(aje.c6));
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
        this.simpleActionBar.setTitle(ki6.M0(2131748793, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new fz5(this, (byte) 0));
        tta a = this.simpleActionBar.E().a(1, 2131232517);
        this.c = a;
        a.setContentDescription(ki6.M0(2131745398, null));
        tta ttaVar = this.c;
        ttaVar.N();
        ttaVar.H0 = new s30(this, (byte) 13);
        this.c.setSearchFieldHint(ki6.M0(2131745398, null));
        sx5 sx5Var = new sx5((byte) 1, context, this);
        this.fragmentView = sx5Var;
        ScrollView scrollView = new ScrollView(context);
        this.e = scrollView;
        scrollView.setVerticalScrollBarEnabled(false);
        this.e.setClipToPadding(false);
        jz5 jz5Var = new jz5(this, context);
        this.f = jz5Var;
        this.e.addView(jz5Var, nqh.c(-2.0f, -1));
        this.d = new iz5(this, context);
        kp4 kp4Var = new kp4(context, null);
        kp4Var.setViewType(6);
        kp4Var.x = false;
        zab zabVar = new zab(context, kp4Var, 0, null);
        this.r = zabVar;
        zabVar.addView(kp4Var, 0);
        this.r.setAnimateLayoutChange(true);
        this.r.d.setText(ki6.M0(2131747792, null));
        this.r.e.setText("");
        this.r.e(hx2.r(this.currentAccount).y(), true);
        this.n = new tb6(1, false);
        this.s = new hz5(this, context);
        kf9 kf9Var = new kf9(context, null);
        this.h = kf9Var;
        kf9Var.z1();
        this.h.setSectionsDrawBackground(true);
        this.h.setEmptyView(this.r);
        this.h.setAdapter(this.s);
        this.h.setLayoutManager(this.n);
        this.h.setVerticalScrollBarEnabled(false);
        kf9 kf9Var2 = this.h;
        if (!ki6.a0) {
            i = 2;
        }
        kf9Var2.setVerticalScrollbarPosition(i);
        sx5Var.addView(this.h, nqh.c(-1.0f, -1));
        sx5Var.addView(this.r);
        this.h.setOnItemClickListener(new dl4(this, (byte) 8));
        this.h.setOnScrollListener(new eq2(this, (byte) 24));
        ff0 ff0Var = new ff0(false);
        ff0Var.l = (short) 180;
        ff0Var.invalidateSelf();
        qu4 qu4Var = new qu4(this.resourceProvider, context, false);
        this.b = qu4Var;
        qu4Var.c.setImageDrawable(ff0Var);
        this.b.e(false, false);
        this.b.setContentDescription(ki6.M0(2131747819, null));
        this.b.setOnClickListener(new s35(this, (byte) 16));
        hz5 hz5Var = this.s;
        if (hz5Var != null && !this.y) {
            int b = hz5Var.b();
            zab zabVar2 = this.r;
            if (b != 2) {
                i2 = 4;
            }
            zabVar2.setVisibility(i2);
        }
        sx5Var.addView(this.d, nqh.d(-1, -2.0f, 48, 6.0f, 0.0f, 6.0f, 0.0f));
        sx5Var.addView(this.b, qu4.b());
        LaunchActivity launchActivity = LaunchActivity.N1;
        if (launchActivity != null) {
            launchActivity.j1.d.add(this);
        }
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        zab zabVar;
        if (i == yv7.O) {
            l0();
        } else if (i == yv7.N && (zabVar = this.r) != null) {
            zabVar.e(false, true);
        }
    }

    @Override
    public final kf9 getListViewForSimpleGlass() {
        return this.h;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new eke(this.h, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.f7));
        arrayList.add(new eke(this.h, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.g7));
        arrayList.add(new eke(this.h, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.h7));
        arrayList.add(new eke(this.h, 4, new Class[]{l06.class}, new String[]{"textView"}, (Drawable[]) null, (dke) null, aje.Ji));
        arrayList.add(new eke(this.h, 4, new Class[]{l06.class}, new String[]{"checkBox"}, (Drawable[]) null, (dke) null, aje.c7));
        arrayList.add(new eke(this.h, 4, new Class[]{l06.class}, new String[]{"checkBox"}, (Drawable[]) null, (dke) null, aje.e7));
        arrayList.add(new eke(this.h, 262148, new Class[]{l06.class}, new String[]{"statusTextView"}, (Drawable[]) null, (dke) null, aje.h6));
        arrayList.add(new eke(this.f, 0, new Class[]{pj5.class}, (Paint) null, (Drawable[]) null, (dke) null, aje.Li));
        arrayList.add(new eke(this.f, 0, new Class[]{pj5.class}, (Paint) null, (Drawable[]) null, (dke) null, aje.Mi));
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
        hz5 hz5Var = this.s;
        if (hz5Var.h) {
            hz5Var.h = false;
            hz5Var.f();
        }
        this.s.E(null);
        this.h.setFastScrollVisible(true);
        this.h.setVerticalScrollBarEnabled(false);
        this.r.e(false, true);
        this.r.setStickerType(0);
        this.r.d.setText(ki6.M0(2131747792, null));
        this.r.e.setText("");
    }

    public final void l0() {
        ArrayList arrayList = new ArrayList(hx2.r(this.currentAccount).e0);
        this.w = arrayList;
        Collections.sort(arrayList, new a23((byte) 28));
        zab zabVar = this.r;
        if (zabVar != null) {
            zabVar.e(false, true);
        }
        hz5 hz5Var = this.s;
        if (hz5Var != null) {
            hz5Var.f();
        }
    }

    public final void m0(int i, View view) {
        l06 l06Var;
        ex2 contact;
        boolean z = false;
        if (i == 0 && !this.y) {
            try {
                Intent intent = new Intent("android.intent.action.SEND");
                intent.setType("text/plain");
                String s = hx2.r(this.currentAccount).s(0);
                intent.putExtra("android.intent.extra.TEXT", s);
                getParentActivity().startActivityForResult(Intent.createChooser(intent, s), 500);
            } catch (Exception e) {
                tg4.g(e, true);
            }
        } else if ((view instanceof l06) && (contact = (l06Var = (l06) view).getContact()) != null) {
            pj5 pj5Var = (pj5) this.H.get(contact.b);
            if (pj5Var != null) {
                this.f.a(pj5Var);
            } else {
                pj5 pj5Var2 = new pj5(getParentActivity(), null, contact, true, this.resourceProvider);
                jz5 jz5Var = this.f;
                ArrayList arrayList = jz5Var.c;
                kz5 kz5Var = jz5Var.f;
                kz5Var.I.add(pj5Var2);
                kz5Var.H.put(pj5Var2.getKey(), pj5Var2);
                AnimatorSet animatorSet = jz5Var.a;
                if (animatorSet != null) {
                    animatorSet.setupEndValues();
                    jz5Var.a.cancel();
                }
                jz5Var.b = false;
                AnimatorSet animatorSet2 = new AnimatorSet();
                jz5Var.a = animatorSet2;
                animatorSet2.addListener(new ti4(jz5Var, (byte) 16));
                jz5Var.a.setInterpolator(h63.h);
                jz5Var.a.setDuration(320L);
                arrayList.clear();
                arrayList.add(ObjectAnimator.ofFloat(pj5Var2, View.SCALE_X, 0.75f, 1.0f));
                arrayList.add(ObjectAnimator.ofFloat(pj5Var2, View.SCALE_Y, 0.75f, 1.0f));
                arrayList.add(ObjectAnimator.ofFloat(pj5Var2, View.ALPHA, 0.0f, 1.0f));
                jz5Var.addView(pj5Var2);
                kz5Var.e.post(new xy5(jz5Var, (byte) 3));
                pj5Var2.setOnClickListener(this);
            }
            this.b.e(!this.I.isEmpty(), true);
            if (pj5Var == null) {
                z = true;
            }
            ji2 ji2Var = l06Var.e;
            if (ji2Var != null) {
                ji2Var.a(z, true);
            }
        }
    }

    public final void n0() {
        ArrayList arrayList = this.I;
        try {
            StringBuilder sb = new StringBuilder();
            int i = 0;
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                ex2 contact = ((pj5) arrayList.get(i2)).getContact();
                if (sb.length() != 0) {
                    sb.append(';');
                }
                sb.append((String) contact.e.get(0));
                if (i2 == 0 && arrayList.size() == 1) {
                    i = contact.l;
                }
            }
            Intent intent = new Intent("android.intent.action.SENDTO", Uri.parse("smsto:" + sb.toString()));
            intent.putExtra("sms_body", hx2.r(this.currentAccount).s(i));
            getParentActivity().startActivityForResult(intent, 500);
        } catch (Exception e) {
            tg4.g(e, true);
        }
        finishFragment();
    }

    @Override
    public final void onClick(View view) {
        l06 l06Var;
        ex2 contact;
        pj5 pj5Var = (pj5) view;
        if (pj5Var.H) {
            this.J = null;
            this.f.a(pj5Var);
            this.b.e(!this.I.isEmpty(), true);
            int childCount = this.h.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = this.h.getChildAt(i);
                if ((childAt instanceof l06) && (contact = (l06Var = (l06) childAt).getContact()) != null) {
                    boolean containsKey = this.H.containsKey(contact.b);
                    ji2 ji2Var = l06Var.e;
                    if (ji2Var != null) {
                        ji2Var.a(containsKey, true);
                    }
                }
            }
            return;
        }
        pj5 pj5Var2 = this.J;
        if (pj5Var2 != null) {
            pj5Var2.a();
        }
        this.J = pj5Var;
        pj5Var.b();
    }

    @Override
    public final boolean onFragmentCreate() {
        yv7.f(this.currentAccount).b(this, yv7.O);
        yv7.f(this.currentAccount).b(this, yv7.N);
        l0();
        if (!b6f.h(this.currentAccount).L) {
            hx2.r(this.currentAccount).l();
            b6f.h(this.currentAccount).L = true;
            b6f.h(this.currentAccount).u(false);
        }
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        yv7.f(this.currentAccount).n(this, yv7.O);
        yv7.f(this.currentAccount).n(this, yv7.N);
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.K = i2;
        this.L = i4;
        j0();
        iz5 iz5Var = this.d;
        if (iz5Var != null) {
            iz5Var.setTranslationY(nm.M(4.0f) + a.getCurrentActionBarHeight() + this.K);
        }
        qu4 qu4Var = this.b;
        if (qu4Var != null) {
            qu4Var.setTranslationY(-Math.max(this.L, this.M));
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            kf9 kf9Var = this.h;
            if (kf9Var != null) {
                kf9Var.F1();
            }
            if (this.f != null) {
                for (int i = 0; i < this.f.getChildCount(); i++) {
                    View childAt = this.f.getChildAt(i);
                    if (childAt instanceof pj5) {
                        childAt.invalidate();
                    }
                }
            }
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    @Override
    public final void r(g0g g0gVar) {
        int i = g0gVar.a.f(8).d;
        this.M = i;
        qu4 qu4Var = this.b;
        if (qu4Var != null) {
            qu4Var.setTranslationY(-Math.max(this.L, i));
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
    public final void z() {
    }

    @Override
    public final void a0(float f, int i) {
    }
}

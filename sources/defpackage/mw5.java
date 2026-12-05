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
public final class mw5 extends e implements nt7, View.OnClickListener, sa4, q9d {
    public final HashMap E;
    public final ArrayList F;
    public ch5 G;
    public int H;
    public int I;
    public int J;
    public final ta4 a;
    public at4 b;
    public usa c;
    public kw5 d;
    public ScrollView e;
    public lw5 f;
    public td9 h;
    public g96 n;
    public gab r;
    public jw5 s;
    public ArrayList w;
    public int x;
    public boolean y;

    public mw5() {
        super(null);
        this.a = new ta4(3, this, j63.h, 350L, 0.0f);
        this.E = new HashMap();
        this.F = new ArrayList();
    }

    public static nsa Z(mw5 mw5Var) {
        return mw5Var.simpleActionBar;
    }

    public static nsa a0(mw5 mw5Var) {
        return mw5Var.simpleActionBar;
    }

    @Override
    public final void A(int i, float f, float f2, ta4 ta4Var) {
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
        hashSet.add(Integer.valueOf(lvb.T7));
        hashSet.add(Integer.valueOf(lvb.Si));
        hashSet.add(Integer.valueOf(lvb.U7));
        hashSet.add(Integer.valueOf(lvb.S7));
        hashSet.add(Integer.valueOf(lvb.R7));
        hashSet.add(Integer.valueOf(lvb.Q7));
        hashSet.add(Integer.valueOf(lvb.P7));
        hashSet.add(Integer.valueOf(lvb.O7));
        hashSet.add(Integer.valueOf(lvb.J7));
        hashSet.add(Integer.valueOf(lvb.y6));
        hashSet.add(Integer.valueOf(lvb.G6));
        hashSet.add(Integer.valueOf(lvb.Ri));
        hashSet.add(Integer.valueOf(lvb.d7));
        hashSet.add(Integer.valueOf(lvb.i6));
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
        jw5 jw5Var = this.s;
        if (jw5Var.h) {
            jw5Var.h = false;
            jw5Var.f();
        }
        this.s.E(null);
        this.h.setFastScrollVisible(true);
        this.h.setVerticalScrollBarEnabled(false);
        this.r.e(false, true);
        this.r.setStickerType(0);
        this.r.d.setText(ag6.M0(2131747901, null));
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
        this.simpleActionBar.setTitle(ag6.M0(2131748897, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new hw5(this, (byte) 0));
        usa a = this.simpleActionBar.D().a(1, 2131232510);
        this.c = a;
        a.setContentDescription(ag6.M0(2131745508, null));
        usa usaVar = this.c;
        usaVar.N();
        usaVar.E0 = new p20(this, (byte) 13);
        this.c.setSearchFieldHint(ag6.M0(2131745508, null));
        hd hdVar = new hd((byte) 28, context, this);
        this.fragmentView = hdVar;
        ScrollView scrollView = new ScrollView(context);
        this.e = scrollView;
        scrollView.setVerticalScrollBarEnabled(false);
        this.e.setClipToPadding(false);
        lw5 lw5Var = new lw5(this, context);
        this.f = lw5Var;
        this.e.addView(lw5Var, j0f.c(-2.0f, -1));
        this.d = new kw5(this, context);
        vn4 vn4Var = new vn4(context, null);
        vn4Var.setViewType(6);
        vn4Var.x = false;
        gab gabVar = new gab(context, vn4Var, 0, null);
        this.r = gabVar;
        gabVar.addView(vn4Var, 0);
        this.r.setAnimateLayoutChange(true);
        this.r.d.setText(ag6.M0(2131747901, null));
        this.r.e.setText("");
        this.r.e(ix2.r(this.currentAccount).y(), true);
        this.n = new g96(1, false);
        this.s = new jw5(this, context);
        td9 td9Var = new td9(context, null);
        this.h = td9Var;
        td9Var.x1();
        this.h.setSectionsDrawBackground(true);
        this.h.setEmptyView(this.r);
        this.h.setAdapter(this.s);
        this.h.setLayoutManager(this.n);
        this.h.setVerticalScrollBarEnabled(false);
        td9 td9Var2 = this.h;
        if (!ag6.a0) {
            i = 2;
        }
        td9Var2.setVerticalScrollbarPosition(i);
        hdVar.addView(this.h, j0f.c(-1.0f, -1));
        hdVar.addView(this.r);
        this.h.setOnItemClickListener(new fk4(this, (byte) 6));
        this.h.setOnScrollListener(new hq2(this, (byte) 22));
        ee0 ee0Var = new ee0(false);
        ee0Var.l = (short) 180;
        ee0Var.invalidateSelf();
        at4 at4Var = new at4(this.resourceProvider, context, false);
        this.b = at4Var;
        at4Var.c.setImageDrawable(ee0Var);
        this.b.e(false, false);
        this.b.setContentDescription(ag6.M0(2131747928, null));
        this.b.setOnClickListener(new ve5(this, (byte) 10));
        jw5 jw5Var = this.s;
        if (jw5Var != null && !this.y) {
            int b = jw5Var.b();
            gab gabVar2 = this.r;
            if (b != 2) {
                i2 = 4;
            }
            gabVar2.setVisibility(i2);
        }
        hdVar.addView(this.d, j0f.d(-1, -2.0f, 48, 6.0f, 0.0f, 6.0f, 0.0f));
        hdVar.addView(this.b, at4.b());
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
        gab gabVar = this.r;
        if (gabVar != null) {
            gabVar.e(false, true);
        }
        jw5 jw5Var = this.s;
        if (jw5Var != null) {
            jw5Var.f();
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        gab gabVar;
        if (i == rt7.O) {
            d0();
        } else if (i == rt7.N && (gabVar = this.r) != null) {
            gabVar.e(false, true);
        }
    }

    public final void e0(int i, View view) {
        rx5 rx5Var;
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
                ef4.g(e, true);
            }
        } else if ((view instanceof rx5) && (contact = (rx5Var = (rx5) view).getContact()) != null) {
            ch5 ch5Var = (ch5) this.E.get(contact.b);
            if (ch5Var != null) {
                this.f.a(ch5Var);
            } else {
                ch5 ch5Var2 = new ch5(getParentActivity(), null, contact, true, this.resourceProvider);
                lw5 lw5Var = this.f;
                ArrayList arrayList = lw5Var.c;
                mw5 mw5Var = lw5Var.f;
                mw5Var.F.add(ch5Var2);
                mw5Var.E.put(ch5Var2.getKey(), ch5Var2);
                AnimatorSet animatorSet = lw5Var.a;
                if (animatorSet != null) {
                    animatorSet.setupEndValues();
                    lw5Var.a.cancel();
                }
                lw5Var.b = false;
                AnimatorSet animatorSet2 = new AnimatorSet();
                lw5Var.a = animatorSet2;
                animatorSet2.addListener(new sw4(lw5Var, (byte) 10));
                lw5Var.a.setInterpolator(j63.h);
                lw5Var.a.setDuration(320L);
                arrayList.clear();
                arrayList.add(ObjectAnimator.ofFloat(ch5Var2, View.SCALE_X, 0.75f, 1.0f));
                arrayList.add(ObjectAnimator.ofFloat(ch5Var2, View.SCALE_Y, 0.75f, 1.0f));
                arrayList.add(ObjectAnimator.ofFloat(ch5Var2, View.ALPHA, 0.0f, 1.0f));
                lw5Var.addView(ch5Var2);
                mw5Var.e.post(new xc5(lw5Var, (byte) 22));
                ch5Var2.setOnClickListener(this);
            }
            this.b.e(!this.F.isEmpty(), true);
            if (ch5Var == null) {
                z = true;
            }
            di2 di2Var = rx5Var.e;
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
                fx2 contact = ((ch5) arrayList.get(i2)).getContact();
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
            ef4.g(e, true);
        }
        finishFragment();
    }

    @Override
    public final td9 getListViewForSimpleGlass() {
        return this.h;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new lwb(this.h, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.l7));
        arrayList.add(new lwb(this.h, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.m7));
        arrayList.add(new lwb(this.h, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.n7));
        arrayList.add(new lwb(this.h, 4, new Class[]{rx5.class}, new String[]{"textView"}, (Drawable[]) null, (kwb) null, lvb.Ri));
        arrayList.add(new lwb(this.h, 4, new Class[]{rx5.class}, new String[]{"checkBox"}, (Drawable[]) null, (kwb) null, lvb.i7));
        arrayList.add(new lwb(this.h, 4, new Class[]{rx5.class}, new String[]{"checkBox"}, (Drawable[]) null, (kwb) null, lvb.k7));
        arrayList.add(new lwb(this.h, 262148, new Class[]{rx5.class}, new String[]{"statusTextView"}, (Drawable[]) null, (kwb) null, lvb.n6));
        arrayList.add(new lwb(this.f, 0, new Class[]{ch5.class}, (Paint) null, (Drawable[]) null, (kwb) null, lvb.Ti));
        arrayList.add(new lwb(this.f, 0, new Class[]{ch5.class}, (Paint) null, (Drawable[]) null, (kwb) null, lvb.Ui));
        return arrayList;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final void onClick(View view) {
        rx5 rx5Var;
        fx2 contact;
        ch5 ch5Var = (ch5) view;
        if (ch5Var.E) {
            this.G = null;
            this.f.a(ch5Var);
            this.b.e(!this.F.isEmpty(), true);
            int childCount = this.h.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = this.h.getChildAt(i);
                if ((childAt instanceof rx5) && (contact = (rx5Var = (rx5) childAt).getContact()) != null) {
                    boolean containsKey = this.E.containsKey(contact.b);
                    di2 di2Var = rx5Var.e;
                    if (di2Var != null) {
                        di2Var.a(containsKey, true);
                    }
                }
            }
            return;
        }
        ch5 ch5Var2 = this.G;
        if (ch5Var2 != null) {
            ch5Var2.a();
        }
        this.G = ch5Var;
        ch5Var.b();
    }

    @Override
    public final boolean onFragmentCreate() {
        rt7.f(this.currentAccount).b(this, rt7.O);
        rt7.f(this.currentAccount).b(this, rt7.N);
        d0();
        if (!nic.h(this.currentAccount).I) {
            ix2.r(this.currentAccount).l();
            nic.h(this.currentAccount).I = true;
            nic.h(this.currentAccount).u(false);
        }
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        rt7.f(this.currentAccount).n(this, rt7.O);
        rt7.f(this.currentAccount).n(this, rt7.N);
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.H = i2;
        this.I = i4;
        b0();
        kw5 kw5Var = this.d;
        if (kw5Var != null) {
            kw5Var.setTranslationY(pl.M(4.0f) + a.getCurrentActionBarHeight() + this.H);
        }
        at4 at4Var = this.b;
        if (at4Var != null) {
            at4Var.setTranslationY(-Math.max(this.I, this.J));
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            td9 td9Var = this.h;
            if (td9Var != null) {
                td9Var.D1();
            }
            if (this.f != null) {
                for (int i = 0; i < this.f.getChildCount(); i++) {
                    View childAt = this.f.getChildAt(i);
                    if (childAt instanceof ch5) {
                        childAt.invalidate();
                    }
                }
            }
        } catch (Exception e) {
            ef4.g(e, true);
        }
    }

    @Override
    public final void p(tad tadVar) {
        int i = tadVar.a.f(8).d;
        this.J = i;
        at4 at4Var = this.b;
        if (at4Var != null) {
            at4Var.setTranslationY(-Math.max(this.I, i));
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
    public final void J(float f, int i) {
    }
}

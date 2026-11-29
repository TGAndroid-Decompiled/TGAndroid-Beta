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
public final class cu5 extends e implements kp7, View.OnClickListener, v94, q4d {
    public final HashMap E;
    public final ArrayList F;
    public te5 G;
    public int H;
    public int I;
    public int J;
    public final w94 a;
    public br4 b;
    public moa c;
    public au5 d;
    public ScrollView e;
    public bu5 f;
    public u99 h;
    public v66 n;
    public v5b r;
    public zt5 s;
    public ArrayList w;
    public int x;
    public boolean y;

    public cu5() {
        super(null);
        this.a = new w94(3, this, r53.h, 350L, 0.0f);
        this.E = new HashMap();
        this.F = new ArrayList();
    }

    public static eoa Z(cu5 cu5Var) {
        return cu5Var.simpleActionBar;
    }

    public static eoa a0(cu5 cu5Var) {
        return cu5Var.simpleActionBar;
    }

    @Override
    public final void B(int i, float f, float f2, w94 w94Var) {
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
    public final View R() {
        return this.fragmentView;
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(brb.T7));
        hashSet.add(Integer.valueOf(brb.Si));
        hashSet.add(Integer.valueOf(brb.U7));
        hashSet.add(Integer.valueOf(brb.S7));
        hashSet.add(Integer.valueOf(brb.R7));
        hashSet.add(Integer.valueOf(brb.Q7));
        hashSet.add(Integer.valueOf(brb.P7));
        hashSet.add(Integer.valueOf(brb.O7));
        hashSet.add(Integer.valueOf(brb.J7));
        hashSet.add(Integer.valueOf(brb.y6));
        hashSet.add(Integer.valueOf(brb.G6));
        hashSet.add(Integer.valueOf(brb.Ri));
        hashSet.add(Integer.valueOf(brb.d7));
        hashSet.add(Integer.valueOf(brb.i6));
    }

    public final void b0() {
        int i;
        if (this.h == null) {
            return;
        }
        float f = this.a.f;
        int currentActionBarHeight = a.getCurrentActionBarHeight();
        if (f > 0.0f) {
            i = hm.L(4.0f) + ((int) f);
        } else {
            i = 0;
        }
        fh0.g(this.h, this.H, this.I, currentActionBarHeight + i, 0);
        this.r.setPadding(0, a.getCurrentActionBarHeight() + this.H, 0, this.I);
    }

    public final void c0() {
        this.y = false;
        zt5 zt5Var = this.s;
        if (zt5Var.h) {
            zt5Var.h = false;
            zt5Var.f();
        }
        this.s.E(null);
        this.h.setFastScrollVisible(true);
        this.h.setVerticalScrollBarEnabled(false);
        this.r.e(false, true);
        this.r.setStickerType(0);
        this.r.d.setText(nd6.M0(2131747922, null));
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
        this.simpleActionBar.setBackButtonImage(2131231244);
        this.simpleActionBar.setTitle(nd6.M0(2131748873, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new tn5(this, (byte) 1));
        moa a = this.simpleActionBar.v().a(1, 2131232503);
        this.c = a;
        a.setContentDescription(nd6.M0(2131745532, null));
        moa moaVar = this.c;
        moaVar.N();
        moaVar.C0 = new q20(this, (byte) 13);
        this.c.setSearchFieldHint(nd6.M0(2131745532, null));
        zd zdVar = new zd((byte) 28, context, this);
        this.fragmentView = zdVar;
        ScrollView scrollView = new ScrollView(context);
        this.e = scrollView;
        scrollView.setVerticalScrollBarEnabled(false);
        this.e.setClipToPadding(false);
        bu5 bu5Var = new bu5(this, context);
        this.f = bu5Var;
        this.e.addView(bu5Var, dve.c(-2.0f, -1));
        this.d = new au5(this, context);
        xl4 xl4Var = new xl4(context, null);
        xl4Var.setViewType(6);
        xl4Var.x = false;
        v5b v5bVar = new v5b(context, xl4Var, 0, null);
        this.r = v5bVar;
        v5bVar.addView(xl4Var, 0);
        this.r.setAnimateLayoutChange(true);
        this.r.d.setText(nd6.M0(2131747922, null));
        this.r.e.setText("");
        this.r.e(rw2.r(this.currentAccount).y(), true);
        this.n = new v66(1, false);
        this.s = new zt5(this, context);
        u99 u99Var = new u99(context, null);
        this.h = u99Var;
        u99Var.t1();
        this.h.setSectionsDrawBackground(true);
        this.h.setEmptyView(this.r);
        this.h.setAdapter(this.s);
        this.h.setLayoutManager(this.n);
        this.h.setVerticalScrollBarEnabled(false);
        u99 u99Var2 = this.h;
        if (!nd6.a0) {
            i = 2;
        }
        u99Var2.setVerticalScrollbarPosition(i);
        zdVar.addView(this.h, dve.c(-1.0f, -1));
        zdVar.addView(this.r);
        this.h.setOnItemClickListener(new mh4(this, (byte) 7));
        this.h.setOnScrollListener(new wp2(this, (byte) 22));
        ge0 ge0Var = new ge0(false);
        ge0Var.l = (short) 180;
        ge0Var.invalidateSelf();
        br4 br4Var = new br4(this.resourceProvider, context, false);
        this.b = br4Var;
        br4Var.c.setImageDrawable(ge0Var);
        this.b.e(false, false);
        this.b.setContentDescription(nd6.M0(2131747949, null));
        this.b.setOnClickListener(new fc5(this, (byte) 11));
        zt5 zt5Var = this.s;
        if (zt5Var != null && !this.y) {
            int b = zt5Var.b();
            v5b v5bVar2 = this.r;
            if (b != 2) {
                i2 = 4;
            }
            v5bVar2.setVisibility(i2);
        }
        zdVar.addView(this.d, dve.d(-1, -2.0f, 48, 6.0f, 0.0f, 6.0f, 0.0f));
        zdVar.addView(this.b, br4.b());
        LaunchActivity launchActivity = LaunchActivity.H1;
        if (launchActivity != null) {
            launchActivity.g1.d.add(this);
        }
        return this.fragmentView;
    }

    public final void d0() {
        ArrayList arrayList = new ArrayList(rw2.r(this.currentAccount).b0);
        this.w = arrayList;
        Collections.sort(arrayList, new k13((byte) 26));
        v5b v5bVar = this.r;
        if (v5bVar != null) {
            v5bVar.e(false, true);
        }
        zt5 zt5Var = this.s;
        if (zt5Var != null) {
            zt5Var.f();
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        v5b v5bVar;
        if (i == op7.O) {
            d0();
        } else if (i == op7.N && (v5bVar = this.r) != null) {
            v5bVar.e(false, true);
        }
    }

    public final void e0(int i, View view) {
        hv5 hv5Var;
        ow2 contact;
        boolean z = false;
        if (i == 0 && !this.y) {
            try {
                Intent intent = new Intent("android.intent.action.SEND");
                intent.setType("text/plain");
                String s = rw2.r(this.currentAccount).s(0);
                intent.putExtra("android.intent.extra.TEXT", s);
                getParentActivity().startActivityForResult(Intent.createChooser(intent, s), 500);
            } catch (Exception e) {
                fd4.g(e, true);
            }
        } else if ((view instanceof hv5) && (contact = (hv5Var = (hv5) view).getContact()) != null) {
            te5 te5Var = (te5) this.E.get(contact.b);
            if (te5Var != null) {
                this.f.a(te5Var);
            } else {
                te5 te5Var2 = new te5(getParentActivity(), null, contact, true, this.resourceProvider);
                bu5 bu5Var = this.f;
                ArrayList arrayList = bu5Var.c;
                cu5 cu5Var = bu5Var.f;
                cu5Var.F.add(te5Var2);
                cu5Var.E.put(te5Var2.getKey(), te5Var2);
                AnimatorSet animatorSet = bu5Var.a;
                if (animatorSet != null) {
                    animatorSet.setupEndValues();
                    bu5Var.a.cancel();
                }
                bu5Var.b = false;
                AnimatorSet animatorSet2 = new AnimatorSet();
                bu5Var.a = animatorSet2;
                animatorSet2.addListener(new zb5(bu5Var, (byte) 6));
                bu5Var.a.setInterpolator(r53.h);
                bu5Var.a.setDuration(320L);
                arrayList.clear();
                arrayList.add(ObjectAnimator.ofFloat(te5Var2, View.SCALE_X, 0.75f, 1.0f));
                arrayList.add(ObjectAnimator.ofFloat(te5Var2, View.SCALE_Y, 0.75f, 1.0f));
                arrayList.add(ObjectAnimator.ofFloat(te5Var2, View.ALPHA, 0.0f, 1.0f));
                bu5Var.addView(te5Var2);
                cu5Var.e.post(new na5(bu5Var, (byte) 22));
                te5Var2.setOnClickListener(this);
            }
            this.b.e(!this.F.isEmpty(), true);
            if (te5Var == null) {
                z = true;
            }
            vh2 vh2Var = hv5Var.e;
            if (vh2Var != null) {
                vh2Var.a(z, true);
            }
        }
    }

    public final void f0() {
        ArrayList arrayList = this.F;
        try {
            StringBuilder sb = new StringBuilder();
            int i = 0;
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                ow2 contact = ((te5) arrayList.get(i2)).getContact();
                if (sb.length() != 0) {
                    sb.append(';');
                }
                sb.append((String) contact.e.get(0));
                if (i2 == 0 && arrayList.size() == 1) {
                    i = contact.l;
                }
            }
            Intent intent = new Intent("android.intent.action.SENDTO", Uri.parse("smsto:" + sb.toString()));
            intent.putExtra("sms_body", rw2.r(this.currentAccount).s(i));
            getParentActivity().startActivityForResult(intent, 500);
        } catch (Exception e) {
            fd4.g(e, true);
        }
        finishFragment();
    }

    @Override
    public final u99 getListViewForSimpleGlass() {
        return this.h;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new csb(this.h, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.l7));
        arrayList.add(new csb(this.h, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.m7));
        arrayList.add(new csb(this.h, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.n7));
        arrayList.add(new csb(this.h, 4, new Class[]{hv5.class}, new String[]{"textView"}, (Drawable[]) null, (bsb) null, brb.Ri));
        arrayList.add(new csb(this.h, 4, new Class[]{hv5.class}, new String[]{"checkBox"}, (Drawable[]) null, (bsb) null, brb.i7));
        arrayList.add(new csb(this.h, 4, new Class[]{hv5.class}, new String[]{"checkBox"}, (Drawable[]) null, (bsb) null, brb.k7));
        arrayList.add(new csb(this.h, 262148, new Class[]{hv5.class}, new String[]{"statusTextView"}, (Drawable[]) null, (bsb) null, brb.n6));
        arrayList.add(new csb(this.f, 0, new Class[]{te5.class}, (Paint) null, (Drawable[]) null, (bsb) null, brb.Ti));
        arrayList.add(new csb(this.f, 0, new Class[]{te5.class}, (Paint) null, (Drawable[]) null, (bsb) null, brb.Ui));
        return arrayList;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final void o(t5d t5dVar) {
        int i = t5dVar.a.f(8).d;
        this.J = i;
        br4 br4Var = this.b;
        if (br4Var != null) {
            br4Var.setTranslationY(-Math.max(this.I, i));
        }
    }

    @Override
    public final void onClick(View view) {
        hv5 hv5Var;
        ow2 contact;
        te5 te5Var = (te5) view;
        if (te5Var.E) {
            this.G = null;
            this.f.a(te5Var);
            this.b.e(!this.F.isEmpty(), true);
            int childCount = this.h.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = this.h.getChildAt(i);
                if ((childAt instanceof hv5) && (contact = (hv5Var = (hv5) childAt).getContact()) != null) {
                    boolean containsKey = this.E.containsKey(contact.b);
                    vh2 vh2Var = hv5Var.e;
                    if (vh2Var != null) {
                        vh2Var.a(containsKey, true);
                    }
                }
            }
            return;
        }
        te5 te5Var2 = this.G;
        if (te5Var2 != null) {
            te5Var2.a();
        }
        this.G = te5Var;
        te5Var.b();
    }

    @Override
    public final boolean onFragmentCreate() {
        op7.f(this.currentAccount).b(this, op7.O);
        op7.f(this.currentAccount).b(this, op7.N);
        d0();
        if (!aec.h(this.currentAccount).I) {
            rw2.r(this.currentAccount).l();
            aec.h(this.currentAccount).I = true;
            aec.h(this.currentAccount).u(false);
        }
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        op7.f(this.currentAccount).n(this, op7.O);
        op7.f(this.currentAccount).n(this, op7.N);
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.H = i2;
        this.I = i4;
        b0();
        au5 au5Var = this.d;
        if (au5Var != null) {
            au5Var.setTranslationY(hm.L(4.0f) + a.getCurrentActionBarHeight() + this.H);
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
            u99 u99Var = this.h;
            if (u99Var != null) {
                u99Var.z1();
            }
            if (this.f != null) {
                for (int i = 0; i < this.f.getChildCount(); i++) {
                    View childAt = this.f.getChildAt(i);
                    if (childAt instanceof te5) {
                        childAt.invalidate();
                    }
                }
            }
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }

    @Override
    public final void P() {
    }

    @Override
    public final void v() {
    }

    @Override
    public final void X(float f, int i) {
    }
}

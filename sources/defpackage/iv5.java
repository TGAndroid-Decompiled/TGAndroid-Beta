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
public final class iv5 extends e implements kr7, View.OnClickListener, y94, c7d {
    public final HashMap E;
    public final ArrayList F;
    public zf5 G;
    public int H;
    public int I;
    public int J;
    public final z94 a;
    public xr4 b;
    public sqa c;
    public gv5 d;
    public ScrollView e;
    public hv5 f;
    public ub9 h;
    public a86 n;
    public a8b r;
    public fv5 s;
    public ArrayList w;
    public int x;
    public boolean y;

    public iv5() {
        super(null);
        this.a = new z94(3, this, q53.h, 350L, 0.0f);
        this.E = new HashMap();
        this.F = new ArrayList();
    }

    public static lqa Z(iv5 iv5Var) {
        return iv5Var.simpleActionBar;
    }

    public static lqa a0(iv5 iv5Var) {
        return iv5Var.simpleActionBar;
    }

    @Override
    public final View S() {
        return this.fragmentView;
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(etb.T7));
        hashSet.add(Integer.valueOf(etb.Si));
        hashSet.add(Integer.valueOf(etb.U7));
        hashSet.add(Integer.valueOf(etb.S7));
        hashSet.add(Integer.valueOf(etb.R7));
        hashSet.add(Integer.valueOf(etb.Q7));
        hashSet.add(Integer.valueOf(etb.P7));
        hashSet.add(Integer.valueOf(etb.O7));
        hashSet.add(Integer.valueOf(etb.J7));
        hashSet.add(Integer.valueOf(etb.y6));
        hashSet.add(Integer.valueOf(etb.G6));
        hashSet.add(Integer.valueOf(etb.Ri));
        hashSet.add(Integer.valueOf(etb.d7));
        hashSet.add(Integer.valueOf(etb.i6));
    }

    public final void b0() {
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
        pg0.i(this.h, this.H, this.I, currentActionBarHeight + i, 0);
        this.r.setPadding(0, a.getCurrentActionBarHeight() + this.H, 0, this.I);
    }

    public final void c0() {
        this.y = false;
        fv5 fv5Var = this.s;
        if (fv5Var.h) {
            fv5Var.h = false;
            fv5Var.f();
        }
        this.s.E(null);
        this.h.setFastScrollVisible(true);
        this.h.setVerticalScrollBarEnabled(false);
        this.r.e(false, true);
        this.r.setStickerType(0);
        this.r.d.setText(ue6.M0(2131747941, null));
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
        this.simpleActionBar.setTitle(ue6.M0(2131748897, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new dv5(this, (byte) 0));
        sqa a = this.simpleActionBar.F().a(1, 2131232506);
        this.c = a;
        a.setContentDescription(ue6.M0(2131745551, null));
        sqa sqaVar = this.c;
        sqaVar.N();
        sqaVar.E0 = new b20(this, (byte) 13);
        this.c.setSearchFieldHint(ue6.M0(2131745551, null));
        yc ycVar = new yc((byte) 28, context, this);
        this.fragmentView = ycVar;
        ScrollView scrollView = new ScrollView(context);
        this.e = scrollView;
        scrollView.setVerticalScrollBarEnabled(false);
        this.e.setClipToPadding(false);
        hv5 hv5Var = new hv5(this, context);
        this.f = hv5Var;
        this.e.addView(hv5Var, vxe.c(-2.0f, -1));
        this.d = new gv5(this, context);
        rm4 rm4Var = new rm4(context, null);
        rm4Var.setViewType(6);
        rm4Var.x = false;
        a8b a8bVar = new a8b(context, rm4Var, 0, null);
        this.r = a8bVar;
        a8bVar.addView(rm4Var, 0);
        this.r.setAnimateLayoutChange(true);
        this.r.d.setText(ue6.M0(2131747941, null));
        this.r.e.setText("");
        this.r.e(pw2.r(this.currentAccount).y(), true);
        this.n = new a86(1, false);
        this.s = new fv5(this, context);
        ub9 ub9Var = new ub9(context, null);
        this.h = ub9Var;
        ub9Var.x1();
        this.h.setSectionsDrawBackground(true);
        this.h.setEmptyView(this.r);
        this.h.setAdapter(this.s);
        this.h.setLayoutManager(this.n);
        this.h.setVerticalScrollBarEnabled(false);
        ub9 ub9Var2 = this.h;
        if (!ue6.a0) {
            i = 2;
        }
        ub9Var2.setVerticalScrollbarPosition(i);
        ycVar.addView(this.h, vxe.c(-1.0f, -1));
        ycVar.addView(this.r);
        this.h.setOnItemClickListener(new aj4(this, (byte) 6));
        this.h.setOnScrollListener(new tp2(this, (byte) 22));
        qd0 qd0Var = new qd0(false);
        qd0Var.l = (short) 180;
        qd0Var.invalidateSelf();
        xr4 xr4Var = new xr4(this.resourceProvider, context, false);
        this.b = xr4Var;
        xr4Var.c.setImageDrawable(qd0Var);
        this.b.e(false, false);
        this.b.setContentDescription(ue6.M0(2131747968, null));
        this.b.setOnClickListener(new sd5(this, (byte) 10));
        fv5 fv5Var = this.s;
        if (fv5Var != null && !this.y) {
            int b = fv5Var.b();
            a8b a8bVar2 = this.r;
            if (b != 2) {
                i2 = 4;
            }
            a8bVar2.setVisibility(i2);
        }
        ycVar.addView(this.d, vxe.d(-1, -2.0f, 48, 6.0f, 0.0f, 6.0f, 0.0f));
        ycVar.addView(this.b, xr4.b());
        LaunchActivity launchActivity = LaunchActivity.H1;
        if (launchActivity != null) {
            launchActivity.g1.d.add(this);
        }
        return this.fragmentView;
    }

    public final void d0() {
        ArrayList arrayList = new ArrayList(pw2.r(this.currentAccount).b0);
        this.w = arrayList;
        Collections.sort(arrayList, new i13((byte) 26));
        a8b a8bVar = this.r;
        if (a8bVar != null) {
            a8bVar.e(false, true);
        }
        fv5 fv5Var = this.s;
        if (fv5Var != null) {
            fv5Var.f();
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        a8b a8bVar;
        if (i == or7.O) {
            d0();
        } else if (i == or7.N && (a8bVar = this.r) != null) {
            a8bVar.e(false, true);
        }
    }

    public final void e0(int i, View view) {
        nw5 nw5Var;
        mw2 contact;
        boolean z = false;
        if (i == 0 && !this.y) {
            try {
                Intent intent = new Intent("android.intent.action.SEND");
                intent.setType("text/plain");
                String s = pw2.r(this.currentAccount).s(0);
                intent.putExtra("android.intent.extra.TEXT", s);
                getParentActivity().startActivityForResult(Intent.createChooser(intent, s), 500);
            } catch (Exception e) {
                zd4.g(e, true);
            }
        } else if ((view instanceof nw5) && (contact = (nw5Var = (nw5) view).getContact()) != null) {
            zf5 zf5Var = (zf5) this.E.get(contact.b);
            if (zf5Var != null) {
                this.f.a(zf5Var);
            } else {
                zf5 zf5Var2 = new zf5(getParentActivity(), null, contact, true, this.resourceProvider);
                hv5 hv5Var = this.f;
                ArrayList arrayList = hv5Var.c;
                iv5 iv5Var = hv5Var.f;
                iv5Var.F.add(zf5Var2);
                iv5Var.E.put(zf5Var2.getKey(), zf5Var2);
                AnimatorSet animatorSet = hv5Var.a;
                if (animatorSet != null) {
                    animatorSet.setupEndValues();
                    hv5Var.a.cancel();
                }
                hv5Var.b = false;
                AnimatorSet animatorSet2 = new AnimatorSet();
                hv5Var.a = animatorSet2;
                animatorSet2.addListener(new fd5(hv5Var, (byte) 6));
                hv5Var.a.setInterpolator(q53.h);
                hv5Var.a.setDuration(320L);
                arrayList.clear();
                arrayList.add(ObjectAnimator.ofFloat(zf5Var2, View.SCALE_X, 0.75f, 1.0f));
                arrayList.add(ObjectAnimator.ofFloat(zf5Var2, View.SCALE_Y, 0.75f, 1.0f));
                arrayList.add(ObjectAnimator.ofFloat(zf5Var2, View.ALPHA, 0.0f, 1.0f));
                hv5Var.addView(zf5Var2);
                iv5Var.e.post(new tb5(hv5Var, (byte) 22));
                zf5Var2.setOnClickListener(this);
            }
            this.b.e(!this.F.isEmpty(), true);
            if (zf5Var == null) {
                z = true;
            }
            qh2 qh2Var = nw5Var.e;
            if (qh2Var != null) {
                qh2Var.a(z, true);
            }
        }
    }

    public final void f0() {
        ArrayList arrayList = this.F;
        try {
            StringBuilder sb = new StringBuilder();
            int i = 0;
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                mw2 contact = ((zf5) arrayList.get(i2)).getContact();
                if (sb.length() != 0) {
                    sb.append(';');
                }
                sb.append((String) contact.e.get(0));
                if (i2 == 0 && arrayList.size() == 1) {
                    i = contact.l;
                }
            }
            Intent intent = new Intent("android.intent.action.SENDTO", Uri.parse("smsto:" + sb.toString()));
            intent.putExtra("sms_body", pw2.r(this.currentAccount).s(i));
            getParentActivity().startActivityForResult(intent, 500);
        } catch (Exception e) {
            zd4.g(e, true);
        }
        finishFragment();
    }

    @Override
    public final ub9 getListViewForSimpleGlass() {
        return this.h;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new eub(this.h, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.l7));
        arrayList.add(new eub(this.h, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.m7));
        arrayList.add(new eub(this.h, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.n7));
        arrayList.add(new eub(this.h, 4, new Class[]{nw5.class}, new String[]{"textView"}, (Drawable[]) null, (dub) null, etb.Ri));
        arrayList.add(new eub(this.h, 4, new Class[]{nw5.class}, new String[]{"checkBox"}, (Drawable[]) null, (dub) null, etb.i7));
        arrayList.add(new eub(this.h, 4, new Class[]{nw5.class}, new String[]{"checkBox"}, (Drawable[]) null, (dub) null, etb.k7));
        arrayList.add(new eub(this.h, 262148, new Class[]{nw5.class}, new String[]{"statusTextView"}, (Drawable[]) null, (dub) null, etb.n6));
        arrayList.add(new eub(this.f, 0, new Class[]{zf5.class}, (Paint) null, (Drawable[]) null, (dub) null, etb.Ti));
        arrayList.add(new eub(this.f, 0, new Class[]{zf5.class}, (Paint) null, (Drawable[]) null, (dub) null, etb.Ui));
        return arrayList;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final void o(f8d f8dVar) {
        int i = f8dVar.a.f(8).d;
        this.J = i;
        xr4 xr4Var = this.b;
        if (xr4Var != null) {
            xr4Var.setTranslationY(-Math.max(this.I, i));
        }
    }

    @Override
    public final void onClick(View view) {
        nw5 nw5Var;
        mw2 contact;
        zf5 zf5Var = (zf5) view;
        if (zf5Var.E) {
            this.G = null;
            this.f.a(zf5Var);
            this.b.e(!this.F.isEmpty(), true);
            int childCount = this.h.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = this.h.getChildAt(i);
                if ((childAt instanceof nw5) && (contact = (nw5Var = (nw5) childAt).getContact()) != null) {
                    boolean containsKey = this.E.containsKey(contact.b);
                    qh2 qh2Var = nw5Var.e;
                    if (qh2Var != null) {
                        qh2Var.a(containsKey, true);
                    }
                }
            }
            return;
        }
        zf5 zf5Var2 = this.G;
        if (zf5Var2 != null) {
            zf5Var2.a();
        }
        this.G = zf5Var;
        zf5Var.b();
    }

    @Override
    public final boolean onFragmentCreate() {
        or7.f(this.currentAccount).b(this, or7.O);
        or7.f(this.currentAccount).b(this, or7.N);
        d0();
        if (!dgc.h(this.currentAccount).I) {
            pw2.r(this.currentAccount).l();
            dgc.h(this.currentAccount).I = true;
            dgc.h(this.currentAccount).u(false);
        }
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        or7.f(this.currentAccount).n(this, or7.O);
        or7.f(this.currentAccount).n(this, or7.N);
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.H = i2;
        this.I = i4;
        b0();
        gv5 gv5Var = this.d;
        if (gv5Var != null) {
            gv5Var.setTranslationY(gl.M(4.0f) + a.getCurrentActionBarHeight() + this.H);
        }
        xr4 xr4Var = this.b;
        if (xr4Var != null) {
            xr4Var.setTranslationY(-Math.max(this.I, this.J));
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            ub9 ub9Var = this.h;
            if (ub9Var != null) {
                ub9Var.D1();
            }
            if (this.f != null) {
                for (int i = 0; i < this.f.getChildCount(); i++) {
                    View childAt = this.f.getChildAt(i);
                    if (childAt instanceof zf5) {
                        childAt.invalidate();
                    }
                }
            }
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }

    @Override
    public final void v(int i, float f, float f2, z94 z94Var) {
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
    public final void Q() {
    }

    @Override
    public final void w() {
    }

    @Override
    public final void D(float f, int i) {
    }
}

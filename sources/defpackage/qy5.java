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
public final class qy5 extends e implements kv7, View.OnClickListener, nb4, bcd {
    public final HashMap E;
    public final ArrayList F;
    public gj5 G;
    public int H;
    public int I;
    public int J;
    public final ob4 a;
    public tt4 b;
    public fva c;
    public oy5 d;
    public ScrollView e;
    public py5 f;
    public ag9 h;
    public lb6 n;
    public tcb r;
    public ny5 s;
    public ArrayList w;
    public int x;
    public boolean y;

    public qy5() {
        super(null);
        this.a = new ob4(3, this, f73.h, 350L, 0.0f);
        this.E = new HashMap();
        this.F = new ArrayList();
    }

    public static yua a0(qy5 qy5Var) {
        return qy5Var.simpleActionBar;
    }

    public static yua b0(qy5 qy5Var) {
        return qy5Var.simpleActionBar;
    }

    @Override
    public final View S() {
        return this.fragmentView;
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(vxb.N7));
        hashSet.add(Integer.valueOf(vxb.Ki));
        hashSet.add(Integer.valueOf(vxb.O7));
        hashSet.add(Integer.valueOf(vxb.M7));
        hashSet.add(Integer.valueOf(vxb.L7));
        hashSet.add(Integer.valueOf(vxb.K7));
        hashSet.add(Integer.valueOf(vxb.J7));
        hashSet.add(Integer.valueOf(vxb.I7));
        hashSet.add(Integer.valueOf(vxb.D7));
        hashSet.add(Integer.valueOf(vxb.s6));
        hashSet.add(Integer.valueOf(vxb.A6));
        hashSet.add(Integer.valueOf(vxb.Ji));
        hashSet.add(Integer.valueOf(vxb.X6));
        hashSet.add(Integer.valueOf(vxb.c6));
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
        this.simpleActionBar.setTitle(fi6.M0(2131748872, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new ly5(this, (byte) 0));
        fva a = this.simpleActionBar.D().a(1, 2131232512);
        this.c = a;
        a.setContentDescription(fi6.M0(2131745476, null));
        fva fvaVar = this.c;
        fvaVar.N();
        fvaVar.E0 = new y20(this, (byte) 13);
        this.c.setSearchFieldHint(fi6.M0(2131745476, null));
        kd kdVar = new kd((byte) 28, context, this);
        this.fragmentView = kdVar;
        ScrollView scrollView = new ScrollView(context);
        this.e = scrollView;
        scrollView.setVerticalScrollBarEnabled(false);
        this.e.setClipToPadding(false);
        py5 py5Var = new py5(this, context);
        this.f = py5Var;
        this.e.addView(py5Var, x2f.c(-2.0f, -1));
        this.d = new oy5(this, context);
        oo4 oo4Var = new oo4(context, null);
        oo4Var.setViewType(6);
        oo4Var.x = false;
        tcb tcbVar = new tcb(context, oo4Var, 0, null);
        this.r = tcbVar;
        tcbVar.addView(oo4Var, 0);
        this.r.setAnimateLayoutChange(true);
        this.r.d.setText(fi6.M0(2131747869, null));
        this.r.e.setText("");
        this.r.e(by2.r(this.currentAccount).y(), true);
        this.n = new lb6(1, false);
        this.s = new ny5(this, context);
        ag9 ag9Var = new ag9(context, null);
        this.h = ag9Var;
        ag9Var.y1();
        this.h.setSectionsDrawBackground(true);
        this.h.setEmptyView(this.r);
        this.h.setAdapter(this.s);
        this.h.setLayoutManager(this.n);
        this.h.setVerticalScrollBarEnabled(false);
        ag9 ag9Var2 = this.h;
        if (!fi6.a0) {
            i = 2;
        }
        ag9Var2.setVerticalScrollbarPosition(i);
        kdVar.addView(this.h, x2f.c(-1.0f, -1));
        kdVar.addView(this.r);
        this.h.setOnItemClickListener(new xk4(this, (byte) 7));
        this.h.setOnScrollListener(new br2(this, (byte) 23));
        pe0 pe0Var = new pe0(false);
        pe0Var.l = (short) 180;
        pe0Var.invalidateSelf();
        tt4 tt4Var = new tt4(this.resourceProvider, context, false);
        this.b = tt4Var;
        tt4Var.c.setImageDrawable(pe0Var);
        this.b.e(false, false);
        this.b.setContentDescription(fi6.M0(2131747896, null));
        this.b.setOnClickListener(new og5(this, (byte) 13));
        ny5 ny5Var = this.s;
        if (ny5Var != null && !this.y) {
            int b = ny5Var.b();
            tcb tcbVar2 = this.r;
            if (b != 2) {
                i2 = 4;
            }
            tcbVar2.setVisibility(i2);
        }
        kdVar.addView(this.d, x2f.d(-1, -2.0f, 48, 6.0f, 0.0f, 6.0f, 0.0f));
        kdVar.addView(this.b, tt4.b());
        LaunchActivity launchActivity = LaunchActivity.I1;
        if (launchActivity != null) {
            launchActivity.g1.d.add(this);
        }
        return this.fragmentView;
    }

    public final void d0() {
        this.y = false;
        ny5 ny5Var = this.s;
        if (ny5Var.h) {
            ny5Var.h = false;
            ny5Var.f();
        }
        this.s.E(null);
        this.h.setFastScrollVisible(true);
        this.h.setVerticalScrollBarEnabled(false);
        this.r.e(false, true);
        this.r.setStickerType(0);
        this.r.d.setText(fi6.M0(2131747869, null));
        this.r.e.setText("");
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        tcb tcbVar;
        if (i == ov7.O) {
            e0();
        } else if (i == ov7.N && (tcbVar = this.r) != null) {
            tcbVar.e(false, true);
        }
    }

    public final void e0() {
        ArrayList arrayList = new ArrayList(by2.r(this.currentAccount).b0);
        this.w = arrayList;
        Collections.sort(arrayList, new v23((byte) 27));
        tcb tcbVar = this.r;
        if (tcbVar != null) {
            tcbVar.e(false, true);
        }
        ny5 ny5Var = this.s;
        if (ny5Var != null) {
            ny5Var.f();
        }
    }

    public final void f0(int i, View view) {
        vz5 vz5Var;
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
                zf4.g(e, true);
            }
        } else if ((view instanceof vz5) && (contact = (vz5Var = (vz5) view).getContact()) != null) {
            gj5 gj5Var = (gj5) this.E.get(contact.b);
            if (gj5Var != null) {
                this.f.a(gj5Var);
            } else {
                gj5 gj5Var2 = new gj5(getParentActivity(), null, contact, true, this.resourceProvider);
                py5 py5Var = this.f;
                ArrayList arrayList = py5Var.c;
                qy5 qy5Var = py5Var.f;
                qy5Var.F.add(gj5Var2);
                qy5Var.E.put(gj5Var2.getKey(), gj5Var2);
                AnimatorSet animatorSet = py5Var.a;
                if (animatorSet != null) {
                    animatorSet.setupEndValues();
                    py5Var.a.cancel();
                }
                py5Var.b = false;
                AnimatorSet animatorSet2 = new AnimatorSet();
                py5Var.a = animatorSet2;
                animatorSet2.addListener(new nx4(py5Var, (byte) 13));
                py5Var.a.setInterpolator(f73.h);
                py5Var.a.setDuration(320L);
                arrayList.clear();
                arrayList.add(ObjectAnimator.ofFloat(gj5Var2, View.SCALE_X, 0.75f, 1.0f));
                arrayList.add(ObjectAnimator.ofFloat(gj5Var2, View.SCALE_Y, 0.75f, 1.0f));
                arrayList.add(ObjectAnimator.ofFloat(gj5Var2, View.ALPHA, 0.0f, 1.0f));
                py5Var.addView(gj5Var2);
                qy5Var.e.post(new ub5(py5Var, (byte) 25));
                gj5Var2.setOnClickListener(this);
            }
            this.b.e(!this.F.isEmpty(), true);
            if (gj5Var == null) {
                z = true;
            }
            yi2 yi2Var = vz5Var.e;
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
                yx2 contact = ((gj5) arrayList.get(i2)).getContact();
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
            zf4.g(e, true);
        }
        finishFragment();
    }

    @Override
    public final ag9 getListViewForSimpleGlass() {
        return this.h;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new zyb(this.h, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, vxb.f7));
        arrayList.add(new zyb(this.h, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, vxb.g7));
        arrayList.add(new zyb(this.h, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, vxb.h7));
        arrayList.add(new zyb(this.h, 4, new Class[]{vz5.class}, new String[]{"textView"}, (Drawable[]) null, (yyb) null, vxb.Ji));
        arrayList.add(new zyb(this.h, 4, new Class[]{vz5.class}, new String[]{"checkBox"}, (Drawable[]) null, (yyb) null, vxb.c7));
        arrayList.add(new zyb(this.h, 4, new Class[]{vz5.class}, new String[]{"checkBox"}, (Drawable[]) null, (yyb) null, vxb.e7));
        arrayList.add(new zyb(this.h, 262148, new Class[]{vz5.class}, new String[]{"statusTextView"}, (Drawable[]) null, (yyb) null, vxb.h6));
        arrayList.add(new zyb(this.f, 0, new Class[]{gj5.class}, (Paint) null, (Drawable[]) null, (yyb) null, vxb.Li));
        arrayList.add(new zyb(this.f, 0, new Class[]{gj5.class}, (Paint) null, (Drawable[]) null, (yyb) null, vxb.Mi));
        return arrayList;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final void onClick(View view) {
        vz5 vz5Var;
        yx2 contact;
        gj5 gj5Var = (gj5) view;
        if (gj5Var.E) {
            this.G = null;
            this.f.a(gj5Var);
            this.b.e(!this.F.isEmpty(), true);
            int childCount = this.h.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = this.h.getChildAt(i);
                if ((childAt instanceof vz5) && (contact = (vz5Var = (vz5) childAt).getContact()) != null) {
                    boolean containsKey = this.E.containsKey(contact.b);
                    yi2 yi2Var = vz5Var.e;
                    if (yi2Var != null) {
                        yi2Var.a(containsKey, true);
                    }
                }
            }
            return;
        }
        gj5 gj5Var2 = this.G;
        if (gj5Var2 != null) {
            gj5Var2.a();
        }
        this.G = gj5Var;
        gj5Var.b();
    }

    @Override
    public final boolean onFragmentCreate() {
        ov7.f(this.currentAccount).b(this, ov7.O);
        ov7.f(this.currentAccount).b(this, ov7.N);
        e0();
        if (!wkc.h(this.currentAccount).I) {
            by2.r(this.currentAccount).l();
            wkc.h(this.currentAccount).I = true;
            wkc.h(this.currentAccount).u(false);
        }
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        ov7.f(this.currentAccount).n(this, ov7.O);
        ov7.f(this.currentAccount).n(this, ov7.N);
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.H = i2;
        this.I = i4;
        c0();
        oy5 oy5Var = this.d;
        if (oy5Var != null) {
            oy5Var.setTranslationY(bm.M(4.0f) + a.getCurrentActionBarHeight() + this.H);
        }
        tt4 tt4Var = this.b;
        if (tt4Var != null) {
            tt4Var.setTranslationY(-Math.max(this.I, this.J));
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            ag9 ag9Var = this.h;
            if (ag9Var != null) {
                ag9Var.E1();
            }
            if (this.f != null) {
                for (int i = 0; i < this.f.getChildCount(); i++) {
                    View childAt = this.f.getChildAt(i);
                    if (childAt instanceof gj5) {
                        childAt.invalidate();
                    }
                }
            }
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override
    public final void p(edd eddVar) {
        int i = eddVar.a.f(8).d;
        this.J = i;
        tt4 tt4Var = this.b;
        if (tt4Var != null) {
            tt4Var.setTranslationY(-Math.max(this.I, i));
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }

    @Override
    public final void w(int i, float f, float f2, ob4 ob4Var) {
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
    public final void Q() {
    }

    @Override
    public final void x() {
    }

    @Override
    public final void F(float f, int i) {
    }
}

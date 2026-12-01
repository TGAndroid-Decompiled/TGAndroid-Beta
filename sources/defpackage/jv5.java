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
public final class jv5 extends e implements jr7, View.OnClickListener, z94, b7d {
    public final HashMap E;
    public final ArrayList F;
    public ag5 G;
    public int H;
    public int I;
    public int J;
    public final aa4 a;
    public yr4 b;
    public rqa c;
    public hv5 d;
    public ScrollView e;
    public iv5 f;
    public tb9 h;
    public b86 n;
    public z7b r;
    public gv5 s;
    public ArrayList w;
    public int x;
    public boolean y;

    public jv5() {
        super(null);
        this.a = new aa4(3, this, q53.h, 350L, 0.0f);
        this.E = new HashMap();
        this.F = new ArrayList();
    }

    public static kqa Y(jv5 jv5Var) {
        return jv5Var.simpleActionBar;
    }

    public static kqa Z(jv5 jv5Var) {
        return jv5Var.simpleActionBar;
    }

    @Override
    public final View R() {
        return this.fragmentView;
    }

    public final void a0() {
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

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(ctb.T7));
        hashSet.add(Integer.valueOf(ctb.Si));
        hashSet.add(Integer.valueOf(ctb.U7));
        hashSet.add(Integer.valueOf(ctb.S7));
        hashSet.add(Integer.valueOf(ctb.R7));
        hashSet.add(Integer.valueOf(ctb.Q7));
        hashSet.add(Integer.valueOf(ctb.P7));
        hashSet.add(Integer.valueOf(ctb.O7));
        hashSet.add(Integer.valueOf(ctb.J7));
        hashSet.add(Integer.valueOf(ctb.y6));
        hashSet.add(Integer.valueOf(ctb.G6));
        hashSet.add(Integer.valueOf(ctb.Ri));
        hashSet.add(Integer.valueOf(ctb.d7));
        hashSet.add(Integer.valueOf(ctb.i6));
    }

    public final void b0() {
        this.y = false;
        gv5 gv5Var = this.s;
        if (gv5Var.h) {
            gv5Var.h = false;
            gv5Var.f();
        }
        this.s.E(null);
        this.h.setFastScrollVisible(true);
        this.h.setVerticalScrollBarEnabled(false);
        this.r.e(false, true);
        this.r.setStickerType(0);
        this.r.d.setText(ve6.M0(2131747946, null));
        this.r.e.setText("");
    }

    public final void c0() {
        ArrayList arrayList = new ArrayList(pw2.r(this.currentAccount).b0);
        this.w = arrayList;
        Collections.sort(arrayList, new i13((byte) 26));
        z7b z7bVar = this.r;
        if (z7bVar != null) {
            z7bVar.e(false, true);
        }
        gv5 gv5Var = this.s;
        if (gv5Var != null) {
            gv5Var.f();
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
        this.simpleActionBar.setTitle(ve6.M0(2131748897, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new ev5(this, (byte) 0));
        rqa a = this.simpleActionBar.F().a(1, 2131232505);
        this.c = a;
        a.setContentDescription(ve6.M0(2131745556, null));
        rqa rqaVar = this.c;
        rqaVar.N();
        rqaVar.E0 = new b20(this, (byte) 13);
        this.c.setSearchFieldHint(ve6.M0(2131745556, null));
        yc ycVar = new yc((byte) 28, context, this);
        this.fragmentView = ycVar;
        ScrollView scrollView = new ScrollView(context);
        this.e = scrollView;
        scrollView.setVerticalScrollBarEnabled(false);
        this.e.setClipToPadding(false);
        iv5 iv5Var = new iv5(this, context);
        this.f = iv5Var;
        this.e.addView(iv5Var, uxe.c(-2.0f, -1));
        this.d = new hv5(this, context);
        sm4 sm4Var = new sm4(context, null);
        sm4Var.setViewType(6);
        sm4Var.x = false;
        z7b z7bVar = new z7b(context, sm4Var, 0, null);
        this.r = z7bVar;
        z7bVar.addView(sm4Var, 0);
        this.r.setAnimateLayoutChange(true);
        this.r.d.setText(ve6.M0(2131747946, null));
        this.r.e.setText("");
        this.r.e(pw2.r(this.currentAccount).y(), true);
        this.n = new b86(1, false);
        this.s = new gv5(this, context);
        tb9 tb9Var = new tb9(context, null);
        this.h = tb9Var;
        tb9Var.x1();
        this.h.setSectionsDrawBackground(true);
        this.h.setEmptyView(this.r);
        this.h.setAdapter(this.s);
        this.h.setLayoutManager(this.n);
        this.h.setVerticalScrollBarEnabled(false);
        tb9 tb9Var2 = this.h;
        if (!ve6.a0) {
            i = 2;
        }
        tb9Var2.setVerticalScrollbarPosition(i);
        ycVar.addView(this.h, uxe.c(-1.0f, -1));
        ycVar.addView(this.r);
        this.h.setOnItemClickListener(new bj4(this, (byte) 6));
        this.h.setOnScrollListener(new tp2(this, (byte) 22));
        qd0 qd0Var = new qd0(false);
        qd0Var.l = (short) 180;
        qd0Var.invalidateSelf();
        yr4 yr4Var = new yr4(this.resourceProvider, context, false);
        this.b = yr4Var;
        yr4Var.c.setImageDrawable(qd0Var);
        this.b.e(false, false);
        this.b.setContentDescription(ve6.M0(2131747973, null));
        this.b.setOnClickListener(new td5(this, (byte) 10));
        gv5 gv5Var = this.s;
        if (gv5Var != null && !this.y) {
            int b = gv5Var.b();
            z7b z7bVar2 = this.r;
            if (b != 2) {
                i2 = 4;
            }
            z7bVar2.setVisibility(i2);
        }
        ycVar.addView(this.d, uxe.d(-1, -2.0f, 48, 6.0f, 0.0f, 6.0f, 0.0f));
        ycVar.addView(this.b, yr4.b());
        LaunchActivity launchActivity = LaunchActivity.H1;
        if (launchActivity != null) {
            launchActivity.g1.d.add(this);
        }
        return this.fragmentView;
    }

    public final void d0(int i, View view) {
        ow5 ow5Var;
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
                ae4.g(e, true);
            }
        } else if ((view instanceof ow5) && (contact = (ow5Var = (ow5) view).getContact()) != null) {
            ag5 ag5Var = (ag5) this.E.get(contact.b);
            if (ag5Var != null) {
                this.f.a(ag5Var);
            } else {
                ag5 ag5Var2 = new ag5(getParentActivity(), null, contact, true, this.resourceProvider);
                iv5 iv5Var = this.f;
                ArrayList arrayList = iv5Var.c;
                jv5 jv5Var = iv5Var.f;
                jv5Var.F.add(ag5Var2);
                jv5Var.E.put(ag5Var2.getKey(), ag5Var2);
                AnimatorSet animatorSet = iv5Var.a;
                if (animatorSet != null) {
                    animatorSet.setupEndValues();
                    iv5Var.a.cancel();
                }
                iv5Var.b = false;
                AnimatorSet animatorSet2 = new AnimatorSet();
                iv5Var.a = animatorSet2;
                animatorSet2.addListener(new gd5(iv5Var, (byte) 6));
                iv5Var.a.setInterpolator(q53.h);
                iv5Var.a.setDuration(320L);
                arrayList.clear();
                arrayList.add(ObjectAnimator.ofFloat(ag5Var2, View.SCALE_X, 0.75f, 1.0f));
                arrayList.add(ObjectAnimator.ofFloat(ag5Var2, View.SCALE_Y, 0.75f, 1.0f));
                arrayList.add(ObjectAnimator.ofFloat(ag5Var2, View.ALPHA, 0.0f, 1.0f));
                iv5Var.addView(ag5Var2);
                jv5Var.e.post(new kc5(iv5Var, (byte) 20));
                ag5Var2.setOnClickListener(this);
            }
            this.b.e(!this.F.isEmpty(), true);
            if (ag5Var == null) {
                z = true;
            }
            qh2 qh2Var = ow5Var.e;
            if (qh2Var != null) {
                qh2Var.a(z, true);
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        z7b z7bVar;
        if (i == nr7.O) {
            c0();
        } else if (i == nr7.N && (z7bVar = this.r) != null) {
            z7bVar.e(false, true);
        }
    }

    public final void e0() {
        ArrayList arrayList = this.F;
        try {
            StringBuilder sb = new StringBuilder();
            int i = 0;
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                mw2 contact = ((ag5) arrayList.get(i2)).getContact();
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
            ae4.g(e, true);
        }
        finishFragment();
    }

    @Override
    public final tb9 getListViewForSimpleGlass() {
        return this.h;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new cub(this.h, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (bub) null, ctb.l7));
        arrayList.add(new cub(this.h, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (bub) null, ctb.m7));
        arrayList.add(new cub(this.h, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (bub) null, ctb.n7));
        arrayList.add(new cub(this.h, 4, new Class[]{ow5.class}, new String[]{"textView"}, (Drawable[]) null, (bub) null, ctb.Ri));
        arrayList.add(new cub(this.h, 4, new Class[]{ow5.class}, new String[]{"checkBox"}, (Drawable[]) null, (bub) null, ctb.i7));
        arrayList.add(new cub(this.h, 4, new Class[]{ow5.class}, new String[]{"checkBox"}, (Drawable[]) null, (bub) null, ctb.k7));
        arrayList.add(new cub(this.h, 262148, new Class[]{ow5.class}, new String[]{"statusTextView"}, (Drawable[]) null, (bub) null, ctb.n6));
        arrayList.add(new cub(this.f, 0, new Class[]{ag5.class}, (Paint) null, (Drawable[]) null, (bub) null, ctb.Ti));
        arrayList.add(new cub(this.f, 0, new Class[]{ag5.class}, (Paint) null, (Drawable[]) null, (bub) null, ctb.Ui));
        return arrayList;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final void o(e8d e8dVar) {
        int i = e8dVar.a.f(8).d;
        this.J = i;
        yr4 yr4Var = this.b;
        if (yr4Var != null) {
            yr4Var.setTranslationY(-Math.max(this.I, i));
        }
    }

    @Override
    public final void onClick(View view) {
        ow5 ow5Var;
        mw2 contact;
        ag5 ag5Var = (ag5) view;
        if (ag5Var.E) {
            this.G = null;
            this.f.a(ag5Var);
            this.b.e(!this.F.isEmpty(), true);
            int childCount = this.h.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = this.h.getChildAt(i);
                if ((childAt instanceof ow5) && (contact = (ow5Var = (ow5) childAt).getContact()) != null) {
                    boolean containsKey = this.E.containsKey(contact.b);
                    qh2 qh2Var = ow5Var.e;
                    if (qh2Var != null) {
                        qh2Var.a(containsKey, true);
                    }
                }
            }
            return;
        }
        ag5 ag5Var2 = this.G;
        if (ag5Var2 != null) {
            ag5Var2.a();
        }
        this.G = ag5Var;
        ag5Var.b();
    }

    @Override
    public final boolean onFragmentCreate() {
        nr7.f(this.currentAccount).b(this, nr7.O);
        nr7.f(this.currentAccount).b(this, nr7.N);
        c0();
        if (!bgc.h(this.currentAccount).I) {
            pw2.r(this.currentAccount).l();
            bgc.h(this.currentAccount).I = true;
            bgc.h(this.currentAccount).u(false);
        }
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        nr7.f(this.currentAccount).n(this, nr7.O);
        nr7.f(this.currentAccount).n(this, nr7.N);
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.H = i2;
        this.I = i4;
        a0();
        hv5 hv5Var = this.d;
        if (hv5Var != null) {
            hv5Var.setTranslationY(gl.M(4.0f) + a.getCurrentActionBarHeight() + this.H);
        }
        yr4 yr4Var = this.b;
        if (yr4Var != null) {
            yr4Var.setTranslationY(-Math.max(this.I, this.J));
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            tb9 tb9Var = this.h;
            if (tb9Var != null) {
                tb9Var.D1();
            }
            if (this.f != null) {
                for (int i = 0; i < this.f.getChildCount(); i++) {
                    View childAt = this.f.getChildAt(i);
                    if (childAt instanceof ag5) {
                        childAt.invalidate();
                    }
                }
            }
        } catch (Exception e) {
            ae4.g(e, true);
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }

    @Override
    public final void v(int i, float f, float f2, aa4 aa4Var) {
        if (i == 3) {
            int paddingTop = this.h.getPaddingTop();
            this.d.invalidate();
            a0();
            int paddingTop2 = this.h.getPaddingTop();
            if (paddingTop2 != paddingTop) {
                this.h.scrollBy(0, paddingTop - paddingTop2);
            }
        }
    }

    @Override
    public final void P() {
    }

    @Override
    public final void w() {
    }

    @Override
    public final void D(float f, int i) {
    }
}

package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class ty2 extends e {
    public l99 a;
    public k34 b;
    public qy2 c;
    public r32 d;
    public boolean e;
    public boolean f;
    public final boolean h;
    public boolean n;
    public sy2 r;
    public final ArrayList s;

    public ty2(ArrayList arrayList, boolean z) {
        super(null);
        if (arrayList != null && !arrayList.isEmpty()) {
            this.s = new ArrayList(arrayList);
        }
        this.h = z;
    }

    public static gpb X(Context context) {
        float f;
        gpb gpbVar = new gpb(context);
        float f2 = 12.0f;
        if (sc6.a0) {
            f = 16.0f;
        } else {
            f = 12.0f;
        }
        int M = gl.M(f);
        if (!sc6.a0) {
            f2 = 16.0f;
        }
        gpbVar.setPadding(M, 0, gl.M(f2), 0);
        wc wcVar = new wc();
        wcVar.b = new wv2(gpbVar, (byte) 1);
        gpbVar.addOnAttachStateChangeListener(wcVar);
        return gpbVar;
    }

    public static SpannableStringBuilder Y(py2 py2Var) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        String E0 = sc6.E0(py2Var.d);
        if (E0 != null) {
            spannableStringBuilder.append((CharSequence) E0).append((CharSequence) " ");
            spannableStringBuilder.setSpan(new oy2((byte) 0), E0.length(), E0.length() + 1, 0);
        }
        spannableStringBuilder.append((CharSequence) py2Var.a);
        return spannableStringBuilder;
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(pqb.B6));
        hashSet.add(Integer.valueOf(pqb.I6));
        hashSet.add(Integer.valueOf(pqb.d7));
        hashSet.add(Integer.valueOf(pqb.i6));
        hashSet.add(Integer.valueOf(pqb.t8));
        hashSet.add(Integer.valueOf(pqb.A8));
        hashSet.add(Integer.valueOf(pqb.v8));
        hashSet.add(Integer.valueOf(pqb.s8));
    }

    @Override
    public final View createView(Context context) {
        this.actionBar.setBackButtonImage(2131231246);
        this.actionBar.setAllowOverlayTitle(false);
        this.actionBar.setTitle(sc6.M0(2131752091, null));
        nrb.h(pqb.d6, null, this.actionBar);
        a aVar = this.actionBar;
        int i = pqb.G6;
        int i2 = 1;
        nrb.l(aVar, 1, i, null);
        nrb.l(this.actionBar, 3, pqb.u8, null);
        nrb.l(this.actionBar, 5, i, null);
        this.actionBar.setActionBarMenuOnItemClick(new tg2(this, (byte) 8));
        r7 a = this.actionBar.u().a(0, 2131232505);
        a.N();
        a.I = new q10(this, (byte) 8);
        a.setSearchFieldHint(sc6.M0(2131745556, null));
        this.actionBar.L(pqb.w0(null, pqb.y6, false), true);
        this.actionBar.L(pqb.w0(null, i, false), false);
        this.actionBar.setSearchCursorColor(pqb.w0(null, i, false));
        this.f = false;
        this.e = false;
        qy2 qy2Var = new qy2(this, context, this.s, this.n);
        this.c = qy2Var;
        this.d = new r32(this, context, qy2Var.s);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        k34 k34Var = new k34(context, null);
        this.b = k34Var;
        k34Var.c();
        this.b.setShowAtCenter(true);
        this.b.setText(sc6.M0(2131747890, null));
        l99 l99Var = new l99(context, null);
        this.a = l99Var;
        l99Var.setSectionsType(3);
        this.a.setEmptyView(this.b);
        this.a.setVerticalScrollBarEnabled(false);
        this.a.setFastScrollEnabled(0);
        this.a.setFastScrollVisible(true);
        this.a.setLayoutManager(new a66(1, false));
        this.a.setAdapter(this.c);
        l99 l99Var2 = this.a;
        if (!sc6.a0) {
            i2 = 2;
        }
        l99Var2.setVerticalScrollbarPosition(i2);
        frameLayout.addView(this.a, que.c(-1.0f, -1));
        frameLayout.addView(this.b, que.c(-1.0f, -1));
        this.a.setOnItemClickListener(new u(this, (byte) 17));
        this.a.setOnScrollListener(new cp2(this, (byte) 2));
        return this.fragmentView;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new prb(this.actionBar, 134217728, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.C8));
        arrayList.add(new prb(this.actionBar, 67108864, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.D8));
        arrayList.add(new prb(this.a, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.l7));
        arrayList.add(new prb(this.a, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.m7));
        arrayList.add(new prb(this.a, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.n7));
        arrayList.add(new prb(this.b, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.c7));
        return arrayList;
    }

    @Override
    public final boolean isLightStatusBar() {
        if (en2.h(pqb.w0(null, pqb.d6, true)) > 0.699999988079071d) {
            return true;
        }
        return false;
    }

    @Override
    public final void onResume() {
        super.onResume();
        qy2 qy2Var = this.c;
        if (qy2Var != null) {
            qy2Var.X(false);
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            a aVar = this.actionBar;
            if (aVar != null) {
                aVar.L(pqb.w0(null, pqb.y6, false), true);
                a aVar2 = this.actionBar;
                int i = pqb.G6;
                aVar2.L(pqb.w0(null, i, false), false);
                this.actionBar.setSearchCursorColor(pqb.w0(null, i, false));
            }
            l99 l99Var = this.a;
            if (l99Var != null) {
                l99Var.A1();
                if (this.a.getFastScroll() != null) {
                    this.a.getFastScroll().invalidate();
                }
            }
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }
}

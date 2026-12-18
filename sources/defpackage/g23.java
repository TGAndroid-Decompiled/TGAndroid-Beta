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
public final class g23 extends e {
    public bn9 a;
    public v84 b;
    public d23 c;
    public b62 d;
    public boolean e;
    public boolean f;
    public final boolean h;
    public boolean n;
    public f23 r;
    public final ArrayList s;

    public g23(ArrayList arrayList, boolean z) {
        super(null);
        if (arrayList != null && !arrayList.isEmpty()) {
            this.s = new ArrayList(arrayList);
        }
        this.h = z;
    }

    public static z4c g0(Context context) {
        float f;
        z4c z4cVar = new z4c(context);
        float f2 = 12.0f;
        if (on6.a0) {
            f = 16.0f;
        } else {
            f = 12.0f;
        }
        int M = cm.M(f);
        if (!on6.a0) {
            f2 = 16.0f;
        }
        z4cVar.setPadding(M, 0, cm.M(f2), 0);
        jd jdVar = new jd();
        jdVar.b = new iz2(z4cVar, (byte) 1);
        z4cVar.addOnAttachStateChangeListener(jdVar);
        return z4cVar;
    }

    public static SpannableStringBuilder h0(c23 c23Var) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        String E0 = on6.E0(c23Var.d);
        if (E0 != null) {
            spannableStringBuilder.append((CharSequence) E0).append((CharSequence) " ");
            spannableStringBuilder.setSpan(new b23((byte) 0), E0.length(), E0.length() + 1, 0);
        }
        spannableStringBuilder.append((CharSequence) c23Var.a);
        return spannableStringBuilder;
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(j6c.v6));
        hashSet.add(Integer.valueOf(j6c.C6));
        hashSet.add(Integer.valueOf(j6c.X6));
        hashSet.add(Integer.valueOf(j6c.c6));
        hashSet.add(Integer.valueOf(j6c.n8));
        hashSet.add(Integer.valueOf(j6c.u8));
        hashSet.add(Integer.valueOf(j6c.p8));
        hashSet.add(Integer.valueOf(j6c.m8));
    }

    @Override
    public final View createView(Context context) {
        this.actionBar.setBackButtonImage(2131231248);
        this.actionBar.setAllowOverlayTitle(false);
        this.actionBar.setTitle(on6.M0(2131752093, null));
        m7c.h(j6c.X5, null, this.actionBar);
        a aVar = this.actionBar;
        int i = j6c.A6;
        int i2 = 1;
        m7c.l(aVar, 1, i, null);
        m7c.l(this.actionBar, 3, j6c.o8, null);
        m7c.l(this.actionBar, 5, i, null);
        this.actionBar.setActionBarMenuOnItemClick(new xj2(this, (byte) 8));
        t7 a = this.actionBar.w().a(0, 2131232516);
        a.N();
        a.L = new i30(this, (byte) 8);
        a.setSearchFieldHint(on6.M0(2131745440, null));
        this.actionBar.O(j6c.v0(null, j6c.s6, false), true);
        this.actionBar.O(j6c.v0(null, i, false), false);
        this.actionBar.setSearchCursorColor(j6c.v0(null, i, false));
        this.f = false;
        this.e = false;
        d23 d23Var = new d23(this, context, this.s, this.n);
        this.c = d23Var;
        this.d = new b62(this, context, d23Var.s);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        v84 v84Var = new v84(context, null);
        this.b = v84Var;
        v84Var.c();
        this.b.setShowAtCenter(true);
        this.b.setText(on6.M0(2131747777, null));
        bn9 bn9Var = new bn9(context, null);
        this.a = bn9Var;
        bn9Var.setSectionsType(3);
        this.a.setEmptyView(this.b);
        this.a.setVerticalScrollBarEnabled(false);
        this.a.setFastScrollEnabled(0);
        this.a.setFastScrollVisible(true);
        this.a.setLayoutManager(new ug6(1, false));
        this.a.setAdapter(this.c);
        bn9 bn9Var2 = this.a;
        if (!on6.a0) {
            i2 = 2;
        }
        bn9Var2.setVerticalScrollbarPosition(i2);
        frameLayout.addView(this.a, zdf.c(-1.0f, -1));
        frameLayout.addView(this.b, zdf.c(-1.0f, -1));
        this.a.setOnItemClickListener(new t(this, (byte) 17));
        this.a.setOnScrollListener(new gs2(this, (byte) 3));
        return this.fragmentView;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new o7c(this.actionBar, 134217728, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.w8));
        arrayList.add(new o7c(this.actionBar, 67108864, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.x8));
        arrayList.add(new o7c(this.a, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.f7));
        arrayList.add(new o7c(this.a, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.g7));
        arrayList.add(new o7c(this.a, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.h7));
        arrayList.add(new o7c(this.b, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.W6));
        return arrayList;
    }

    @Override
    public final boolean isLightStatusBar() {
        if (lq2.h(j6c.v0(null, j6c.X5, true)) > 0.699999988079071d) {
            return true;
        }
        return false;
    }

    @Override
    public final void onResume() {
        super.onResume();
        d23 d23Var = this.c;
        if (d23Var != null) {
            d23Var.X(false);
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            a aVar = this.actionBar;
            if (aVar != null) {
                aVar.O(j6c.v0(null, j6c.s6, false), true);
                a aVar2 = this.actionBar;
                int i = j6c.A6;
                aVar2.O(j6c.v0(null, i, false), false);
                this.actionBar.setSearchCursorColor(j6c.v0(null, i, false));
            }
            bn9 bn9Var = this.a;
            if (bn9Var != null) {
                bn9Var.E1();
                if (this.a.getFastScroll() != null) {
                    this.a.getFastScroll().invalidate();
                }
            }
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }
}

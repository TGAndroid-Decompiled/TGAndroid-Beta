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
public final class a33 extends e {
    public oo9 a;
    public w94 b;
    public x23 c;
    public r62 d;
    public boolean e;
    public boolean f;
    public final boolean h;
    public boolean n;
    public z23 r;
    public final ArrayList s;

    public a33(ArrayList arrayList, boolean z) {
        super(null);
        if (arrayList != null && !arrayList.isEmpty()) {
            this.s = new ArrayList(arrayList);
        }
        this.h = z;
    }

    public static fqd h0(Context context) {
        float f;
        fqd fqdVar = new fqd(context);
        float f2 = 12.0f;
        if (qo6.a0) {
            f = 16.0f;
        } else {
            f = 12.0f;
        }
        int M = an.M(f);
        if (!qo6.a0) {
            f2 = 16.0f;
        }
        fqdVar.setPadding(M, 0, an.M(f2), 0);
        ke keVar = new ke();
        keVar.b = new d03(fqdVar, (byte) 1);
        fqdVar.addOnAttachStateChangeListener(keVar);
        return fqdVar;
    }

    public static SpannableStringBuilder i0(w23 w23Var) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        String E0 = qo6.E0(w23Var.d);
        if (E0 != null) {
            spannableStringBuilder.append((CharSequence) E0).append((CharSequence) " ");
            spannableStringBuilder.setSpan(new v23((byte) 0), E0.length(), E0.length() + 1, 0);
        }
        spannableStringBuilder.append((CharSequence) w23Var.a);
        return spannableStringBuilder;
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(ord.v6));
        hashSet.add(Integer.valueOf(ord.C6));
        hashSet.add(Integer.valueOf(ord.X6));
        hashSet.add(Integer.valueOf(ord.c6));
        hashSet.add(Integer.valueOf(ord.n8));
        hashSet.add(Integer.valueOf(ord.u8));
        hashSet.add(Integer.valueOf(ord.p8));
        hashSet.add(Integer.valueOf(ord.m8));
    }

    @Override
    public final View createView(Context context) {
        this.actionBar.setBackButtonImage(2131231249);
        this.actionBar.setAllowOverlayTitle(false);
        this.actionBar.setTitle(qo6.M0(2131752057, null));
        qsd.h(ord.X5, null, this.actionBar);
        a aVar = this.actionBar;
        int i = ord.A6;
        int i2 = 1;
        qsd.l(aVar, 1, i, null);
        qsd.l(this.actionBar, 3, ord.o8, null);
        qsd.l(this.actionBar, 5, i, null);
        this.actionBar.setActionBarMenuOnItemClick(new sk2(this, (byte) 8));
        t7 a = this.actionBar.y().a(0, 2131232517);
        a.N();
        a.L = new h40(this, (byte) 8);
        a.setSearchFieldHint(qo6.M0(2131745398, null));
        this.actionBar.Q(ord.v0(null, ord.s6, false), true);
        this.actionBar.Q(ord.v0(null, i, false), false);
        this.actionBar.setSearchCursorColor(ord.v0(null, i, false));
        this.f = false;
        this.e = false;
        x23 x23Var = new x23(this, context, this.s, this.n);
        this.c = x23Var;
        this.d = new r62(this, context, x23Var.s);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        w94 w94Var = new w94(context, null);
        this.b = w94Var;
        w94Var.c();
        this.b.setShowAtCenter(true);
        this.b.setText(qo6.M0(2131747736, null));
        oo9 oo9Var = new oo9(context, null);
        this.a = oo9Var;
        oo9Var.setSectionsType(3);
        this.a.setEmptyView(this.b);
        this.a.setVerticalScrollBarEnabled(false);
        this.a.setFastScrollEnabled(0);
        this.a.setFastScrollVisible(true);
        this.a.setLayoutManager(new xh6(1, false));
        this.a.setAdapter(this.c);
        oo9 oo9Var2 = this.a;
        if (!qo6.a0) {
            i2 = 2;
        }
        oo9Var2.setVerticalScrollbarPosition(i2);
        frameLayout.addView(this.a, tzg.c(-1.0f, -1));
        frameLayout.addView(this.b, tzg.c(-1.0f, -1));
        this.a.setOnItemClickListener(new t(this, (byte) 18));
        this.a.setOnScrollListener(new ts2(this, (byte) 4));
        return this.fragmentView;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new ssd(this.actionBar, 134217728, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.w8));
        arrayList.add(new ssd(this.actionBar, 67108864, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.x8));
        arrayList.add(new ssd(this.a, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.f7));
        arrayList.add(new ssd(this.a, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.g7));
        arrayList.add(new ssd(this.a, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.h7));
        arrayList.add(new ssd(this.b, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.W6));
        return arrayList;
    }

    @Override
    public final boolean isLightStatusBar() {
        if (gr2.h(ord.v0(null, ord.X5, true)) > 0.699999988079071d) {
            return true;
        }
        return false;
    }

    @Override
    public final void onResume() {
        super.onResume();
        x23 x23Var = this.c;
        if (x23Var != null) {
            x23Var.X(false);
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            a aVar = this.actionBar;
            if (aVar != null) {
                aVar.Q(ord.v0(null, ord.s6, false), true);
                a aVar2 = this.actionBar;
                int i = ord.A6;
                aVar2.Q(ord.v0(null, i, false), false);
                this.actionBar.setSearchCursorColor(ord.v0(null, i, false));
            }
            oo9 oo9Var = this.a;
            if (oo9Var != null) {
                oo9Var.F1();
                if (this.a.getFastScroll() != null) {
                    this.a.getFastScroll().invalidate();
                }
            }
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }
}

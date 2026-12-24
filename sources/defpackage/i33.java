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
public final class i33 extends e {
    public uo9 a;
    public ca4 b;
    public f33 c;
    public y62 d;
    public boolean e;
    public boolean f;
    public final boolean h;
    public boolean n;
    public h33 r;
    public final ArrayList s;

    public i33(ArrayList arrayList, boolean z) {
        super(null);
        if (arrayList != null && !arrayList.isEmpty()) {
            this.s = new ArrayList(arrayList);
        }
        this.h = z;
    }

    public static b7c g0(Context context) {
        float f;
        b7c b7cVar = new b7c(context);
        float f2 = 12.0f;
        if (xo6.a0) {
            f = 16.0f;
        } else {
            f = 12.0f;
        }
        int M = cn.M(f);
        if (!xo6.a0) {
            f2 = 16.0f;
        }
        b7cVar.setPadding(M, 0, cn.M(f2), 0);
        ke keVar = new ke();
        keVar.b = new l03(b7cVar, (byte) 1);
        b7cVar.addOnAttachStateChangeListener(keVar);
        return b7cVar;
    }

    public static SpannableStringBuilder h0(e33 e33Var) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        String E0 = xo6.E0(e33Var.d);
        if (E0 != null) {
            spannableStringBuilder.append((CharSequence) E0).append((CharSequence) " ");
            spannableStringBuilder.setSpan(new d33((byte) 0), E0.length(), E0.length() + 1, 0);
        }
        spannableStringBuilder.append((CharSequence) e33Var.a);
        return spannableStringBuilder;
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(l8c.v6));
        hashSet.add(Integer.valueOf(l8c.C6));
        hashSet.add(Integer.valueOf(l8c.X6));
        hashSet.add(Integer.valueOf(l8c.c6));
        hashSet.add(Integer.valueOf(l8c.n8));
        hashSet.add(Integer.valueOf(l8c.u8));
        hashSet.add(Integer.valueOf(l8c.p8));
        hashSet.add(Integer.valueOf(l8c.m8));
    }

    @Override
    public final View createView(Context context) {
        this.actionBar.setBackButtonImage(2131231249);
        this.actionBar.setAllowOverlayTitle(false);
        this.actionBar.setTitle(xo6.M0(2131752057, null));
        n9c.h(l8c.X5, null, this.actionBar);
        a aVar = this.actionBar;
        int i = l8c.A6;
        int i2 = 1;
        n9c.l(aVar, 1, i, null);
        n9c.l(this.actionBar, 3, l8c.o8, null);
        n9c.l(this.actionBar, 5, i, null);
        this.actionBar.setActionBarMenuOnItemClick(new bl2(this, (byte) 8));
        t7 a = this.actionBar.y().a(0, 2131232517);
        a.N();
        a.L = new j40(this, (byte) 8);
        a.setSearchFieldHint(xo6.M0(2131745395, null));
        this.actionBar.P(l8c.v0(null, l8c.s6, false), true);
        this.actionBar.P(l8c.v0(null, i, false), false);
        this.actionBar.setSearchCursorColor(l8c.v0(null, i, false));
        this.f = false;
        this.e = false;
        f33 f33Var = new f33(this, context, this.s, this.n);
        this.c = f33Var;
        this.d = new y62(this, context, f33Var.s);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        ca4 ca4Var = new ca4(context, null);
        this.b = ca4Var;
        ca4Var.c();
        this.b.setShowAtCenter(true);
        this.b.setText(xo6.M0(2131747733, null));
        uo9 uo9Var = new uo9(context, null);
        this.a = uo9Var;
        uo9Var.setSectionsType(3);
        this.a.setEmptyView(this.b);
        this.a.setVerticalScrollBarEnabled(false);
        this.a.setFastScrollEnabled(0);
        this.a.setFastScrollVisible(true);
        this.a.setLayoutManager(new di6(1, false));
        this.a.setAdapter(this.c);
        uo9 uo9Var2 = this.a;
        if (!xo6.a0) {
            i2 = 2;
        }
        uo9Var2.setVerticalScrollbarPosition(i2);
        frameLayout.addView(this.a, mgf.c(-1.0f, -1));
        frameLayout.addView(this.b, mgf.c(-1.0f, -1));
        this.a.setOnItemClickListener(new t(this, (byte) 18));
        this.a.setOnScrollListener(new bt2(this, (byte) 4));
        return this.fragmentView;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new p9c(this.actionBar, 134217728, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.w8));
        arrayList.add(new p9c(this.actionBar, 67108864, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.x8));
        arrayList.add(new p9c(this.a, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.f7));
        arrayList.add(new p9c(this.a, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.g7));
        arrayList.add(new p9c(this.a, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.h7));
        arrayList.add(new p9c(this.b, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.W6));
        return arrayList;
    }

    @Override
    public final boolean isLightStatusBar() {
        if (or2.h(l8c.v0(null, l8c.X5, true)) > 0.699999988079071d) {
            return true;
        }
        return false;
    }

    @Override
    public final void onResume() {
        super.onResume();
        f33 f33Var = this.c;
        if (f33Var != null) {
            f33Var.X(false);
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            a aVar = this.actionBar;
            if (aVar != null) {
                aVar.P(l8c.v0(null, l8c.s6, false), true);
                a aVar2 = this.actionBar;
                int i = l8c.A6;
                aVar2.P(l8c.v0(null, i, false), false);
                this.actionBar.setSearchCursorColor(l8c.v0(null, i, false));
            }
            uo9 uo9Var = this.a;
            if (uo9Var != null) {
                uo9Var.F1();
                if (this.a.getFastScroll() != null) {
                    this.a.getFastScroll().invalidate();
                }
            }
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }
}

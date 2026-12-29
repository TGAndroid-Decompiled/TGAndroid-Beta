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
public final class h03 extends e {
    public ch9 a;
    public h64 b;
    public e03 c;
    public u42 d;
    public boolean e;
    public boolean f;
    public final boolean h;
    public boolean n;
    public g03 r;
    public final ArrayList s;

    public h03(ArrayList arrayList, boolean z) {
        super(null);
        if (arrayList != null && !arrayList.isEmpty()) {
            this.s = new ArrayList(arrayList);
        }
        this.h = z;
    }

    public static nke h0(Context context) {
        float f;
        nke nkeVar = new nke(context);
        float f2 = 12.0f;
        if (fj6.a0) {
            f = 16.0f;
        } else {
            f = 12.0f;
        }
        int M = nm.M(f);
        if (!fj6.a0) {
            f2 = 16.0f;
        }
        nkeVar.setPadding(M, 0, nm.M(f2), 0);
        ge geVar = new ge();
        geVar.b = new lx2(nkeVar, (byte) 1);
        nkeVar.addOnAttachStateChangeListener(geVar);
        return nkeVar;
    }

    public static SpannableStringBuilder i0(d03 d03Var) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        String E0 = fj6.E0(d03Var.d);
        if (E0 != null) {
            spannableStringBuilder.append((CharSequence) E0).append((CharSequence) " ");
            spannableStringBuilder.setSpan(new c03((byte) 0), E0.length(), E0.length() + 1, 0);
        }
        spannableStringBuilder.append((CharSequence) d03Var.a);
        return spannableStringBuilder;
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(yle.v6));
        hashSet.add(Integer.valueOf(yle.C6));
        hashSet.add(Integer.valueOf(yle.X6));
        hashSet.add(Integer.valueOf(yle.c6));
        hashSet.add(Integer.valueOf(yle.n8));
        hashSet.add(Integer.valueOf(yle.u8));
        hashSet.add(Integer.valueOf(yle.p8));
        hashSet.add(Integer.valueOf(yle.m8));
    }

    @Override
    public final View createView(Context context) {
        this.actionBar.setBackButtonImage(2131231249);
        this.actionBar.setAllowOverlayTitle(false);
        this.actionBar.setTitle(fj6.M0(2131752057, null));
        ane.h(yle.X5, null, this.actionBar);
        a aVar = this.actionBar;
        int i = yle.A6;
        int i2 = 1;
        ane.l(aVar, 1, i, null);
        ane.l(this.actionBar, 3, yle.o8, null);
        ane.l(this.actionBar, 5, i, null);
        this.actionBar.setActionBarMenuOnItemClick(new gi2(this, (byte) 8));
        r7 a = this.actionBar.y().a(0, 2131232517);
        a.O();
        a.L = new s30(this, (byte) 8);
        a.setSearchFieldHint(fj6.M0(2131745365, null));
        this.actionBar.Q(yle.v0(null, yle.s6, false), true);
        this.actionBar.Q(yle.v0(null, i, false), false);
        this.actionBar.setSearchCursorColor(yle.v0(null, i, false));
        this.f = false;
        this.e = false;
        e03 e03Var = new e03(this, context, this.s, this.n);
        this.c = e03Var;
        this.d = new u42(this, context, e03Var.s);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        h64 h64Var = new h64(context, null);
        this.b = h64Var;
        h64Var.c();
        this.b.setShowAtCenter(true);
        this.b.setText(fj6.M0(2131747703, null));
        ch9 ch9Var = new ch9(context, null);
        this.a = ch9Var;
        ch9Var.setSectionsType(3);
        this.a.setEmptyView(this.b);
        this.a.setVerticalScrollBarEnabled(false);
        this.a.setFastScrollEnabled(0);
        this.a.setFastScrollVisible(true);
        this.a.setLayoutManager(new xb6(1, false));
        this.a.setAdapter(this.c);
        ch9 ch9Var2 = this.a;
        if (!fj6.a0) {
            i2 = 2;
        }
        ch9Var2.setVerticalScrollbarPosition(i2);
        frameLayout.addView(this.a, euh.c(-1.0f, -1));
        frameLayout.addView(this.b, euh.c(-1.0f, -1));
        this.a.setOnItemClickListener(new t(this, (byte) 18));
        this.a.setOnScrollListener(new fq2(this, (byte) 4));
        return this.fragmentView;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new cne(this.actionBar, 134217728, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.w8));
        arrayList.add(new cne(this.actionBar, 67108864, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.x8));
        arrayList.add(new cne(this.a, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.f7));
        arrayList.add(new cne(this.a, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.g7));
        arrayList.add(new cne(this.a, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.h7));
        arrayList.add(new cne(this.b, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.W6));
        return arrayList;
    }

    @Override
    public final boolean isLightStatusBar() {
        if (so2.h(yle.v0(null, yle.X5, true)) > 0.699999988079071d) {
            return true;
        }
        return false;
    }

    @Override
    public final void onResume() {
        super.onResume();
        e03 e03Var = this.c;
        if (e03Var != null) {
            e03Var.X(false);
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            a aVar = this.actionBar;
            if (aVar != null) {
                aVar.Q(yle.v0(null, yle.s6, false), true);
                a aVar2 = this.actionBar;
                int i = yle.A6;
                aVar2.Q(yle.v0(null, i, false), false);
                this.actionBar.setSearchCursorColor(yle.v0(null, i, false));
            }
            ch9 ch9Var = this.a;
            if (ch9Var != null) {
                ch9Var.F1();
                if (this.a.getFastScroll() != null) {
                    this.a.getFastScroll().invalidate();
                }
            }
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }
}

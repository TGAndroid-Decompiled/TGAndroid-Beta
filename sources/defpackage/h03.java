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
    public mc9 a;
    public e54 b;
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

    public static osb Z(Context context) {
        float f;
        osb osbVar = new osb(context);
        float f2 = 12.0f;
        if (pf6.a0) {
            f = 16.0f;
        } else {
            f = 12.0f;
        }
        int M = ol.M(f);
        if (!pf6.a0) {
            f2 = 16.0f;
        }
        osbVar.setPadding(M, 0, ol.M(f2), 0);
        ed edVar = new ed();
        edVar.b = new kx2(osbVar, (byte) 1);
        osbVar.addOnAttachStateChangeListener(edVar);
        return osbVar;
    }

    public static SpannableStringBuilder a0(d03 d03Var) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        String E0 = pf6.E0(d03Var.d);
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
        hashSet.add(Integer.valueOf(xtb.B6));
        hashSet.add(Integer.valueOf(xtb.I6));
        hashSet.add(Integer.valueOf(xtb.d7));
        hashSet.add(Integer.valueOf(xtb.i6));
        hashSet.add(Integer.valueOf(xtb.t8));
        hashSet.add(Integer.valueOf(xtb.A8));
        hashSet.add(Integer.valueOf(xtb.v8));
        hashSet.add(Integer.valueOf(xtb.s8));
    }

    @Override
    public final View createView(Context context) {
        this.actionBar.setBackButtonImage(2131231246);
        this.actionBar.setAllowOverlayTitle(false);
        this.actionBar.setTitle(pf6.M0(2131752091, null));
        vub.h(xtb.d6, null, this.actionBar);
        a aVar = this.actionBar;
        int i = xtb.G6;
        int i2 = 1;
        vub.l(aVar, 1, i, null);
        vub.l(this.actionBar, 3, xtb.u8, null);
        vub.l(this.actionBar, 5, i, null);
        this.actionBar.setActionBarMenuOnItemClick(new ep2(this, (byte) 7));
        r7 a = this.actionBar.w().a(0, 2131232506);
        a.N();
        a.I = new o20(this, (byte) 8);
        a.setSearchFieldHint(pf6.M0(2131745551, null));
        this.actionBar.P(xtb.w0(null, xtb.y6, false), true);
        this.actionBar.P(xtb.w0(null, i, false), false);
        this.actionBar.setSearchCursorColor(xtb.w0(null, i, false));
        this.f = false;
        this.e = false;
        e03 e03Var = new e03(this, context, this.s, this.n);
        this.c = e03Var;
        this.d = new u42(this, context, e03Var.s);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        e54 e54Var = new e54(context, null);
        this.b = e54Var;
        e54Var.c();
        this.b.setShowAtCenter(true);
        this.b.setText(pf6.M0(2131747885, null));
        mc9 mc9Var = new mc9(context, null);
        this.a = mc9Var;
        mc9Var.setSectionsType(3);
        this.a.setEmptyView(this.b);
        this.a.setVerticalScrollBarEnabled(false);
        this.a.setFastScrollEnabled(0);
        this.a.setFastScrollVisible(true);
        this.a.setLayoutManager(new v86(1, false));
        this.a.setAdapter(this.c);
        mc9 mc9Var2 = this.a;
        if (!pf6.a0) {
            i2 = 2;
        }
        mc9Var2.setVerticalScrollbarPosition(i2);
        frameLayout.addView(this.a, tye.c(-1.0f, -1));
        frameLayout.addView(this.b, tye.c(-1.0f, -1));
        this.a.setOnItemClickListener(new u(this, (byte) 17));
        this.a.setOnScrollListener(new gq2(this, (byte) 3));
        return this.fragmentView;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new xub(this.actionBar, 134217728, (Class[]) null, (Paint) null, (Drawable[]) null, (wub) null, xtb.C8));
        arrayList.add(new xub(this.actionBar, 67108864, (Class[]) null, (Paint) null, (Drawable[]) null, (wub) null, xtb.D8));
        arrayList.add(new xub(this.a, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (wub) null, xtb.l7));
        arrayList.add(new xub(this.a, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (wub) null, xtb.m7));
        arrayList.add(new xub(this.a, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (wub) null, xtb.n7));
        arrayList.add(new xub(this.b, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (wub) null, xtb.c7));
        return arrayList;
    }

    @Override
    public final boolean isLightStatusBar() {
        if (lo2.h(xtb.w0(null, xtb.d6, true)) > 0.699999988079071d) {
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
                aVar.P(xtb.w0(null, xtb.y6, false), true);
                a aVar2 = this.actionBar;
                int i = xtb.G6;
                aVar2.P(xtb.w0(null, i, false), false);
                this.actionBar.setSearchCursorColor(xtb.w0(null, i, false));
            }
            mc9 mc9Var = this.a;
            if (mc9Var != null) {
                mc9Var.E1();
                if (this.a.getFastScroll() != null) {
                    this.a.getFastScroll().invalidate();
                }
            }
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }
}

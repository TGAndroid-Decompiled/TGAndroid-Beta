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
    public td9 a;
    public f54 b;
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

    public static bub Z(Context context) {
        float f;
        bub bubVar = new bub(context);
        float f2 = 12.0f;
        if (ag6.a0) {
            f = 16.0f;
        } else {
            f = 12.0f;
        }
        int M = pl.M(f);
        if (!ag6.a0) {
            f2 = 16.0f;
        }
        bubVar.setPadding(M, 0, pl.M(f2), 0);
        fd fdVar = new fd();
        fdVar.b = new kx2(bubVar, (byte) 1);
        bubVar.addOnAttachStateChangeListener(fdVar);
        return bubVar;
    }

    public static SpannableStringBuilder a0(d03 d03Var) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        String E0 = ag6.E0(d03Var.d);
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
        hashSet.add(Integer.valueOf(lvb.B6));
        hashSet.add(Integer.valueOf(lvb.I6));
        hashSet.add(Integer.valueOf(lvb.d7));
        hashSet.add(Integer.valueOf(lvb.i6));
        hashSet.add(Integer.valueOf(lvb.t8));
        hashSet.add(Integer.valueOf(lvb.A8));
        hashSet.add(Integer.valueOf(lvb.v8));
        hashSet.add(Integer.valueOf(lvb.s8));
    }

    @Override
    public final View createView(Context context) {
        this.actionBar.setBackButtonImage(2131231246);
        this.actionBar.setAllowOverlayTitle(false);
        this.actionBar.setTitle(ag6.M0(2131752091, null));
        jwb.h(lvb.d6, null, this.actionBar);
        a aVar = this.actionBar;
        int i = lvb.G6;
        int i2 = 1;
        jwb.l(aVar, 1, i, null);
        jwb.l(this.actionBar, 3, lvb.u8, null);
        jwb.l(this.actionBar, 5, i, null);
        this.actionBar.setActionBarMenuOnItemClick(new fp2(this, (byte) 7));
        s7 a = this.actionBar.w().a(0, 2131232510);
        a.N();
        a.I = new p20(this, (byte) 8);
        a.setSearchFieldHint(ag6.M0(2131745508, null));
        this.actionBar.P(lvb.w0(null, lvb.y6, false), true);
        this.actionBar.P(lvb.w0(null, i, false), false);
        this.actionBar.setSearchCursorColor(lvb.w0(null, i, false));
        this.f = false;
        this.e = false;
        e03 e03Var = new e03(this, context, this.s, this.n);
        this.c = e03Var;
        this.d = new u42(this, context, e03Var.s);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        f54 f54Var = new f54(context, null);
        this.b = f54Var;
        f54Var.c();
        this.b.setShowAtCenter(true);
        this.b.setText(ag6.M0(2131747845, null));
        td9 td9Var = new td9(context, null);
        this.a = td9Var;
        td9Var.setSectionsType(3);
        this.a.setEmptyView(this.b);
        this.a.setVerticalScrollBarEnabled(false);
        this.a.setFastScrollEnabled(0);
        this.a.setFastScrollVisible(true);
        this.a.setLayoutManager(new g96(1, false));
        this.a.setAdapter(this.c);
        td9 td9Var2 = this.a;
        if (!ag6.a0) {
            i2 = 2;
        }
        td9Var2.setVerticalScrollbarPosition(i2);
        frameLayout.addView(this.a, j0f.c(-1.0f, -1));
        frameLayout.addView(this.b, j0f.c(-1.0f, -1));
        this.a.setOnItemClickListener(new u(this, (byte) 17));
        this.a.setOnScrollListener(new hq2(this, (byte) 3));
        return this.fragmentView;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new lwb(this.actionBar, 134217728, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.C8));
        arrayList.add(new lwb(this.actionBar, 67108864, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.D8));
        arrayList.add(new lwb(this.a, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.l7));
        arrayList.add(new lwb(this.a, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.m7));
        arrayList.add(new lwb(this.a, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.n7));
        arrayList.add(new lwb(this.b, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.c7));
        return arrayList;
    }

    @Override
    public final boolean isLightStatusBar() {
        if (mo2.h(lvb.w0(null, lvb.d6, true)) > 0.699999988079071d) {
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
                aVar.P(lvb.w0(null, lvb.y6, false), true);
                a aVar2 = this.actionBar;
                int i = lvb.G6;
                aVar2.P(lvb.w0(null, i, false), false);
                this.actionBar.setSearchCursorColor(lvb.w0(null, i, false));
            }
            td9 td9Var = this.a;
            if (td9Var != null) {
                td9Var.D1();
                if (this.a.getFastScroll() != null) {
                    this.a.getFastScroll().invalidate();
                }
            }
        } catch (Exception e) {
            ef4.g(e, true);
        }
    }
}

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
public final class r03 extends e {
    public hf9 a;
    public n54 b;
    public o03 c;
    public d52 d;
    public boolean e;
    public boolean f;
    public final boolean h;
    public boolean n;
    public q03 r;
    public final ArrayList s;

    public r03(ArrayList arrayList, boolean z) {
        super(null);
        if (arrayList != null && !arrayList.isEmpty()) {
            this.s = new ArrayList(arrayList);
        }
        this.h = z;
    }

    public static evb Z(Context context) {
        float f;
        evb evbVar = new evb(context);
        float f2 = 12.0f;
        if (kh6.a0) {
            f = 16.0f;
        } else {
            f = 12.0f;
        }
        int M = bm.M(f);
        if (!kh6.a0) {
            f2 = 16.0f;
        }
        evbVar.setPadding(M, 0, bm.M(f2), 0);
        id idVar = new id();
        idVar.b = new ux2(evbVar, (byte) 1);
        evbVar.addOnAttachStateChangeListener(idVar);
        return evbVar;
    }

    public static SpannableStringBuilder a0(n03 n03Var) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        String E0 = kh6.E0(n03Var.d);
        if (E0 != null) {
            spannableStringBuilder.append((CharSequence) E0).append((CharSequence) " ");
            spannableStringBuilder.setSpan(new m03((byte) 0), E0.length(), E0.length() + 1, 0);
        }
        spannableStringBuilder.append((CharSequence) n03Var.a);
        return spannableStringBuilder;
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(nwb.B6));
        hashSet.add(Integer.valueOf(nwb.I6));
        hashSet.add(Integer.valueOf(nwb.d7));
        hashSet.add(Integer.valueOf(nwb.i6));
        hashSet.add(Integer.valueOf(nwb.t8));
        hashSet.add(Integer.valueOf(nwb.A8));
        hashSet.add(Integer.valueOf(nwb.v8));
        hashSet.add(Integer.valueOf(nwb.s8));
    }

    @Override
    public final View createView(Context context) {
        this.actionBar.setBackButtonImage(2131231246);
        this.actionBar.setAllowOverlayTitle(false);
        this.actionBar.setTitle(kh6.M0(2131752092, null));
        lxb.h(nwb.d6, null, this.actionBar);
        a aVar = this.actionBar;
        int i = nwb.G6;
        int i2 = 1;
        lxb.l(aVar, 1, i, null);
        lxb.l(this.actionBar, 3, nwb.u8, null);
        lxb.l(this.actionBar, 5, i, null);
        this.actionBar.setActionBarMenuOnItemClick(new op2(this, (byte) 7));
        t7 a = this.actionBar.x().a(0, 2131232512);
        a.N();
        a.I = new z20(this, (byte) 8);
        a.setSearchFieldHint(kh6.M0(2131745500, null));
        this.actionBar.P(nwb.x0(null, nwb.y6, false), true);
        this.actionBar.P(nwb.x0(null, i, false), false);
        this.actionBar.setSearchCursorColor(nwb.x0(null, i, false));
        this.f = false;
        this.e = false;
        o03 o03Var = new o03(this, context, this.s, this.n);
        this.c = o03Var;
        this.d = new d52(this, context, o03Var.s);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        n54 n54Var = new n54(context, null);
        this.b = n54Var;
        n54Var.c();
        this.b.setShowAtCenter(true);
        this.b.setText(kh6.M0(2131747837, null));
        hf9 hf9Var = new hf9(context, null);
        this.a = hf9Var;
        hf9Var.setSectionsType(3);
        this.a.setEmptyView(this.b);
        this.a.setVerticalScrollBarEnabled(false);
        this.a.setFastScrollEnabled(0);
        this.a.setFastScrollVisible(true);
        this.a.setLayoutManager(new ra6(1, false));
        this.a.setAdapter(this.c);
        hf9 hf9Var2 = this.a;
        if (!kh6.a0) {
            i2 = 2;
        }
        hf9Var2.setVerticalScrollbarPosition(i2);
        frameLayout.addView(this.a, k1f.c(-1.0f, -1));
        frameLayout.addView(this.b, k1f.c(-1.0f, -1));
        this.a.setOnItemClickListener(new u(this, (byte) 17));
        this.a.setOnScrollListener(new qq2(this, (byte) 3));
        return this.fragmentView;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new nxb(this.actionBar, 134217728, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.C8));
        arrayList.add(new nxb(this.actionBar, 67108864, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.D8));
        arrayList.add(new nxb(this.a, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.l7));
        arrayList.add(new nxb(this.a, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.m7));
        arrayList.add(new nxb(this.a, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.n7));
        arrayList.add(new nxb(this.b, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.c7));
        return arrayList;
    }

    @Override
    public final boolean isLightStatusBar() {
        if (vo2.h(nwb.x0(null, nwb.d6, true)) > 0.699999988079071d) {
            return true;
        }
        return false;
    }

    @Override
    public final void onResume() {
        super.onResume();
        o03 o03Var = this.c;
        if (o03Var != null) {
            o03Var.X(false);
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            a aVar = this.actionBar;
            if (aVar != null) {
                aVar.P(nwb.x0(null, nwb.y6, false), true);
                a aVar2 = this.actionBar;
                int i = nwb.G6;
                aVar2.P(nwb.x0(null, i, false), false);
                this.actionBar.setSearchCursorColor(nwb.x0(null, i, false));
            }
            hf9 hf9Var = this.a;
            if (hf9Var != null) {
                hf9Var.E1();
                if (this.a.getFastScroll() != null) {
                    this.a.getFastScroll().invalidate();
                }
            }
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }
}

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
public final class o03 extends e {
    public ye9 a;
    public l54 b;
    public l03 c;
    public z42 d;
    public boolean e;
    public boolean f;
    public final boolean h;
    public boolean n;
    public n03 r;
    public final ArrayList s;

    public o03(ArrayList arrayList, boolean z) {
        super(null);
        if (arrayList != null && !arrayList.isEmpty()) {
            this.s = new ArrayList(arrayList);
        }
        this.h = z;
    }

    public static avb a0(Context context) {
        float f;
        avb avbVar = new avb(context);
        float f2 = 12.0f;
        if (jh6.a0) {
            f = 16.0f;
        } else {
            f = 12.0f;
        }
        int M = am.M(f);
        if (!jh6.a0) {
            f2 = 16.0f;
        }
        avbVar.setPadding(M, 0, am.M(f2), 0);
        hd hdVar = new hd();
        hdVar.b = new rx2(avbVar, (byte) 1);
        avbVar.addOnAttachStateChangeListener(hdVar);
        return avbVar;
    }

    public static SpannableStringBuilder b0(k03 k03Var) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        String E0 = jh6.E0(k03Var.d);
        if (E0 != null) {
            spannableStringBuilder.append((CharSequence) E0).append((CharSequence) " ");
            spannableStringBuilder.setSpan(new j03((byte) 0), E0.length(), E0.length() + 1, 0);
        }
        spannableStringBuilder.append((CharSequence) k03Var.a);
        return spannableStringBuilder;
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(jwb.B6));
        hashSet.add(Integer.valueOf(jwb.I6));
        hashSet.add(Integer.valueOf(jwb.d7));
        hashSet.add(Integer.valueOf(jwb.i6));
        hashSet.add(Integer.valueOf(jwb.t8));
        hashSet.add(Integer.valueOf(jwb.A8));
        hashSet.add(Integer.valueOf(jwb.v8));
        hashSet.add(Integer.valueOf(jwb.s8));
    }

    @Override
    public final View createView(Context context) {
        this.actionBar.setBackButtonImage(2131231246);
        this.actionBar.setAllowOverlayTitle(false);
        this.actionBar.setTitle(jh6.M0(2131752093, null));
        hxb.h(jwb.d6, null, this.actionBar);
        a aVar = this.actionBar;
        int i = jwb.G6;
        int i2 = 1;
        hxb.l(aVar, 1, i, null);
        hxb.l(this.actionBar, 3, jwb.u8, null);
        hxb.l(this.actionBar, 5, i, null);
        this.actionBar.setActionBarMenuOnItemClick(new ii2(this, (byte) 8));
        t7 a = this.actionBar.x().a(0, 2131232512);
        a.N();
        a.I = new y20(this, (byte) 8);
        a.setSearchFieldHint(jh6.M0(2131745492, null));
        this.actionBar.P(jwb.x0(null, jwb.y6, false), true);
        this.actionBar.P(jwb.x0(null, i, false), false);
        this.actionBar.setSearchCursorColor(jwb.x0(null, i, false));
        this.f = false;
        this.e = false;
        l03 l03Var = new l03(this, context, this.s, this.n);
        this.c = l03Var;
        this.d = new z42(this, context, l03Var.s);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        l54 l54Var = new l54(context, null);
        this.b = l54Var;
        l54Var.c();
        this.b.setShowAtCenter(true);
        this.b.setText(jh6.M0(2131747829, null));
        ye9 ye9Var = new ye9(context, null);
        this.a = ye9Var;
        ye9Var.setSectionsType(3);
        this.a.setEmptyView(this.b);
        this.a.setVerticalScrollBarEnabled(false);
        this.a.setFastScrollEnabled(0);
        this.a.setFastScrollVisible(true);
        this.a.setLayoutManager(new pa6(1, false));
        this.a.setAdapter(this.c);
        ye9 ye9Var2 = this.a;
        if (!jh6.a0) {
            i2 = 2;
        }
        ye9Var2.setVerticalScrollbarPosition(i2);
        frameLayout.addView(this.a, b1f.c(-1.0f, -1));
        frameLayout.addView(this.b, b1f.c(-1.0f, -1));
        this.a.setOnItemClickListener(new u(this, (byte) 17));
        this.a.setOnScrollListener(new pq2(this, (byte) 3));
        return this.fragmentView;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new jxb(this.actionBar, 134217728, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.C8));
        arrayList.add(new jxb(this.actionBar, 67108864, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.D8));
        arrayList.add(new jxb(this.a, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.l7));
        arrayList.add(new jxb(this.a, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.m7));
        arrayList.add(new jxb(this.a, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.n7));
        arrayList.add(new jxb(this.b, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.c7));
        return arrayList;
    }

    @Override
    public final boolean isLightStatusBar() {
        if (vo2.h(jwb.x0(null, jwb.d6, true)) > 0.699999988079071d) {
            return true;
        }
        return false;
    }

    @Override
    public final void onResume() {
        super.onResume();
        l03 l03Var = this.c;
        if (l03Var != null) {
            l03Var.X(false);
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            a aVar = this.actionBar;
            if (aVar != null) {
                aVar.P(jwb.x0(null, jwb.y6, false), true);
                a aVar2 = this.actionBar;
                int i = jwb.G6;
                aVar2.P(jwb.x0(null, i, false), false);
                this.actionBar.setSearchCursorColor(jwb.x0(null, i, false));
            }
            ye9 ye9Var = this.a;
            if (ye9Var != null) {
                ye9Var.E1();
                if (this.a.getFastScroll() != null) {
                    this.a.getFastScroll().invalidate();
                }
            }
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }
}

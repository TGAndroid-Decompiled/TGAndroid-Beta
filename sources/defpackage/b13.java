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
public final class b13 extends e {
    public ag9 a;
    public z54 b;
    public y03 c;
    public z42 d;
    public boolean e;
    public boolean f;
    public final boolean h;
    public boolean n;
    public a13 r;
    public final ArrayList s;

    public b13(ArrayList arrayList, boolean z) {
        super(null);
        if (arrayList != null && !arrayList.isEmpty()) {
            this.s = new ArrayList(arrayList);
        }
        this.h = z;
    }

    public static nwb a0(Context context) {
        float f;
        nwb nwbVar = new nwb(context);
        float f2 = 12.0f;
        if (fi6.a0) {
            f = 16.0f;
        } else {
            f = 12.0f;
        }
        int M = bm.M(f);
        if (!fi6.a0) {
            f2 = 16.0f;
        }
        nwbVar.setPadding(M, 0, bm.M(f2), 0);
        id idVar = new id();
        idVar.b = new dy2(nwbVar, (byte) 1);
        nwbVar.addOnAttachStateChangeListener(idVar);
        return nwbVar;
    }

    public static SpannableStringBuilder b0(x03 x03Var) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        String E0 = fi6.E0(x03Var.d);
        if (E0 != null) {
            spannableStringBuilder.append((CharSequence) E0).append((CharSequence) " ");
            spannableStringBuilder.setSpan(new w03((byte) 0), E0.length(), E0.length() + 1, 0);
        }
        spannableStringBuilder.append((CharSequence) x03Var.a);
        return spannableStringBuilder;
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(vxb.v6));
        hashSet.add(Integer.valueOf(vxb.C6));
        hashSet.add(Integer.valueOf(vxb.X6));
        hashSet.add(Integer.valueOf(vxb.c6));
        hashSet.add(Integer.valueOf(vxb.n8));
        hashSet.add(Integer.valueOf(vxb.u8));
        hashSet.add(Integer.valueOf(vxb.p8));
        hashSet.add(Integer.valueOf(vxb.m8));
    }

    @Override
    public final View createView(Context context) {
        this.actionBar.setBackButtonImage(2131231246);
        this.actionBar.setAllowOverlayTitle(false);
        this.actionBar.setTitle(fi6.M0(2131752093, null));
        xyb.h(vxb.X5, null, this.actionBar);
        a aVar = this.actionBar;
        int i = vxb.A6;
        int i2 = 1;
        xyb.l(aVar, 1, i, null);
        xyb.l(this.actionBar, 3, vxb.o8, null);
        xyb.l(this.actionBar, 5, i, null);
        this.actionBar.setActionBarMenuOnItemClick(new ui2(this, (byte) 8));
        t7 a = this.actionBar.x().a(0, 2131232512);
        a.N();
        a.I = new y20(this, (byte) 8);
        a.setSearchFieldHint(fi6.M0(2131745476, null));
        this.actionBar.P(vxb.v0(null, vxb.s6, false), true);
        this.actionBar.P(vxb.v0(null, i, false), false);
        this.actionBar.setSearchCursorColor(vxb.v0(null, i, false));
        this.f = false;
        this.e = false;
        y03 y03Var = new y03(this, context, this.s, this.n);
        this.c = y03Var;
        this.d = new z42(this, context, y03Var.s);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        z54 z54Var = new z54(context, null);
        this.b = z54Var;
        z54Var.c();
        this.b.setShowAtCenter(true);
        this.b.setText(fi6.M0(2131747813, null));
        ag9 ag9Var = new ag9(context, null);
        this.a = ag9Var;
        ag9Var.setSectionsType(3);
        this.a.setEmptyView(this.b);
        this.a.setVerticalScrollBarEnabled(false);
        this.a.setFastScrollEnabled(0);
        this.a.setFastScrollVisible(true);
        this.a.setLayoutManager(new lb6(1, false));
        this.a.setAdapter(this.c);
        ag9 ag9Var2 = this.a;
        if (!fi6.a0) {
            i2 = 2;
        }
        ag9Var2.setVerticalScrollbarPosition(i2);
        frameLayout.addView(this.a, x2f.c(-1.0f, -1));
        frameLayout.addView(this.b, x2f.c(-1.0f, -1));
        this.a.setOnItemClickListener(new u(this, (byte) 17));
        this.a.setOnScrollListener(new br2(this, (byte) 3));
        return this.fragmentView;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new zyb(this.actionBar, 134217728, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, vxb.w8));
        arrayList.add(new zyb(this.actionBar, 67108864, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, vxb.x8));
        arrayList.add(new zyb(this.a, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, vxb.f7));
        arrayList.add(new zyb(this.a, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, vxb.g7));
        arrayList.add(new zyb(this.a, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, vxb.h7));
        arrayList.add(new zyb(this.b, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, vxb.W6));
        return arrayList;
    }

    @Override
    public final boolean isLightStatusBar() {
        if (hp2.h(vxb.v0(null, vxb.X5, true)) > 0.699999988079071d) {
            return true;
        }
        return false;
    }

    @Override
    public final void onResume() {
        super.onResume();
        y03 y03Var = this.c;
        if (y03Var != null) {
            y03Var.X(false);
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            a aVar = this.actionBar;
            if (aVar != null) {
                aVar.P(vxb.v0(null, vxb.s6, false), true);
                a aVar2 = this.actionBar;
                int i = vxb.A6;
                aVar2.P(vxb.v0(null, i, false), false);
                this.actionBar.setSearchCursorColor(vxb.v0(null, i, false));
            }
            ag9 ag9Var = this.a;
            if (ag9Var != null) {
                ag9Var.E1();
                if (this.a.getFastScroll() != null) {
                    this.a.getFastScroll().invalidate();
                }
            }
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }
}

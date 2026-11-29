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
public final class qz2 extends e {
    public u99 a;
    public g44 b;
    public nz2 c;
    public n42 d;
    public boolean e;
    public boolean f;
    public final boolean h;
    public boolean n;
    public pz2 r;
    public final ArrayList s;

    public qz2(ArrayList arrayList, boolean z) {
        super(null);
        if (arrayList != null && !arrayList.isEmpty()) {
            this.s = new ArrayList(arrayList);
        }
        this.h = z;
    }

    public static rpb Z(Context context) {
        float f;
        rpb rpbVar = new rpb(context);
        float f2 = 12.0f;
        if (nd6.a0) {
            f = 16.0f;
        } else {
            f = 12.0f;
        }
        int L = hm.L(f);
        if (!nd6.a0) {
            f2 = 16.0f;
        }
        rpbVar.setPadding(L, 0, hm.L(f2), 0);
        xd xdVar = new xd();
        xdVar.b = new tw2(rpbVar, (byte) 1);
        rpbVar.addOnAttachStateChangeListener(xdVar);
        return rpbVar;
    }

    public static SpannableStringBuilder a0(mz2 mz2Var) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        String E0 = nd6.E0(mz2Var.d);
        if (E0 != null) {
            spannableStringBuilder.append((CharSequence) E0).append((CharSequence) " ");
            spannableStringBuilder.setSpan(new lz2((byte) 0), E0.length(), E0.length() + 1, 0);
        }
        spannableStringBuilder.append((CharSequence) mz2Var.a);
        return spannableStringBuilder;
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(brb.B6));
        hashSet.add(Integer.valueOf(brb.I6));
        hashSet.add(Integer.valueOf(brb.d7));
        hashSet.add(Integer.valueOf(brb.i6));
        hashSet.add(Integer.valueOf(brb.t8));
        hashSet.add(Integer.valueOf(brb.A8));
        hashSet.add(Integer.valueOf(brb.v8));
        hashSet.add(Integer.valueOf(brb.s8));
    }

    @Override
    public final View createView(Context context) {
        this.actionBar.setBackButtonImage(2131231244);
        this.actionBar.setAllowOverlayTitle(false);
        this.actionBar.setTitle(nd6.M0(2131752067, null));
        asb.h(brb.d6, null, this.actionBar);
        a aVar = this.actionBar;
        int i = brb.G6;
        int i2 = 1;
        asb.l(aVar, 1, i, null);
        asb.l(this.actionBar, 3, brb.u8, null);
        asb.l(this.actionBar, 5, i, null);
        this.actionBar.setActionBarMenuOnItemClick(new qh2(this, (byte) 8));
        r7 a = this.actionBar.u().a(0, 2131232503);
        a.N();
        a.I = new q20(this, (byte) 8);
        a.setSearchFieldHint(nd6.M0(2131745532, null));
        this.actionBar.M(brb.w0(null, brb.y6, false), true);
        this.actionBar.M(brb.w0(null, i, false), false);
        this.actionBar.setSearchCursorColor(brb.w0(null, i, false));
        this.f = false;
        this.e = false;
        nz2 nz2Var = new nz2(this, context, this.s, this.n);
        this.c = nz2Var;
        this.d = new n42(this, context, nz2Var.s);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        g44 g44Var = new g44(context, null);
        this.b = g44Var;
        g44Var.c();
        this.b.setShowAtCenter(true);
        this.b.setText(nd6.M0(2131747866, null));
        u99 u99Var = new u99(context, null);
        this.a = u99Var;
        u99Var.setSectionsType(3);
        this.a.setEmptyView(this.b);
        this.a.setVerticalScrollBarEnabled(false);
        this.a.setFastScrollEnabled(0);
        this.a.setFastScrollVisible(true);
        this.a.setLayoutManager(new v66(1, false));
        this.a.setAdapter(this.c);
        u99 u99Var2 = this.a;
        if (!nd6.a0) {
            i2 = 2;
        }
        u99Var2.setVerticalScrollbarPosition(i2);
        frameLayout.addView(this.a, dve.c(-1.0f, -1));
        frameLayout.addView(this.b, dve.c(-1.0f, -1));
        this.a.setOnItemClickListener(new u(this, (byte) 18));
        this.a.setOnScrollListener(new wp2(this, (byte) 3));
        return this.fragmentView;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new csb(this.actionBar, 134217728, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.C8));
        arrayList.add(new csb(this.actionBar, 67108864, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.D8));
        arrayList.add(new csb(this.a, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.l7));
        arrayList.add(new csb(this.a, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.m7));
        arrayList.add(new csb(this.a, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.n7));
        arrayList.add(new csb(this.b, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.c7));
        return arrayList;
    }

    @Override
    public final boolean isLightStatusBar() {
        if (co2.h(brb.w0(null, brb.d6, true)) > 0.699999988079071d) {
            return true;
        }
        return false;
    }

    @Override
    public final void onResume() {
        super.onResume();
        nz2 nz2Var = this.c;
        if (nz2Var != null) {
            nz2Var.X(false);
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            a aVar = this.actionBar;
            if (aVar != null) {
                aVar.M(brb.w0(null, brb.y6, false), true);
                a aVar2 = this.actionBar;
                int i = brb.G6;
                aVar2.M(brb.w0(null, i, false), false);
                this.actionBar.setSearchCursorColor(brb.w0(null, i, false));
            }
            u99 u99Var = this.a;
            if (u99Var != null) {
                u99Var.z1();
                if (this.a.getFastScroll() != null) {
                    this.a.getFastScroll().invalidate();
                }
            }
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }
}

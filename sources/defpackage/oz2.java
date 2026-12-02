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
public final class oz2 extends e {
    public ub9 a;
    public j44 b;
    public lz2 c;
    public h42 d;
    public boolean e;
    public boolean f;
    public final boolean h;
    public boolean n;
    public nz2 r;
    public final ArrayList s;

    public oz2(ArrayList arrayList, boolean z) {
        super(null);
        if (arrayList != null && !arrayList.isEmpty()) {
            this.s = new ArrayList(arrayList);
        }
        this.h = z;
    }

    public static vrb Z(Context context) {
        float f;
        vrb vrbVar = new vrb(context);
        float f2 = 12.0f;
        if (ue6.a0) {
            f = 16.0f;
        } else {
            f = 12.0f;
        }
        int M = gl.M(f);
        if (!ue6.a0) {
            f2 = 16.0f;
        }
        vrbVar.setPadding(M, 0, gl.M(f2), 0);
        wc wcVar = new wc();
        wcVar.b = new rw2(vrbVar, (byte) 1);
        vrbVar.addOnAttachStateChangeListener(wcVar);
        return vrbVar;
    }

    public static SpannableStringBuilder a0(kz2 kz2Var) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        String E0 = ue6.E0(kz2Var.d);
        if (E0 != null) {
            spannableStringBuilder.append((CharSequence) E0).append((CharSequence) " ");
            spannableStringBuilder.setSpan(new jz2((byte) 0), E0.length(), E0.length() + 1, 0);
        }
        spannableStringBuilder.append((CharSequence) kz2Var.a);
        return spannableStringBuilder;
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(etb.B6));
        hashSet.add(Integer.valueOf(etb.I6));
        hashSet.add(Integer.valueOf(etb.d7));
        hashSet.add(Integer.valueOf(etb.i6));
        hashSet.add(Integer.valueOf(etb.t8));
        hashSet.add(Integer.valueOf(etb.A8));
        hashSet.add(Integer.valueOf(etb.v8));
        hashSet.add(Integer.valueOf(etb.s8));
    }

    @Override
    public final View createView(Context context) {
        this.actionBar.setBackButtonImage(2131231246);
        this.actionBar.setAllowOverlayTitle(false);
        this.actionBar.setTitle(ue6.M0(2131752091, null));
        cub.h(etb.d6, null, this.actionBar);
        a aVar = this.actionBar;
        int i = etb.G6;
        int i2 = 1;
        cub.l(aVar, 1, i, null);
        cub.l(this.actionBar, 3, etb.u8, null);
        cub.l(this.actionBar, 5, i, null);
        this.actionBar.setActionBarMenuOnItemClick(new ro2(this, (byte) 7));
        r7 a = this.actionBar.x().a(0, 2131232506);
        a.N();
        a.I = new b20(this, (byte) 8);
        a.setSearchFieldHint(ue6.M0(2131745551, null));
        this.actionBar.P(etb.w0(null, etb.y6, false), true);
        this.actionBar.P(etb.w0(null, i, false), false);
        this.actionBar.setSearchCursorColor(etb.w0(null, i, false));
        this.f = false;
        this.e = false;
        lz2 lz2Var = new lz2(this, context, this.s, this.n);
        this.c = lz2Var;
        this.d = new h42(this, context, lz2Var.s);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        j44 j44Var = new j44(context, null);
        this.b = j44Var;
        j44Var.c();
        this.b.setShowAtCenter(true);
        this.b.setText(ue6.M0(2131747885, null));
        ub9 ub9Var = new ub9(context, null);
        this.a = ub9Var;
        ub9Var.setSectionsType(3);
        this.a.setEmptyView(this.b);
        this.a.setVerticalScrollBarEnabled(false);
        this.a.setFastScrollEnabled(0);
        this.a.setFastScrollVisible(true);
        this.a.setLayoutManager(new a86(1, false));
        this.a.setAdapter(this.c);
        ub9 ub9Var2 = this.a;
        if (!ue6.a0) {
            i2 = 2;
        }
        ub9Var2.setVerticalScrollbarPosition(i2);
        frameLayout.addView(this.a, vxe.c(-1.0f, -1));
        frameLayout.addView(this.b, vxe.c(-1.0f, -1));
        this.a.setOnItemClickListener(new u(this, (byte) 17));
        this.a.setOnScrollListener(new tp2(this, (byte) 3));
        return this.fragmentView;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new eub(this.actionBar, 134217728, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.C8));
        arrayList.add(new eub(this.actionBar, 67108864, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.D8));
        arrayList.add(new eub(this.a, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.l7));
        arrayList.add(new eub(this.a, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.m7));
        arrayList.add(new eub(this.a, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.n7));
        arrayList.add(new eub(this.b, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.c7));
        return arrayList;
    }

    @Override
    public final boolean isLightStatusBar() {
        if (yn2.h(etb.w0(null, etb.d6, true)) > 0.699999988079071d) {
            return true;
        }
        return false;
    }

    @Override
    public final void onResume() {
        super.onResume();
        lz2 lz2Var = this.c;
        if (lz2Var != null) {
            lz2Var.X(false);
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            a aVar = this.actionBar;
            if (aVar != null) {
                aVar.P(etb.w0(null, etb.y6, false), true);
                a aVar2 = this.actionBar;
                int i = etb.G6;
                aVar2.P(etb.w0(null, i, false), false);
                this.actionBar.setSearchCursorColor(etb.w0(null, i, false));
            }
            ub9 ub9Var = this.a;
            if (ub9Var != null) {
                ub9Var.D1();
                if (this.a.getFastScroll() != null) {
                    this.a.getFastScroll().invalidate();
                }
            }
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }
}

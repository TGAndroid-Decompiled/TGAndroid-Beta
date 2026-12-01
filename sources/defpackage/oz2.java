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
    public tb9 a;
    public k44 b;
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

    public static trb Y(Context context) {
        float f;
        trb trbVar = new trb(context);
        float f2 = 12.0f;
        if (ve6.a0) {
            f = 16.0f;
        } else {
            f = 12.0f;
        }
        int M = gl.M(f);
        if (!ve6.a0) {
            f2 = 16.0f;
        }
        trbVar.setPadding(M, 0, gl.M(f2), 0);
        wc wcVar = new wc();
        wcVar.b = new rw2(trbVar, (byte) 1);
        trbVar.addOnAttachStateChangeListener(wcVar);
        return trbVar;
    }

    public static SpannableStringBuilder Z(kz2 kz2Var) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        String E0 = ve6.E0(kz2Var.d);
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
        hashSet.add(Integer.valueOf(ctb.B6));
        hashSet.add(Integer.valueOf(ctb.I6));
        hashSet.add(Integer.valueOf(ctb.d7));
        hashSet.add(Integer.valueOf(ctb.i6));
        hashSet.add(Integer.valueOf(ctb.t8));
        hashSet.add(Integer.valueOf(ctb.A8));
        hashSet.add(Integer.valueOf(ctb.v8));
        hashSet.add(Integer.valueOf(ctb.s8));
    }

    @Override
    public final View createView(Context context) {
        this.actionBar.setBackButtonImage(2131231246);
        this.actionBar.setAllowOverlayTitle(false);
        this.actionBar.setTitle(ve6.M0(2131752091, null));
        aub.h(ctb.d6, null, this.actionBar);
        a aVar = this.actionBar;
        int i = ctb.G6;
        int i2 = 1;
        aub.l(aVar, 1, i, null);
        aub.l(this.actionBar, 3, ctb.u8, null);
        aub.l(this.actionBar, 5, i, null);
        this.actionBar.setActionBarMenuOnItemClick(new ro2(this, (byte) 7));
        r7 a = this.actionBar.x().a(0, 2131232505);
        a.N();
        a.I = new b20(this, (byte) 8);
        a.setSearchFieldHint(ve6.M0(2131745556, null));
        this.actionBar.P(ctb.w0(null, ctb.y6, false), true);
        this.actionBar.P(ctb.w0(null, i, false), false);
        this.actionBar.setSearchCursorColor(ctb.w0(null, i, false));
        this.f = false;
        this.e = false;
        lz2 lz2Var = new lz2(this, context, this.s, this.n);
        this.c = lz2Var;
        this.d = new h42(this, context, lz2Var.s);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        k44 k44Var = new k44(context, null);
        this.b = k44Var;
        k44Var.c();
        this.b.setShowAtCenter(true);
        this.b.setText(ve6.M0(2131747890, null));
        tb9 tb9Var = new tb9(context, null);
        this.a = tb9Var;
        tb9Var.setSectionsType(3);
        this.a.setEmptyView(this.b);
        this.a.setVerticalScrollBarEnabled(false);
        this.a.setFastScrollEnabled(0);
        this.a.setFastScrollVisible(true);
        this.a.setLayoutManager(new b86(1, false));
        this.a.setAdapter(this.c);
        tb9 tb9Var2 = this.a;
        if (!ve6.a0) {
            i2 = 2;
        }
        tb9Var2.setVerticalScrollbarPosition(i2);
        frameLayout.addView(this.a, uxe.c(-1.0f, -1));
        frameLayout.addView(this.b, uxe.c(-1.0f, -1));
        this.a.setOnItemClickListener(new u(this, (byte) 17));
        this.a.setOnScrollListener(new tp2(this, (byte) 3));
        return this.fragmentView;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new cub(this.actionBar, 134217728, (Class[]) null, (Paint) null, (Drawable[]) null, (bub) null, ctb.C8));
        arrayList.add(new cub(this.actionBar, 67108864, (Class[]) null, (Paint) null, (Drawable[]) null, (bub) null, ctb.D8));
        arrayList.add(new cub(this.a, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (bub) null, ctb.l7));
        arrayList.add(new cub(this.a, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (bub) null, ctb.m7));
        arrayList.add(new cub(this.a, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (bub) null, ctb.n7));
        arrayList.add(new cub(this.b, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (bub) null, ctb.c7));
        return arrayList;
    }

    @Override
    public final boolean isLightStatusBar() {
        if (yn2.h(ctb.w0(null, ctb.d6, true)) > 0.699999988079071d) {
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
                aVar.P(ctb.w0(null, ctb.y6, false), true);
                a aVar2 = this.actionBar;
                int i = ctb.G6;
                aVar2.P(ctb.w0(null, i, false), false);
                this.actionBar.setSearchCursorColor(ctb.w0(null, i, false));
            }
            tb9 tb9Var = this.a;
            if (tb9Var != null) {
                tb9Var.D1();
                if (this.a.getFastScroll() != null) {
                    this.a.getFastScroll().invalidate();
                }
            }
        } catch (Exception e) {
            ae4.g(e, true);
        }
    }
}

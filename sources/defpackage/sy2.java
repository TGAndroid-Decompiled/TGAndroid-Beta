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
public final class sy2 extends e {
    public rb9 a;
    public j44 b;
    public py2 c;
    public q32 d;
    public boolean e;
    public boolean f;
    public final boolean h;
    public boolean n;
    public ry2 r;
    public final ArrayList s;

    public sy2(ArrayList arrayList, boolean z) {
        super(null);
        if (arrayList != null && !arrayList.isEmpty()) {
            this.s = new ArrayList(arrayList);
        }
        this.h = z;
    }

    public static pte e0(Context context) {
        float f;
        pte pteVar = new pte(context);
        float f2 = 12.0f;
        if (rf6.a0) {
            f = 16.0f;
        } else {
            f = 12.0f;
        }
        int M = pm.M(f);
        if (!rf6.a0) {
            f2 = 16.0f;
        }
        pteVar.setPadding(M, 0, pm.M(f2), 0);
        ie ieVar = new ie();
        ieVar.b = new wv2(pteVar, (byte) 1);
        pteVar.addOnAttachStateChangeListener(ieVar);
        return pteVar;
    }

    public static SpannableStringBuilder f0(oy2 oy2Var) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        String E0 = rf6.E0(oy2Var.d);
        if (E0 != null) {
            spannableStringBuilder.append((CharSequence) E0).append((CharSequence) " ");
            spannableStringBuilder.setSpan(new ny2((byte) 0), E0.length(), E0.length() + 1, 0);
        }
        spannableStringBuilder.append((CharSequence) oy2Var.a);
        return spannableStringBuilder;
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(ave.v6));
        hashSet.add(Integer.valueOf(ave.C6));
        hashSet.add(Integer.valueOf(ave.X6));
        hashSet.add(Integer.valueOf(ave.c6));
        hashSet.add(Integer.valueOf(ave.n8));
        hashSet.add(Integer.valueOf(ave.u8));
        hashSet.add(Integer.valueOf(ave.p8));
        hashSet.add(Integer.valueOf(ave.m8));
    }

    @Override
    public final View createView(Context context) {
        this.actionBar.setBackButtonImage(2131231249);
        this.actionBar.setAllowOverlayTitle(false);
        this.actionBar.setTitle(rf6.M0(2131752057, null));
        bwe.h(ave.X5, null, this.actionBar);
        a aVar = this.actionBar;
        int i = ave.A6;
        int i2 = 1;
        bwe.l(aVar, 1, i, null);
        bwe.l(this.actionBar, 3, ave.o8, null);
        bwe.l(this.actionBar, 5, i, null);
        this.actionBar.setActionBarMenuOnItemClick(new tg2(this, (byte) 8));
        t7 a = this.actionBar.y().a(0, 2131232517);
        a.O();
        a.L = new n30(this, (byte) 8);
        a.setSearchFieldHint(rf6.M0(2131745365, null));
        this.actionBar.P(ave.v0(null, ave.s6, false), true);
        this.actionBar.P(ave.v0(null, i, false), false);
        this.actionBar.setSearchCursorColor(ave.v0(null, i, false));
        this.f = false;
        this.e = false;
        py2 py2Var = new py2(this, context, this.s, this.n);
        this.c = py2Var;
        this.d = new q32(this, context, py2Var.s);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        j44 j44Var = new j44(context, null);
        this.b = j44Var;
        j44Var.c();
        this.b.setShowAtCenter(true);
        this.b.setText(rf6.M0(2131747703, null));
        rb9 rb9Var = new rb9(context, null);
        this.a = rb9Var;
        rb9Var.setSectionsType(3);
        this.a.setEmptyView(this.b);
        this.a.setVerticalScrollBarEnabled(false);
        this.a.setFastScrollEnabled(0);
        this.a.setFastScrollVisible(true);
        this.a.setLayoutManager(new l86(1, false));
        this.a.setAdapter(this.c);
        rb9 rb9Var2 = this.a;
        if (!rf6.a0) {
            i2 = 2;
        }
        rb9Var2.setVerticalScrollbarPosition(i2);
        frameLayout.addView(this.a, g2i.c(-1.0f, -1));
        frameLayout.addView(this.b, g2i.c(-1.0f, -1));
        this.a.setOnItemClickListener(new t(this, (byte) 18));
        this.a.setOnScrollListener(new qo2(this, (byte) 4));
        return this.fragmentView;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new dwe(this.actionBar, 134217728, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.w8));
        arrayList.add(new dwe(this.actionBar, 67108864, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.x8));
        arrayList.add(new dwe(this.a, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.f7));
        arrayList.add(new dwe(this.a, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.g7));
        arrayList.add(new dwe(this.a, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.h7));
        arrayList.add(new dwe(this.b, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.W6));
        return arrayList;
    }

    @Override
    public final boolean isLightStatusBar() {
        if (en2.h(ave.v0(null, ave.X5, true)) > 0.699999988079071d) {
            return true;
        }
        return false;
    }

    @Override
    public final void onResume() {
        super.onResume();
        py2 py2Var = this.c;
        if (py2Var != null) {
            py2Var.X(false);
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            a aVar = this.actionBar;
            if (aVar != null) {
                aVar.P(ave.v0(null, ave.s6, false), true);
                a aVar2 = this.actionBar;
                int i = ave.A6;
                aVar2.P(ave.v0(null, i, false), false);
                this.actionBar.setSearchCursorColor(ave.v0(null, i, false));
            }
            rb9 rb9Var = this.a;
            if (rb9Var != null) {
                rb9Var.F1();
                if (this.a.getFastScroll() != null) {
                    this.a.getFastScroll().invalidate();
                }
            }
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }
}

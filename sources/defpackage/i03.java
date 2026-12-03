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
public final class i03 extends e {
    public mc9 a;
    public f54 b;
    public f03 c;
    public v42 d;
    public boolean e;
    public boolean f;
    public final boolean h;
    public boolean n;
    public h03 r;
    public final ArrayList s;

    public i03(ArrayList arrayList, boolean z) {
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
        if (qf6.a0) {
            f = 16.0f;
        } else {
            f = 12.0f;
        }
        int M = pl.M(f);
        if (!qf6.a0) {
            f2 = 16.0f;
        }
        osbVar.setPadding(M, 0, pl.M(f2), 0);
        fd fdVar = new fd();
        fdVar.b = new lx2(osbVar, (byte) 1);
        osbVar.addOnAttachStateChangeListener(fdVar);
        return osbVar;
    }

    public static SpannableStringBuilder a0(e03 e03Var) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        String E0 = qf6.E0(e03Var.d);
        if (E0 != null) {
            spannableStringBuilder.append((CharSequence) E0).append((CharSequence) " ");
            spannableStringBuilder.setSpan(new d03((byte) 0), E0.length(), E0.length() + 1, 0);
        }
        spannableStringBuilder.append((CharSequence) e03Var.a);
        return spannableStringBuilder;
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(wtb.B6));
        hashSet.add(Integer.valueOf(wtb.I6));
        hashSet.add(Integer.valueOf(wtb.d7));
        hashSet.add(Integer.valueOf(wtb.i6));
        hashSet.add(Integer.valueOf(wtb.t8));
        hashSet.add(Integer.valueOf(wtb.A8));
        hashSet.add(Integer.valueOf(wtb.v8));
        hashSet.add(Integer.valueOf(wtb.s8));
    }

    @Override
    public final View createView(Context context) {
        this.actionBar.setBackButtonImage(2131231246);
        this.actionBar.setAllowOverlayTitle(false);
        this.actionBar.setTitle(qf6.M0(2131752091, null));
        uub.h(wtb.d6, null, this.actionBar);
        a aVar = this.actionBar;
        int i = wtb.G6;
        int i2 = 1;
        uub.l(aVar, 1, i, null);
        uub.l(this.actionBar, 3, wtb.u8, null);
        uub.l(this.actionBar, 5, i, null);
        this.actionBar.setActionBarMenuOnItemClick(new fp2(this, (byte) 7));
        r7 a = this.actionBar.w().a(0, 2131232506);
        a.N();
        a.I = new p20(this, (byte) 8);
        a.setSearchFieldHint(qf6.M0(2131745549, null));
        this.actionBar.P(wtb.w0(null, wtb.y6, false), true);
        this.actionBar.P(wtb.w0(null, i, false), false);
        this.actionBar.setSearchCursorColor(wtb.w0(null, i, false));
        this.f = false;
        this.e = false;
        f03 f03Var = new f03(this, context, this.s, this.n);
        this.c = f03Var;
        this.d = new v42(this, context, f03Var.s);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        f54 f54Var = new f54(context, null);
        this.b = f54Var;
        f54Var.c();
        this.b.setShowAtCenter(true);
        this.b.setText(qf6.M0(2131747885, null));
        mc9 mc9Var = new mc9(context, null);
        this.a = mc9Var;
        mc9Var.setSectionsType(3);
        this.a.setEmptyView(this.b);
        this.a.setVerticalScrollBarEnabled(false);
        this.a.setFastScrollEnabled(0);
        this.a.setFastScrollVisible(true);
        this.a.setLayoutManager(new w86(1, false));
        this.a.setAdapter(this.c);
        mc9 mc9Var2 = this.a;
        if (!qf6.a0) {
            i2 = 2;
        }
        mc9Var2.setVerticalScrollbarPosition(i2);
        frameLayout.addView(this.a, sye.c(-1.0f, -1));
        frameLayout.addView(this.b, sye.c(-1.0f, -1));
        this.a.setOnItemClickListener(new u(this, (byte) 17));
        this.a.setOnScrollListener(new hq2(this, (byte) 3));
        return this.fragmentView;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new wub(this.actionBar, 134217728, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.C8));
        arrayList.add(new wub(this.actionBar, 67108864, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.D8));
        arrayList.add(new wub(this.a, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.l7));
        arrayList.add(new wub(this.a, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.m7));
        arrayList.add(new wub(this.a, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.n7));
        arrayList.add(new wub(this.b, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.c7));
        return arrayList;
    }

    @Override
    public final boolean isLightStatusBar() {
        if (mo2.h(wtb.w0(null, wtb.d6, true)) > 0.699999988079071d) {
            return true;
        }
        return false;
    }

    @Override
    public final void onResume() {
        super.onResume();
        f03 f03Var = this.c;
        if (f03Var != null) {
            f03Var.X(false);
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            a aVar = this.actionBar;
            if (aVar != null) {
                aVar.P(wtb.w0(null, wtb.y6, false), true);
                a aVar2 = this.actionBar;
                int i = wtb.G6;
                aVar2.P(wtb.w0(null, i, false), false);
                this.actionBar.setSearchCursorColor(wtb.w0(null, i, false));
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

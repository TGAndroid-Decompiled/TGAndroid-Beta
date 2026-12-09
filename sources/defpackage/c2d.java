package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Wallet.c;
public final class c2d extends dic implements zu7 {
    public final ArrayList e = new ArrayList();
    public boolean f;

    public static LinearLayout i0(Activity activity, iwb iwbVar, int i, String str) {
        LinearLayout l = lu2.l(activity, 0);
        l.setPadding(0, bm.M(8.0f), 0, bm.M(8.0f));
        ImageView imageView = new ImageView(activity);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        int i2 = nwb.G6;
        lxb.s(imageView, i2, iwbVar, PorterDuff.Mode.SRC_IN);
        imageView.setImageResource(i);
        l.addView(imageView, k1f.t(28, 28, 16, 0, 0, 14, 0));
        TextView textView = new TextView(activity);
        textView.setTextSize(1, 14.0f);
        lxb.X(textView, i2, iwbVar);
        textView.setText(bm.V2(str));
        l.addView(textView, k1f.p(-1, -2, 1.0f, 16));
        return l;
    }

    public static LinearLayout j0(int i, int i2, iwb iwbVar, Context context, ArrayList arrayList) {
        LinearLayout j = op9.j(context, 1);
        int i3 = i;
        while (i3 < i2) {
            LinearLayout linearLayout = new LinearLayout(context);
            int i4 = 0;
            linearLayout.setOrientation(0);
            linearLayout.setGravity(16);
            TextView textView = new TextView(context);
            textView.setTextSize(1, 15.0f);
            textView.setGravity(8388613);
            textView.setIncludeFontPadding(false);
            textView.setLineSpacing(0.0f, 1.0f);
            lxb.X(textView, nwb.z6, iwbVar);
            StringBuilder sb = new StringBuilder();
            int i5 = i3 + 1;
            sb.append(i5);
            sb.append(".");
            textView.setText(sb.toString());
            TextView m = js8.m(linearLayout, textView, k1f.t(26, -2, 8388613, 0, 0, 6, 0), context);
            m.setTextSize(1, 15.0f);
            m.setTypeface(bm.o());
            m.setIncludeFontPadding(false);
            m.setLineSpacing(0.0f, 1.0f);
            lxb.X(m, nwb.G6, iwbVar);
            m.setText((CharSequence) arrayList.get(i3));
            linearLayout.addView(m, k1f.o(-2, -2));
            if (i3 != i) {
                i4 = 10;
            }
            j.addView(linearLayout, k1f.t(-2, -2, 8388611, 0, i4, 0, 0));
            i3 = i5;
        }
        return j;
    }

    public static void k0(Activity activity, ArrayList arrayList, iwb iwbVar, gwc gwcVar) {
        vy0 vy0Var;
        vy0 i = js8.i(activity, false, 1, iwbVar);
        LinearLayout l = lu2.l(activity, 1);
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(1);
        linearLayout.setPadding(0, bm.M(24.0f), 0, 0);
        lf0 lf0Var = new lf0(activity);
        lf0Var.setAspectFit(true);
        lf0Var.getImageReceiver().d = bm.u0();
        dy6.d0(bm.u0()).f2(lf0Var, "RestrictedEmoji", "📝", "100_100");
        linearLayout.addView(lf0Var, k1f.t(100, 100, 1, 0, 0, 0, 12));
        TextView textView = new TextView(activity);
        textView.setTextSize(1, 17.0f);
        textView.setTypeface(bm.o());
        textView.setGravity(1);
        js8.x(textView, nwb.G6, iwbVar, null, 2131742446);
        linearLayout.addView(textView, k1f.t(-2, -2, 1, 0, 0, 0, 0));
        TextView textView2 = new TextView(activity);
        textView2.setTextSize(1, 14.0f);
        textView2.setGravity(1);
        js8.x(textView2, nwb.z6, iwbVar, null, 2131742601);
        textView2.setMaxWidth(bm.M(330.0f));
        textView2.setPadding(bm.M(12.0f), bm.M(4.0f), bm.M(12.0f), 0);
        textView2.setGravity(1);
        linearLayout.addView(textView2, k1f.r(-2, -2, 1));
        LinearLayout linearLayout2 = new LinearLayout(activity);
        linearLayout2.setOrientation(1);
        linearLayout2.setGravity(1);
        LinearLayout linearLayout3 = new LinearLayout(activity);
        linearLayout3.setOrientation(0);
        linearLayout3.setGravity(1);
        int size = (arrayList.size() + 1) / 2;
        LinearLayout j0 = j0(0, size, iwbVar, activity, arrayList);
        LinearLayout j02 = j0(size, arrayList.size(), iwbVar, activity, arrayList);
        linearLayout3.addView(j0, k1f.p(0, -2, 1.0f, 48));
        linearLayout3.addView(new View(activity), k1f.o(10, 0));
        linearLayout3.addView(j02, k1f.p(0, -2, 1.0f, 48));
        linearLayout2.addView(linearLayout3, k1f.r(-1, -2, 1));
        linearLayout.addView(linearLayout2, k1f.k(40.0f, 32.0f, 40.0f, 28.0f, -1, -2));
        l.addView(linearLayout, k1f.o(-1, -2));
        l61 l61Var = new l61(iwbVar, activity, true);
        l61Var.setRoundRadius(24);
        l.addView(l61Var, k1f.d(-1, 48.0f, 1, 14.0f, 14.0f, 14.0f, 14.0f));
        i.N = l;
        i.G();
        if (gwcVar != null) {
            int i2 = nwb.q7;
            l61Var.setColor(nwb.w0(i2, iwbVar));
            if (l61Var.getBackground() != null) {
                Drawable background = l61Var.getBackground();
                hxb M = lxb.M(i2);
                l61Var.setBackground(background);
                lxb.j(l61Var, background, M, null, iwbVar);
            }
            l61Var.setText(kh6.M0(2131742726, null));
            vy0Var = i;
            l61Var.setOnClickListener(new wg(activity, iwbVar, gwcVar, vy0Var, (byte) 19));
        } else {
            vy0Var = i;
            l61Var.setText(kh6.M0(2131742712, null));
            l61Var.setOnClickListener(new lh(vy0Var, (byte) 8));
        }
        vy0Var.show();
    }

    public static void l0(Activity activity, iwb iwbVar, glc glcVar) {
        vy0 i = js8.i(activity, false, 1, iwbVar);
        LinearLayout l = lu2.l(activity, 1);
        l.setPadding(0, 0, 0, bm.M(8.0f));
        LinearLayout l2 = lu2.l(activity, 1);
        l2.setPadding(bm.M(36.0f), 0, bm.M(36.0f), 0);
        e6c e6cVar = new e6c(activity, iwbVar);
        e6cVar.setPadding(bm.M(0.0f), bm.M(24.0f), bm.M(0.0f), bm.M(4.0f));
        e6cVar.setEmojiSize(100);
        lf0 lf0Var = e6cVar.b;
        lf0Var.getImageReceiver().d = bm.u0();
        dy6.d0(bm.u0()).f2(lf0Var, "RestrictedEmoji", "📝", "100_100");
        l2.addView(e6cVar, k1f.r(-1, -2, 7));
        String M0 = kh6.M0(2131742598, null);
        ic6 ic6Var = e6cVar.c;
        CharSequence m = dy3.m(M0, ic6Var.getPaint().getFontMetricsInt(), false, null, 0);
        String M02 = kh6.M0(2131742599, null);
        ic6 ic6Var2 = e6cVar.d;
        e6cVar.a(m, dy3.m(M02, ic6Var2.getPaint().getFontMetricsInt(), false, null, 0));
        lxb.X(ic6Var, nwb.G6, iwbVar);
        lxb.X(ic6Var2, nwb.z6, iwbVar);
        dv7.i(ic6Var);
        dv7.i(ic6Var2);
        l2.addView(i0(activity, iwbVar, 2131232864, kh6.M0(2131742597, null)));
        l2.addView(i0(activity, iwbVar, 2131232868, kh6.M0(2131742602, null)));
        l2.addView(i0(activity, iwbVar, 2131232866, kh6.M0(2131742596, null)));
        l.addView(l2, k1f.o(-1, -2));
        l61 l61Var = new l61(iwbVar, activity, true);
        l61Var.setRoundRadius(24);
        l61Var.i(kh6.M0(2131742600, null), false, true);
        l.addView(l61Var, k1f.d(-1, 48.0f, 7, 14.0f, 14.0f, 14.0f, 0.0f));
        i.N = l;
        i.G();
        l61Var.setOnClickListener(new wg(l61Var, glcVar, i, iwbVar, (byte) 20));
        i.show();
    }

    @Override
    public final CharSequence a0() {
        return kh6.M0(2131742663, null);
    }

    @Override
    public final void b0(sgc sgcVar, View view) {
        int i = sgcVar.d;
        if (i == 1) {
            c D = c.D(this.currentAccount);
            if (D.f()) {
                w1d w1dVar = new w1d();
                w1dVar.s = D.E();
                presentFragment(w1dVar);
                return;
            }
            l0(getParentActivity(), getResourceProvider(), new x1d(this, (byte) 0));
        } else if (i == 3) {
            c D2 = c.D(this.currentAccount);
            de deVar = new de(3, null, getParentActivity());
            deVar.r(500L);
            p pVar = new p(this, deVar, D2, (byte) 29);
            c.S("emulate disable backup: when ready");
            di4 di4Var = new di4(D2, pVar, (byte) 20);
            if (D2.P() && D2.f != null) {
                di4Var.run();
            } else {
                D2.x.add(new WeakReference(di4Var));
            }
        } else if (i == 2) {
            c D3 = c.D(this.currentAccount);
            x1d x1dVar = new x1d(this, (byte) 1);
            c.S("enable backup: when ready...");
            D3.D0(new di4(D3, x1dVar, (byte) 18));
        } else if (i == 4) {
            Activity parentActivity = getParentActivity();
            String M0 = kh6.M0(2131742722, null);
            String M02 = kh6.M0(2131742723, null);
            boolean z = o21.a;
            de f0 = dk.f0(parentActivity, M0, M02, null, kh6.M0(2131742725, null), new x1d(this, (byte) 2), getResourceProvider(), false);
            TextView textView = (TextView) f0.d(-1);
            if (textView != null) {
                lxb.X(textView, nwb.q7, f0.j1);
            }
        } else if (sgcVar.I(a2d.class)) {
            String charSequence = sgcVar.m.toString();
            l0(getParentActivity(), getResourceProvider(), new tv0(this, c.D(this.currentAccount), charSequence, new x85(this.currentAccount, getParentActivity(), charSequence), (byte) 24));
        }
    }

    @Override
    public final boolean c0(sgc sgcVar, View view) {
        return false;
    }

    @Override
    public final View createView(Context context) {
        this.fragmentView = super.createView(context);
        this.actionBar.setAdaptiveBackground(this.a);
        this.a.y1();
        this.a.setClipToPadding(false);
        return this.fragmentView;
    }

    public final void d0() {
        ozc.O0(this.currentAccount, getResourceProvider(), getParentActivity());
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        za zaVar;
        if (i == dv7.e4 && (zaVar = this.a) != null) {
            zaVar.h3.O(true);
        }
    }

    public final void e0(Boolean bool) {
        c D = c.D(this.currentAccount);
        if (bool.booleanValue()) {
            boolean z = o21.a;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
        alertDialog$Builder.a.S = kh6.M0(2131742594, null);
        alertDialog$Builder.j(kh6.M0(2131742735, null), new ic8(this, bool, D, (byte) 22));
        alertDialog$Builder.g(kh6.M0(2131742675, null), new v7a(this, bool, (byte) 24));
        alertDialog$Builder.o();
    }

    public final void f0(glc glcVar, x85 x85Var, h85 h85Var) {
        if (h85Var == null) {
            glcVar.a("STORAGE_FAILED");
            return;
        }
        glcVar.a(null);
        ArrayList f = h85Var.f();
        Activity parentActivity = getParentActivity();
        iwb iwbVar = this.resourceProvider;
        boolean z = o21.a;
        k0(parentActivity, f, iwbVar, new gwc(this, x85Var, (byte) 19));
    }

    public final void g0(glc glcVar, h85 h85Var, String str) {
        if (str != null) {
            glcVar.a(str);
        } else if (h85Var == null) {
            glcVar.a("WORDS_NULL");
        } else {
            glcVar.a(null);
            k0(getParentActivity(), h85Var.f(), this.resourceProvider, null);
        }
    }

    public final void h0(glc glcVar) {
        c.D(this.currentAccount).F(true, false, false, new lg7(this, glcVar, (byte) 19));
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, dv7.e4);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, dv7.e4);
        this.f = true;
        ArrayList arrayList = this.e;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((e85) obj).close();
        }
        arrayList.clear();
        super.onFragmentDestroy();
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.a.setPadding(0, 0, 0, i4);
        this.a.setClipToPadding(false);
    }
}

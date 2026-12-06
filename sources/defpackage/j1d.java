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
public final class j1d extends jhc implements ut7 {
    public final ArrayList e = new ArrayList();
    public boolean f;

    public static LinearLayout i0(Activity activity, nvb nvbVar, int i, String str) {
        LinearLayout l = gu2.l(activity, 0);
        l.setPadding(0, ul.M(8.0f), 0, ul.M(8.0f));
        ImageView imageView = new ImageView(activity);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        int i2 = svb.G6;
        qwb.s(imageView, i2, nvbVar, PorterDuff.Mode.SRC_IN);
        imageView.setImageResource(i);
        l.addView(imageView, n0f.t(28, 28, 16, 0, 0, 14, 0));
        TextView textView = new TextView(activity);
        textView.setTextSize(1, 14.0f);
        qwb.X(textView, i2, nvbVar);
        textView.setText(ul.U2(str));
        l.addView(textView, n0f.p(-1, -2, 1.0f, 16));
        return l;
    }

    public static LinearLayout j0(int i, int i2, nvb nvbVar, Context context, ArrayList arrayList) {
        LinearLayout j = to9.j(context, 1);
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
            qwb.X(textView, svb.z6, nvbVar);
            StringBuilder sb = new StringBuilder();
            int i5 = i3 + 1;
            sb.append(i5);
            sb.append(".");
            textView.setText(sb.toString());
            TextView m = er8.m(linearLayout, textView, n0f.t(26, -2, 8388613, 0, 0, 6, 0), context);
            m.setTextSize(1, 15.0f);
            m.setTypeface(ul.o());
            m.setIncludeFontPadding(false);
            m.setLineSpacing(0.0f, 1.0f);
            qwb.X(m, svb.G6, nvbVar);
            m.setText((CharSequence) arrayList.get(i3));
            linearLayout.addView(m, n0f.o(-2, -2));
            if (i3 != i) {
                i4 = 10;
            }
            j.addView(linearLayout, n0f.t(-2, -2, 8388611, 0, i4, 0, 0));
            i3 = i5;
        }
        return j;
    }

    public static void k0(Activity activity, ArrayList arrayList, nvb nvbVar, pxc pxcVar) {
        qy0 qy0Var;
        qy0 i = er8.i(activity, false, 1, nvbVar);
        LinearLayout l = gu2.l(activity, 1);
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(1);
        linearLayout.setPadding(0, ul.M(24.0f), 0, 0);
        gf0 gf0Var = new gf0(activity);
        gf0Var.setAspectFit(true);
        gf0Var.getImageReceiver().d = ul.u0();
        yw6.d0(ul.u0()).f2(gf0Var, "RestrictedEmoji", "📝", "100_100");
        linearLayout.addView(gf0Var, n0f.t(100, 100, 1, 0, 0, 0, 12));
        TextView textView = new TextView(activity);
        textView.setTextSize(1, 17.0f);
        textView.setTypeface(ul.o());
        textView.setGravity(1);
        er8.x(textView, svb.G6, nvbVar, null, 2131742455);
        linearLayout.addView(textView, n0f.t(-2, -2, 1, 0, 0, 0, 0));
        TextView textView2 = new TextView(activity);
        textView2.setTextSize(1, 14.0f);
        textView2.setGravity(1);
        er8.x(textView2, svb.z6, nvbVar, null, 2131742610);
        textView2.setMaxWidth(ul.M(330.0f));
        textView2.setPadding(ul.M(12.0f), ul.M(4.0f), ul.M(12.0f), 0);
        textView2.setGravity(1);
        linearLayout.addView(textView2, n0f.r(-2, -2, 1));
        LinearLayout linearLayout2 = new LinearLayout(activity);
        linearLayout2.setOrientation(1);
        linearLayout2.setGravity(1);
        LinearLayout linearLayout3 = new LinearLayout(activity);
        linearLayout3.setOrientation(0);
        linearLayout3.setGravity(1);
        int size = (arrayList.size() + 1) / 2;
        LinearLayout j0 = j0(0, size, nvbVar, activity, arrayList);
        LinearLayout j02 = j0(size, arrayList.size(), nvbVar, activity, arrayList);
        linearLayout3.addView(j0, n0f.p(0, -2, 1.0f, 48));
        linearLayout3.addView(new View(activity), n0f.o(10, 0));
        linearLayout3.addView(j02, n0f.p(0, -2, 1.0f, 48));
        linearLayout2.addView(linearLayout3, n0f.r(-1, -2, 1));
        linearLayout.addView(linearLayout2, n0f.k(40.0f, 32.0f, 40.0f, 28.0f, -1, -2));
        l.addView(linearLayout, n0f.o(-1, -2));
        g61 g61Var = new g61(nvbVar, activity, true);
        g61Var.setRoundRadius(24);
        l.addView(g61Var, n0f.d(-1, 48.0f, 1, 14.0f, 14.0f, 14.0f, 14.0f));
        i.N = l;
        i.F();
        if (pxcVar != null) {
            int i2 = svb.q7;
            g61Var.setColor(svb.w0(i2, nvbVar));
            if (g61Var.getBackground() != null) {
                Drawable background = g61Var.getBackground();
                mwb M = qwb.M(i2);
                g61Var.setBackground(background);
                qwb.j(g61Var, background, M, null, nvbVar);
            }
            g61Var.setText(fg6.M0(2131742735, null));
            qy0Var = i;
            g61Var.setOnClickListener(new qg(activity, nvbVar, pxcVar, qy0Var, (byte) 19));
        } else {
            qy0Var = i;
            g61Var.setText(fg6.M0(2131742721, null));
            g61Var.setOnClickListener(new fh(qy0Var, (byte) 8));
        }
        qy0Var.show();
    }

    public static void l0(Activity activity, nvb nvbVar, mkc mkcVar) {
        qy0 i = er8.i(activity, false, 1, nvbVar);
        LinearLayout l = gu2.l(activity, 1);
        l.setPadding(0, 0, 0, ul.M(8.0f));
        LinearLayout l2 = gu2.l(activity, 1);
        l2.setPadding(ul.M(36.0f), 0, ul.M(36.0f), 0);
        k5c k5cVar = new k5c(activity, nvbVar);
        k5cVar.setPadding(ul.M(0.0f), ul.M(24.0f), ul.M(0.0f), ul.M(4.0f));
        k5cVar.setEmojiSize(100);
        gf0 gf0Var = k5cVar.b;
        gf0Var.getImageReceiver().d = ul.u0();
        yw6.d0(ul.u0()).f2(gf0Var, "RestrictedEmoji", "📝", "100_100");
        l2.addView(k5cVar, n0f.r(-1, -2, 7));
        String M0 = fg6.M0(2131742607, null);
        db6 db6Var = k5cVar.c;
        CharSequence m = yx3.m(M0, db6Var.getPaint().getFontMetricsInt(), false, null, 0);
        String M02 = fg6.M0(2131742608, null);
        db6 db6Var2 = k5cVar.d;
        k5cVar.a(m, yx3.m(M02, db6Var2.getPaint().getFontMetricsInt(), false, null, 0));
        qwb.X(db6Var, svb.G6, nvbVar);
        qwb.X(db6Var2, svb.z6, nvbVar);
        yt7.i(db6Var);
        yt7.i(db6Var2);
        l2.addView(i0(activity, nvbVar, 2131232861, fg6.M0(2131742606, null)));
        l2.addView(i0(activity, nvbVar, 2131232865, fg6.M0(2131742611, null)));
        l2.addView(i0(activity, nvbVar, 2131232863, fg6.M0(2131742605, null)));
        l.addView(l2, n0f.o(-1, -2));
        g61 g61Var = new g61(nvbVar, activity, true);
        g61Var.setRoundRadius(24);
        g61Var.i(fg6.M0(2131742609, null), false, true);
        l.addView(g61Var, n0f.d(-1, 48.0f, 7, 14.0f, 14.0f, 14.0f, 0.0f));
        i.N = l;
        i.F();
        g61Var.setOnClickListener(new qg(g61Var, mkcVar, i, nvbVar, (byte) 20));
        i.show();
    }

    @Override
    public final CharSequence a0() {
        return fg6.M0(2131742672, null);
    }

    @Override
    public final void b0(yfc yfcVar, View view) {
        int i = yfcVar.d;
        if (i == 1) {
            c D = c.D(this.currentAccount);
            if (D.f()) {
                d1d d1dVar = new d1d();
                d1dVar.s = D.E();
                presentFragment(d1dVar);
                return;
            }
            l0(getParentActivity(), getResourceProvider(), new e1d(this, (byte) 0));
        } else if (i == 3) {
            c D2 = c.D(this.currentAccount);
            wd wdVar = new wd(3, null, getParentActivity());
            wdVar.t(500L);
            p pVar = new p(this, wdVar, D2, (byte) 29);
            c.S("emulate disable backup: when ready");
            zh4 zh4Var = new zh4(D2, pVar, (byte) 17);
            if (D2.P() && D2.f != null) {
                zh4Var.run();
            } else {
                D2.x.add(new WeakReference(zh4Var));
            }
        } else if (i == 2) {
            c D3 = c.D(this.currentAccount);
            e1d e1dVar = new e1d(this, (byte) 1);
            c.S("enable backup: when ready...");
            D3.D0(new zh4(D3, e1dVar, (byte) 15));
        } else if (i == 4) {
            Activity parentActivity = getParentActivity();
            String M0 = fg6.M0(2131742731, null);
            String M02 = fg6.M0(2131742732, null);
            boolean z = j21.a;
            wd f0 = xj.f0(parentActivity, M0, M02, null, fg6.M0(2131742734, null), new e1d(this, (byte) 2), getResourceProvider(), false);
            TextView textView = (TextView) f0.f(-1);
            if (textView != null) {
                qwb.X(textView, svb.q7, f0.r1);
            }
        } else if (yfcVar.I(h1d.class)) {
            String charSequence = yfcVar.m.toString();
            l0(getParentActivity(), getResourceProvider(), new ov0(this, c.D(this.currentAccount), charSequence, new s75(this.currentAccount, getParentActivity(), charSequence), (byte) 24));
        }
    }

    @Override
    public final boolean c0(yfc yfcVar, View view) {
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
        wyc.O0(this.currentAccount, getResourceProvider(), getParentActivity());
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ya yaVar;
        if (i == yt7.e4 && (yaVar = this.a) != null) {
            yaVar.h3.O(true);
        }
    }

    public final void e0(Boolean bool) {
        c D = c.D(this.currentAccount);
        if (bool.booleanValue()) {
            boolean z = j21.a;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
        alertDialog$Builder.a.S = fg6.M0(2131742603, null);
        alertDialog$Builder.j(fg6.M0(2131742744, null), new db8(this, bool, D, (byte) 22));
        alertDialog$Builder.g(fg6.M0(2131742684, null), new b7a(this, bool, (byte) 24));
        alertDialog$Builder.o();
    }

    public final void f0(mkc mkcVar, s75 s75Var, b75 b75Var) {
        if (b75Var == null) {
            mkcVar.a("STORAGE_FAILED");
            return;
        }
        mkcVar.a(null);
        ArrayList f = b75Var.f();
        Activity parentActivity = getParentActivity();
        nvb nvbVar = this.resourceProvider;
        boolean z = j21.a;
        k0(parentActivity, f, nvbVar, new pxc(this, s75Var, (byte) 9));
    }

    public final void g0(mkc mkcVar, b75 b75Var, String str) {
        if (str != null) {
            mkcVar.a(str);
        } else if (b75Var == null) {
            mkcVar.a("WORDS_NULL");
        } else {
            mkcVar.a(null);
            k0(getParentActivity(), b75Var.f(), this.resourceProvider, null);
        }
    }

    public final void h0(mkc mkcVar) {
        c.D(this.currentAccount).F(true, false, false, new ff7(this, mkcVar, (byte) 19));
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, yt7.e4);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, yt7.e4);
        this.f = true;
        ArrayList arrayList = this.e;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((y65) obj).close();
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

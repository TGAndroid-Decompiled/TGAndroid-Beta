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
public final class jed extends msc implements r18 {
    public final ArrayList e = new ArrayList();
    public boolean f;

    public static LinearLayout p0(Activity activity, f6c f6cVar, int i, String str) {
        LinearLayout m = nk4.m(activity, 0);
        m.setPadding(0, cm.M(8.0f), 0, cm.M(8.0f));
        ImageView imageView = new ImageView(activity);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        int i2 = j6c.A6;
        m7c.s(imageView, i2, f6cVar, PorterDuff.Mode.SRC_IN);
        imageView.setImageResource(i);
        m.addView(imageView, zdf.t(28, 28, 16, 0, 0, 14, 0));
        TextView textView = new TextView(activity);
        textView.setTextSize(1, 14.0f);
        m7c.X(textView, i2, f6cVar);
        textView.setText(cm.V2(str));
        m.addView(textView, zdf.p(-1, -2, 1.0f, 16));
        return m;
    }

    public static LinearLayout q0(int i, int i2, f6c f6cVar, Context context, ArrayList arrayList) {
        LinearLayout k = le9.k(context, 1);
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
            m7c.X(textView, j6c.t6, f6cVar);
            StringBuilder sb = new StringBuilder();
            int i5 = i3 + 1;
            sb.append(i5);
            sb.append(".");
            textView.setText(sb.toString());
            TextView m = wz8.m(linearLayout, textView, zdf.t(26, -2, 8388613, 0, 0, 6, 0), context);
            m.setTextSize(1, 15.0f);
            m.setTypeface(cm.o());
            m.setIncludeFontPadding(false);
            m.setLineSpacing(0.0f, 1.0f);
            m7c.X(m, j6c.A6, f6cVar);
            m.setText((CharSequence) arrayList.get(i3));
            linearLayout.addView(m, zdf.o(-2, -2));
            if (i3 != i) {
                i4 = 10;
            }
            k.addView(linearLayout, zdf.t(-2, -2, 8388611, 0, i4, 0, 0));
            i3 = i5;
        }
        return k;
    }

    public static void r0(Activity activity, ArrayList arrayList, f6c f6cVar, mad madVar) {
        jz0 jz0Var;
        jz0 i = wz8.i(activity, false, 1, f6cVar);
        LinearLayout m = nk4.m(activity, 1);
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(1);
        linearLayout.setPadding(0, cm.M(24.0f), 0, 0);
        xf0 xf0Var = new xf0(activity);
        xf0Var.setAspectFit(true);
        xf0Var.getImageReceiver().d = cm.u0();
        l47.d0(cm.u0()).f2(xf0Var, "RestrictedEmoji", "📝", "100_100");
        linearLayout.addView(xf0Var, zdf.t(100, 100, 1, 0, 0, 0, 12));
        TextView textView = new TextView(activity);
        textView.setTextSize(1, 17.0f);
        textView.setTypeface(cm.o());
        textView.setGravity(1);
        wz8.y(textView, j6c.A6, f6cVar, null, 2131742374);
        linearLayout.addView(textView, zdf.t(-2, -2, 1, 0, 0, 0, 0));
        TextView textView2 = new TextView(activity);
        textView2.setTextSize(1, 14.0f);
        textView2.setGravity(1);
        wz8.y(textView2, j6c.t6, f6cVar, null, 2131742532);
        textView2.setMaxWidth(cm.M(330.0f));
        textView2.setPadding(cm.M(12.0f), cm.M(4.0f), cm.M(12.0f), 0);
        textView2.setGravity(1);
        linearLayout.addView(textView2, zdf.r(-2, -2, 1));
        LinearLayout linearLayout2 = new LinearLayout(activity);
        linearLayout2.setOrientation(1);
        linearLayout2.setGravity(1);
        LinearLayout linearLayout3 = new LinearLayout(activity);
        linearLayout3.setOrientation(0);
        linearLayout3.setGravity(1);
        int size = (arrayList.size() + 1) / 2;
        LinearLayout q0 = q0(0, size, f6cVar, activity, arrayList);
        LinearLayout q02 = q0(size, arrayList.size(), f6cVar, activity, arrayList);
        linearLayout3.addView(q0, zdf.p(0, -2, 1.0f, 48));
        linearLayout3.addView(new View(activity), zdf.o(10, 0));
        linearLayout3.addView(q02, zdf.p(0, -2, 1.0f, 48));
        linearLayout2.addView(linearLayout3, zdf.r(-1, -2, 1));
        linearLayout.addView(linearLayout2, zdf.k(40.0f, 32.0f, 40.0f, 28.0f, -1, -2));
        m.addView(linearLayout, zdf.o(-1, -2));
        f71 f71Var = new f71(f6cVar, activity, true);
        f71Var.setRoundRadius(24);
        m.addView(f71Var, zdf.d(-1, 48.0f, 1, 14.0f, 14.0f, 14.0f, 14.0f));
        i.Q = m;
        i.D();
        if (madVar != null) {
            int i2 = j6c.k7;
            f71Var.setColor(j6c.u0(i2, f6cVar));
            if (f71Var.getBackground() != null) {
                Drawable background = f71Var.getBackground();
                i7c M = m7c.M(i2);
                f71Var.setBackground(background);
                m7c.j(f71Var, background, M, null, f6cVar);
            }
            f71Var.setText(on6.M0(2131742658, null));
            jz0Var = i;
            f71Var.setOnClickListener(new xg(activity, f6cVar, madVar, jz0Var, (byte) 19));
        } else {
            jz0Var = i;
            f71Var.setText(on6.M0(2131742644, null));
            f71Var.setOnClickListener(new mh(jz0Var, (byte) 8));
        }
        jz0Var.show();
    }

    public static void s0(Activity activity, f6c f6cVar, yvc yvcVar) {
        jz0 i = wz8.i(activity, false, 1, f6cVar);
        LinearLayout m = nk4.m(activity, 1);
        m.setPadding(0, 0, 0, cm.M(8.0f));
        LinearLayout m2 = nk4.m(activity, 1);
        m2.setPadding(cm.M(36.0f), 0, cm.M(36.0f), 0);
        jgc jgcVar = new jgc(activity, f6cVar);
        jgcVar.setPadding(cm.M(0.0f), cm.M(24.0f), cm.M(0.0f), cm.M(4.0f));
        jgcVar.setEmojiSize(100);
        xf0 xf0Var = jgcVar.b;
        xf0Var.getImageReceiver().d = cm.u0();
        l47.d0(cm.u0()).f2(xf0Var, "RestrictedEmoji", "📝", "100_100");
        m2.addView(jgcVar, zdf.r(-1, -2, 7));
        String M0 = on6.M0(2131742529, null);
        mi6 mi6Var = jgcVar.c;
        CharSequence m3 = m14.m(M0, mi6Var.getPaint().getFontMetricsInt(), false, null, 0);
        String M02 = on6.M0(2131742530, null);
        mi6 mi6Var2 = jgcVar.d;
        jgcVar.a(m3, m14.m(M02, mi6Var2.getPaint().getFontMetricsInt(), false, null, 0));
        m7c.X(mi6Var, j6c.A6, f6cVar);
        m7c.X(mi6Var2, j6c.t6, f6cVar);
        v18.i(mi6Var);
        v18.i(mi6Var2);
        m2.addView(p0(activity, f6cVar, 2131232868, on6.M0(2131742528, null)));
        m2.addView(p0(activity, f6cVar, 2131232872, on6.M0(2131742533, null)));
        m2.addView(p0(activity, f6cVar, 2131232870, on6.M0(2131742527, null)));
        m.addView(m2, zdf.o(-1, -2));
        f71 f71Var = new f71(f6cVar, activity, true);
        f71Var.setRoundRadius(24);
        f71Var.i(on6.M0(2131742531, null), false, true);
        m.addView(f71Var, zdf.d(-1, 48.0f, 7, 14.0f, 14.0f, 14.0f, 0.0f));
        i.Q = m;
        i.D();
        f71Var.setOnClickListener(new xg(f71Var, yvcVar, i, f6cVar, (byte) 20));
        i.show();
    }

    @Override
    public final View createView(Context context) {
        this.fragmentView = super.createView(context);
        this.actionBar.setAdaptiveBackground(this.a);
        this.a.y1();
        this.a.setClipToPadding(false);
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        za zaVar;
        if (i == v18.e4 && (zaVar = this.a) != null) {
            zaVar.k3.O(true);
        }
    }

    @Override
    public final CharSequence h0() {
        return on6.M0(2131742595, null);
    }

    @Override
    public final void i0(zqc zqcVar, View view) {
        int i = zqcVar.d;
        if (i == 1) {
            c D = c.D(this.currentAccount);
            if (D.f()) {
                ced cedVar = new ced();
                cedVar.s = D.E();
                presentFragment(cedVar);
                return;
            }
            s0(getParentActivity(), getResourceProvider(), new ded(this, (byte) 0));
        } else if (i == 3) {
            c D2 = c.D(this.currentAccount);
            ee eeVar = new ee(3, null, getParentActivity());
            eeVar.r(500L);
            o oVar = new o(this, eeVar, D2, (byte) 29);
            c.S("emulate disable backup: when ready");
            hm4 hm4Var = new hm4(D2, oVar, (byte) 26);
            if (D2.P() && D2.f != null) {
                hm4Var.run();
            } else {
                D2.y.add(new WeakReference(hm4Var));
            }
        } else if (i == 2) {
            c D3 = c.D(this.currentAccount);
            ded dedVar = new ded(this, (byte) 1);
            c.S("enable backup: when ready...");
            D3.E0(new hm4(D3, dedVar, (byte) 24));
        } else if (i == 4) {
            Activity parentActivity = getParentActivity();
            String M0 = on6.M0(2131742654, null);
            String M02 = on6.M0(2131742655, null);
            boolean z = g31.a;
            ee f0 = ek.f0(parentActivity, M0, M02, null, on6.M0(2131742657, null), new ded(this, (byte) 2), getResourceProvider(), false);
            TextView textView = (TextView) f0.d(-1);
            if (textView != null) {
                m7c.X(textView, j6c.k7, f0.m1);
            }
        } else if (zqcVar.J(hed.class)) {
            String charSequence = zqcVar.m.toString();
            s0(getParentActivity(), getResourceProvider(), new hw0(this, c.D(this.currentAccount), charSequence, new ge5(this.currentAccount, getParentActivity(), charSequence), (byte) 24));
        }
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean j0(zqc zqcVar, View view) {
        return false;
    }

    public final void k0() {
        vbd.W0(this.currentAccount, getResourceProvider(), getParentActivity());
    }

    public final void l0(Boolean bool) {
        c D = c.D(this.currentAccount);
        if (bool.booleanValue()) {
            boolean z = g31.a;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
        alertDialog$Builder.a.V = on6.M0(2131742525, null);
        alertDialog$Builder.j(on6.M0(2131742667, null), new xj8(this, bool, D, (byte) 22));
        alertDialog$Builder.g(on6.M0(2131742607, null), new g8a(this, bool, (byte) 29));
        alertDialog$Builder.o();
    }

    public final void m0(yvc yvcVar, ge5 ge5Var, pd5 pd5Var) {
        if (pd5Var == null) {
            yvcVar.a("STORAGE_FAILED");
            return;
        }
        yvcVar.a(null);
        ArrayList h = pd5Var.h();
        Activity parentActivity = getParentActivity();
        f6c f6cVar = this.resourceProvider;
        boolean z = g31.a;
        r0(parentActivity, h, f6cVar, new mad(this, ge5Var, (byte) 11));
    }

    public final void n0(yvc yvcVar, pd5 pd5Var, String str) {
        if (str != null) {
            yvcVar.a(str);
        } else if (pd5Var == null) {
            yvcVar.a("WORDS_NULL");
        } else {
            yvcVar.a(null);
            r0(getParentActivity(), pd5Var.h(), this.resourceProvider, null);
        }
    }

    public final void o0(yvc yvcVar) {
        c.D(this.currentAccount).F(true, false, false, new tm7(this, yvcVar, (byte) 19));
    }

    @Override
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, v18.e4);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, v18.e4);
        this.f = true;
        ArrayList arrayList = this.e;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((md5) obj).close();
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

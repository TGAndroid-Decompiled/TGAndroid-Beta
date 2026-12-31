package defpackage;

import android.app.Activity;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PremiumPreviewFragment;
public final class uo8 extends FrameLayout {
    public final t1 H;
    public final wf0 I;
    public final TextView J;
    public final TextView K;
    public final k61 L;
    public final TextView M;
    public boolean N;
    public int O;
    public int P;
    public boolean Q;
    public boolean R;
    public int S;
    public boolean T;
    public boolean U;
    public fn2 V;
    public fn2 W;
    public final e a;
    public am a0;
    public final int b;
    public final fn2[] b0;
    public final pgf c;
    public final ro8 c0;
    public mtc d;
    public final ArrayList e;
    public int f;
    public boolean h;
    public final ArrayList n;
    public int r;
    public boolean s;
    public boolean w;
    public String x;
    public final FrameLayout y;

    public uo8(Activity activity, e eVar) {
        super(activity);
        this.e = new ArrayList();
        this.n = new ArrayList();
        this.O = -1;
        this.P = 0;
        this.S = -1;
        this.b0 = new fn2[1];
        this.c0 = new ro8(this, (byte) 1);
        this.a = eVar;
        int currentAccount = eVar.getCurrentAccount();
        this.b = currentAccount;
        pgf pgfVar = new pgf(activity, currentAccount, 0, false, new un8(this, (byte) 3), new kv7(this, (byte) 23), null, null);
        this.c = pgfVar;
        pgfVar.l(new ak1(this, eVar, (byte) 8));
        addView(pgfVar, g2i.e(-1, -1, 119));
        FrameLayout frameLayout = new FrameLayout(activity);
        this.y = frameLayout;
        t1 t1Var = new t1((byte) 10, activity, false);
        this.H = t1Var;
        t1Var.setOrientation(1);
        frameLayout.addView(t1Var, g2i.d(-2, -2.0f, 17, 32.0f, 0.0f, 32.0f, 0.0f));
        wf0 wf0Var = new wf0(activity);
        this.I = wf0Var;
        wf0Var.setVisibility(8);
        t1Var.addView(wf0Var, g2i.t(130, 130, 1, 0, 0, 0, 12));
        TextView textView = new TextView(activity);
        this.J = textView;
        textView.setTextSize(1, 16.0f);
        textView.setTypeface(pm.o());
        textView.setGravity(17);
        textView.setSingleLine(false);
        textView.setMaxLines(4);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        t1Var.addView(textView, g2i.r(-2, -2, 1));
        TextView textView2 = new TextView(activity);
        this.K = textView2;
        textView2.setTextSize(1, 14.0f);
        textView2.setGravity(17);
        textView2.setSingleLine(false);
        textView2.setMaxLines(4);
        textView2.setEllipsize(truncateAt);
        t1Var.addView(textView2, g2i.t(-2, -2, 1, 0, 9, 0, 0));
        k61 k61Var = new k61(null, activity, true);
        k61Var.setRoundRadius(24);
        this.L = k61Var;
        t1Var.addView(k61Var, g2i.t(-1, 44, 7, 0, 19, 0, 0));
        TextView textView3 = new TextView(activity);
        this.M = textView3;
        textView3.setTextSize(1, 12.0f);
        textView3.setGravity(17);
        t1Var.addView(textView3, g2i.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
        addView(frameLayout, g2i.e(-1, -1, 119));
        pgfVar.setHideIfEmpty(false);
        pgfVar.setEmptyView(frameLayout);
        pgfVar.a2 = true;
        pgfVar.b2 = false;
        c();
        d();
    }

    public final void a(boolean z) {
        long j;
        mtc mtcVar;
        if (!this.w) {
            boolean isEmpty = TextUtils.isEmpty(this.x);
            if (isEmpty) {
                if (this.h) {
                    return;
                }
            } else if (this.s || this.d == null) {
                return;
            }
            this.w = true;
            int i = this.b;
            gg7 w1 = gg7.w1(i);
            ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i);
            ?? tLMethod = new TLMethod();
            String str = this.x;
            if (str == null) {
                str = "";
            }
            tLMethod.query = str;
            tLMethod.limit = 30;
            if (isEmpty) {
                ArrayList arrayList = this.e;
                if (!arrayList.isEmpty()) {
                    z77 z77Var = (z77) c50.g(1, arrayList);
                    tLMethod.offset_rate = this.f;
                    tLMethod.offset_id = z77Var.Q1();
                    tLMethod.offset_peer = w1.p1(z77Var.k.peer_id);
                } else {
                    tLMethod.offset_peer = new TLObject();
                }
            } else {
                ArrayList arrayList2 = this.n;
                if (!arrayList2.isEmpty()) {
                    z77 z77Var2 = (z77) c50.g(1, arrayList2);
                    tLMethod.offset_rate = this.r;
                    tLMethod.offset_id = z77Var2.Q1();
                    tLMethod.offset_peer = w1.p1(z77Var2.k.peer_id);
                } else {
                    tLMethod.offset_peer = new TLObject();
                }
            }
            if (z && (mtcVar = this.d) != null) {
                tLMethod.flags |= 4;
                j = mtcVar.stars_amount;
                tLMethod.allow_paid_stars = j;
            } else {
                j = 0;
            }
            this.O = connectionsManager.sendRequest(tLMethod, new b30(this, w1, isEmpty, (h3e) tLMethod, z, j, connectionsManager), 1024);
            d();
            this.c.j3.O(true);
        }
    }

    public final void b(String str) {
        boolean z;
        int i = this.S;
        int i2 = this.b;
        if (i >= 0) {
            ConnectionsManager.getInstance(i2).cancelRequest(this.S, true);
            this.S = -1;
        }
        if (!this.Q) {
            if (this.U && (!this.n.isEmpty() || !this.s)) {
                z = true;
            } else {
                z = false;
            }
            this.R = z;
        }
        this.Q = true;
        ?? tLMethod = new TLMethod();
        if (!TextUtils.isEmpty(str)) {
            tLMethod.query = str;
        }
        this.S = ConnectionsManager.getInstance(i2).sendRequest(tLMethod, new zg5(this, (byte) 16));
    }

    public final void c() {
        this.y.setBackgroundColor(ave.v0(null, ave.X5, false));
        this.J.setTextColor(ave.v0(null, ave.A6, false));
        int i = ave.s6;
        this.M.setTextColor(ave.v0(null, i, false));
        this.K.setTextColor(ave.v0(null, i, false));
        pgf pgfVar = this.c;
        pgfVar.setAdapter(null);
        pgfVar.setAdapter(pgfVar.j3);
        if (this.a0 != null) {
            this.a0 = null;
            d();
        }
    }

    public final void d() {
        mtc mtcVar;
        String str;
        Object valueOf;
        Object valueOf2;
        ro8 ro8Var = this.c0;
        pm.r(ro8Var);
        int i = this.b;
        int currentTime = ConnectionsManager.getInstance(i).getCurrentTime();
        boolean p = zhf.h(i).p();
        TextView textView = this.K;
        TextView textView2 = this.J;
        wf0 wf0Var = this.I;
        TextView textView3 = this.M;
        k61 k61Var = this.L;
        if (!p) {
            wf0Var.setVisibility(8);
            textView2.setText(rf6.M0(2131745242, null));
            textView.setText(rf6.M0(2131745243, null));
            k61Var.setVisibility(0);
            k61Var.i(rf6.M0(2131745257, null), true, true);
            k61Var.g(null, true);
            k61Var.setOnClickListener(new View.OnClickListener(this) {
                public final uo8 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b = r2;
                    uo8 uo8Var = this.b;
                    switch (b) {
                        case 0:
                            uo8Var.a.presentFragment(new PremiumPreviewFragment(0, "search"));
                            return;
                        case 1:
                            uo8Var.L.setLoading(true);
                            uo8Var.a(true);
                            return;
                        default:
                            uo8Var.L.setLoading(true);
                            uo8Var.a(false);
                            return;
                    }
                }
            });
            textView3.setVisibility(0);
            textView3.setText(rf6.M0(2131745244, null));
            return;
        }
        boolean isEmpty = TextUtils.isEmpty(this.x);
        ArrayList arrayList = this.n;
        if (!isEmpty && arrayList.isEmpty() && this.s) {
            if (wf0Var.getImageReceiver().W == null) {
                wf0Var.setImageDrawable(new a79(2131624332, pm.M(130.0f), pm.M(130.0f)));
            }
            wf0Var.setVisibility(0);
            textView2.setText(rf6.M0(2131745246, null));
            textView.setText(rf6.a0(null, null, 2131745245, TextUtils.ellipsize(this.x, textView.getPaint(), pm.M(100.0f), TextUtils.TruncateAt.END)));
            k61Var.setVisibility(8);
            textView3.setVisibility(8);
        } else if (!TextUtils.isEmpty(this.x) && (mtcVar = this.d) != null && (mtcVar.flags & 2) != 0 && currentTime < mtcVar.wait_till) {
            wf0Var.setVisibility(8);
            textView2.setText(rf6.M0(2131745250, null));
            textView.setText(rf6.H(',', "SearchPostsLimitReachedText", this.d.total_daily));
            int i2 = this.d.wait_till - currentTime;
            int i3 = i2 / 3600;
            int i4 = i2 - (i3 * 3600);
            int i5 = i4 / 60;
            int i6 = i4 - (i5 * 60);
            k61Var.setVisibility(0);
            k61Var.i(n2b.d1(rf6.H(',', "SearchPostsButtonPay", (int) this.d.stars_amount), 1.13f, this.b0), true, true);
            if (i3 > 0) {
                str = vp1.o(i3, ":");
            } else {
                str = "";
            }
            StringBuilder sb = new StringBuilder(str);
            if (i5 < 10) {
                valueOf = loa.k(i5, "0");
            } else {
                valueOf = Integer.valueOf(i5);
            }
            sb.append(valueOf);
            sb.append(":");
            if (i6 < 10) {
                valueOf2 = loa.k(i6, "0");
            } else {
                valueOf2 = Integer.valueOf(i6);
            }
            sb.append(valueOf2);
            k61Var.g(rf6.a0(null, null, 2131745256, sb.toString()), true);
            k61Var.e.r(false, true);
            k61Var.setOnClickListener(new View.OnClickListener(this) {
                public final uo8 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b = r2;
                    uo8 uo8Var = this.b;
                    switch (b) {
                        case 0:
                            uo8Var.a.presentFragment(new PremiumPreviewFragment(0, "search"));
                            return;
                        case 1:
                            uo8Var.L.setLoading(true);
                            uo8Var.a(true);
                            return;
                        default:
                            uo8Var.L.setLoading(true);
                            uo8Var.a(false);
                            return;
                    }
                }
            });
            pm.i3(ro8Var, 1000L);
            textView3.setVisibility(8);
        } else if (arrayList.isEmpty() && !this.w && !TextUtils.isEmpty(this.x)) {
            wf0Var.setVisibility(8);
            textView2.setText(rf6.M0(2131745242, null));
            textView.setText(rf6.M0(2131745243, null));
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("s ");
            if (this.V == null) {
                fn2 fn2Var = new fn2(2131232773, 0);
                this.V = fn2Var;
                fn2Var.L = 0.79f;
                fn2Var.M = 0.79f;
            }
            if (this.a0 == null) {
                this.a0 = new am((byte) 3, ave.s(ave.v0(null, ave.xi, false), ave.q1(0.75f, ave.v0(null, ave.Bi, false))), false);
            }
            spannableStringBuilder.setSpan(this.V, 0, 1, 0);
            spannableStringBuilder.append((CharSequence) rf6.M0(2131745261, null));
            spannableStringBuilder.append((CharSequence) " ");
            int length = spannableStringBuilder.length();
            spannableStringBuilder.append(TextUtils.ellipsize(this.x, k61Var.getTextPaint(), pm.M(100.0f), TextUtils.TruncateAt.END));
            spannableStringBuilder.setSpan(this.a0, length, spannableStringBuilder.length(), 33);
            spannableStringBuilder.append((CharSequence) " >");
            fn2 fn2Var2 = this.W;
            if (fn2Var2 == null) {
                fn2Var2 = new fn2(2131232256, 0);
                this.W = fn2Var2;
                fn2Var2.L = 1.05f;
                fn2Var2.M = 1.05f;
            }
            spannableStringBuilder.setSpan(fn2Var2, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
            k61Var.setVisibility(0);
            k61Var.i(spannableStringBuilder, true, true);
            k61Var.d.r(false, false);
            k61Var.g(null, true);
            k61Var.setOnClickListener(new View.OnClickListener(this) {
                public final uo8 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b = r2;
                    uo8 uo8Var = this.b;
                    switch (b) {
                        case 0:
                            uo8Var.a.presentFragment(new PremiumPreviewFragment(0, "search"));
                            return;
                        case 1:
                            uo8Var.L.setLoading(true);
                            uo8Var.a(true);
                            return;
                        default:
                            uo8Var.L.setLoading(true);
                            uo8Var.a(false);
                            return;
                    }
                }
            });
            if (this.d != null) {
                textView3.setVisibility(0);
                mtc mtcVar2 = this.d;
                int i7 = mtcVar2.remains;
                if (i7 < 1) {
                    i7 = mtcVar2.total_daily;
                }
                textView3.setText(rf6.H(',', "SearchPostsFreeSearches", i7));
                return;
            }
            textView3.setVisibility(8);
        } else {
            wf0Var.setVisibility(8);
            textView2.setText(rf6.M0(2131745242, null));
            textView.setText(rf6.M0(2131745243, null));
            k61Var.setVisibility(8);
            if (this.d != null) {
                textView3.setVisibility(0);
                mtc mtcVar3 = this.d;
                int i8 = mtcVar3.remains;
                if (i8 < 1) {
                    i8 = mtcVar3.total_daily;
                }
                textView3.setText(rf6.H(',', "SearchPostsFreeSearches", i8));
                return;
            }
            textView3.setVisibility(8);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.d == null) {
            b(null);
        }
        if (!this.T) {
            this.T = true;
            gg7.g1().edit().putInt("searchpostsnew", gg7.g1().getInt("searchpostsnew", 0) + 1).apply();
            l0b.v(this.b, false).m();
        }
    }

    @Override
    public final void requestLayout() {
        if (this.N) {
            return;
        }
        super.requestLayout();
    }

    public void setKeyboardHeight(int i) {
        this.H.animate().translationY((-i) / 2.0f).setDuration(250L).setInterpolator(kb.w).start();
    }
}

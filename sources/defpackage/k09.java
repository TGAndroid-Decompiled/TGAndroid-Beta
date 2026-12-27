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
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PremiumPreviewFragment;
public final class k09 extends FrameLayout {
    public final t1 H;
    public final vg0 I;
    public final TextView J;
    public final TextView K;
    public final z71 L;
    public final TextView M;
    public boolean N;
    public int O;
    public int P;
    public boolean Q;
    public boolean R;
    public int S;
    public boolean T;
    public boolean U;
    public hr2 V;
    public hr2 W;
    public final e a;
    public lm a0;
    public final int b;
    public final hr2[] b0;
    public final cee c;
    public final h09 c0;
    public TLRPC.SearchPostsFlood d;
    public final ArrayList e;
    public int f;
    public boolean h;
    public final ArrayList n;
    public int r;
    public boolean s;
    public boolean w;
    public String x;
    public final FrameLayout y;

    public k09(Activity activity, e eVar) {
        super(activity);
        this.e = new ArrayList();
        this.n = new ArrayList();
        this.O = -1;
        this.P = 0;
        this.S = -1;
        this.b0 = new hr2[1];
        this.c0 = new h09(this, (byte) 1);
        this.a = eVar;
        int currentAccount = eVar.getCurrentAccount();
        this.b = currentAccount;
        cee ceeVar = new cee(activity, currentAccount, 0, false, new hz8(this, (byte) 3), new ha8(this, (byte) 19), null, null);
        this.c = ceeVar;
        ceeVar.l(new cm1(this, eVar, (byte) 7));
        addView(ceeVar, tzg.e(-1, -1, 119));
        FrameLayout frameLayout = new FrameLayout(activity);
        this.y = frameLayout;
        t1 t1Var = new t1((byte) 7, activity, false);
        this.H = t1Var;
        t1Var.setOrientation(1);
        frameLayout.addView(t1Var, tzg.d(-2, -2.0f, 17, 32.0f, 0.0f, 32.0f, 0.0f));
        vg0 vg0Var = new vg0(activity);
        this.I = vg0Var;
        vg0Var.setVisibility(8);
        t1Var.addView(vg0Var, tzg.t(130, 130, 1, 0, 0, 0, 12));
        TextView textView = new TextView(activity);
        this.J = textView;
        textView.setTextSize(1, 16.0f);
        textView.setTypeface(an.o());
        textView.setGravity(17);
        textView.setSingleLine(false);
        textView.setMaxLines(4);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        t1Var.addView(textView, tzg.r(-2, -2, 1));
        TextView textView2 = new TextView(activity);
        this.K = textView2;
        textView2.setTextSize(1, 14.0f);
        textView2.setGravity(17);
        textView2.setSingleLine(false);
        textView2.setMaxLines(4);
        textView2.setEllipsize(truncateAt);
        t1Var.addView(textView2, tzg.t(-2, -2, 1, 0, 9, 0, 0));
        z71 z71Var = new z71(null, activity, true);
        z71Var.setRoundRadius(24);
        this.L = z71Var;
        t1Var.addView(z71Var, tzg.t(-1, 44, 7, 0, 19, 0, 0));
        TextView textView3 = new TextView(activity);
        this.M = textView3;
        textView3.setTextSize(1, 12.0f);
        textView3.setGravity(17);
        t1Var.addView(textView3, tzg.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
        addView(frameLayout, tzg.e(-1, -1, 119));
        ceeVar.setHideIfEmpty(false);
        ceeVar.setEmptyView(frameLayout);
        ceeVar.a2 = true;
        ceeVar.b2 = false;
        c();
        d();
    }

    public final void a(boolean z) {
        long j;
        TLRPC.SearchPostsFlood searchPostsFlood;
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
            kq7 w1 = kq7.w1(i);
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
                    vh7 vh7Var = (vh7) w50.g(1, arrayList);
                    tLMethod.offset_rate = this.f;
                    tLMethod.offset_id = vh7Var.P1();
                    tLMethod.offset_peer = w1.q1(vh7Var.k.peer_id);
                } else {
                    tLMethod.offset_peer = new TLRPC.TL_inputPeerEmpty();
                }
            } else {
                ArrayList arrayList2 = this.n;
                if (!arrayList2.isEmpty()) {
                    vh7 vh7Var2 = (vh7) w50.g(1, arrayList2);
                    tLMethod.offset_rate = this.r;
                    tLMethod.offset_id = vh7Var2.P1();
                    tLMethod.offset_peer = w1.q1(vh7Var2.k.peer_id);
                } else {
                    tLMethod.offset_peer = new TLRPC.TL_inputPeerEmpty();
                }
            }
            if (z && (searchPostsFlood = this.d) != null) {
                tLMethod.flags |= 4;
                j = searchPostsFlood.stars_amount;
                tLMethod.allow_paid_stars = j;
            } else {
                j = 0;
            }
            this.O = connectionsManager.sendRequest(tLMethod, new v30(this, w1, isEmpty, (hzc) tLMethod, z, j, connectionsManager), 1024);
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
        this.S = ConnectionsManager.getInstance(i2).sendRequest(tLMethod, new lk5(this, (byte) 17));
    }

    public final void c() {
        this.y.setBackgroundColor(ord.v0(null, ord.X5, false));
        this.J.setTextColor(ord.v0(null, ord.A6, false));
        int i = ord.s6;
        this.M.setTextColor(ord.v0(null, i, false));
        this.K.setTextColor(ord.v0(null, i, false));
        cee ceeVar = this.c;
        ceeVar.setAdapter(null);
        ceeVar.setAdapter(ceeVar.j3);
        if (this.a0 != null) {
            this.a0 = null;
            d();
        }
    }

    public final void d() {
        TLRPC.SearchPostsFlood searchPostsFlood;
        String str;
        Object valueOf;
        Object valueOf2;
        h09 h09Var = this.c0;
        an.r(h09Var);
        int i = this.b;
        int currentTime = ConnectionsManager.getInstance(i).getCurrentTime();
        boolean p = mfe.h(i).p();
        TextView textView = this.K;
        TextView textView2 = this.J;
        vg0 vg0Var = this.I;
        TextView textView3 = this.M;
        z71 z71Var = this.L;
        if (!p) {
            vg0Var.setVisibility(8);
            textView2.setText(qo6.M0(2131745275, null));
            textView.setText(qo6.M0(2131745276, null));
            z71Var.setVisibility(0);
            z71Var.i(qo6.M0(2131745290, null), true, true);
            z71Var.g(null, true);
            z71Var.setOnClickListener(new View.OnClickListener(this) {
                public final k09 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b = r2;
                    k09 k09Var = this.b;
                    switch (b) {
                        case 0:
                            k09Var.a.presentFragment(new PremiumPreviewFragment(0, "search"));
                            return;
                        case 1:
                            k09Var.L.setLoading(true);
                            k09Var.a(true);
                            return;
                        default:
                            k09Var.L.setLoading(true);
                            k09Var.a(false);
                            return;
                    }
                }
            });
            textView3.setVisibility(0);
            textView3.setText(qo6.M0(2131745277, null));
            return;
        }
        boolean isEmpty = TextUtils.isEmpty(this.x);
        ArrayList arrayList = this.n;
        if (!isEmpty && arrayList.isEmpty() && this.s) {
            if (vg0Var.getImageReceiver().W == null) {
                vg0Var.setImageDrawable(new qj9(2131624332, an.M(130.0f), an.M(130.0f)));
            }
            vg0Var.setVisibility(0);
            textView2.setText(qo6.M0(2131745279, null));
            textView.setText(qo6.a0(null, null, 2131745278, TextUtils.ellipsize(this.x, textView.getPaint(), an.M(100.0f), TextUtils.TruncateAt.END)));
            z71Var.setVisibility(8);
            textView3.setVisibility(8);
        } else if (!TextUtils.isEmpty(this.x) && (searchPostsFlood = this.d) != null && (searchPostsFlood.flags & 2) != 0 && currentTime < searchPostsFlood.wait_till) {
            vg0Var.setVisibility(8);
            textView2.setText(qo6.M0(2131745283, null));
            textView.setText(qo6.H(',', "SearchPostsLimitReachedText", this.d.total_daily));
            int i2 = this.d.wait_till - currentTime;
            int i3 = i2 / 3600;
            int i4 = i2 - (i3 * 3600);
            int i5 = i4 / 60;
            int i6 = i4 - (i5 * 60);
            z71Var.setVisibility(0);
            z71Var.i(wib.c1(qo6.H(',', "SearchPostsButtonPay", (int) this.d.stars_amount), 1.13f, this.b0), true, true);
            if (i3 > 0) {
                str = xr1.o(i3, ":");
            } else {
                str = "";
            }
            StringBuilder sb = new StringBuilder(str);
            if (i5 < 10) {
                valueOf = ayb.i(i5, "0");
            } else {
                valueOf = Integer.valueOf(i5);
            }
            sb.append(valueOf);
            sb.append(":");
            if (i6 < 10) {
                valueOf2 = ayb.i(i6, "0");
            } else {
                valueOf2 = Integer.valueOf(i6);
            }
            sb.append(valueOf2);
            z71Var.g(qo6.a0(null, null, 2131745289, sb.toString()), true);
            z71Var.e.r(false, true);
            z71Var.setOnClickListener(new View.OnClickListener(this) {
                public final k09 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b = r2;
                    k09 k09Var = this.b;
                    switch (b) {
                        case 0:
                            k09Var.a.presentFragment(new PremiumPreviewFragment(0, "search"));
                            return;
                        case 1:
                            k09Var.L.setLoading(true);
                            k09Var.a(true);
                            return;
                        default:
                            k09Var.L.setLoading(true);
                            k09Var.a(false);
                            return;
                    }
                }
            });
            an.i3(h09Var, 1000L);
            textView3.setVisibility(8);
        } else if (arrayList.isEmpty() && !this.w && !TextUtils.isEmpty(this.x)) {
            vg0Var.setVisibility(8);
            textView2.setText(qo6.M0(2131745275, null));
            textView.setText(qo6.M0(2131745276, null));
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("s ");
            if (this.V == null) {
                hr2 hr2Var = new hr2(2131232773, 0);
                this.V = hr2Var;
                hr2Var.L = 0.79f;
                hr2Var.M = 0.79f;
            }
            if (this.a0 == null) {
                this.a0 = new lm((byte) 3, ord.s(ord.v0(null, ord.xi, false), ord.q1(0.75f, ord.v0(null, ord.Bi, false))), false);
            }
            spannableStringBuilder.setSpan(this.V, 0, 1, 0);
            spannableStringBuilder.append((CharSequence) qo6.M0(2131745294, null));
            spannableStringBuilder.append((CharSequence) " ");
            int length = spannableStringBuilder.length();
            spannableStringBuilder.append(TextUtils.ellipsize(this.x, z71Var.getTextPaint(), an.M(100.0f), TextUtils.TruncateAt.END));
            spannableStringBuilder.setSpan(this.a0, length, spannableStringBuilder.length(), 33);
            spannableStringBuilder.append((CharSequence) " >");
            hr2 hr2Var2 = this.W;
            if (hr2Var2 == null) {
                hr2Var2 = new hr2(2131232256, 0);
                this.W = hr2Var2;
                hr2Var2.L = 1.05f;
                hr2Var2.M = 1.05f;
            }
            spannableStringBuilder.setSpan(hr2Var2, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
            z71Var.setVisibility(0);
            z71Var.i(spannableStringBuilder, true, true);
            z71Var.d.r(false, false);
            z71Var.g(null, true);
            z71Var.setOnClickListener(new View.OnClickListener(this) {
                public final k09 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b = r2;
                    k09 k09Var = this.b;
                    switch (b) {
                        case 0:
                            k09Var.a.presentFragment(new PremiumPreviewFragment(0, "search"));
                            return;
                        case 1:
                            k09Var.L.setLoading(true);
                            k09Var.a(true);
                            return;
                        default:
                            k09Var.L.setLoading(true);
                            k09Var.a(false);
                            return;
                    }
                }
            });
            if (this.d != null) {
                textView3.setVisibility(0);
                TLRPC.SearchPostsFlood searchPostsFlood2 = this.d;
                int i7 = searchPostsFlood2.remains;
                if (i7 < 1) {
                    i7 = searchPostsFlood2.total_daily;
                }
                textView3.setText(qo6.H(',', "SearchPostsFreeSearches", i7));
                return;
            }
            textView3.setVisibility(8);
        } else {
            vg0Var.setVisibility(8);
            textView2.setText(qo6.M0(2131745275, null));
            textView.setText(qo6.M0(2131745276, null));
            z71Var.setVisibility(8);
            if (this.d != null) {
                textView3.setVisibility(0);
                TLRPC.SearchPostsFlood searchPostsFlood3 = this.d;
                int i8 = searchPostsFlood3.remains;
                if (i8 < 1) {
                    i8 = searchPostsFlood3.total_daily;
                }
                textView3.setText(qo6.H(',', "SearchPostsFreeSearches", i8));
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
            kq7.g1().edit().putInt("searchpostsnew", kq7.g1().getInt("searchpostsnew", 0) + 1).apply();
            sgb.v(this.b, false).m();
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

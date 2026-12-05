package defpackage;

import android.app.Activity;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PremiumPreviewFragment;
public final class bq8 extends FrameLayout {
    public final u1 E;
    public final bf0 F;
    public final TextView G;
    public final TextView H;
    public final b61 I;
    public final TextView J;
    public boolean K;
    public int L;
    public int M;
    public boolean N;
    public boolean O;
    public int P;
    public boolean Q;
    public boolean R;
    public no2 S;
    public no2 T;
    public al U;
    public final no2[] V;
    public final yp8 W;
    public final e a;
    public final int b;
    public final fhc c;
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

    public bq8(Activity activity, e eVar) {
        super(activity);
        this.e = new ArrayList();
        this.n = new ArrayList();
        this.L = -1;
        this.M = 0;
        this.P = -1;
        this.V = new no2[1];
        this.W = new yp8(this, (byte) 1);
        this.a = eVar;
        int currentAccount = eVar.getCurrentAccount();
        this.b = currentAccount;
        fhc fhcVar = new fhc(activity, currentAccount, 0, false, new zo8(this, (byte) 3), new r58(this, (byte) 13), null, null);
        this.c = fhcVar;
        fhcVar.j(new ck1(this, eVar, (byte) 7));
        addView(fhcVar, j0f.e(-1, -1, 119));
        FrameLayout frameLayout = new FrameLayout(activity);
        this.y = frameLayout;
        u1 u1Var = new u1((byte) 7, activity, false);
        this.E = u1Var;
        u1Var.setOrientation(1);
        frameLayout.addView(u1Var, j0f.d(-2, -2.0f, 17, 32.0f, 0.0f, 32.0f, 0.0f));
        bf0 bf0Var = new bf0(activity);
        this.F = bf0Var;
        bf0Var.setVisibility(8);
        u1Var.addView(bf0Var, j0f.t(130, 130, 1, 0, 0, 0, 12));
        TextView textView = new TextView(activity);
        this.G = textView;
        textView.setTextSize(1, 16.0f);
        textView.setTypeface(pl.o());
        textView.setGravity(17);
        textView.setSingleLine(false);
        textView.setMaxLines(4);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        u1Var.addView(textView, j0f.r(-2, -2, 1));
        TextView textView2 = new TextView(activity);
        this.H = textView2;
        textView2.setTextSize(1, 14.0f);
        textView2.setGravity(17);
        textView2.setSingleLine(false);
        textView2.setMaxLines(4);
        textView2.setEllipsize(truncateAt);
        u1Var.addView(textView2, j0f.t(-2, -2, 1, 0, 9, 0, 0));
        b61 b61Var = new b61(null, activity, true);
        b61Var.setRoundRadius(24);
        this.I = b61Var;
        u1Var.addView(b61Var, j0f.t(-1, 44, 7, 0, 19, 0, 0));
        TextView textView3 = new TextView(activity);
        this.J = textView3;
        textView3.setTextSize(1, 12.0f);
        textView3.setGravity(17);
        u1Var.addView(textView3, j0f.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
        addView(frameLayout, j0f.e(-1, -1, 119));
        fhcVar.setHideIfEmpty(false);
        fhcVar.setEmptyView(frameLayout);
        fhcVar.X1 = true;
        fhcVar.Y1 = false;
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
            kh7 s1 = kh7.s1(i);
            ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i);
            TLRPC.TL_channels_searchPosts tL_channels_searchPosts = new TLRPC.TL_channels_searchPosts();
            tL_channels_searchPosts.flags |= 2;
            tL_channels_searchPosts.query = this.x;
            tL_channels_searchPosts.limit = 30;
            if (isEmpty) {
                ArrayList arrayList = this.e;
                if (!arrayList.isEmpty()) {
                    e97 e97Var = (e97) a10.g(1, arrayList);
                    tL_channels_searchPosts.offset_rate = this.f;
                    tL_channels_searchPosts.offset_id = e97Var.M1();
                    tL_channels_searchPosts.offset_peer = s1.m1(e97Var.k.peer_id);
                } else {
                    tL_channels_searchPosts.offset_peer = new TLRPC.TL_inputPeerEmpty();
                }
            } else {
                ArrayList arrayList2 = this.n;
                if (!arrayList2.isEmpty()) {
                    e97 e97Var2 = (e97) a10.g(1, arrayList2);
                    tL_channels_searchPosts.offset_rate = this.r;
                    tL_channels_searchPosts.offset_id = e97Var2.M1();
                    tL_channels_searchPosts.offset_peer = s1.m1(e97Var2.k.peer_id);
                } else {
                    tL_channels_searchPosts.offset_peer = new TLRPC.TL_inputPeerEmpty();
                }
            }
            if (z && (searchPostsFlood = this.d) != null) {
                tL_channels_searchPosts.flags |= 4;
                j = searchPostsFlood.stars_amount;
                tL_channels_searchPosts.allow_paid_stars = j;
            } else {
                j = 0;
            }
            this.L = connectionsManager.sendRequest(tL_channels_searchPosts, new d20(this, s1, isEmpty, tL_channels_searchPosts, z, j, connectionsManager), 1024);
            d();
            this.c.g3.O(true);
        }
    }

    public final void b(String str) {
        boolean z;
        int i = this.P;
        int i2 = this.b;
        if (i >= 0) {
            ConnectionsManager.getInstance(i2).cancelRequest(this.P, true);
            this.P = -1;
        }
        if (!this.N) {
            if (this.R && (!this.n.isEmpty() || !this.s)) {
                z = true;
            } else {
                z = false;
            }
            this.O = z;
        }
        this.N = true;
        TLRPC.TL_channels_checkSearchPostsFlood tL_channels_checkSearchPostsFlood = new TLRPC.TL_channels_checkSearchPostsFlood();
        if (!TextUtils.isEmpty(str)) {
            tL_channels_checkSearchPostsFlood.flags |= 1;
            tL_channels_checkSearchPostsFlood.query = str;
        }
        this.P = ConnectionsManager.getInstance(i2).sendRequest(tL_channels_checkSearchPostsFlood, new p55(this, (byte) 20));
    }

    public final void c() {
        this.y.setBackgroundColor(lvb.w0(null, lvb.d6, false));
        this.G.setTextColor(lvb.w0(null, lvb.G6, false));
        int i = lvb.y6;
        this.J.setTextColor(lvb.w0(null, i, false));
        this.H.setTextColor(lvb.w0(null, i, false));
        fhc fhcVar = this.c;
        fhcVar.setAdapter(null);
        fhcVar.setAdapter(fhcVar.g3);
        if (this.U != null) {
            this.U = null;
            d();
        }
    }

    public final void d() {
        TLRPC.SearchPostsFlood searchPostsFlood;
        String str;
        Object valueOf;
        Object valueOf2;
        yp8 yp8Var = this.W;
        pl.r(yp8Var);
        int i = this.b;
        int currentTime = ConnectionsManager.getInstance(i).getCurrentTime();
        boolean p = nic.h(i).p();
        TextView textView = this.H;
        TextView textView2 = this.G;
        bf0 bf0Var = this.F;
        TextView textView3 = this.J;
        b61 b61Var = this.I;
        if (!p) {
            bf0Var.setVisibility(8);
            textView2.setText(ag6.M0(2131745385, null));
            textView.setText(ag6.M0(2131745386, null));
            b61Var.setVisibility(0);
            b61Var.i(ag6.M0(2131745400, null), true, true);
            b61Var.g(null, true);
            b61Var.setOnClickListener(new View.OnClickListener(this) {
                public final bq8 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b = r2;
                    bq8 bq8Var = this.b;
                    switch (b) {
                        case 0:
                            bq8Var.a.presentFragment(new PremiumPreviewFragment(0, "search"));
                            return;
                        case 1:
                            bq8Var.I.setLoading(true);
                            bq8Var.a(true);
                            return;
                        default:
                            bq8Var.I.setLoading(true);
                            bq8Var.a(false);
                            return;
                    }
                }
            });
            textView3.setVisibility(0);
            textView3.setText(ag6.M0(2131745387, null));
            return;
        }
        boolean isEmpty = TextUtils.isEmpty(this.x);
        ArrayList arrayList = this.n;
        if (!isEmpty && arrayList.isEmpty() && this.s) {
            if (bf0Var.getImageReceiver().T == null) {
                bf0Var.setImageDrawable(new u89(2131624317, pl.M(130.0f), pl.M(130.0f)));
            }
            bf0Var.setVisibility(0);
            textView2.setText(ag6.M0(2131745389, null));
            textView.setText(ag6.a0(null, null, 2131745388, TextUtils.ellipsize(this.x, textView.getPaint(), pl.M(100.0f), TextUtils.TruncateAt.END)));
            b61Var.setVisibility(8);
            textView3.setVisibility(8);
        } else if (!TextUtils.isEmpty(this.x) && (searchPostsFlood = this.d) != null && (searchPostsFlood.flags & 2) != 0 && currentTime < searchPostsFlood.wait_till) {
            bf0Var.setVisibility(8);
            textView2.setText(ag6.M0(2131745393, null));
            textView.setText(ag6.H(',', "SearchPostsLimitReachedText", this.d.total_daily));
            int i2 = this.d.wait_till - currentTime;
            int i3 = i2 / 3600;
            int i4 = i2 - (i3 * 3600);
            int i5 = i4 / 60;
            int i6 = i4 - (i5 * 60);
            b61Var.setVisibility(0);
            b61Var.i(t6b.U0(ag6.H(',', "SearchPostsButtonPay", (int) this.d.stars_amount), 1.13f, this.V), true, true);
            if (i3 > 0) {
                str = cq1.o(i3, ":");
            } else {
                str = "";
            }
            StringBuilder sb = new StringBuilder(str);
            if (i5 < 10) {
                valueOf = io9.j(i5, "0");
            } else {
                valueOf = Integer.valueOf(i5);
            }
            sb.append(valueOf);
            sb.append(":");
            if (i6 < 10) {
                valueOf2 = io9.j(i6, "0");
            } else {
                valueOf2 = Integer.valueOf(i6);
            }
            sb.append(valueOf2);
            b61Var.g(ag6.a0(null, null, 2131745399, sb.toString()), true);
            b61Var.e.r(false, true);
            b61Var.setOnClickListener(new View.OnClickListener(this) {
                public final bq8 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b = r2;
                    bq8 bq8Var = this.b;
                    switch (b) {
                        case 0:
                            bq8Var.a.presentFragment(new PremiumPreviewFragment(0, "search"));
                            return;
                        case 1:
                            bq8Var.I.setLoading(true);
                            bq8Var.a(true);
                            return;
                        default:
                            bq8Var.I.setLoading(true);
                            bq8Var.a(false);
                            return;
                    }
                }
            });
            pl.f3(yp8Var, 1000L);
            textView3.setVisibility(8);
        } else if (arrayList.isEmpty() && !this.w && !TextUtils.isEmpty(this.x)) {
            bf0Var.setVisibility(8);
            textView2.setText(ag6.M0(2131745385, null));
            textView.setText(ag6.M0(2131745386, null));
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("s ");
            if (this.S == null) {
                no2 no2Var = new no2(2131232765, 0);
                this.S = no2Var;
                no2Var.I = 0.79f;
                no2Var.J = 0.79f;
            }
            if (this.U == null) {
                this.U = new al((byte) 3, lvb.v(lvb.w0(null, lvb.Fi, false), lvb.p1(0.75f, lvb.w0(null, lvb.Ji, false))), false);
            }
            spannableStringBuilder.setSpan(this.S, 0, 1, 0);
            spannableStringBuilder.append((CharSequence) ag6.M0(2131745404, null));
            spannableStringBuilder.append((CharSequence) " ");
            int length = spannableStringBuilder.length();
            spannableStringBuilder.append(TextUtils.ellipsize(this.x, b61Var.getTextPaint(), pl.M(100.0f), TextUtils.TruncateAt.END));
            spannableStringBuilder.setSpan(this.U, length, spannableStringBuilder.length(), 33);
            spannableStringBuilder.append((CharSequence) " >");
            no2 no2Var2 = this.T;
            if (no2Var2 == null) {
                no2Var2 = new no2(2131232249, 0);
                this.T = no2Var2;
                no2Var2.I = 1.05f;
                no2Var2.J = 1.05f;
            }
            spannableStringBuilder.setSpan(no2Var2, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
            b61Var.setVisibility(0);
            b61Var.i(spannableStringBuilder, true, true);
            b61Var.d.r(false, false);
            b61Var.g(null, true);
            b61Var.setOnClickListener(new View.OnClickListener(this) {
                public final bq8 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b = r2;
                    bq8 bq8Var = this.b;
                    switch (b) {
                        case 0:
                            bq8Var.a.presentFragment(new PremiumPreviewFragment(0, "search"));
                            return;
                        case 1:
                            bq8Var.I.setLoading(true);
                            bq8Var.a(true);
                            return;
                        default:
                            bq8Var.I.setLoading(true);
                            bq8Var.a(false);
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
                textView3.setText(ag6.H(',', "SearchPostsFreeSearches", i7));
                return;
            }
            textView3.setVisibility(8);
        } else {
            bf0Var.setVisibility(8);
            textView2.setText(ag6.M0(2131745385, null));
            textView.setText(ag6.M0(2131745386, null));
            b61Var.setVisibility(8);
            if (this.d != null) {
                textView3.setVisibility(0);
                TLRPC.SearchPostsFlood searchPostsFlood3 = this.d;
                int i8 = searchPostsFlood3.remains;
                if (i8 < 1) {
                    i8 = searchPostsFlood3.total_daily;
                }
                textView3.setText(ag6.H(',', "SearchPostsFreeSearches", i8));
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
        if (!this.Q) {
            this.Q = true;
            kh7.e1().edit().putInt("searchpostsnew", kh7.e1().getInt("searchpostsnew", 0) + 1).apply();
            o4b.v(this.b, false).m();
        }
    }

    @Override
    public final void requestLayout() {
        if (this.K) {
            return;
        }
        super.requestLayout();
    }

    public void setKeyboardHeight(int i) {
        this.E.animate().translationY((-i) / 2.0f).setDuration(250L).setInterpolator(hb.w).start();
    }
}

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
public final class dr8 extends FrameLayout {
    public final u1 E;
    public final lf0 F;
    public final TextView G;
    public final TextView H;
    public final l61 I;
    public final TextView J;
    public boolean K;
    public int L;
    public int M;
    public boolean N;
    public boolean O;
    public int P;
    public boolean Q;
    public boolean R;
    public wo2 S;
    public wo2 T;
    public ll U;
    public final wo2[] V;
    public final ar8 W;
    public final e a;
    public final int b;
    public final whc c;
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

    public dr8(Activity activity, e eVar) {
        super(activity);
        this.e = new ArrayList();
        this.n = new ArrayList();
        this.L = -1;
        this.M = 0;
        this.P = -1;
        this.V = new wo2[1];
        this.W = new ar8(this, (byte) 1);
        this.a = eVar;
        int currentAccount = eVar.getCurrentAccount();
        this.b = currentAccount;
        whc whcVar = new whc(activity, currentAccount, 0, false, new cq8(this, (byte) 3), new e68(this, (byte) 14), null, null);
        this.c = whcVar;
        whcVar.j(new lk1(this, eVar, (byte) 7));
        addView(whcVar, b1f.e(-1, -1, 119));
        FrameLayout frameLayout = new FrameLayout(activity);
        this.y = frameLayout;
        u1 u1Var = new u1((byte) 7, activity, false);
        this.E = u1Var;
        u1Var.setOrientation(1);
        frameLayout.addView(u1Var, b1f.d(-2, -2.0f, 17, 32.0f, 0.0f, 32.0f, 0.0f));
        lf0 lf0Var = new lf0(activity);
        this.F = lf0Var;
        lf0Var.setVisibility(8);
        u1Var.addView(lf0Var, b1f.t(130, 130, 1, 0, 0, 0, 12));
        TextView textView = new TextView(activity);
        this.G = textView;
        textView.setTextSize(1, 16.0f);
        textView.setTypeface(am.o());
        textView.setGravity(17);
        textView.setSingleLine(false);
        textView.setMaxLines(4);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        u1Var.addView(textView, b1f.r(-2, -2, 1));
        TextView textView2 = new TextView(activity);
        this.H = textView2;
        textView2.setTextSize(1, 14.0f);
        textView2.setGravity(17);
        textView2.setSingleLine(false);
        textView2.setMaxLines(4);
        textView2.setEllipsize(truncateAt);
        u1Var.addView(textView2, b1f.t(-2, -2, 1, 0, 9, 0, 0));
        l61 l61Var = new l61(null, activity, true);
        l61Var.setRoundRadius(24);
        this.I = l61Var;
        u1Var.addView(l61Var, b1f.t(-1, 44, 7, 0, 19, 0, 0));
        TextView textView3 = new TextView(activity);
        this.J = textView3;
        textView3.setTextSize(1, 12.0f);
        textView3.setGravity(17);
        u1Var.addView(textView3, b1f.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
        addView(frameLayout, b1f.e(-1, -1, 119));
        whcVar.setHideIfEmpty(false);
        whcVar.setEmptyView(frameLayout);
        whcVar.X1 = true;
        whcVar.Y1 = false;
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
            li7 s1 = li7.s1(i);
            ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i);
            TLRPC.TL_channels_searchPosts tL_channels_searchPosts = new TLRPC.TL_channels_searchPosts();
            tL_channels_searchPosts.flags |= 2;
            tL_channels_searchPosts.query = this.x;
            tL_channels_searchPosts.limit = 30;
            if (isEmpty) {
                ArrayList arrayList = this.e;
                if (!arrayList.isEmpty()) {
                    ca7 ca7Var = (ca7) j10.g(1, arrayList);
                    tL_channels_searchPosts.offset_rate = this.f;
                    tL_channels_searchPosts.offset_id = ca7Var.M1();
                    tL_channels_searchPosts.offset_peer = s1.m1(ca7Var.k.peer_id);
                } else {
                    tL_channels_searchPosts.offset_peer = new TLRPC.TL_inputPeerEmpty();
                }
            } else {
                ArrayList arrayList2 = this.n;
                if (!arrayList2.isEmpty()) {
                    ca7 ca7Var2 = (ca7) j10.g(1, arrayList2);
                    tL_channels_searchPosts.offset_rate = this.r;
                    tL_channels_searchPosts.offset_id = ca7Var2.M1();
                    tL_channels_searchPosts.offset_peer = s1.m1(ca7Var2.k.peer_id);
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
            this.L = connectionsManager.sendRequest(tL_channels_searchPosts, new m20(this, s1, isEmpty, tL_channels_searchPosts, z, j, connectionsManager), 1024);
            d();
            this.c.h3.O(true);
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
        this.P = ConnectionsManager.getInstance(i2).sendRequest(tL_channels_checkSearchPostsFlood, new z65(this, (byte) 19));
    }

    public final void c() {
        this.y.setBackgroundColor(jwb.x0(null, jwb.d6, false));
        this.G.setTextColor(jwb.x0(null, jwb.G6, false));
        int i = jwb.y6;
        this.J.setTextColor(jwb.x0(null, i, false));
        this.H.setTextColor(jwb.x0(null, i, false));
        whc whcVar = this.c;
        whcVar.setAdapter(null);
        whcVar.setAdapter(whcVar.h3);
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
        ar8 ar8Var = this.W;
        am.r(ar8Var);
        int i = this.b;
        int currentTime = ConnectionsManager.getInstance(i).getCurrentTime();
        boolean p = djc.h(i).p();
        TextView textView = this.H;
        TextView textView2 = this.G;
        lf0 lf0Var = this.F;
        TextView textView3 = this.J;
        l61 l61Var = this.I;
        if (!p) {
            lf0Var.setVisibility(8);
            textView2.setText(jh6.M0(2131745369, null));
            textView.setText(jh6.M0(2131745370, null));
            l61Var.setVisibility(0);
            l61Var.i(jh6.M0(2131745384, null), true, true);
            l61Var.g(null, true);
            l61Var.setOnClickListener(new View.OnClickListener(this) {
                public final dr8 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b = r2;
                    dr8 dr8Var = this.b;
                    switch (b) {
                        case 0:
                            dr8Var.a.presentFragment(new PremiumPreviewFragment(0, "search"));
                            return;
                        case 1:
                            dr8Var.I.setLoading(true);
                            dr8Var.a(true);
                            return;
                        default:
                            dr8Var.I.setLoading(true);
                            dr8Var.a(false);
                            return;
                    }
                }
            });
            textView3.setVisibility(0);
            textView3.setText(jh6.M0(2131745371, null));
            return;
        }
        boolean isEmpty = TextUtils.isEmpty(this.x);
        ArrayList arrayList = this.n;
        if (!isEmpty && arrayList.isEmpty() && this.s) {
            if (lf0Var.getImageReceiver().T == null) {
                lf0Var.setImageDrawable(new z99(2131624318, am.M(130.0f), am.M(130.0f)));
            }
            lf0Var.setVisibility(0);
            textView2.setText(jh6.M0(2131745373, null));
            textView.setText(jh6.a0(null, null, 2131745372, TextUtils.ellipsize(this.x, textView.getPaint(), am.M(100.0f), TextUtils.TruncateAt.END)));
            l61Var.setVisibility(8);
            textView3.setVisibility(8);
        } else if (!TextUtils.isEmpty(this.x) && (searchPostsFlood = this.d) != null && (searchPostsFlood.flags & 2) != 0 && currentTime < searchPostsFlood.wait_till) {
            lf0Var.setVisibility(8);
            textView2.setText(jh6.M0(2131745377, null));
            textView.setText(jh6.H(',', "SearchPostsLimitReachedText", this.d.total_daily));
            int i2 = this.d.wait_till - currentTime;
            int i3 = i2 / 3600;
            int i4 = i2 - (i3 * 3600);
            int i5 = i4 / 60;
            int i6 = i4 - (i5 * 60);
            l61Var.setVisibility(0);
            l61Var.i(t7b.V0(jh6.H(',', "SearchPostsButtonPay", (int) this.d.stars_amount), 1.13f, this.V), true, true);
            if (i3 > 0) {
                str = kq1.p(i3, ":");
            } else {
                str = "";
            }
            StringBuilder sb = new StringBuilder(str);
            if (i5 < 10) {
                valueOf = gp9.k(i5, "0");
            } else {
                valueOf = Integer.valueOf(i5);
            }
            sb.append(valueOf);
            sb.append(":");
            if (i6 < 10) {
                valueOf2 = gp9.k(i6, "0");
            } else {
                valueOf2 = Integer.valueOf(i6);
            }
            sb.append(valueOf2);
            l61Var.g(jh6.a0(null, null, 2131745383, sb.toString()), true);
            l61Var.e.r(false, true);
            l61Var.setOnClickListener(new View.OnClickListener(this) {
                public final dr8 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b = r2;
                    dr8 dr8Var = this.b;
                    switch (b) {
                        case 0:
                            dr8Var.a.presentFragment(new PremiumPreviewFragment(0, "search"));
                            return;
                        case 1:
                            dr8Var.I.setLoading(true);
                            dr8Var.a(true);
                            return;
                        default:
                            dr8Var.I.setLoading(true);
                            dr8Var.a(false);
                            return;
                    }
                }
            });
            am.g3(ar8Var, 1000L);
            textView3.setVisibility(8);
        } else if (arrayList.isEmpty() && !this.w && !TextUtils.isEmpty(this.x)) {
            lf0Var.setVisibility(8);
            textView2.setText(jh6.M0(2131745369, null));
            textView.setText(jh6.M0(2131745370, null));
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("s ");
            if (this.S == null) {
                wo2 wo2Var = new wo2(2131232768, 0);
                this.S = wo2Var;
                wo2Var.I = 0.79f;
                wo2Var.J = 0.79f;
            }
            if (this.U == null) {
                this.U = new ll((byte) 3, jwb.v(jwb.x0(null, jwb.Di, false), jwb.r1(0.75f, jwb.x0(null, jwb.Hi, false))), false);
            }
            spannableStringBuilder.setSpan(this.S, 0, 1, 0);
            spannableStringBuilder.append((CharSequence) jh6.M0(2131745388, null));
            spannableStringBuilder.append((CharSequence) " ");
            int length = spannableStringBuilder.length();
            spannableStringBuilder.append(TextUtils.ellipsize(this.x, l61Var.getTextPaint(), am.M(100.0f), TextUtils.TruncateAt.END));
            spannableStringBuilder.setSpan(this.U, length, spannableStringBuilder.length(), 33);
            spannableStringBuilder.append((CharSequence) " >");
            wo2 wo2Var2 = this.T;
            if (wo2Var2 == null) {
                wo2Var2 = new wo2(2131232251, 0);
                this.T = wo2Var2;
                wo2Var2.I = 1.05f;
                wo2Var2.J = 1.05f;
            }
            spannableStringBuilder.setSpan(wo2Var2, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
            l61Var.setVisibility(0);
            l61Var.i(spannableStringBuilder, true, true);
            l61Var.d.r(false, false);
            l61Var.g(null, true);
            l61Var.setOnClickListener(new View.OnClickListener(this) {
                public final dr8 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b = r2;
                    dr8 dr8Var = this.b;
                    switch (b) {
                        case 0:
                            dr8Var.a.presentFragment(new PremiumPreviewFragment(0, "search"));
                            return;
                        case 1:
                            dr8Var.I.setLoading(true);
                            dr8Var.a(true);
                            return;
                        default:
                            dr8Var.I.setLoading(true);
                            dr8Var.a(false);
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
                textView3.setText(jh6.H(',', "SearchPostsFreeSearches", i7));
                return;
            }
            textView3.setVisibility(8);
        } else {
            lf0Var.setVisibility(8);
            textView2.setText(jh6.M0(2131745369, null));
            textView.setText(jh6.M0(2131745370, null));
            l61Var.setVisibility(8);
            if (this.d != null) {
                textView3.setVisibility(0);
                TLRPC.SearchPostsFlood searchPostsFlood3 = this.d;
                int i8 = searchPostsFlood3.remains;
                if (i8 < 1) {
                    i8 = searchPostsFlood3.total_daily;
                }
                textView3.setText(jh6.H(',', "SearchPostsFreeSearches", i8));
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
            li7.e1().edit().putInt("searchpostsnew", li7.e1().getInt("searchpostsnew", 0) + 1).apply();
            o5b.v(this.b, false).m();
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
        this.E.animate().translationY((-i) / 2.0f).setDuration(250L).setInterpolator(jb.w).start();
    }
}

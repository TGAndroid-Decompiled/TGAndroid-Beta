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
public final class do8 extends FrameLayout {
    public final u1 E;
    public final ne0 F;
    public final TextView G;
    public final TextView H;
    public final o51 I;
    public final TextView J;
    public boolean K;
    public int L;
    public int M;
    public boolean N;
    public boolean O;
    public int P;
    public boolean Q;
    public boolean R;
    public zn2 S;
    public zn2 T;
    public rk U;
    public final zn2[] V;
    public final ao8 W;
    public final e a;
    public final int b;
    public final vec c;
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

    public do8(Activity activity, e eVar) {
        super(activity);
        this.e = new ArrayList();
        this.n = new ArrayList();
        this.L = -1;
        this.M = 0;
        this.P = -1;
        this.V = new zn2[1];
        this.W = new ao8(this, (byte) 1);
        this.a = eVar;
        int currentAccount = eVar.getCurrentAccount();
        this.b = currentAccount;
        vec vecVar = new vec(activity, currentAccount, 0, false, new cn8(this, (byte) 2), new s38(this, (byte) 13), null, null);
        this.c = vecVar;
        vecVar.j(new pj1(this, eVar, (byte) 7));
        addView(vecVar, vxe.e(-1, -1, 119));
        FrameLayout frameLayout = new FrameLayout(activity);
        this.y = frameLayout;
        u1 u1Var = new u1((byte) 7, activity, false);
        this.E = u1Var;
        u1Var.setOrientation(1);
        frameLayout.addView(u1Var, vxe.d(-2, -2.0f, 17, 32.0f, 0.0f, 32.0f, 0.0f));
        ne0 ne0Var = new ne0(activity);
        this.F = ne0Var;
        ne0Var.setVisibility(8);
        u1Var.addView(ne0Var, vxe.t(130, 130, 1, 0, 0, 0, 12));
        TextView textView = new TextView(activity);
        this.G = textView;
        textView.setTextSize(1, 16.0f);
        textView.setTypeface(gl.o());
        textView.setGravity(17);
        textView.setSingleLine(false);
        textView.setMaxLines(4);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        u1Var.addView(textView, vxe.r(-2, -2, 1));
        TextView textView2 = new TextView(activity);
        this.H = textView2;
        textView2.setTextSize(1, 14.0f);
        textView2.setGravity(17);
        textView2.setSingleLine(false);
        textView2.setMaxLines(4);
        textView2.setEllipsize(truncateAt);
        u1Var.addView(textView2, vxe.t(-2, -2, 1, 0, 9, 0, 0));
        o51 o51Var = new o51(null, activity, true);
        o51Var.setRoundRadius(24);
        this.I = o51Var;
        u1Var.addView(o51Var, vxe.t(-1, 44, 7, 0, 19, 0, 0));
        TextView textView3 = new TextView(activity);
        this.J = textView3;
        textView3.setTextSize(1, 12.0f);
        textView3.setGravity(17);
        u1Var.addView(textView3, vxe.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
        addView(frameLayout, vxe.e(-1, -1, 119));
        vecVar.setHideIfEmpty(false);
        vecVar.setEmptyView(frameLayout);
        vecVar.X1 = true;
        vecVar.Y1 = false;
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
            fg7 s1 = fg7.s1(i);
            ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i);
            TLRPC.TL_channels_searchPosts tL_channels_searchPosts = new TLRPC.TL_channels_searchPosts();
            tL_channels_searchPosts.flags |= 2;
            tL_channels_searchPosts.query = this.x;
            tL_channels_searchPosts.limit = 30;
            if (isEmpty) {
                ArrayList arrayList = this.e;
                if (!arrayList.isEmpty()) {
                    z77 z77Var = (z77) m00.g(1, arrayList);
                    tL_channels_searchPosts.offset_rate = this.f;
                    tL_channels_searchPosts.offset_id = z77Var.L1();
                    tL_channels_searchPosts.offset_peer = s1.m1(z77Var.k.peer_id);
                } else {
                    tL_channels_searchPosts.offset_peer = new TLRPC.TL_inputPeerEmpty();
                }
            } else {
                ArrayList arrayList2 = this.n;
                if (!arrayList2.isEmpty()) {
                    z77 z77Var2 = (z77) m00.g(1, arrayList2);
                    tL_channels_searchPosts.offset_rate = this.r;
                    tL_channels_searchPosts.offset_id = z77Var2.L1();
                    tL_channels_searchPosts.offset_peer = s1.m1(z77Var2.k.peer_id);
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
            this.L = connectionsManager.sendRequest(tL_channels_searchPosts, new p10(this, s1, isEmpty, tL_channels_searchPosts, z, j, connectionsManager), 1024);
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
        this.P = ConnectionsManager.getInstance(i2).sendRequest(tL_channels_checkSearchPostsFlood, new l45(this, (byte) 18));
    }

    public final void c() {
        this.y.setBackgroundColor(etb.w0(null, etb.d6, false));
        this.G.setTextColor(etb.w0(null, etb.G6, false));
        int i = etb.y6;
        this.J.setTextColor(etb.w0(null, i, false));
        this.H.setTextColor(etb.w0(null, i, false));
        vec vecVar = this.c;
        vecVar.setAdapter(null);
        vecVar.setAdapter(vecVar.g3);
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
        ao8 ao8Var = this.W;
        gl.r(ao8Var);
        int i = this.b;
        int currentTime = ConnectionsManager.getInstance(i).getCurrentTime();
        boolean p = dgc.h(i).p();
        TextView textView = this.H;
        TextView textView2 = this.G;
        ne0 ne0Var = this.F;
        TextView textView3 = this.J;
        o51 o51Var = this.I;
        if (!p) {
            ne0Var.setVisibility(8);
            textView2.setText(ue6.M0(2131745428, null));
            textView.setText(ue6.M0(2131745429, null));
            o51Var.setVisibility(0);
            o51Var.i(ue6.M0(2131745443, null), true, true);
            o51Var.g(null, true);
            o51Var.setOnClickListener(new View.OnClickListener(this) {
                public final do8 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b = r2;
                    do8 do8Var = this.b;
                    switch (b) {
                        case 0:
                            do8Var.a.presentFragment(new PremiumPreviewFragment(0, "search"));
                            return;
                        case 1:
                            do8Var.I.setLoading(true);
                            do8Var.a(true);
                            return;
                        default:
                            do8Var.I.setLoading(true);
                            do8Var.a(false);
                            return;
                    }
                }
            });
            textView3.setVisibility(0);
            textView3.setText(ue6.M0(2131745430, null));
            return;
        }
        boolean isEmpty = TextUtils.isEmpty(this.x);
        ArrayList arrayList = this.n;
        if (!isEmpty && arrayList.isEmpty() && this.s) {
            if (ne0Var.getImageReceiver().T == null) {
                ne0Var.setImageDrawable(new t69(2131624317, gl.M(130.0f), gl.M(130.0f)));
            }
            ne0Var.setVisibility(0);
            textView2.setText(ue6.M0(2131745432, null));
            textView.setText(ue6.a0(null, null, 2131745431, TextUtils.ellipsize(this.x, textView.getPaint(), gl.M(100.0f), TextUtils.TruncateAt.END)));
            o51Var.setVisibility(8);
            textView3.setVisibility(8);
        } else if (!TextUtils.isEmpty(this.x) && (searchPostsFlood = this.d) != null && (searchPostsFlood.flags & 2) != 0 && currentTime < searchPostsFlood.wait_till) {
            ne0Var.setVisibility(8);
            textView2.setText(ue6.M0(2131745436, null));
            textView.setText(ue6.H(',', "SearchPostsLimitReachedText", this.d.total_daily));
            int i2 = this.d.wait_till - currentTime;
            int i3 = i2 / 3600;
            int i4 = i2 - (i3 * 3600);
            int i5 = i4 / 60;
            int i6 = i4 - (i5 * 60);
            o51Var.setVisibility(0);
            o51Var.i(m4b.U0(ue6.H(',', "SearchPostsButtonPay", (int) this.d.stars_amount), 1.13f, this.V), true, true);
            if (i3 > 0) {
                str = pp1.n(i3, ":");
            } else {
                str = "";
            }
            StringBuilder sb = new StringBuilder(str);
            if (i5 < 10) {
                valueOf = nm9.j(i5, "0");
            } else {
                valueOf = Integer.valueOf(i5);
            }
            sb.append(valueOf);
            sb.append(":");
            if (i6 < 10) {
                valueOf2 = nm9.j(i6, "0");
            } else {
                valueOf2 = Integer.valueOf(i6);
            }
            sb.append(valueOf2);
            o51Var.g(ue6.a0(null, null, 2131745442, sb.toString()), true);
            o51Var.e.r(false, true);
            o51Var.setOnClickListener(new View.OnClickListener(this) {
                public final do8 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b = r2;
                    do8 do8Var = this.b;
                    switch (b) {
                        case 0:
                            do8Var.a.presentFragment(new PremiumPreviewFragment(0, "search"));
                            return;
                        case 1:
                            do8Var.I.setLoading(true);
                            do8Var.a(true);
                            return;
                        default:
                            do8Var.I.setLoading(true);
                            do8Var.a(false);
                            return;
                    }
                }
            });
            gl.e3(ao8Var, 1000L);
            textView3.setVisibility(8);
        } else if (arrayList.isEmpty() && !this.w && !TextUtils.isEmpty(this.x)) {
            ne0Var.setVisibility(8);
            textView2.setText(ue6.M0(2131745428, null));
            textView.setText(ue6.M0(2131745429, null));
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("s ");
            if (this.S == null) {
                zn2 zn2Var = new zn2(2131232761, 0);
                this.S = zn2Var;
                zn2Var.I = 0.79f;
                zn2Var.J = 0.79f;
            }
            if (this.U == null) {
                this.U = new rk((byte) 3, etb.v(etb.w0(null, etb.Fi, false), etb.p1(0.75f, etb.w0(null, etb.Ji, false))), false);
            }
            spannableStringBuilder.setSpan(this.S, 0, 1, 0);
            spannableStringBuilder.append((CharSequence) ue6.M0(2131745447, null));
            spannableStringBuilder.append((CharSequence) " ");
            int length = spannableStringBuilder.length();
            spannableStringBuilder.append(TextUtils.ellipsize(this.x, o51Var.getTextPaint(), gl.M(100.0f), TextUtils.TruncateAt.END));
            spannableStringBuilder.setSpan(this.U, length, spannableStringBuilder.length(), 33);
            spannableStringBuilder.append((CharSequence) " >");
            zn2 zn2Var2 = this.T;
            if (zn2Var2 == null) {
                zn2Var2 = new zn2(2131232249, 0);
                this.T = zn2Var2;
                zn2Var2.I = 1.05f;
                zn2Var2.J = 1.05f;
            }
            spannableStringBuilder.setSpan(zn2Var2, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
            o51Var.setVisibility(0);
            o51Var.i(spannableStringBuilder, true, true);
            o51Var.d.r(false, false);
            o51Var.g(null, true);
            o51Var.setOnClickListener(new View.OnClickListener(this) {
                public final do8 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b = r2;
                    do8 do8Var = this.b;
                    switch (b) {
                        case 0:
                            do8Var.a.presentFragment(new PremiumPreviewFragment(0, "search"));
                            return;
                        case 1:
                            do8Var.I.setLoading(true);
                            do8Var.a(true);
                            return;
                        default:
                            do8Var.I.setLoading(true);
                            do8Var.a(false);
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
                textView3.setText(ue6.H(',', "SearchPostsFreeSearches", i7));
                return;
            }
            textView3.setVisibility(8);
        } else {
            ne0Var.setVisibility(8);
            textView2.setText(ue6.M0(2131745428, null));
            textView.setText(ue6.M0(2131745429, null));
            o51Var.setVisibility(8);
            if (this.d != null) {
                textView3.setVisibility(0);
                TLRPC.SearchPostsFlood searchPostsFlood3 = this.d;
                int i8 = searchPostsFlood3.remains;
                if (i8 < 1) {
                    i8 = searchPostsFlood3.total_daily;
                }
                textView3.setText(ue6.H(',', "SearchPostsFreeSearches", i8));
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
            fg7.e1().edit().putInt("searchpostsnew", fg7.e1().getInt("searchpostsnew", 0) + 1).apply();
            j2b.v(this.b, false).m();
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
        this.E.animate().translationY((-i) / 2.0f).setDuration(250L).setInterpolator(gb.w).start();
    }
}

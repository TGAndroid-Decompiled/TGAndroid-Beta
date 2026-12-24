package defpackage;

import android.content.SharedPreferences;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.concurrent.TimeUnit;
import java.util.function.IntSupplier;
import java.util.function.LongSupplier;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
public final class ht {
    public static final String[] V3 = {"stories_stealth_future_period", "stories_stealth_past_period", "stories_stealth_cooldown_period", "authorization_autoconfirm_period"};
    public final tw2 A;
    public final kx2 A0;
    public final cx2 A1;
    public final cx2 A2;
    public final cx2 A3;
    public final tw2 B;
    public final tw2 B0;
    public final cx2 B1;
    public final cx2 B2;
    public final cx2 B3;
    public final tw2 C;
    public final tw2 C0;
    public final cx2 C1;
    public final tw2 C2;
    public final cx2 C3;
    public final tw2 D;
    public final fx2 D0;
    public final cx2 D1;
    public final jx2 D2;
    public final cx2 D3;
    public final kx2 E;
    public final kx2 E0;
    public final cx2 E1;
    public final cx2 E2;
    public final ww2 E3;
    public final cx2 F;
    public final tw2 F0;
    public final cx2 F1;
    public final fx2 F2;
    public final ww2 F3;
    public final cx2 G;
    public final hx2 G0;
    public final cx2 G1;
    public final fx2 G2;
    public final ww2 G3;
    public final cx2 H;
    public final tw2 H0;
    public final cx2 H1;
    public final cx2 H2;
    public final ww2 H3;
    public final nx2 I;
    public final cx2 I0;
    public final cx2 I1;
    public final jx2 I2;
    public final cx2 I3;
    public final nx2 J;
    public final tw2 J0;
    public final cx2 J1;
    public final jx2 J2;
    public final cx2 J3;
    public final cx2 K;
    public final tw2 K0;
    public final cx2 K1;
    public final tw2 K2;
    public final nx2 K3;
    public final cx2 L;
    public final fx2 L0;
    public final cx2 L1;
    public final tw2 L2;
    public final cx2 L3;
    public final cx2 M;
    public final fx2 M0;
    public final cx2 M1;
    public final tw2 M2;
    public final cx2 M3;
    public final tw2 N;
    public final fx2 N0;
    public final cx2 N1;
    public final fx2 N2;
    public final tw2 N3;
    public final jx2 O;
    public final fx2 O0;
    public final cx2 O1;
    public final fx2 O2;
    public final tw2 O3;
    public final jx2 P;
    public final fx2 P0;
    public final cx2 P1;
    public final tw2 P2;
    public final kx2 P3;
    public final cx2 Q;
    public final tw2 Q0;
    public final cx2 Q1;
    public final tw2 Q2;
    public final kx2 Q3;
    public final tw2 R;
    public final tw2 R0;
    public final cx2 R1;
    public final tw2 R2;
    public final kx2 R3;
    public final tw2 S;
    public final tw2 S0;
    public final cx2 S1;
    public final cx2 S2;
    public final kx2 S3;
    public final tw2 T;
    public final jx2 T0;
    public final cx2 T1;
    public final cx2 T2;
    public final kx2 T3;
    public final tw2 U;
    public final cx2 U0;
    public final tw2 U1;
    public final cx2 U2;
    public final kx2 U3;
    public final nx2 V;
    public final jx2 V0;
    public final jx2 V1;
    public final tw2 V2;
    public final nx2 W;
    public final tw2 W0;
    public final fx2 W1;
    public final cx2 W2;
    public final jx2 X;
    public final jx2 X0;
    public final cx2 X1;
    public final cx2 X2;
    public final cx2 Y;
    public final tw2 Y0;
    public final cx2 Y1;
    public final jx2 Y2;
    public final cx2 Z;
    public final tw2 Z0;
    public final tw2 Z1;
    public final jx2 Z2;
    public final ix2 a;
    public final cx2 a0;
    public final tw2 a1;
    public final tw2 a2;
    public final cx2 a3;
    public final int b;
    public final cx2 b0;
    public final cx2 b1;
    public final jx2 b2;
    public final fx2 b3;
    public final cx2 c;
    public final nx2 c0;
    public final cx2 c1;
    public final cx2 c2;
    public final fx2 c3;
    public final cx2 d;
    public final cx2 d0;
    public final cx2 d1;
    public final tw2 d2;
    public final tw2 d3;
    public final cx2 e;
    public final cx2 e0;
    public final cx2 e1;
    public final cx2 e2;
    public final jx2 e3;
    public final cx2 f;
    public final cx2 f0;
    public final tw2 f1;
    public final cx2 f2;
    public final jx2 f3;
    public final cx2 g;
    public final jx2 g0;
    public final cx2 g1;
    public final cx2 g2;
    public final tw2 g3;
    public final nx2 h;
    public final cx2 h0;
    public final cx2 h1;
    public final cx2 h2;
    public final tw2 h3;
    public final nx2 i;
    public final cx2 i0;
    public final cx2 i1;
    public final cx2 i2;
    public final tw2 i3;
    public final nx2 j;
    public final cx2 j0;
    public final cx2 j1;
    public final cx2 j2;
    public final tw2 j3;
    public final ww2 k;
    public final cx2 k0;
    public final cx2 k1;
    public final cx2 k2;
    public final tw2 k3;
    public final tw2 l;
    public final cx2 l0;
    public final cx2 l1;
    public final cx2 l2;
    public final cx2 l3;
    public final cx2 m;
    public final tw2 m0;
    public final cx2 m1;
    public final cx2 m2;
    public final fx2 m3;
    public final cx2 n;
    public final cx2 n0;
    public final cx2 n1;
    public final cx2 n2;
    public final fx2 n3;
    public final cx2 o;
    public final cx2 o0;
    public final cx2 o1;
    public final cx2 o2;
    public final jx2 o3;
    public final cx2 p;
    public final cx2 p0;
    public final cx2 p1;
    public final cx2 p2;
    public final tw2 p3;
    public final fx2 q;
    public final cx2 q0;
    public final cx2 q1;
    public final cx2 q2;
    public final zw2 q3;
    public final fx2 r;
    public final cx2 r0;
    public final cx2 r1;
    public final cx2 r2;
    public final fx2 r3;
    public final tw2 s;
    public final jx2 s0;
    public final cx2 s1;
    public final cx2 s2;
    public final nx2 s3;
    public final tw2 t;
    public final jx2 t0;
    public final cx2 t1;
    public final cx2 t2;
    public final nx2 t3;
    public final jx2 u;
    public final jx2 u0;
    public final cx2 u1;
    public final cx2 u2;
    public final cx2 u3;
    public final jx2 v;
    public final cx2 v0;
    public final cx2 v1;
    public final cx2 v2;
    public final cx2 v3;
    public final cx2 w;
    public final cx2 w0;
    public final cx2 w1;
    public final cx2 w2;
    public final cx2 w3;
    public final tw2 x;
    public final cx2 x0;
    public final cx2 x1;
    public final cx2 x2;
    public final nx2 x3;
    public final tw2 y;
    public final cx2 y0;
    public final cx2 y1;
    public final cx2 y2;
    public final cx2 y3;
    public final cx2 z;
    public final tw2 z0;
    public final cx2 z1;
    public final cx2 z2;
    public final tw2 z3;

    public ht(int i) {
        ix2 ix2Var = new ix2();
        this.a = ix2Var;
        this.c = j19.k("stars_paid_messages_channel_amount_default", 10, 0, Integer.MAX_VALUE, ix2Var);
        this.d = j19.k("stars_suggested_post_commission_permille", 850, 0, 1000, ix2Var);
        this.e = j19.k("stars_suggested_post_amount_min", 5, 0, Integer.MAX_VALUE, ix2Var);
        this.f = j19.k("stars_suggested_post_amount_max", 100000, 0, Integer.MAX_VALUE, ix2Var);
        this.g = j19.k("ton_suggested_post_commission_permille", 850, 0, 1000, ix2Var);
        mx2 e = ax2.e();
        e.o("stars_suggested_post_age_min");
        TimeUnit timeUnit = TimeUnit.SECONDS;
        e.f = timeUnit;
        e.v(86400L);
        this.h = e.u(ix2Var);
        mx2 e2 = ax2.e();
        e2.o("stars_suggested_post_future_min");
        e2.f = timeUnit;
        e2.v(300L);
        this.i = e2.u(ix2Var);
        mx2 e3 = ax2.e();
        e3.o("stars_suggested_post_future_max");
        e3.f = timeUnit;
        e3.v(2678400L);
        this.j = e3.u(ix2Var);
        vw2 c = ds1.c();
        c.o("ton_usd_rate");
        c.d = 3.0d;
        c.w();
        this.k = c.u(ix2Var);
        gx2 f = ax2.f();
        f.o("stars_rating_learnmore_url");
        f.d = "https://telegram.org/blog/telegram-stars";
        f.v(ix2Var);
        sw2 b = ds1.b();
        b.o("need_age_video_verification");
        this.l = b.u(ix2Var);
        this.m = j19.k("stars_stargift_resale_commission_permille", 800, 0, 1000, ix2Var);
        this.n = j19.k("ton_stargift_resale_commission_permille", 800, 0, 1000, ix2Var);
        this.o = j19.k("stars_stargift_resale_amount_min", 125, 0, Integer.MAX_VALUE, ix2Var);
        this.p = j19.k("stars_stargift_resale_amount_max", 35000, 0, Integer.MAX_VALUE, ix2Var);
        ex2 c2 = ax2.c();
        c2.o("ton_stargift_resale_amount_min");
        c2.d = 10000000L;
        c2.v();
        this.q = c2.u(ix2Var);
        ex2 c3 = ax2.c();
        c3.o("ton_stargift_resale_amount_max");
        c3.d = 10000000000000L;
        c3.v();
        this.r = c3.u(ix2Var);
        sw2 b2 = ds1.b();
        b2.o("stargifts_fragment_resale_enabled");
        b2.n();
        this.s = b2.u(ix2Var);
        sw2 b3 = ds1.b();
        b3.o("stargifts_fixed_sale_enabled");
        b3.n();
        this.t = b3.u(ix2Var);
        gx2 f2 = ax2.f();
        f2.o("stargifts_stars_resale");
        f2.d = "default";
        f2.n();
        this.u = f2.v(ix2Var);
        gx2 f3 = ax2.f();
        f3.o("stargifts_ton_resale");
        f3.d = "default";
        f3.n();
        this.v = f3.v(ix2Var);
        this.w = j19.k("stargifts_merged_resale_collections_limit", 5, 1, Integer.MAX_VALUE, ix2Var);
        sw2 b4 = ds1.b();
        b4.o("stars_resale_ton_topup_enabled");
        b4.n();
        this.x = b4.u(ix2Var);
        sw2 b5 = ds1.b();
        b5.o("stargifts_craft_minted_first_source");
        this.y = b5.u(ix2Var);
        bx2 b6 = ax2.b();
        b6.o("map_version");
        b6.w(0);
        b6.x(0, Integer.MAX_VALUE);
        b6.n();
        this.z = b6.v(ix2Var);
        sw2 b7 = ds1.b();
        b7.o("android_mtproto_engine");
        b7.d = true;
        b7.n();
        this.A = b7.u(ix2Var);
        sw2 b8 = ds1.b();
        b8.o("sim_bind_diagnostics");
        b8.n();
        this.B = b8.u(ix2Var);
        sw2 b9 = ds1.b();
        b9.o("sim_bind_enabled");
        b9.n();
        this.C = b9.u(ix2Var);
        sw2 b10 = ds1.b();
        b10.o("sim_bind_native");
        b10.n();
        this.D = b10.u(ix2Var);
        gx2 g = ax2.g();
        g.o("sim_bind_phone_prefixes");
        g.n();
        this.E = g.w(ix2Var);
        bx2 b11 = ax2.b();
        b11.o("sim_bind_prompt_interval");
        b11.w(86400);
        b11.x(0, Integer.MAX_VALUE);
        b11.n();
        this.F = b11.v(ix2Var);
        this.G = j19.k("stargifts_collections_limit", 100, 1, Integer.MAX_VALUE, ix2Var);
        bx2 b12 = ax2.b();
        b12.o("stargifts_collection_gifts_limit");
        b12.w(100);
        b12.x(1, Integer.MAX_VALUE);
        b12.v(ix2Var);
        bx2 b13 = ax2.b();
        b13.o("stories_albums_limit");
        b13.w(100);
        b13.x(1, Integer.MAX_VALUE);
        this.H = b13.v(ix2Var);
        bx2 b14 = ax2.b();
        b14.o("stories_album_stories_limit");
        b14.w(100);
        b14.x(1, Integer.MAX_VALUE);
        b14.v(ix2Var);
        mx2 e4 = ax2.e();
        e4.o("message_typing_draft_ttl");
        e4.f = timeUnit;
        e4.v(30L);
        this.I = e4.u(ix2Var);
        mx2 e5 = ax2.e();
        e5.o("group_call_message_ttl");
        e5.f = timeUnit;
        e5.v(10L);
        this.J = e5.u(ix2Var);
        this.K = j19.k("group_call_message_length_limit", 128, 1, Integer.MAX_VALUE, ix2Var);
        this.L = j19.k("contact_note_length_limit", 128, 1, Integer.MAX_VALUE, ix2Var);
        this.M = j19.k("passkeys_account_passkeys_max", 5, 1, Integer.MAX_VALUE, ix2Var);
        sw2 b15 = ds1.b();
        b15.o("settings_display_passkeys");
        boolean z = g41.a;
        b15.d = true;
        this.N = b15.u(ix2Var);
        gx2 f4 = ax2.f();
        f4.o("android_call_audio_device");
        f4.d = "java";
        this.O = f4.v(ix2Var);
        gx2 f5 = ax2.f();
        f5.o("android_group_call_engine");
        f5.d = "reference";
        this.P = f5.v(ix2Var);
        bx2 b16 = ax2.b();
        b16.o("group_call_dred_loss");
        b16.w(25);
        b16.x(0, 100);
        b16.u();
        b16.n();
        this.Q = b16.v(ix2Var);
        sw2 b17 = ds1.b();
        b17.o("android_killswitch_disable_group_call_dred_receive");
        b17.n();
        this.R = b17.u(ix2Var);
        sw2 b18 = ds1.b();
        b18.o("android_killswitch_disable_call_dred");
        b18.n();
        this.S = b18.u(ix2Var);
        sw2 b19 = ds1.b();
        b19.o("android_disable_blur_in_light_theme");
        this.T = b19.u(ix2Var);
        sw2 b20 = ds1.b();
        b20.o("android_disable_blur_in_dark_theme");
        this.U = b20.u(ix2Var);
        mx2 e6 = ax2.e();
        e6.o("no_forwards_request_expire_period");
        e6.f = timeUnit;
        e6.v(86400L);
        this.V = e6.u(ix2Var);
        mx2 e7 = ax2.e();
        e7.o("poll_close_period_max");
        e7.f = timeUnit;
        e7.v(2592000L);
        this.W = e7.u(ix2Var);
        gx2 f6 = ax2.f();
        f6.o("music_search_username");
        this.X = f6.v(ix2Var);
        this.Y = j19.k("poll_answers_max", 12, 1, Integer.MAX_VALUE, ix2Var);
        this.Z = j19.k("poll_countries_max", 12, 1, Integer.MAX_VALUE, ix2Var);
        this.a0 = j19.k("poll_answer_length_max", 100, 1, Integer.MAX_VALUE, ix2Var);
        bx2 b21 = ax2.b();
        b21.o("poll_question_length_max");
        b21.w(255);
        b21.x(1, Integer.MAX_VALUE);
        b21.v(ix2Var);
        bx2 b22 = ax2.b();
        b22.o("poll_solution_length_max");
        b22.w(200);
        b22.x(1, Integer.MAX_VALUE);
        b22.v(ix2Var);
        bx2 b23 = ax2.b();
        b23.o("poll_caption_length_max");
        b23.w(300);
        b23.x(1, Integer.MAX_VALUE);
        this.b0 = b23.v(ix2Var);
        mx2 e8 = ax2.e();
        e8.o("poll_answer_delete_period");
        e8.f = timeUnit;
        e8.v(300L);
        this.c0 = e8.u(ix2Var);
        this.d0 = j19.k("bots_create_limit_default", 20, 1, Integer.MAX_VALUE, ix2Var);
        this.e0 = j19.k("bots_create_limit_premium", 40, 1, Integer.MAX_VALUE, ix2Var);
        this.f0 = j19.k("bot_additional_usernames_limit", 2, 0, Integer.MAX_VALUE, ix2Var);
        gx2 f7 = ax2.f();
        f7.o("phone_country_iso2");
        f7.d = "en";
        this.g0 = f7.v(ix2Var);
        this.h0 = j19.k("aicompose_tone_examples_num", 3, 1, 10, ix2Var);
        this.i0 = j19.k("aicompose_tone_title_length_max", 12, 1, Integer.MAX_VALUE, ix2Var);
        this.j0 = j19.k("aicompose_tone_prompt_length_max", 1024, 1, Integer.MAX_VALUE, ix2Var);
        this.k0 = j19.k("aicompose_tone_saved_limit_default", 5, 1, Integer.MAX_VALUE, ix2Var);
        this.l0 = j19.k("aicompose_tone_saved_limit_premium", 20, 1, Integer.MAX_VALUE, ix2Var);
        sw2 b24 = ds1.b();
        b24.o("message_primary_edited_date");
        this.m0 = b24.u(ix2Var);
        this.n0 = j19.k("rich_message_length_limit", 32768, 1, Integer.MAX_VALUE, ix2Var);
        this.o0 = j19.k("rich_message_max_blocks", 500, 1, Integer.MAX_VALUE, ix2Var);
        this.p0 = j19.k("rich_message_max_depth", 16, 1, Integer.MAX_VALUE, ix2Var);
        this.q0 = j19.k("rich_message_max_media", 50, 1, Integer.MAX_VALUE, ix2Var);
        this.r0 = j19.k("rich_message_max_table_cols", 20, 1, Integer.MAX_VALUE, ix2Var);
        gx2 f8 = ax2.f();
        f8.o("rich_message_posting");
        f8.d = "premium";
        this.s0 = f8.v(ix2Var);
        gx2 f9 = ax2.f();
        f9.o("speech_to_text");
        f9.d = "enabled";
        this.t0 = f9.v(ix2Var);
        gx2 f10 = ax2.f();
        f10.o("news_feed");
        f10.d = "premium";
        this.u0 = f10.v(ix2Var);
        bx2 b25 = ax2.b();
        b25.o("community_peers_limit");
        b25.w(100);
        b25.x(1, Integer.MAX_VALUE);
        b25.v(ix2Var);
        bx2 b26 = ax2.b();
        b26.o("community_bot_peers_limit");
        b26.w(100);
        b26.x(1, Integer.MAX_VALUE);
        b26.v(ix2Var);
        bx2 b27 = ax2.b();
        b27.o("message_length_limit_default");
        b27.w(4096);
        b27.x(1, Integer.MAX_VALUE);
        this.v0 = b27.v(ix2Var);
        this.w0 = j19.k("message_length_limit_premium", 8192, 1, Integer.MAX_VALUE, ix2Var);
        this.x0 = j19.k("quick_reply_messages_limit", 20, 1, Integer.MAX_VALUE, ix2Var);
        this.y0 = j19.k("ephemeral_welcome_messages_max", 5, 1, Integer.MAX_VALUE, ix2Var);
        sw2 b28 = ds1.b();
        b28.o("stars_spend_topup_invoice_disabled");
        this.z0 = b28.u(ix2Var);
        gx2 g2 = ax2.g();
        g2.o("bot_allowed_suffixes");
        g2.d = Collections.singleton("bot");
        this.A0 = g2.w(ix2Var);
        sw2 b29 = ds1.b();
        b29.o("wallet_available");
        b29.d = true;
        b29.n();
        this.B0 = b29.u(ix2Var);
        sw2 b30 = ds1.b();
        b30.o("wallet_paid_message_recipient_message_amount_check");
        b30.d = true;
        this.C0 = b30.u(ix2Var);
        ex2 c4 = ax2.c();
        c4.o("wallet_transfer_min_nanos");
        c4.d = 100000000L;
        c4.v();
        this.D0 = c4.u(ix2Var);
        ex2 c5 = ax2.c();
        c5.o("wallet_gasless_min_nanos");
        c5.d = 100000000L;
        c5.v();
        c5.u(ix2Var);
        gx2 g3 = ax2.g();
        g3.o("wallet_card_bg_gifts");
        this.E0 = g3.w(ix2Var);
        sw2 b31 = ds1.b();
        b31.o("wallet_staking");
        b31.n();
        this.F0 = b31.u(ix2Var);
        gx2 d = ax2.d();
        d.o("agent_bot_ids");
        this.G0 = d.u(ix2Var);
        sw2 b32 = ds1.b();
        b32.o("widgets_disabled");
        this.H0 = b32.u(ix2Var);
        this.I0 = j19.k("widgets_processes", 6, 1, 8, ix2Var);
        sw2 b33 = ds1.b();
        b33.o("android_download_improvement_killswitch");
        b33.n();
        this.J0 = b33.u(ix2Var);
        sw2 b34 = ds1.b();
        b34.o("pkpass_preview_disabled");
        this.K0 = b34.u(ix2Var);
        ex2 c6 = ax2.c();
        c6.o("boosts_per_sent_gift");
        c6.d = 3L;
        this.L0 = c6.u(ix2Var);
        ex2 c7 = ax2.c();
        c7.o("giveaway_boosts_per_premium");
        c7.d = 4L;
        this.M0 = c7.u(ix2Var);
        ex2 c8 = ax2.c();
        c8.o("giveaway_period_max");
        c8.d = 7L;
        this.N0 = c8.u(ix2Var);
        ex2 c9 = ax2.c();
        c9.o("giveaway_add_peers_max");
        c9.d = 10L;
        this.O0 = c9.u(ix2Var);
        ex2 c10 = ax2.c();
        c10.o("giveaway_countries_max");
        c10.d = 10L;
        this.P0 = c10.u(ix2Var);
        sw2 b35 = ds1.b();
        b35.o("premium_gift_text_field_icon");
        b35.t("giftTextFieldIcon");
        this.Q0 = b35.u(ix2Var);
        sw2 b36 = ds1.b();
        b36.o("premium_gift_attach_menu_icon");
        b36.t("giftAttachMenuIcon");
        this.R0 = b36.u(ix2Var);
        sw2 b37 = ds1.b();
        b37.o("upload_markup_video");
        b37.t("uploadMarkupVideo");
        b37.d = true;
        this.S0 = b37.u(ix2Var);
        gx2 f11 = ax2.f();
        f11.o("premium_bot_username");
        f11.t("premiumBotUsername");
        this.T0 = f11.v(ix2Var);
        this.U0 = j19.l("verify_age_min", "verifyAgeMin", 18, ix2Var);
        gx2 f12 = ax2.f();
        f12.o("premium_invoice_slug");
        f12.t("premiumInvoiceSlug");
        this.V0 = f12.v(ix2Var);
        sw2 b38 = ds1.b();
        b38.o("dialog_filters_enabled");
        b38.t("filtersEnabled");
        this.W0 = b38.u(ix2Var);
        gx2 f13 = ax2.f();
        f13.o("youtube_pip");
        f13.t("youtubePipType");
        f13.d = "disabled";
        this.X0 = f13.v(ix2Var);
        sw2 b39 = ds1.b();
        b39.o("qr_login_camera");
        b39.t("qrLoginCamera");
        b39.d = true;
        this.Y0 = b39.u(ix2Var);
        sw2 b40 = ds1.b();
        b40.o("save_gifs_with_stickers");
        b40.t("saveGifsWithStickers");
        this.Z0 = b40.u(ix2Var);
        sw2 b41 = ds1.b();
        b41.o("autoarchive_setting_available");
        b41.t("autoarchiveAvailable");
        this.a1 = b41.u(ix2Var);
        this.b1 = j19.l("groupcall_video_participants_max", "groipCallVideoMaxParticipants", 30, ix2Var);
        this.c1 = j19.l("chat_read_mark_size_threshold", "chatReadMarkSizeThreshold", 100, ix2Var);
        this.d1 = j19.l("chat_read_mark_expire_period", "chatReadMarkExpirePeriod", 604800, ix2Var);
        this.e1 = j19.l("pm_read_date_expire_period", "pmReadDateExpirePeriod", 604800, ix2Var);
        sw2 b42 = ds1.b();
        b42.o("stickers_emoji_suggest_only_api");
        b42.t("suggestStickersApiOnly");
        this.f1 = b42.u(ix2Var);
        this.g1 = j19.l("ringtone_size_max", "ringtoneSizeMax", 102400, ix2Var);
        this.h1 = j19.l("ringtone_duration_max", "ringtoneDurationMax", 5, ix2Var);
        this.i1 = j19.l("saved_gifs_limit_default", "savedGifsLimitDefault", 200, ix2Var);
        this.j1 = j19.l("saved_gifs_limit_premium", "savedGifsLimitPremium", 400, ix2Var);
        this.k1 = j19.l("stickers_faved_limit_default", "stickersFavedLimitDefault", 5, ix2Var);
        this.l1 = j19.l("stickers_faved_limit_premium", "stickersFavedLimitPremium", 200, ix2Var);
        this.m1 = j19.l("pinned_dialogs_count_max_default", "maxPinnedDialogsCountDefault", 5, ix2Var);
        this.n1 = j19.l("pinned_dialogs_count_max_premium", "maxPinnedDialogsCountPremium", 5, ix2Var);
        this.o1 = j19.l("dialog_filters_limit_default", "dialogFiltersLimitDefault", 10, ix2Var);
        this.p1 = j19.l("dialog_filters_limit_premium", "dialogFiltersLimitPremium", 20, ix2Var);
        this.q1 = j19.l("dialog_filters_chats_limit_default", "dialogFiltersChatsLimitDefault", 100, ix2Var);
        this.r1 = j19.l("dialog_filters_chats_limit_premium", "dialogFiltersChatsLimitPremium", 200, ix2Var);
        this.s1 = j19.l("dialog_filters_pinned_limit_default", "dialogFiltersPinnedLimitDefault", 5, ix2Var);
        this.t1 = j19.l("dialog_filters_pinned_limit_premium", "dialogFiltersPinnedLimitPremium", 10, ix2Var);
        this.u1 = j19.l("channels_public_limit_premium", "publicLinksLimitPremium", 20, ix2Var);
        this.v1 = j19.l("caption_length_limit_default", "captionLengthLimitDefault", 1024, ix2Var);
        this.w1 = j19.l("caption_length_limit_premium", "captionLengthLimitPremium", 4096, ix2Var);
        this.x1 = j19.l("story_caption_length_limit_default", "storyCaptionLengthLimit", 200, ix2Var);
        this.y1 = j19.l("story_caption_length_limit_premium", "storyCaptionLengthLimitPremium", 2048, ix2Var);
        this.z1 = j19.l("about_length_limit_default", "aboutLengthLimitDefault", 70, ix2Var);
        this.A1 = j19.l("about_length_limit_premium", "aboutLengthLimitPremium", 140, ix2Var);
        this.B1 = j19.l("reactions_user_max_default", "reactionsUserMaxDefault", 1, ix2Var);
        this.C1 = j19.l("reactions_user_max_premium", "reactionsUserMaxPremium", 3, ix2Var);
        bx2 b43 = ax2.b();
        b43.o("reactions_in_chat_max");
        b43.t("reactionsInChatMax");
        b43.w(3);
        b43.v(ix2Var);
        bx2 b44 = ax2.b();
        b44.o("forum_upgrade_participants_min");
        b44.t("forumUpgradeParticipantsMin");
        b44.w(200);
        this.D1 = b44.v(ix2Var);
        this.E1 = j19.l("topics_pinned_limit", "topicsPinnedLimit", 3, ix2Var);
        this.F1 = j19.l("telegram_antispam_group_size_min", "telegramAntispamGroupSizeMin", 100, ix2Var);
        this.G1 = j19.l("hidden_members_group_size_min", "hiddenMembersGroupSizeMin", 100, ix2Var);
        this.H1 = j19.l("chatlist_update_period", "chatlistUpdatePeriod", 3600, ix2Var);
        bx2 b45 = ax2.b();
        b45.o("android_check_reset_langpack");
        b45.t("checkResetLangpack");
        this.I1 = b45.v(ix2Var);
        this.J1 = j19.l("chatlist_invites_limit_default", "chatlistInvitesLimitDefault", 3, ix2Var);
        this.K1 = j19.l("story_expiring_limit_default", "storyExpiringLimitDefault", 50, ix2Var);
        this.L1 = j19.l("story_expiring_limit_premium", "storyExpiringLimitPremium", 100, ix2Var);
        this.M1 = j19.l("stories_suggested_reactions_limit_default", "storiesSuggestedReactionsLimitDefault", 1, ix2Var);
        this.N1 = j19.l("stories_suggested_reactions_limit_premium", "storiesSuggestedReactionsLimitPremium", 5, ix2Var);
        this.O1 = j19.l("stories_sent_weekly_limit_default", "storiesSentWeeklyLimitDefault", 7, ix2Var);
        this.P1 = j19.l("stories_sent_weekly_limit_premium", "storiesSentWeeklyLimitPremium", 70, ix2Var);
        this.Q1 = j19.l("stories_sent_monthly_limit_default", "storiesSentMonthlyLimitDefault", 30, ix2Var);
        this.R1 = j19.l("stories_sent_monthly_limit_premium", "storiesSentMonthlyLimitPremium", 300, ix2Var);
        this.S1 = j19.l("chatlists_joined_limit_default", "chatlistJoinedLimitDefault", 2, ix2Var);
        this.T1 = j19.l("stargifts_message_length_max", "stargiftsMessageLengthMax", 255, ix2Var);
        sw2 b46 = ds1.b();
        b46.o("bot_fullscreen_blur_disable");
        b46.t("disableBotFullscreenBlur");
        this.U1 = b46.u(ix2Var);
        gx2 f14 = ax2.f();
        f14.o("ton_blockchain_explorer_url");
        f14.t("tonBlockchainExplorerUrl");
        f14.d = "https://tonviewer.com/";
        this.V1 = f14.v(ix2Var);
        ex2 c11 = ax2.c();
        c11.o("stars_paid_message_amount_max");
        c11.t("starsPaidMessageAmountMax");
        c11.d = 10000L;
        this.W1 = c11.u(ix2Var);
        this.X1 = j19.l("stars_paid_message_commission_permille", "starsPaidMessageCommissionPermille", 850, ix2Var);
        this.Y1 = j19.l("stargifts_pinned_to_top_limit", "stargiftsPinnedToTopLimit", 6, ix2Var);
        sw2 b47 = ds1.b();
        b47.o("stars_paid_messages_available");
        b47.t("starsPaidMessagesAvailable");
        b47.d = true;
        this.Z1 = b47.u(ix2Var);
        sw2 b48 = ds1.b();
        b48.o("enable_gifts_in_profile");
        b48.t("enableGiftsInProfile");
        b48.d = true;
        this.a2 = b48.u(ix2Var);
        gx2 f15 = ax2.f();
        f15.o("stories_entities");
        f15.t("storiesEntities");
        f15.d = "premium";
        this.b2 = f15.v(ix2Var);
        sw2 b49 = ds1.b();
        b49.o("stories_export_nopublic_link");
        b49.t("storiesExportNopublicLink");
        b49.u(ix2Var);
        bx2 b50 = ax2.b();
        b50.o("quote_length_max");
        b50.t("quoteLengthMax");
        b50.w(1024);
        this.c2 = b50.v(ix2Var);
        sw2 b51 = ds1.b();
        b51.o("giveaway_gifts_purchase_available");
        b51.t("giveawayGiftsPurchaseAvailable");
        this.d2 = b51.u(ix2Var);
        this.e2 = j19.l("transcribe_audio_trial_duration_max", "transcribeAudioTrialDurationMax", 300, ix2Var);
        this.f2 = j19.l("recommended_channels_limit_default", "recommendedChannelsLimitDefault", 10, ix2Var);
        this.g2 = j19.l("recommended_channels_limit_premium", "recommendedChannelsLimitPremium", 100, ix2Var);
        this.h2 = j19.l("boosts_channel_level_max", "boostsChannelLevelMax", 100, ix2Var);
        this.i2 = j19.l("channel_restrict_sponsored_level_min", "channelRestrictSponsoredLevelMin", 30, ix2Var);
        this.j2 = j19.l("channel_autotranslation_level_min", "channelAutotranslationLevelMin", 3, ix2Var);
        this.k2 = j19.l("channel_bg_icon_level_min", "channelBgIconLevelMin", 1, ix2Var);
        this.l2 = j19.l("channel_profile_bg_icon_level_min", "channelProfileIconLevelMin", 1, ix2Var);
        this.m2 = j19.l("channel_emoji_status_level_min", "channelEmojiStatusLevelMin", 1, ix2Var);
        this.n2 = j19.l("group_custom_wallpaper_level_min", "groupCustomWallpaperLevelMin", 1, ix2Var);
        this.o2 = j19.l("group_transcribe_level_min", "groupTranscribeLevelMin", 1, ix2Var);
        this.p2 = j19.l("quick_replies_limit", "quickRepliesLimit", 10, ix2Var);
        this.q2 = j19.l("group_wallpaper_level_min", "groupWallpaperLevelMin", 1, ix2Var);
        this.r2 = j19.l("group_emoji_status_level_min", "groupEmojiStatusLevelMin", 1, ix2Var);
        this.s2 = j19.l("group_emoji_stickers_level_min", "groupEmojiStickersLevelMin", 1, ix2Var);
        this.t2 = j19.l("group_profile_bg_icon_level_min", "groupProfileBgIconLevelMin", 1, ix2Var);
        this.u2 = j19.l("channel_wallpaper_level_min", "channelWallpaperLevelMin", 1, ix2Var);
        this.v2 = j19.l("channel_custom_wallpaper_level_min", "channelCustomWallpaperLevelMin", 1, ix2Var);
        this.w2 = j19.l("saved_dialogs_pinned_limit_default", "savedDialogsPinnedLimitDefault", 4, ix2Var);
        this.x2 = j19.l("saved_dialogs_pinned_limit_premium", "savedDialogsPinnedLimitPremium", 6, ix2Var);
        this.y2 = j19.l("upload_premium_speedup_notify_period", "uploadPremiumSpeedupNotifyPeriod2", 3600, ix2Var);
        this.z2 = j19.l("intro_title_length_limit", "introTitleLengthLimit", 32, ix2Var);
        this.A2 = j19.l("intro_description_length_limit", "introDescriptionLengthLimit", 72, ix2Var);
        this.B2 = j19.l("business_chat_links_limit", "businessChatLinksLimit", 100, ix2Var);
        sw2 b52 = ds1.b();
        b52.o("new_noncontact_peers_require_premium_without_ownpremium");
        b52.t("newNoncontactPeersRequirePremiumWithoutOwnpremium");
        this.C2 = b52.u(ix2Var);
        gx2 f16 = ax2.f();
        f16.o("premium_manage_subscription_url");
        f16.t("premiumManageSubscriptionUrl");
        a.t();
        f16.d = "https://play.google.com/store/account/subscriptions?sku=telegram_premium&package=org.telegram.messenger";
        this.D2 = f16.v(ix2Var);
        this.E2 = j19.l("stories_pinned_to_top_count_max", "storiesPinnedToTopCountMax", 3, ix2Var);
        ex2 c12 = ax2.c();
        c12.o("stars_revenue_withdrawal_min");
        c12.t("starsRevenueWithdrawalMin");
        c12.d = 1000L;
        this.F2 = c12.u(ix2Var);
        ex2 c13 = ax2.c();
        c13.o("stars_paid_post_amount_max");
        c13.t("starsPaidPostAmountMax");
        c13.d = 10000L;
        this.G2 = c13.u(ix2Var);
        this.H2 = j19.l("bot_preview_medias_max", "botPreviewMediasMax", 10, ix2Var);
        gx2 f17 = ax2.f();
        f17.o("ton_proxy_address");
        f17.t("tonProxyAddress");
        f17.d = "magic.org";
        this.I2 = f17.v(ix2Var);
        gx2 f18 = ax2.f();
        f18.o("weather_search_username");
        f18.t("weatherSearchUsername");
        f18.d = "izweatherbot";
        this.J2 = f18.v(ix2Var);
        sw2 b53 = ds1.b();
        b53.o("story_weather_preload");
        b53.t("storyWeatherPreload");
        b53.d = true;
        this.K2 = b53.u(ix2Var);
        sw2 b54 = ds1.b();
        b54.o("stars_gifts_enabled");
        b54.t("starsGiftsEnabled");
        b54.d = true;
        this.L2 = b54.u(ix2Var);
        sw2 b55 = ds1.b();
        b55.o("stargifts_blocked");
        b55.t("stargiftsBlocked");
        b55.d = true;
        this.M2 = b55.u(ix2Var);
        ex2 c14 = ax2.c();
        c14.o("stars_paid_reaction_amount_max");
        c14.t("starsPaidReactionAmountMax");
        c14.d = 10000L;
        this.N2 = c14.u(ix2Var);
        ex2 c15 = ax2.c();
        c15.o("stars_subscription_amount_max");
        c15.t("starsSubscriptionAmountMax");
        c15.d = 2500L;
        this.O2 = c15.u(ix2Var);
        sw2 b56 = ds1.b();
        b56.o("sponsored_links_inapp_allow");
        b56.t("sponsoredLinksInappAllow");
        this.P2 = b56.u(ix2Var);
        sw2 b57 = ds1.b();
        b57.o("starref_program_allowed");
        b57.t("starrefProgramAllowed");
        this.Q2 = b57.u(ix2Var);
        sw2 b58 = ds1.b();
        b58.o("starref_connect_allowed");
        b58.t("starrefConnectAllowed");
        this.R2 = b58.u(ix2Var);
        this.S2 = j19.l("starref_min_commission_permille", "starrefMinCommissionPermille", 1, ix2Var);
        this.T2 = j19.l("starref_max_commission_permille", "starrefMaxCommissionPermille", 400, ix2Var);
        this.U2 = j19.l("bot_verification_description_length_limit", "botVerificationDescriptionLengthLimit", 70, ix2Var);
        sw2 b59 = ds1.b();
        b59.o("call_requests_disabled");
        b59.t("callRequestsDisabled");
        this.V2 = b59.u(ix2Var);
        this.W2 = j19.l("todo_title_length_max", "todoTitleLengthMax", 32, ix2Var);
        this.X2 = j19.l("todo_item_length_max", "todoItemLengthMax", 64, ix2Var);
        gx2 f19 = ax2.f();
        f19.o("translations_manual_enabled");
        f19.t("translationsManualEnabled");
        f19.d = "enabled";
        this.Y2 = f19.v(ix2Var);
        gx2 f20 = ax2.f();
        f20.o("translations_auto_enabled");
        f20.t("translationsAutoEnabled");
        f20.d = "enabled";
        this.Z2 = f20.v(ix2Var);
        this.a3 = j19.l("stars_groupcall_message_amount_max", "starsGroupcallMessageAmountMax", 10000, ix2Var);
        ex2 c16 = ax2.c();
        c16.o("ton_stakedice_stake_amount_min");
        c16.t("tonStakeddiceStakeAmountMin");
        c16.d = 100000000L;
        this.b3 = c16.u(ix2Var);
        ex2 c17 = ax2.c();
        c17.o("ton_stakedice_stake_amount_max");
        c17.t("tonStakeddiceStakeAmountMax");
        c17.d = 50000000000L;
        this.c3 = c17.u(ix2Var);
        sw2 b60 = ds1.b();
        b60.o("stars_purchase_blocked");
        b60.t("starsLocked");
        b60.d = true;
        b60.n();
        this.d3 = b60.u(ix2Var);
        gx2 f21 = ax2.f();
        f21.o("verify_age_bot_username");
        f21.t("verifyAgeBotUsername");
        f21.n();
        this.e3 = f21.v(ix2Var);
        gx2 f22 = ax2.f();
        f22.o("verify_age_country");
        f22.t("verifyAgeCountry");
        f22.d = "GB";
        f22.n();
        this.f3 = f22.v(ix2Var);
        sw2 b61 = ds1.b();
        b61.o("getfile_experimental_params");
        b61.t("getfileExperimentalParams");
        b61.n();
        this.g3 = b61.u(ix2Var);
        sw2 b62 = ds1.b();
        b62.o("smsjobs_sticky_notification_enabled");
        b62.t("smsjobsStickyNotificationEnabled");
        b62.n();
        b62.u(ix2Var);
        sw2 b63 = ds1.b();
        b63.o("video_ignore_alt_documents");
        b63.t("videoIgnoreAltDocuments");
        b63.n();
        this.h3 = b63.u(ix2Var);
        sw2 b64 = ds1.b();
        b64.o("channel_revenue_withdrawal_enabled");
        b64.t("channelRevenueWithdrawalEnabled");
        b64.n();
        this.i3 = b64.u(ix2Var);
        sw2 b65 = ds1.b();
        b65.o("show_annual_per_month");
        b65.t("showAnnualPerMonth");
        b65.n();
        this.j3 = b65.u(ix2Var);
        sw2 b66 = ds1.b();
        b66.o("can_edit_factcheck");
        b66.t("canEditFactcheck");
        b66.n();
        this.k3 = b66.u(ix2Var);
        bx2 b67 = ax2.b();
        b67.o("factcheck_length_limit");
        b67.t("factcheckLengthLimit");
        b67.w(1024);
        b67.n();
        this.l3 = b67.v(ix2Var);
        ex2 c18 = ax2.c();
        c18.o("freeze_since_date");
        c18.t("freezeSinceDate");
        c18.n();
        this.m3 = c18.u(ix2Var);
        ex2 c19 = ax2.c();
        c19.o("freeze_until_date");
        c19.t("freezeUntilDate");
        c19.n();
        this.n3 = c19.u(ix2Var);
        gx2 f23 = ax2.f();
        f23.o("freeze_appeal_url");
        f23.t("freezeAppealUrl");
        f23.d = "t.me/spambot";
        f23.n();
        this.o3 = f23.v(ix2Var);
        sw2 b68 = ds1.b();
        b68.o("premium_purchase_blocked");
        b68.t("premiumLocked");
        this.p3 = b68.u(ix2Var);
        yw2 d2 = ds1.d();
        d2.o("emojies_animated_zoom");
        d2.t("animatedEmojisZoom");
        d2.d = 0.625f;
        this.q3 = d2.u(ix2Var);
        ex2 c20 = ax2.c();
        c20.o("stories_changelog_user_id");
        c20.d = 777000L;
        this.r3 = c20.u(ix2Var);
        mx2 e9 = ax2.e();
        e9.o("stories_stealth_future_period");
        e9.t("storiesStealthFuturePeriodSec");
        e9.f = timeUnit;
        e9.v(1500L);
        this.s3 = e9.u(ix2Var);
        mx2 e10 = ax2.e();
        e10.o("stories_stealth_past_period");
        e10.t("storiesStealthPastPeriodSec");
        e10.f = timeUnit;
        e10.v(300L);
        e10.u(ix2Var);
        mx2 e11 = ax2.e();
        e11.o("stories_stealth_cooldown_period");
        e11.t("storiesStealthCooldownPeriodSec");
        e11.f = timeUnit;
        e11.v(3600L);
        this.t3 = e11.u(ix2Var);
        this.u3 = j19.l("large_queue_max_active_operations_count", "largeQueueMaxActiveOperations", 2, ix2Var);
        this.v3 = j19.l("small_queue_max_active_operations_count", "smallQueueMaxActiveOperations", 5, ix2Var);
        bx2 b69 = ax2.b();
        b69.o("channels_public_limit_default");
        b69.w(10);
        this.w3 = b69.v(ix2Var);
        mx2 e12 = ax2.e();
        e12.o("authorization_autoconfirm_period");
        e12.t("authorizationAutoconfirmPeriodSec");
        e12.f = timeUnit;
        e12.v(604800L);
        this.x3 = e12.u(ix2Var);
        bx2 b70 = ax2.b();
        b70.o("reactions_uniq_max");
        b70.w(11);
        this.y3 = b70.v(ix2Var);
        sw2 b71 = ds1.b();
        b71.o("android_collect_device_stats");
        b71.n();
        this.z3 = b71.u(ix2Var);
        this.A3 = j19.l("channels_limit_default", "channelsLimitDefault", 500, ix2Var);
        bx2 b72 = ax2.b();
        b72.o("channels_limit_premium");
        b72.t("channelsLimitPremium");
        b72.e = new IntSupplier(this) {
            public final ht b;

            {
                this.b = this;
            }

            @Override
            public final int getAsInt() {
                int f24;
                byte b73 = r2;
                ht htVar = this.b;
                switch (b73) {
                    case 0:
                        f24 = htVar.A3.f();
                        break;
                    case 1:
                        f24 = htVar.C3.f();
                        break;
                    case 2:
                        if (!ConnectionsManager.getInstance(htVar.b).isTestBackend()) {
                            return 20;
                        }
                        return 5;
                    case 3:
                        if (!ConnectionsManager.getInstance(htVar.b).isTestBackend()) {
                            return 20;
                        }
                        return 5;
                    case 4:
                        if (ConnectionsManager.getInstance(htVar.b).isTestBackend()) {
                            return 5;
                        }
                        return 100;
                    default:
                        if (ConnectionsManager.getInstance(htVar.b).isTestBackend()) {
                            return 10;
                        }
                        return 30;
                }
                return f24 << 1;
            }
        };
        this.B3 = b72.v(ix2Var);
        this.C3 = j19.l("upload_max_fileparts_default", "uploadMaxFileParts", 4000, ix2Var);
        bx2 b73 = ax2.b();
        b73.o("upload_max_fileparts_premium");
        b73.t("uploadMaxFilePartsPremium");
        b73.e = new IntSupplier(this) {
            public final ht b;

            {
                this.b = this;
            }

            @Override
            public final int getAsInt() {
                int f24;
                byte b732 = r2;
                ht htVar = this.b;
                switch (b732) {
                    case 0:
                        f24 = htVar.A3.f();
                        break;
                    case 1:
                        f24 = htVar.C3.f();
                        break;
                    case 2:
                        if (!ConnectionsManager.getInstance(htVar.b).isTestBackend()) {
                            return 20;
                        }
                        return 5;
                    case 3:
                        if (!ConnectionsManager.getInstance(htVar.b).isTestBackend()) {
                            return 20;
                        }
                        return 5;
                    case 4:
                        if (ConnectionsManager.getInstance(htVar.b).isTestBackend()) {
                            return 5;
                        }
                        return 100;
                    default:
                        if (ConnectionsManager.getInstance(htVar.b).isTestBackend()) {
                            return 10;
                        }
                        return 30;
                }
                return f24 << 1;
            }
        };
        this.D3 = b73.v(ix2Var);
        vw2 c21 = ds1.c();
        c21.o("upload_premium_speedup_upload");
        c21.d = 10.0d;
        c21.v(0.01d);
        this.E3 = c21.u(ix2Var);
        vw2 c22 = ds1.c();
        c22.o("upload_premium_speedup_download");
        c22.d = 10.0d;
        c22.v(0.01d);
        this.F3 = c22.u(ix2Var);
        vw2 c23 = ds1.c();
        c23.o("stars_usd_sell_rate_x1000");
        c23.d = 2000.0d;
        c23.v(0.001d);
        this.G3 = c23.u(ix2Var);
        vw2 c24 = ds1.c();
        c24.o("stars_usd_withdraw_rate_x1000");
        c24.d = 1200.0d;
        c24.v(0.001d);
        this.H3 = c24.u(ix2Var);
        bx2 b74 = ax2.b();
        b74.o("chatlist_invites_limit_premium");
        b74.t("chatlistInvitesLimitPremium");
        b74.e = new IntSupplier(this) {
            public final ht b;

            {
                this.b = this;
            }

            @Override
            public final int getAsInt() {
                int f24;
                byte b732 = r2;
                ht htVar = this.b;
                switch (b732) {
                    case 0:
                        f24 = htVar.A3.f();
                        break;
                    case 1:
                        f24 = htVar.C3.f();
                        break;
                    case 2:
                        if (!ConnectionsManager.getInstance(htVar.b).isTestBackend()) {
                            return 20;
                        }
                        return 5;
                    case 3:
                        if (!ConnectionsManager.getInstance(htVar.b).isTestBackend()) {
                            return 20;
                        }
                        return 5;
                    case 4:
                        if (ConnectionsManager.getInstance(htVar.b).isTestBackend()) {
                            return 5;
                        }
                        return 100;
                    default:
                        if (ConnectionsManager.getInstance(htVar.b).isTestBackend()) {
                            return 10;
                        }
                        return 30;
                }
                return f24 << 1;
            }
        };
        this.I3 = b74.v(ix2Var);
        bx2 b75 = ax2.b();
        b75.o("chatlists_joined_limit_premium");
        b75.t("chatlistJoinedLimitPremium");
        b75.e = new IntSupplier(this) {
            public final ht b;

            {
                this.b = this;
            }

            @Override
            public final int getAsInt() {
                int f24;
                byte b732 = r2;
                ht htVar = this.b;
                switch (b732) {
                    case 0:
                        f24 = htVar.A3.f();
                        break;
                    case 1:
                        f24 = htVar.C3.f();
                        break;
                    case 2:
                        if (!ConnectionsManager.getInstance(htVar.b).isTestBackend()) {
                            return 20;
                        }
                        return 5;
                    case 3:
                        if (!ConnectionsManager.getInstance(htVar.b).isTestBackend()) {
                            return 20;
                        }
                        return 5;
                    case 4:
                        if (ConnectionsManager.getInstance(htVar.b).isTestBackend()) {
                            return 5;
                        }
                        return 100;
                    default:
                        if (ConnectionsManager.getInstance(htVar.b).isTestBackend()) {
                            return 10;
                        }
                        return 30;
                }
                return f24 << 1;
            }
        };
        this.J3 = b75.v(ix2Var);
        mx2 e13 = ax2.e();
        e13.o("stargifts_convert_period_max");
        e13.f = timeUnit;
        e13.e = new LongSupplier() {
            @Override
            public final long getAsLong() {
                if (ConnectionsManager.getInstance(ht.this.b).isTestBackend()) {
                    return 300L;
                }
                return 7776000L;
            }
        };
        this.K3 = e13.u(ix2Var);
        bx2 b76 = ax2.b();
        b76.o("conference_call_size_limit");
        b76.t("conferenceCallSizeLimit");
        b76.e = new IntSupplier(this) {
            public final ht b;

            {
                this.b = this;
            }

            @Override
            public final int getAsInt() {
                int f24;
                byte b732 = r2;
                ht htVar = this.b;
                switch (b732) {
                    case 0:
                        f24 = htVar.A3.f();
                        break;
                    case 1:
                        f24 = htVar.C3.f();
                        break;
                    case 2:
                        if (!ConnectionsManager.getInstance(htVar.b).isTestBackend()) {
                            return 20;
                        }
                        return 5;
                    case 3:
                        if (!ConnectionsManager.getInstance(htVar.b).isTestBackend()) {
                            return 20;
                        }
                        return 5;
                    case 4:
                        if (ConnectionsManager.getInstance(htVar.b).isTestBackend()) {
                            return 5;
                        }
                        return 100;
                    default:
                        if (ConnectionsManager.getInstance(htVar.b).isTestBackend()) {
                            return 10;
                        }
                        return 30;
                }
                return f24 << 1;
            }
        };
        this.L3 = b76.v(ix2Var);
        bx2 b77 = ax2.b();
        b77.o("todo_items_max");
        b77.t("todoItemsMax");
        b77.e = new IntSupplier(this) {
            public final ht b;

            {
                this.b = this;
            }

            @Override
            public final int getAsInt() {
                int f24;
                byte b732 = r2;
                ht htVar = this.b;
                switch (b732) {
                    case 0:
                        f24 = htVar.A3.f();
                        break;
                    case 1:
                        f24 = htVar.C3.f();
                        break;
                    case 2:
                        if (!ConnectionsManager.getInstance(htVar.b).isTestBackend()) {
                            return 20;
                        }
                        return 5;
                    case 3:
                        if (!ConnectionsManager.getInstance(htVar.b).isTestBackend()) {
                            return 20;
                        }
                        return 5;
                    case 4:
                        if (ConnectionsManager.getInstance(htVar.b).isTestBackend()) {
                            return 5;
                        }
                        return 100;
                    default:
                        if (ConnectionsManager.getInstance(htVar.b).isTestBackend()) {
                            return 10;
                        }
                        return 30;
                }
                return f24 << 1;
            }
        };
        this.M3 = b77.v(ix2Var);
        sw2 b78 = ds1.b();
        b78.o("keep_alive_service");
        b78.t("keepAliveService");
        this.N3 = b78.u(ix2Var);
        sw2 b79 = ds1.b();
        b79.o("background_connection");
        b79.t("backgroundConnection");
        this.O3 = b79.u(ix2Var);
        gx2 g4 = ax2.g();
        g4.o("premium_playmarket_direct_currency_list");
        g4.t("directPaymentsCurrency");
        this.P3 = g4.w(ix2Var);
        gx2 g5 = ax2.g();
        g5.o("url_auth_domains");
        g5.t("authDomains");
        this.Q3 = g5.w(ix2Var);
        gx2 g6 = ax2.g();
        g6.o("autologin_domains");
        g6.t("autologinDomains");
        this.R3 = g6.w(ix2Var);
        gx2 g7 = ax2.g();
        g7.o("export_regex");
        g7.t("exportUri2");
        g7.d = new HashSet(Arrays.asList("content://(\\d+@)?com\\.whatsapp\\.provider\\.media/export_chat/", "content://(\\d+@)?com\\.whatsapp\\.w4b\\.provider\\.media/export_chat/", "content://jp\\.naver\\.line\\.android\\.line\\.common\\.FileProvider/export-chat/", ".*WhatsApp.*\\.txt$", ".*WhatsApp.*\\.zip$"));
        this.S3 = g7.w(ix2Var);
        gx2 g8 = ax2.g();
        g8.o("export_group_urls");
        g8.t("exportGroupUri");
        g8.d = Collections.singleton("@g.us/");
        this.T3 = g8.w(ix2Var);
        gx2 g9 = ax2.g();
        g9.o("export_private_urls");
        g9.t("exportPrivateUri");
        g9.d = Collections.singleton("@s.whatsapp.net/");
        this.U3 = g9.w(ix2Var);
        this.b = i;
    }

    public static String c(jx2 jx2Var) {
        String str = jx2Var.f;
        if (!"visible".equals(str) && !"hidden".equals(str)) {
            return "default";
        }
        return str;
    }

    public final boolean a(SharedPreferences.Editor editor, TLRPC.TL_jsonObject tL_jsonObject) {
        ix2 ix2Var = this.a;
        HashMap hashMap = ix2Var.a;
        ArrayList arrayList = new ArrayList();
        HashSet hashSet = new HashSet();
        int size = tL_jsonObject.value.size();
        for (int i = 0; i < size; i++) {
            TLRPC.TL_jsonObjectValue tL_jsonObjectValue = tL_jsonObject.value.get(i);
            xw2 xw2Var = (xw2) hashMap.get(tL_jsonObjectValue.key);
            if (xw2Var != null && tL_jsonObjectValue.value != null) {
                hashSet.add(xw2Var);
                if (xw2Var.b(editor, tL_jsonObjectValue.value) && !arrayList.contains(xw2Var)) {
                    arrayList.add(xw2Var);
                }
            }
        }
        for (xw2 xw2Var2 : hashMap.values()) {
            if (!hashSet.contains(xw2Var2) && xw2Var2.c(editor)) {
                arrayList.add(xw2Var2);
            }
        }
        ix2Var.c.addAll(arrayList);
        return !arrayList.isEmpty();
    }

    public final void b() {
        ix2 ix2Var = this.a;
        ix2Var.getClass();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        ArrayList arrayList = ix2Var.c;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            linkedHashSet.addAll(((xw2) arrayList.get(i)).c);
        }
        arrayList.clear();
        Iterator it = linkedHashSet.iterator();
        while (it.hasNext()) {
            try {
                ((Runnable) it.next()).run();
            } catch (Exception e) {
                tk4.g(e, true);
            }
        }
    }
}

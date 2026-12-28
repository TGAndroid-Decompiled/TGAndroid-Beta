package defpackage;

import android.animation.ValueAnimator;
import android.app.DatePickerDialog;
import android.app.TimePickerDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.DatePicker;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.TimePicker;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.TwoStepVerificationActivity;
public class lf2 extends e implements uv7 {
    public int A0;
    public int B0;
    public int C0;
    public int D0;
    public boolean E0;
    public int F0;
    public int G0;
    public final int H;
    public int H0;
    public final boolean I;
    public int I0;
    public final boolean J;
    public int J0;
    public final boolean K;
    public int K0;
    public boolean L;
    public int L0;
    public final boolean M;
    public int M0;
    public float N;
    public int N0;
    public boolean O;
    public int O0;
    public final boolean P;
    public int P0;
    public final TLRPC.TL_chatAdminRights Q;
    public int Q0;
    public final TLRPC.TL_chatAdminRights R;
    public int R0;
    public TLRPC.TL_chatBannedRights S;
    public boolean S0;
    public final TLRPC.TL_chatBannedRights T;
    public int T0;
    public boolean U;
    public int U0;
    public final String V;
    public int V0;
    public String W;
    public int W0;
    public final String X;
    public boolean X0;
    public final boolean Y;
    public int Y0;
    public int Z;
    public int Z0;
    public kf2 a;
    public int a0;
    public int a1;
    public ov b;
    public int b0;
    public if2 b1;
    public lt c;
    public int c0;
    public final String c1;
    public FrameLayout d;
    public int d0;
    public final boolean d1;
    public FrameLayout e;
    public int e0;
    public final boolean e1;
    public vo f;
    public int f0;
    public ValueAnimator f1;
    public int g0;
    public pta h;
    public int h0;
    public int i0;
    public int j0;
    public int k0;
    public int l0;
    public int m0;
    public long n;
    public int n0;
    public int o0;
    public int p0;
    public int q0;
    public boolean r;
    public int r0;
    public long s;
    public int s0;
    public int t0;
    public int u0;
    public int v0;
    public final qzc w;
    public int w0;
    public tub x;
    public int x0;
    public vub y;
    public int y0;
    public int z0;

    public lf2(long j, long j2, TLRPC.TL_chatAdminRights tL_chatAdminRights, TLRPC.TL_chatBannedRights tL_chatBannedRights, TLRPC.TL_chatBannedRights tL_chatBannedRights2, String str, int i, boolean z, boolean z2, String str2) {
        super(null);
        boolean z3;
        boolean z4;
        TLRPC.TL_chatAdminRights tL_chatAdminRights2;
        boolean z5;
        float f;
        boolean z6;
        boolean z7;
        rzc c2;
        TLRPC.TL_chatAdminRights tL_chatAdminRights3;
        boolean z8;
        boolean z9;
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        boolean z15;
        boolean z16;
        boolean z17;
        boolean z18;
        boolean z19;
        boolean z20;
        boolean z21;
        boolean z22;
        boolean z23;
        boolean z24;
        boolean z25;
        TLRPC.TL_chatBannedRights tL_chatBannedRights3;
        boolean z26;
        boolean z27;
        TLRPC.TL_chatAdminRights tL_chatAdminRights4 = tL_chatAdminRights;
        this.L = false;
        this.N = 0.0f;
        this.O = false;
        this.P = false;
        this.V = "";
        this.d1 = z2;
        this.s = j2;
        qzc b2 = gj7.w1(this.currentAccount).b2(Long.valueOf(j));
        this.w = b2;
        this.H = i;
        this.M = z;
        boolean z28 = true;
        boolean z29 = !z;
        this.X0 = z29;
        this.S0 = z29;
        this.c1 = str2;
        this.x = getMessagesController().O0(Long.valueOf(this.s));
        this.y = getMessagesController().P0(this.s);
        if (b2 != null && b2.bot_guard) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.Y = z3;
        String str3 = str != null ? str : "";
        this.W = str3;
        this.X = str3;
        this.J = pe2.Y(this.x);
        tub tubVar = this.x;
        if (tubVar != null) {
            if (pe2.T(tubVar) && !this.x.megagroup) {
                z27 = true;
            } else {
                z27 = false;
            }
            this.I = z27;
            this.K = pe2.c0(this.x);
            tubVar = this.x;
            this.R = tubVar.admin_rights;
        }
        if (this.R == null) {
            if (i == 2 && (tubVar == null || !tubVar.creator)) {
                z26 = false;
            } else {
                z26 = true;
            }
            this.R = m0(z26);
        }
        if (i != 0 && i != 2) {
            if (i == 1) {
                this.T = tL_chatBannedRights;
                if (tL_chatBannedRights == null) {
                    tL_chatBannedRights3 = new TLRPC.TL_chatBannedRights();
                    this.T = tL_chatBannedRights3;
                    tL_chatBannedRights3.view_messages = false;
                    tL_chatBannedRights3.send_media = false;
                    tL_chatBannedRights3.send_messages = false;
                    tL_chatBannedRights3.embed_links = false;
                    tL_chatBannedRights3.send_stickers = false;
                    tL_chatBannedRights3.send_gifs = false;
                    tL_chatBannedRights3.send_games = false;
                    tL_chatBannedRights3.send_inline = false;
                    tL_chatBannedRights3.send_polls = false;
                    tL_chatBannedRights3.invite_users = false;
                    tL_chatBannedRights3.change_info = false;
                    tL_chatBannedRights3.pin_messages = false;
                    tL_chatBannedRights3.manage_topics = false;
                    tL_chatBannedRights3.send_plain = false;
                    tL_chatBannedRights3.send_videos = false;
                    tL_chatBannedRights3.send_photos = false;
                    tL_chatBannedRights3.send_audios = false;
                    tL_chatBannedRights3.send_docs = false;
                    tL_chatBannedRights3.send_voices = false;
                    tL_chatBannedRights3.send_roundvideos = false;
                    tL_chatBannedRights3.edit_rank = false;
                    tL_chatBannedRights3.send_reactions = false;
                } else {
                    tL_chatBannedRights3 = tL_chatBannedRights;
                }
                TLRPC.TL_chatBannedRights tL_chatBannedRights4 = new TLRPC.TL_chatBannedRights();
                this.S = tL_chatBannedRights4;
                if (tL_chatBannedRights2 == null) {
                    tL_chatBannedRights4.view_messages = false;
                    tL_chatBannedRights4.send_media = false;
                    tL_chatBannedRights4.send_messages = false;
                    tL_chatBannedRights4.embed_links = false;
                    tL_chatBannedRights4.send_stickers = false;
                    tL_chatBannedRights4.send_gifs = false;
                    tL_chatBannedRights4.send_games = false;
                    tL_chatBannedRights4.send_inline = false;
                    tL_chatBannedRights4.send_polls = false;
                    tL_chatBannedRights4.invite_users = false;
                    tL_chatBannedRights4.change_info = false;
                    tL_chatBannedRights4.pin_messages = false;
                    tL_chatBannedRights4.manage_topics = false;
                    tL_chatBannedRights4.edit_rank = false;
                    tL_chatBannedRights4.send_reactions = false;
                } else {
                    tL_chatBannedRights4.view_messages = tL_chatBannedRights2.view_messages;
                    tL_chatBannedRights4.send_messages = tL_chatBannedRights2.send_messages;
                    tL_chatBannedRights4.send_media = tL_chatBannedRights2.send_media;
                    tL_chatBannedRights4.send_stickers = tL_chatBannedRights2.send_stickers;
                    tL_chatBannedRights4.send_gifs = tL_chatBannedRights2.send_gifs;
                    tL_chatBannedRights4.send_games = tL_chatBannedRights2.send_games;
                    tL_chatBannedRights4.send_inline = tL_chatBannedRights2.send_inline;
                    tL_chatBannedRights4.embed_links = tL_chatBannedRights2.embed_links;
                    tL_chatBannedRights4.send_polls = tL_chatBannedRights2.send_polls;
                    tL_chatBannedRights4.invite_users = tL_chatBannedRights2.invite_users;
                    tL_chatBannedRights4.change_info = tL_chatBannedRights2.change_info;
                    tL_chatBannedRights4.pin_messages = tL_chatBannedRights2.pin_messages;
                    tL_chatBannedRights4.until_date = tL_chatBannedRights2.until_date;
                    tL_chatBannedRights4.manage_topics = tL_chatBannedRights2.manage_topics;
                    tL_chatBannedRights4.send_photos = tL_chatBannedRights2.send_photos;
                    tL_chatBannedRights4.send_videos = tL_chatBannedRights2.send_videos;
                    tL_chatBannedRights4.send_roundvideos = tL_chatBannedRights2.send_roundvideos;
                    tL_chatBannedRights4.send_audios = tL_chatBannedRights2.send_audios;
                    tL_chatBannedRights4.send_voices = tL_chatBannedRights2.send_voices;
                    tL_chatBannedRights4.send_docs = tL_chatBannedRights2.send_docs;
                    tL_chatBannedRights4 = this.S;
                    tL_chatBannedRights4.send_plain = tL_chatBannedRights2.send_plain;
                    tL_chatBannedRights4.edit_rank = tL_chatBannedRights2.edit_rank;
                    tL_chatBannedRights4.send_reactions = tL_chatBannedRights2.send_reactions;
                }
                if (tL_chatBannedRights3.view_messages) {
                    tL_chatBannedRights4.view_messages = true;
                }
                if (tL_chatBannedRights3.send_messages) {
                    tL_chatBannedRights4.send_messages = true;
                }
                if (tL_chatBannedRights3.send_media) {
                    tL_chatBannedRights4.send_media = true;
                }
                if (tL_chatBannedRights3.send_stickers) {
                    tL_chatBannedRights4.send_stickers = true;
                }
                if (tL_chatBannedRights3.send_gifs) {
                    tL_chatBannedRights4.send_gifs = true;
                }
                if (tL_chatBannedRights3.send_games) {
                    tL_chatBannedRights4.send_games = true;
                }
                if (tL_chatBannedRights3.send_inline) {
                    tL_chatBannedRights4.send_inline = true;
                }
                if (tL_chatBannedRights3.embed_links) {
                    tL_chatBannedRights4.embed_links = true;
                }
                if (tL_chatBannedRights3.send_polls) {
                    tL_chatBannedRights4.send_polls = true;
                }
                if (tL_chatBannedRights3.invite_users) {
                    tL_chatBannedRights4.invite_users = true;
                }
                if (tL_chatBannedRights3.change_info) {
                    tL_chatBannedRights4.change_info = true;
                }
                if (tL_chatBannedRights3.pin_messages) {
                    tL_chatBannedRights4.pin_messages = true;
                }
                if (tL_chatBannedRights3.edit_rank) {
                    tL_chatBannedRights4.edit_rank = true;
                }
                if (tL_chatBannedRights3.send_reactions) {
                    tL_chatBannedRights4.send_reactions = true;
                }
                if (tL_chatBannedRights3.manage_topics) {
                    tL_chatBannedRights4.manage_topics = true;
                }
                if (tL_chatBannedRights3.send_photos) {
                    tL_chatBannedRights4.send_photos = true;
                }
                if (tL_chatBannedRights3.send_videos) {
                    tL_chatBannedRights4.send_videos = true;
                }
                if (tL_chatBannedRights3.send_audios) {
                    tL_chatBannedRights4.send_audios = true;
                }
                if (tL_chatBannedRights3.send_docs) {
                    tL_chatBannedRights4.send_docs = true;
                }
                if (tL_chatBannedRights3.send_voices) {
                    tL_chatBannedRights4.send_voices = true;
                }
                if (tL_chatBannedRights3.send_roundvideos) {
                    tL_chatBannedRights4.send_roundvideos = true;
                }
                if (tL_chatBannedRights3.send_plain) {
                    tL_chatBannedRights4.send_plain = true;
                }
                this.V = pe2.D(tL_chatBannedRights4);
                if (tL_chatBannedRights2 != null && tL_chatBannedRights2.view_messages) {
                    z28 = false;
                }
                this.e1 = z28;
            }
            z7 = false;
        } else {
            if (i == 2 && (c2 = getMessagesController().c2(j)) != null) {
                if (this.I) {
                    tL_chatAdminRights3 = c2.bot_broadcast_admin_rights;
                } else {
                    tL_chatAdminRights3 = c2.bot_group_admin_rights;
                }
                if (tL_chatAdminRights3 != null) {
                    if (tL_chatAdminRights4 == null) {
                        tL_chatAdminRights4 = tL_chatAdminRights3;
                    } else {
                        if (!tL_chatAdminRights4.ban_users && !tL_chatAdminRights3.ban_users) {
                            z8 = false;
                        } else {
                            z8 = true;
                        }
                        tL_chatAdminRights4.ban_users = z8;
                        if (!tL_chatAdminRights4.add_admins && !tL_chatAdminRights3.add_admins) {
                            z9 = false;
                        } else {
                            z9 = true;
                        }
                        tL_chatAdminRights4.add_admins = z9;
                        if (!tL_chatAdminRights4.post_messages && !tL_chatAdminRights3.post_messages) {
                            z10 = false;
                        } else {
                            z10 = true;
                        }
                        tL_chatAdminRights4.post_messages = z10;
                        if (!tL_chatAdminRights4.pin_messages && !tL_chatAdminRights3.pin_messages) {
                            z11 = false;
                        } else {
                            z11 = true;
                        }
                        tL_chatAdminRights4.pin_messages = z11;
                        if (!tL_chatAdminRights4.manage_ranks && !tL_chatAdminRights3.manage_ranks) {
                            z12 = false;
                        } else {
                            z12 = true;
                        }
                        tL_chatAdminRights4.manage_ranks = z12;
                        if (!tL_chatAdminRights4.delete_messages && !tL_chatAdminRights3.delete_messages) {
                            z13 = false;
                        } else {
                            z13 = true;
                        }
                        tL_chatAdminRights4.delete_messages = z13;
                        if (!tL_chatAdminRights4.change_info && !tL_chatAdminRights3.change_info) {
                            z14 = false;
                        } else {
                            z14 = true;
                        }
                        tL_chatAdminRights4.change_info = z14;
                        if (!tL_chatAdminRights4.anonymous && !tL_chatAdminRights3.anonymous) {
                            z15 = false;
                        } else {
                            z15 = true;
                        }
                        tL_chatAdminRights4.anonymous = z15;
                        if (!tL_chatAdminRights4.edit_messages && !tL_chatAdminRights3.edit_messages) {
                            z16 = false;
                        } else {
                            z16 = true;
                        }
                        tL_chatAdminRights4.edit_messages = z16;
                        if (!tL_chatAdminRights4.manage_call && !tL_chatAdminRights3.manage_call) {
                            z17 = false;
                        } else {
                            z17 = true;
                        }
                        tL_chatAdminRights4.manage_call = z17;
                        if (!tL_chatAdminRights4.manage_topics && !tL_chatAdminRights3.manage_topics) {
                            z18 = false;
                        } else {
                            z18 = true;
                        }
                        tL_chatAdminRights4.manage_topics = z18;
                        if (!tL_chatAdminRights4.post_stories && !tL_chatAdminRights3.post_stories) {
                            z19 = false;
                        } else {
                            z19 = true;
                        }
                        tL_chatAdminRights4.post_stories = z19;
                        if (!tL_chatAdminRights4.edit_stories && !tL_chatAdminRights3.edit_stories) {
                            z20 = false;
                        } else {
                            z20 = true;
                        }
                        tL_chatAdminRights4.edit_stories = z20;
                        if (!tL_chatAdminRights4.delete_stories && !tL_chatAdminRights3.delete_stories) {
                            z21 = false;
                        } else {
                            z21 = true;
                        }
                        tL_chatAdminRights4.delete_stories = z21;
                        if (!tL_chatAdminRights4.manage_direct_messages && !tL_chatAdminRights3.manage_direct_messages) {
                            z22 = false;
                        } else {
                            z22 = true;
                        }
                        tL_chatAdminRights4.manage_direct_messages = z22;
                        if (!tL_chatAdminRights4.manage_welcome_messages && !tL_chatAdminRights3.manage_welcome_messages) {
                            z23 = false;
                        } else {
                            z23 = true;
                        }
                        tL_chatAdminRights4.manage_welcome_messages = z23;
                        if (!tL_chatAdminRights4.manage_linked_peers && !tL_chatAdminRights3.manage_linked_peers) {
                            z24 = false;
                        } else {
                            z24 = true;
                        }
                        tL_chatAdminRights4.manage_linked_peers = z24;
                        if (!tL_chatAdminRights4.other && !tL_chatAdminRights3.other) {
                            z25 = false;
                        } else {
                            z25 = true;
                        }
                        tL_chatAdminRights4.other = z25;
                    }
                }
            }
            if (tL_chatAdminRights4 == null) {
                this.P = false;
                if (i == 2) {
                    tL_chatAdminRights2 = m0(false);
                    this.Q = tL_chatAdminRights2;
                    boolean z30 = this.I;
                    this.O = z30;
                    this.N = z30 ? 1.0f : 0.0f;
                    this.e1 = false;
                } else {
                    tL_chatAdminRights2 = new TLRPC.TL_chatAdminRights();
                    this.Q = tL_chatAdminRights2;
                    TLRPC.TL_chatAdminRights tL_chatAdminRights5 = this.R;
                    tL_chatAdminRights2.change_info = tL_chatAdminRights5.change_info;
                    tL_chatAdminRights2.post_messages = tL_chatAdminRights5.post_messages;
                    tL_chatAdminRights2.edit_messages = tL_chatAdminRights5.edit_messages;
                    tL_chatAdminRights2.delete_messages = tL_chatAdminRights5.delete_messages;
                    tL_chatAdminRights2.manage_call = tL_chatAdminRights5.manage_call;
                    tL_chatAdminRights2.ban_users = tL_chatAdminRights5.ban_users;
                    tL_chatAdminRights2.invite_users = tL_chatAdminRights5.invite_users;
                    tL_chatAdminRights2.pin_messages = tL_chatAdminRights5.pin_messages;
                    tL_chatAdminRights2.manage_ranks = tL_chatAdminRights5.manage_ranks;
                    tL_chatAdminRights2.manage_topics = tL_chatAdminRights5.manage_topics;
                    tL_chatAdminRights2.post_stories = tL_chatAdminRights5.post_stories;
                    tL_chatAdminRights2.edit_stories = tL_chatAdminRights5.edit_stories;
                    tL_chatAdminRights2.delete_stories = tL_chatAdminRights5.delete_stories;
                    tL_chatAdminRights2.manage_direct_messages = tL_chatAdminRights5.manage_direct_messages;
                    tL_chatAdminRights2.manage_welcome_messages = tL_chatAdminRights5.manage_welcome_messages;
                    tL_chatAdminRights2.manage_linked_peers = tL_chatAdminRights5.manage_linked_peers;
                    tL_chatAdminRights2.other = tL_chatAdminRights5.other;
                    this.e1 = false;
                }
            } else {
                this.P = true;
                TLRPC.TL_chatAdminRights tL_chatAdminRights6 = new TLRPC.TL_chatAdminRights();
                this.Q = tL_chatAdminRights6;
                boolean z31 = tL_chatAdminRights4.change_info;
                tL_chatAdminRights6.change_info = z31;
                boolean z32 = tL_chatAdminRights4.post_messages;
                tL_chatAdminRights6.post_messages = z32;
                boolean z33 = tL_chatAdminRights4.edit_messages;
                tL_chatAdminRights6.edit_messages = z33;
                boolean z34 = tL_chatAdminRights4.delete_messages;
                tL_chatAdminRights6.delete_messages = z34;
                boolean z35 = tL_chatAdminRights4.manage_call;
                tL_chatAdminRights6.manage_call = z35;
                boolean z36 = tL_chatAdminRights4.ban_users;
                tL_chatAdminRights6.ban_users = z36;
                boolean z37 = tL_chatAdminRights4.invite_users;
                tL_chatAdminRights6.invite_users = z37;
                boolean z38 = tL_chatAdminRights4.pin_messages;
                tL_chatAdminRights6.pin_messages = z38;
                boolean z39 = tL_chatAdminRights4.manage_ranks;
                tL_chatAdminRights6.manage_ranks = z39;
                boolean z40 = tL_chatAdminRights4.manage_topics;
                tL_chatAdminRights6.manage_topics = z40;
                tL_chatAdminRights6.post_stories = tL_chatAdminRights4.post_stories;
                tL_chatAdminRights6.edit_stories = tL_chatAdminRights4.edit_stories;
                tL_chatAdminRights6.delete_stories = tL_chatAdminRights4.delete_stories;
                boolean z41 = tL_chatAdminRights4.manage_direct_messages;
                tL_chatAdminRights6.manage_direct_messages = z41;
                boolean z42 = tL_chatAdminRights4.manage_welcome_messages;
                tL_chatAdminRights6.manage_welcome_messages = z42;
                boolean z43 = tL_chatAdminRights4.manage_linked_peers;
                tL_chatAdminRights6.manage_linked_peers = z43;
                boolean z44 = tL_chatAdminRights4.add_admins;
                tL_chatAdminRights6.add_admins = z44;
                boolean z45 = tL_chatAdminRights4.anonymous;
                tL_chatAdminRights6.anonymous = z45;
                boolean z46 = tL_chatAdminRights4.other;
                tL_chatAdminRights6.other = z46;
                if (!z31 && !z32 && !z41 && !z42 && !z33 && !z34 && !z36 && !z37 && !z43 && !z38 && !z39 && !z44 && !z35 && !z45 && !z40 && !z46) {
                    z4 = false;
                } else {
                    z4 = true;
                }
                this.e1 = z4;
                if (i == 2) {
                    if (!this.I && !z4) {
                        z5 = false;
                    } else {
                        z5 = true;
                    }
                    this.O = z5;
                    if (z5) {
                        f = 1.0f;
                    } else {
                        f = 0.0f;
                    }
                    this.N = f;
                    this.e1 = false;
                }
                tL_chatAdminRights2 = tL_chatAdminRights6;
            }
            tub tubVar2 = this.x;
            if (tubVar2 != null) {
                this.T = tubVar2.default_banned_rights;
            }
            if (this.T == null) {
                TLRPC.TL_chatBannedRights tL_chatBannedRights5 = new TLRPC.TL_chatBannedRights();
                this.T = tL_chatBannedRights5;
                tL_chatBannedRights5.view_messages = false;
                tL_chatBannedRights5.send_media = false;
                tL_chatBannedRights5.send_messages = false;
                tL_chatBannedRights5.embed_links = false;
                tL_chatBannedRights5.send_stickers = false;
                tL_chatBannedRights5.send_gifs = false;
                tL_chatBannedRights5.send_games = false;
                tL_chatBannedRights5.send_inline = false;
                tL_chatBannedRights5.send_polls = false;
                tL_chatBannedRights5.invite_users = false;
                tL_chatBannedRights5.change_info = false;
                tL_chatBannedRights5.pin_messages = false;
                tL_chatBannedRights5.manage_topics = false;
                tL_chatBannedRights5.send_plain = false;
                tL_chatBannedRights5.send_videos = false;
                tL_chatBannedRights5.send_photos = false;
                tL_chatBannedRights5.send_audios = false;
                tL_chatBannedRights5.send_docs = false;
                tL_chatBannedRights5.send_voices = false;
                tL_chatBannedRights5.send_roundvideos = false;
                tL_chatBannedRights5.edit_rank = false;
                tL_chatBannedRights5.send_reactions = false;
            }
            TLRPC.TL_chatBannedRights tL_chatBannedRights6 = this.T;
            if (!tL_chatBannedRights6.change_info && !this.I) {
                z6 = true;
                tL_chatAdminRights2.change_info = true;
            } else {
                z6 = true;
            }
            if (!tL_chatBannedRights6.pin_messages) {
                tL_chatAdminRights2.pin_messages = z6;
            }
            z7 = false;
        }
        A0(z7);
    }

    public static TLRPC.TL_chatAdminRights m0(boolean z) {
        TLRPC.TL_chatAdminRights tL_chatAdminRights = new TLRPC.TL_chatAdminRights();
        tL_chatAdminRights.manage_linked_peers = z;
        tL_chatAdminRights.manage_ranks = z;
        tL_chatAdminRights.manage_welcome_messages = z;
        tL_chatAdminRights.manage_direct_messages = z;
        tL_chatAdminRights.delete_stories = z;
        tL_chatAdminRights.edit_stories = z;
        tL_chatAdminRights.post_stories = z;
        tL_chatAdminRights.manage_topics = z;
        tL_chatAdminRights.manage_call = z;
        tL_chatAdminRights.add_admins = z;
        tL_chatAdminRights.pin_messages = z;
        tL_chatAdminRights.invite_users = z;
        tL_chatAdminRights.ban_users = z;
        tL_chatAdminRights.delete_messages = z;
        tL_chatAdminRights.edit_messages = z;
        tL_chatAdminRights.post_messages = z;
        tL_chatAdminRights.change_info = z;
        return tL_chatAdminRights;
    }

    public static TLRPC.TL_chatAdminRights x0(TLRPC.TL_chatAdminRights tL_chatAdminRights, TLRPC.TL_chatAdminRights tL_chatAdminRights2) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        boolean z15;
        boolean z16;
        TLRPC.TL_chatAdminRights tL_chatAdminRights3 = new TLRPC.TL_chatAdminRights();
        boolean z17 = true;
        if (!tL_chatAdminRights.change_info && !tL_chatAdminRights2.change_info) {
            z = false;
        } else {
            z = true;
        }
        tL_chatAdminRights3.change_info = z;
        if (!tL_chatAdminRights.post_messages && !tL_chatAdminRights2.post_messages) {
            z2 = false;
        } else {
            z2 = true;
        }
        tL_chatAdminRights3.post_messages = z2;
        if (!tL_chatAdminRights.edit_messages && !tL_chatAdminRights2.edit_messages) {
            z3 = false;
        } else {
            z3 = true;
        }
        tL_chatAdminRights3.edit_messages = z3;
        if (!tL_chatAdminRights.delete_messages && !tL_chatAdminRights2.delete_messages) {
            z4 = false;
        } else {
            z4 = true;
        }
        tL_chatAdminRights3.delete_messages = z4;
        if (!tL_chatAdminRights.ban_users && !tL_chatAdminRights2.ban_users) {
            z5 = false;
        } else {
            z5 = true;
        }
        tL_chatAdminRights3.ban_users = z5;
        if (!tL_chatAdminRights.invite_users && !tL_chatAdminRights2.invite_users) {
            z6 = false;
        } else {
            z6 = true;
        }
        tL_chatAdminRights3.invite_users = z6;
        if (!tL_chatAdminRights.pin_messages && !tL_chatAdminRights2.pin_messages) {
            z7 = false;
        } else {
            z7 = true;
        }
        tL_chatAdminRights3.pin_messages = z7;
        if (!tL_chatAdminRights.manage_ranks && !tL_chatAdminRights2.manage_ranks) {
            z8 = false;
        } else {
            z8 = true;
        }
        tL_chatAdminRights3.manage_ranks = z8;
        if (!tL_chatAdminRights.add_admins && !tL_chatAdminRights2.add_admins) {
            z9 = false;
        } else {
            z9 = true;
        }
        tL_chatAdminRights3.add_admins = z9;
        if (!tL_chatAdminRights.manage_call && !tL_chatAdminRights2.manage_call) {
            z10 = false;
        } else {
            z10 = true;
        }
        tL_chatAdminRights3.manage_call = z10;
        if (!tL_chatAdminRights.manage_topics && !tL_chatAdminRights2.manage_topics) {
            z11 = false;
        } else {
            z11 = true;
        }
        tL_chatAdminRights3.manage_topics = z11;
        if (!tL_chatAdminRights.post_stories && !tL_chatAdminRights2.post_stories) {
            z12 = false;
        } else {
            z12 = true;
        }
        tL_chatAdminRights3.post_stories = z12;
        if (!tL_chatAdminRights.edit_stories && !tL_chatAdminRights2.edit_stories) {
            z13 = false;
        } else {
            z13 = true;
        }
        tL_chatAdminRights3.edit_stories = z13;
        if (!tL_chatAdminRights.delete_stories && !tL_chatAdminRights2.delete_stories) {
            z14 = false;
        } else {
            z14 = true;
        }
        tL_chatAdminRights3.delete_stories = z14;
        if (!tL_chatAdminRights.manage_direct_messages && !tL_chatAdminRights2.manage_direct_messages) {
            z15 = false;
        } else {
            z15 = true;
        }
        tL_chatAdminRights3.manage_direct_messages = z15;
        if (!tL_chatAdminRights.manage_welcome_messages && !tL_chatAdminRights2.manage_welcome_messages) {
            z16 = false;
        } else {
            z16 = true;
        }
        tL_chatAdminRights3.manage_welcome_messages = z16;
        if (!tL_chatAdminRights.manage_linked_peers && !tL_chatAdminRights2.manage_linked_peers) {
            z17 = false;
        }
        tL_chatAdminRights3.manage_linked_peers = z17;
        return tL_chatAdminRights3;
    }

    public final void A0(boolean z) {
        int i;
        int i2;
        int min = Math.min(this.w0, this.x0);
        this.a0 = -1;
        this.b0 = -1;
        this.c0 = -1;
        this.d0 = -1;
        this.e0 = -1;
        this.f0 = -1;
        this.g0 = -1;
        this.h0 = -1;
        this.i0 = -1;
        this.j0 = -1;
        this.k0 = -1;
        this.l0 = -1;
        this.m0 = -1;
        this.n0 = -1;
        this.o0 = -1;
        this.p0 = -1;
        this.s0 = -1;
        this.t0 = -1;
        this.u0 = -1;
        this.v0 = -1;
        this.w0 = -1;
        this.x0 = -1;
        this.y0 = -1;
        this.z0 = -1;
        this.A0 = -1;
        this.C0 = -1;
        this.D0 = -1;
        this.R0 = -1;
        this.T0 = -1;
        this.U0 = -1;
        this.V0 = -1;
        this.W0 = -1;
        this.Y0 = -1;
        this.Z0 = -1;
        this.a1 = -1;
        this.F0 = -1;
        this.G0 = -1;
        this.H0 = -1;
        this.I0 = -1;
        this.J0 = -1;
        this.K0 = -1;
        this.L0 = -1;
        this.M0 = -1;
        this.N0 = -1;
        this.O0 = -1;
        this.P0 = -1;
        this.Q0 = -1;
        this.B0 = -1;
        this.q0 = -1;
        this.r0 = -1;
        int i3 = 3;
        this.Z = 3;
        int i4 = 8;
        boolean z2 = this.J;
        boolean z3 = this.I;
        boolean z4 = this.K;
        int i5 = this.H;
        if (i5 != 0 && i5 != 2) {
            if (i5 == 1) {
                this.C0 = 3;
                this.Z = 5;
                this.D0 = 4;
                if (this.E0) {
                    this.F0 = 5;
                    this.G0 = 6;
                    this.I0 = 7;
                    this.H0 = 8;
                    this.J0 = 9;
                    this.K0 = 10;
                    this.L0 = 11;
                    this.M0 = 12;
                    this.N0 = 13;
                    i2 = 15;
                    this.Z = 15;
                    this.n0 = 14;
                } else {
                    i2 = 5;
                }
                this.k0 = i2;
                this.l0 = i2 + 1;
                this.m0 = i2 + 2;
                int i6 = i2 + 4;
                this.Z = i6;
                this.b0 = i2 + 3;
                if (z4) {
                    int i7 = i2 + 5;
                    this.Z = i7;
                    this.q0 = i6;
                    i6 = i7;
                }
                this.P0 = i6;
                int i8 = i6 + 2;
                this.Z = i8;
                this.Q0 = i6 + 1;
                i3 = i8;
            }
        } else if (z2) {
            this.b0 = 3;
            this.r0 = 4;
            this.h0 = 5;
            this.Z = 7;
            this.j0 = 6;
            i3 = 7;
        } else if (z3) {
            this.b0 = 3;
            this.Z = 5;
            this.R0 = 4;
            if (this.S0) {
                this.T0 = 5;
                this.U0 = 6;
                this.Z = 8;
                this.V0 = 7;
            } else {
                i4 = 5;
            }
            int i9 = i4 + 1;
            this.Z = i9;
            this.W0 = i4;
            if (this.X0) {
                this.Y0 = i9;
                int i10 = i4 + 3;
                this.Z0 = i4 + 2;
                int i11 = i4 + 4;
                this.Z = i11;
                this.a1 = i10;
                i9 = i11;
            }
            this.d0 = i9;
            this.e0 = i9 + 1;
            this.k0 = i9 + 2;
            this.O0 = i9 + 3;
            int i12 = i9 + 5;
            this.h0 = i9 + 4;
            i3 = i9 + 6;
            this.Z = i3;
            this.j0 = i12;
        } else {
            if (i5 == 2) {
                this.Z = 4;
                this.a0 = 3;
                i3 = 4;
            }
            this.b0 = i3;
            this.g0 = i3 + 1;
            this.j0 = i3 + 2;
            this.k0 = i3 + 3;
            int i13 = i3 + 5;
            this.Z = i13;
            this.l0 = i3 + 4;
            if (i5 != 2) {
                this.Z = i3 + 6;
                this.m0 = i13;
            }
            if (pe2.T(this.x)) {
                int i14 = this.Z;
                int i15 = i14 + 1;
                this.Z = i15;
                this.W0 = i14;
                if (this.X0) {
                    this.Y0 = i15;
                    this.Z0 = i14 + 2;
                    this.Z = i14 + 4;
                    this.a1 = i14 + 3;
                }
            }
            int i16 = this.Z;
            this.e0 = i16;
            this.O0 = i16 + 1;
            this.h0 = i16 + 2;
            int i17 = i16 + 4;
            this.Z = i17;
            this.i0 = i16 + 3;
            if (z4) {
                i3 = i16 + 5;
                this.Z = i3;
                this.q0 = i17;
            } else {
                i3 = i17;
            }
            if (this.Y) {
                int i18 = i3 + 1;
                this.o0 = i3;
                i3 += 2;
                this.Z = i3;
                this.p0 = i18;
            }
        }
        boolean z5 = this.M;
        qzc qzcVar = this.w;
        if (z5) {
            if (!z3 && (i5 == 0 || ((i5 == 2 && this.O) || i5 == 1))) {
                this.s0 = i3;
                int i19 = i3 + 2;
                this.z0 = i3 + 1;
                i3 += 3;
                this.Z = i3;
                this.A0 = i19;
            }
            tub tubVar = this.x;
            if (tubVar != null && tubVar.creator && i5 == 0) {
                TLRPC.TL_chatAdminRights tL_chatAdminRights = this.Q;
                if (!z3 ? !(!tL_chatAdminRights.change_info || !tL_chatAdminRights.delete_messages || !tL_chatAdminRights.ban_users || !tL_chatAdminRights.invite_users || !tL_chatAdminRights.pin_messages || !tL_chatAdminRights.manage_ranks || !tL_chatAdminRights.add_admins || !tL_chatAdminRights.manage_call || ((z4 && !tL_chatAdminRights.manage_topics) || !tL_chatAdminRights.manage_welcome_messages)) : !(!tL_chatAdminRights.change_info || !tL_chatAdminRights.post_messages || !tL_chatAdminRights.edit_messages || !tL_chatAdminRights.delete_messages || !tL_chatAdminRights.invite_users || !tL_chatAdminRights.add_admins || !tL_chatAdminRights.manage_call || !tL_chatAdminRights.post_stories || !tL_chatAdminRights.edit_stories || !tL_chatAdminRights.delete_stories || !tL_chatAdminRights.manage_direct_messages || !tL_chatAdminRights.manage_welcome_messages)) {
                    if (!qzcVar.bot && !z2) {
                        int i20 = this.s0;
                        if (i20 == -1) {
                            int i21 = i3 + 1;
                            this.Z = i21;
                            this.w0 = i3;
                            i3 = i21;
                        }
                        int i22 = i3 + 1;
                        this.Z = i22;
                        this.x0 = i3;
                        if (i20 != -1) {
                            i3 += 2;
                            this.Z = i3;
                            this.w0 = i22;
                        } else {
                            i3 = i22;
                        }
                    }
                }
            }
            if (this.e1) {
                if (this.s0 == -1) {
                    int i23 = i3 + 1;
                    this.Z = i23;
                    this.s0 = i3;
                    i3 = i23;
                }
                int i24 = i3 + 1;
                this.t0 = i3;
                i3 += 2;
                this.Z = i3;
                this.u0 = i24;
            }
        } else {
            if (i5 == 0) {
                if (!z3 && (!this.W.isEmpty() || (this.x.creator && n6f.D(qzcVar)))) {
                    int i25 = this.Z;
                    this.s0 = i25;
                    this.Z = i25 + 2;
                    this.z0 = i25 + 1;
                    if (this.x.creator && n6f.D(qzcVar)) {
                        int i26 = this.Z;
                        i = i26 + 1;
                        this.Z = i;
                        this.A0 = i26;
                    } else {
                        int i27 = this.Z;
                        i = i27 + 1;
                        this.Z = i;
                        this.v0 = i27;
                    }
                } else {
                    int i28 = this.Z;
                    i = i28 + 1;
                    this.Z = i;
                    this.v0 = i28;
                }
            } else {
                i = i3 + 1;
                this.Z = i;
                this.s0 = i3;
            }
            i3 = i;
        }
        if (i5 == 2) {
            this.Z = i3 + 1;
            this.B0 = i3;
        }
        if (z) {
            int i29 = this.w0;
            if (min == -1) {
                if (i29 != -1) {
                    this.a.p(Math.min(i29, this.x0), 2);
                }
            } else if (i29 == -1) {
                this.a.q(min, 2);
            }
        }
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(aje.y5));
        hashSet.add(Integer.valueOf(aje.x5));
        hashSet.add(Integer.valueOf(aje.O7));
        hashSet.add(Integer.valueOf(aje.N7));
        hashSet.add(Integer.valueOf(aje.M7));
        hashSet.add(Integer.valueOf(aje.L7));
        hashSet.add(Integer.valueOf(aje.K7));
        hashSet.add(Integer.valueOf(aje.J7));
        hashSet.add(Integer.valueOf(aje.I7));
        hashSet.add(Integer.valueOf(aje.D7));
        hashSet.add(Integer.valueOf(aje.A6));
        hashSet.add(Integer.valueOf(aje.B6));
        hashSet.add(Integer.valueOf(aje.u6));
        hashSet.add(Integer.valueOf(aje.F6));
        hashSet.add(Integer.valueOf(aje.t6));
        hashSet.add(Integer.valueOf(aje.g6));
        hashSet.add(Integer.valueOf(aje.C6));
        hashSet.add(Integer.valueOf(aje.j7));
        hashSet.add(Integer.valueOf(aje.v6));
        hashSet.add(Integer.valueOf(aje.X6));
        hashSet.add(Integer.valueOf(aje.c6));
        hashSet.add(Integer.valueOf(aje.n8));
        hashSet.add(Integer.valueOf(aje.u8));
        hashSet.add(Integer.valueOf(aje.m8));
        hashSet.add(Integer.valueOf(aje.X5));
    }

    @Override
    public final View createView(Context context) {
        boolean z;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231249);
        mta mtaVar = this.simpleActionBar;
        int i = 2;
        int i2 = this.H;
        if (i2 == 0) {
            mtaVar.setTitle(ki6.M0(2131751255, null));
        } else if (i2 == 2) {
            mtaVar.setTitle(ki6.M0(2131754456, null));
        } else {
            mtaVar.setTitle(ki6.M0(2131743176, null));
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new s8(this, (byte) 28));
        if (this.M || (!this.I && this.x.creator && n6f.D(this.w))) {
            this.h = this.simpleActionBar.D(1, ki6.M0(2131745508, null), null, null);
        }
        s91 s91Var = new s91(this, context, (byte) 1);
        this.fragmentView = s91Var;
        s91Var.setFocusableInTouchMode(true);
        ov ovVar = new ov((byte) 12, context, this);
        this.b = ovVar;
        if (i2 != 2) {
            z = true;
        } else {
            z = false;
        }
        ovVar.setClipChildren(z);
        lt ltVar = new lt((byte) 4, 1, false);
        this.c = ltVar;
        ltVar.E = (byte) 100;
        this.b.setLayoutManager(ltVar);
        ov ovVar2 = this.b;
        kf2 kf2Var = new kf2(this, context);
        this.a = kf2Var;
        ovVar2.setAdapter(kf2Var);
        qe3 qe3Var = new qe3();
        if (i2 == 2) {
            this.b.setResetSelectorOnChanged(false);
        }
        qe3Var.m = false;
        qe3Var.C = false;
        qe3Var.o(h63.h);
        qe3Var.n(350L);
        this.b.setItemAnimator(qe3Var);
        ov ovVar3 = this.b;
        if (ki6.a0) {
            i = 1;
        }
        ovVar3.setVerticalScrollbarPosition(i);
        s91Var.addView(this.b, nqh.c(-1.0f, -1));
        this.b.z1();
        this.b.setOnScrollListener(new x(this, (byte) 26));
        this.b.setSectionsDrawBackground(true);
        this.b.setOnItemClickListener(new k0(this, context, (byte) 10));
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == yv7.V) {
            vub vubVar = (vub) objArr[0];
            tub tubVar = this.x;
            if (tubVar != null && vubVar.id == tubVar.id) {
                this.y = vubVar;
                l0();
            }
        } else if (i == yv7.A1) {
            if ((-this.s) == ((Long) objArr[0]).longValue()) {
                jr5 jr5Var = this.parentLayout;
                if (jr5Var != null && jr5Var.getLastFragment() == this) {
                    finishFragment();
                } else {
                    removeSelfFromStack();
                }
            }
        }
    }

    @Override
    public final kf9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        yb2 yb2Var = new yb2(this, (byte) 1);
        arrayList.add(new eke(this.b, 0, new Class[]{wfe.class}, new String[]{"checkBox"}, (Drawable[]) null, (dke) null, aje.O6));
        arrayList.add(new eke(this.b, 0, new Class[]{wfe.class}, new String[]{"checkBox"}, (Drawable[]) null, (dke) null, aje.P6));
        arrayList.add(new eke(this.b, 262144, new Class[]{zl5.class}, new String[]{"textView2"}, (Drawable[]) null, (dke) null, aje.j7));
        arrayList.add(new eke(this.b, 0, new Class[]{x5f.class}, new String[]{"statusColor"}, (Drawable[]) null, yb2Var, aje.s6));
        arrayList.add(new eke(this.b, 0, new Class[]{x5f.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, yb2Var, aje.h6));
        arrayList.add(new eke((View) null, 0, new Class[]{lj3.class}, new String[]{"textView"}, (Drawable[]) null, (dke) null, aje.k5));
        return arrayList;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final boolean j0() {
        TLRPC.TL_chatBannedRights tL_chatBannedRights = this.T;
        if (tL_chatBannedRights.send_photos && tL_chatBannedRights.send_videos && tL_chatBannedRights.send_stickers && tL_chatBannedRights.send_audios && tL_chatBannedRights.send_docs && tL_chatBannedRights.send_voices && tL_chatBannedRights.send_roundvideos && tL_chatBannedRights.embed_links && tL_chatBannedRights.send_polls && tL_chatBannedRights.send_reactions) {
            return true;
        }
        return false;
    }

    public final boolean k0(boolean z) {
        boolean equals;
        int i = this.H;
        if (i != 2) {
            if (i == 1) {
                equals = this.V.equals(pe2.D(this.S));
            } else {
                equals = this.X.equals(this.W);
            }
            if (!equals) {
                if (z) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                    String M0 = ki6.M0(2131743175, null);
                    ze zeVar = alertDialog$Builder.a;
                    zeVar.V = M0;
                    zeVar.X = nm.X2(ki6.a0("UserRestrictionsApplyChangesText", null, 2131743174, gj7.w1(this.currentAccount).O0(Long.valueOf(this.s)).title));
                    alertDialog$Builder.j(ki6.M0(2131754169, null), new cf2(this, (byte) 0));
                    alertDialog$Builder.g(ki6.M0(2131747145, null), new cf2(this, (byte) 4));
                    showDialog(zeVar);
                }
                return false;
            }
        }
        return true;
    }

    public final void l0() {
        boolean z;
        qzc qzcVar;
        long j;
        int i = this.o0;
        if (i >= 0) {
            wfe wfeVar = (wfe) this.c.m(i);
            if (wfeVar != null) {
                vub vubVar = this.y;
                if (vubVar != null && (qzcVar = this.w) != null) {
                    if (this.r) {
                        j = this.n;
                    } else {
                        j = vubVar.guard_bot_id;
                    }
                    if (j == qzcVar.id) {
                        z = true;
                        wfeVar.setChecked(z);
                        return;
                    }
                }
                z = false;
                wfeVar.setChecked(z);
                return;
            }
            this.a.g(this.o0);
        }
    }

    public final void n0(y2c y2cVar, TwoStepVerificationActivity twoStepVerificationActivity) {
        y2c y2cVar2;
        if (getParentActivity() == null) {
            return;
        }
        if (y2cVar != null && !pe2.T(this.x)) {
            gj7.w1(this.currentAccount).R(getParentActivity(), this.s, this, new ag(this, y2cVar, twoStepVerificationActivity, (byte) 29), null);
            return;
        }
        ?? tLMethod = new TLMethod();
        if (pe2.T(this.x)) {
            ?? tLObject = new TLObject();
            tLMethod.channel = tLObject;
            tub tubVar = this.x;
            tLObject.channel_id = tubVar.id;
            tLObject.access_hash = tubVar.access_hash;
        } else {
            tLMethod.channel = new TLObject();
        }
        if (y2cVar != null) {
            y2cVar2 = y2cVar;
        } else {
            y2cVar2 = new TLObject();
        }
        tLMethod.password = y2cVar2;
        tLMethod.user_id = getMessagesController().u1(this.w);
        getConnectionsManager().sendRequest(tLMethod, new rv0(this, y2cVar, twoStepVerificationActivity, (Object) tLMethod, (byte) 4));
    }

    public final boolean o0() {
        TLRPC.TL_chatAdminRights tL_chatAdminRights = this.Q;
        boolean z = tL_chatAdminRights.change_info;
        boolean z2 = this.K;
        if (!z || !tL_chatAdminRights.delete_messages || !tL_chatAdminRights.ban_users || !tL_chatAdminRights.invite_users || !tL_chatAdminRights.pin_messages || !tL_chatAdminRights.manage_ranks || ((z2 && !tL_chatAdminRights.manage_topics) || !tL_chatAdminRights.manage_call || tL_chatAdminRights.add_admins || tL_chatAdminRights.anonymous)) {
            if (!z && !tL_chatAdminRights.delete_messages && !tL_chatAdminRights.ban_users && !tL_chatAdminRights.invite_users && !tL_chatAdminRights.pin_messages && !tL_chatAdminRights.manage_ranks) {
                if ((!z2 || !tL_chatAdminRights.manage_topics) && !tL_chatAdminRights.manage_call && !tL_chatAdminRights.add_admins && !tL_chatAdminRights.anonymous) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        return k0(z);
    }

    @Override
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, yv7.A1);
        getNotificationCenter().b(this, yv7.V);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, yv7.A1);
        getNotificationCenter().n(this, yv7.V);
        super.onFragmentDestroy();
    }

    @Override
    public final void onResume() {
        super.onResume();
        kf2 kf2Var = this.a;
        if (kf2Var != null) {
            kf2Var.f();
        }
        nm.a3(getParentActivity(), this.classGuid);
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    public final void p0(i75 i75Var, View view) {
        int intValue = ((Integer) view.getTag()).intValue();
        if (intValue != 0) {
            if (intValue != 1) {
                if (intValue != 2) {
                    if (intValue != 3) {
                        if (intValue == 4) {
                            Calendar calendar = Calendar.getInstance();
                            try {
                                DatePickerDialog datePickerDialog = new DatePickerDialog(getParentActivity(), new DatePickerDialog.OnDateSetListener() {
                                    @Override
                                    public final void onDateSet(DatePicker datePicker, int i, int i2, int i3) {
                                        final lf2 lf2Var = lf2.this;
                                        lf2Var.getClass();
                                        Calendar calendar2 = Calendar.getInstance();
                                        calendar2.clear();
                                        calendar2.set(i, i2, i3);
                                        final int time = (int) (calendar2.getTime().getTime() / 1000);
                                        try {
                                            TimePickerDialog timePickerDialog = new TimePickerDialog(lf2Var.getParentActivity(), new TimePickerDialog.OnTimeSetListener() {
                                                @Override
                                                public final void onTimeSet(TimePicker timePicker, int i4, int i5) {
                                                    lf2 lf2Var2 = lf2.this;
                                                    lf2Var2.S.until_date = (i5 * 60) + (i4 * 3600) + time;
                                                    lf2Var2.a.g(lf2Var2.Q0);
                                                }
                                            }, 0, 0, true);
                                            timePickerDialog.setButton(-1, ki6.M0(2131745106, null), timePickerDialog);
                                            timePickerDialog.setButton(-2, ki6.M0(2131752532, null), (DialogInterface.OnClickListener) new Object());
                                            lf2Var.showDialog(timePickerDialog);
                                        } catch (Exception e) {
                                            tg4.g(e, true);
                                        }
                                    }
                                }, calendar.get(1), calendar.get(2), calendar.get(5));
                                DatePicker datePicker = datePickerDialog.getDatePicker();
                                Calendar calendar2 = Calendar.getInstance();
                                calendar2.setTimeInMillis(System.currentTimeMillis());
                                calendar2.set(11, calendar2.getMinimum(11));
                                calendar2.set(12, calendar2.getMinimum(12));
                                calendar2.set(13, calendar2.getMinimum(13));
                                calendar2.set(14, calendar2.getMinimum(14));
                                datePicker.setMinDate(calendar2.getTimeInMillis());
                                calendar2.setTimeInMillis(System.currentTimeMillis() + 31536000000L);
                                calendar2.set(11, calendar2.getMaximum(11));
                                calendar2.set(12, calendar2.getMaximum(12));
                                calendar2.set(13, calendar2.getMaximum(13));
                                calendar2.set(14, calendar2.getMaximum(14));
                                datePicker.setMaxDate(calendar2.getTimeInMillis());
                                datePickerDialog.setButton(-1, ki6.M0(2131745106, null), datePickerDialog);
                                datePickerDialog.setButton(-2, ki6.M0(2131752532, null), (DialogInterface.OnClickListener) new Object());
                                datePickerDialog.setOnShowListener(new ci(datePicker, (byte) 4));
                                showDialog(datePickerDialog);
                            } catch (Exception e) {
                                tg4.g(e, true);
                            }
                        }
                    } else {
                        this.S.until_date = ConnectionsManager.getInstance(this.currentAccount).getCurrentTime() + 2592000;
                        this.a.g(this.Q0);
                    }
                } else {
                    this.S.until_date = ConnectionsManager.getInstance(this.currentAccount).getCurrentTime() + 604800;
                    this.a.g(this.Q0);
                }
            } else {
                this.S.until_date = ConnectionsManager.getInstance(this.currentAccount).getCurrentTime() + 86400;
                this.a.g(this.Q0);
            }
        } else {
            this.S.until_date = 0;
            this.a.g(this.Q0);
        }
        ((dz0) i75Var.b).z0.run();
    }

    public final void q0(long j) {
        long j2;
        qzc qzcVar;
        vub vubVar = this.y;
        if (vubVar != null) {
            j2 = vubVar.guard_bot_id;
        } else {
            j2 = 0;
        }
        if (j2 != 0) {
            qzcVar = getMessagesController().b2(Long.valueOf(j2));
        } else {
            qzcVar = null;
        }
        qzc qzcVar2 = qzcVar;
        if (qzcVar2 != null && j != 0 && qzcVar2.id != j) {
            new lk5(getParentActivity(), this.resourceProvider, qzcVar2, this.w, new df2(this, j, (byte) 0)).show();
            return;
        }
        this.n = j;
        this.r = true;
        l0();
    }

    public final void r0(android.content.Context r29, android.view.View r30, int r31) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lf2.r0(android.content.Context, android.view.View, int):void");
    }

    public final void s0(y2c y2cVar, TwoStepVerificationActivity twoStepVerificationActivity, long j) {
        if (j != 0) {
            this.s = j;
            this.x = gj7.w1(this.currentAccount).O0(Long.valueOf(j));
            n0(y2cVar, twoStepVerificationActivity);
        }
    }

    public final void t0(TLRPC.TL_error tL_error, y2c y2cVar, TwoStepVerificationActivity twoStepVerificationActivity, mqd mqdVar) {
        int i;
        int i2;
        int M;
        int i3;
        int i4;
        int M2;
        int i5;
        int i6;
        int i7;
        qzc qzcVar = this.w;
        if (tL_error != null) {
            if (getParentActivity() != null) {
                boolean equals = "PASSWORD_HASH_INVALID".equals(tL_error.text);
                boolean z = this.I;
                if (equals) {
                    if (y2cVar == null) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                        ze zeVar = alertDialog$Builder.a;
                        if (z) {
                            zeVar.V = ki6.M0(2131751245, null);
                        } else {
                            zeVar.V = ki6.M0(2131751238, null);
                        }
                        zeVar.X = nm.X2(ki6.a0(null, null, 2131751216, this.x.title, n6f.k(qzcVar, true)));
                        alertDialog$Builder.j(ki6.M0(2131751219, null), new cf2(this, (byte) 5));
                        alertDialog$Builder.g(ki6.M0(2131752532, null), null);
                        showDialog(zeVar);
                    }
                } else if (!"PASSWORD_MISSING".equals(tL_error.text) && !tL_error.text.startsWith("PASSWORD_TOO_FRESH_") && !tL_error.text.startsWith("SESSION_TOO_FRESH_")) {
                    if ("SRP_ID_INVALID".equals(tL_error.text)) {
                        ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TLMethod<>(), new wm(this, twoStepVerificationActivity, (byte) 22), 8);
                    } else if (tL_error.text.equals("CHANNELS_TOO_MUCH")) {
                        if (getParentActivity() != null && !b6f.h(j5.a(this.currentAccount).a).p()) {
                            showDialog(new gb6(5, this.currentAccount, null, getParentActivity(), this));
                        } else {
                            presentFragment(new dse(1));
                        }
                    } else {
                        if (twoStepVerificationActivity != null) {
                            twoStepVerificationActivity.B0();
                            twoStepVerificationActivity.finishFragment();
                        }
                        qk.e0(tL_error, this, z, this.J, mqdVar);
                    }
                } else {
                    if (twoStepVerificationActivity != null) {
                        twoStepVerificationActivity.B0();
                    }
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getParentActivity());
                    String M0 = ki6.M0(2131751220, null);
                    ze zeVar2 = alertDialog$Builder2.a;
                    zeVar2.V = M0;
                    LinearLayout linearLayout = new LinearLayout(getParentActivity());
                    linearLayout.setPadding(nm.M(24.0f), nm.M(2.0f), nm.M(24.0f), 0);
                    linearLayout.setOrientation(1);
                    alertDialog$Builder2.n(linearLayout);
                    TextView textView = new TextView(getParentActivity());
                    int i8 = aje.d5;
                    cke.X(textView, i8, null);
                    textView.setTextSize(1, 16.0f);
                    if (ki6.a0) {
                        i = 5;
                    } else {
                        i = 3;
                    }
                    textView.setGravity(i | 48);
                    if (z) {
                        g59.q("EditChannelAdminTransferAlertText", null, 2131751206, new Object[]{n6f.k(qzcVar, true)}, textView);
                    } else {
                        g59.q("EditAdminTransferAlertText", null, 2131751224, new Object[]{n6f.k(qzcVar, true)}, textView);
                    }
                    linearLayout.addView(textView, nqh.o(-1, -2));
                    LinearLayout linearLayout2 = new LinearLayout(getParentActivity());
                    linearLayout2.setOrientation(0);
                    linearLayout.addView(linearLayout2, nqh.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                    ImageView imageView = new ImageView(getParentActivity());
                    imageView.setImageResource(2131231633);
                    if (ki6.a0) {
                        i2 = nm.M(11.0f);
                    } else {
                        i2 = 0;
                    }
                    int M3 = nm.M(9.0f);
                    if (ki6.a0) {
                        M = 0;
                    } else {
                        M = nm.M(11.0f);
                    }
                    imageView.setPadding(i2, M3, M, 0);
                    PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                    cke.s(imageView, i8, null, mode);
                    TextView textView2 = new TextView(getParentActivity());
                    cke.X(textView2, i8, null);
                    textView2.setTextSize(1, 16.0f);
                    if (ki6.a0) {
                        i3 = 5;
                    } else {
                        i3 = 3;
                    }
                    textView2.setGravity(i3 | 48);
                    textView2.setText(nm.X2(ki6.M0(2131751223, null)));
                    if (ki6.a0) {
                        linearLayout2.addView(textView2, nqh.o(-1, -2));
                        linearLayout2.addView(imageView, nqh.r(-2, -2, 5));
                    } else {
                        linearLayout2.addView(imageView, nqh.o(-2, -2));
                        linearLayout2.addView(textView2, nqh.o(-1, -2));
                    }
                    LinearLayout linearLayout3 = new LinearLayout(getParentActivity());
                    linearLayout3.setOrientation(0);
                    linearLayout.addView(linearLayout3, nqh.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                    ImageView imageView2 = new ImageView(getParentActivity());
                    imageView2.setImageResource(2131231633);
                    if (ki6.a0) {
                        i4 = nm.M(11.0f);
                    } else {
                        i4 = 0;
                    }
                    int M4 = nm.M(9.0f);
                    if (ki6.a0) {
                        M2 = 0;
                    } else {
                        M2 = nm.M(11.0f);
                    }
                    imageView2.setPadding(i4, M4, M2, 0);
                    cke.s(imageView2, i8, null, mode);
                    TextView textView3 = new TextView(getParentActivity());
                    cke.X(textView3, i8, null);
                    textView3.setTextSize(1, 16.0f);
                    if (ki6.a0) {
                        i5 = 5;
                    } else {
                        i5 = 3;
                    }
                    textView3.setGravity(i5 | 48);
                    textView3.setText(nm.X2(ki6.M0(2131751222, null)));
                    if (ki6.a0) {
                        linearLayout3.addView(textView3, nqh.o(-1, -2));
                        i6 = 5;
                        linearLayout3.addView(imageView2, nqh.r(-2, -2, 5));
                    } else {
                        i6 = 5;
                        linearLayout3.addView(imageView2, nqh.o(-2, -2));
                        linearLayout3.addView(textView3, nqh.o(-1, -2));
                    }
                    if ("PASSWORD_MISSING".equals(tL_error.text)) {
                        alertDialog$Builder2.j(ki6.M0(2131751214, null), new cf2(this, (byte) 6));
                        alertDialog$Builder2.g(ki6.M0(2131752532, null), null);
                    } else {
                        TextView textView4 = new TextView(getParentActivity());
                        cke.X(textView4, i8, null);
                        textView4.setTextSize(1, 16.0f);
                        if (ki6.a0) {
                            i7 = i6;
                        } else {
                            i7 = 3;
                        }
                        g59.p(textView4, i7 | 48, null, 2131751221);
                        linearLayout.addView(textView4, nqh.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                        alertDialog$Builder2.g(ki6.M0(2131747396, null), null);
                    }
                    showDialog(zeVar2);
                }
            }
        } else if (y2cVar != null) {
            this.b1.a(qzcVar);
            removeSelfFromStack();
            twoStepVerificationActivity.B0();
            twoStepVerificationActivity.finishFragment();
        }
    }

    public final void u0(long j) {
        if (j != 0) {
            this.s = j;
            this.x = gj7.w1(this.currentAccount).O0(Long.valueOf(j));
            w0(true);
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final boolean v0(TLRPC.TL_error tL_error) {
        y0(false);
        if (tL_error != null && "USER_PRIVACY_RESTRICTED".equals(tL_error.text)) {
            if (!pe2.T(this.x)) {
                gb6 gb6Var = new gb6(11, this.currentAccount, getResourceProvider(), getParentActivity(), this);
                ArrayList arrayList = new ArrayList();
                arrayList.add(this.w);
                gb6Var.p1(this.x, arrayList, null, null, null);
                gb6Var.show();
            }
            return false;
        }
        return true;
    }

    public final void w0(boolean r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lf2.w0(boolean):void");
    }

    public final void y0(boolean z) {
        this.L = z;
        this.simpleActionBar.getBackButton().setEnabled(!this.L);
        pta ptaVar = this.h;
        if (ptaVar != null) {
            ptaVar.b(this.L);
        }
    }

    public final void z0(View view) {
        int i;
        int i2;
        if (view instanceof zl5) {
            zl5 zl5Var = (zl5) view;
            String str = this.W;
            if (str != null) {
                i = str.codePointCount(0, str.length());
            } else {
                i = 0;
            }
            int i3 = 16 - i;
            if (i3 <= 4.8f) {
                zl5Var.setText2(String.format("%d", Integer.valueOf(i3)));
                hua textView2 = zl5Var.getTextView2();
                if (i3 < 0) {
                    i2 = aje.j7;
                } else {
                    i2 = aje.u6;
                }
                cke.W(textView2, i2, null);
                textView2.setTag(Integer.valueOf(i2));
                return;
            }
            zl5Var.setText2("");
        }
    }
}

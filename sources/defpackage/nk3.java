package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class nk3 implements the, do9, us7 {
    public final byte a;
    public final tk3 b;

    public nk3(tk3 tk3Var, byte b) {
        this.a = b;
        this.b = tk3Var;
    }

    @Override
    public final void b(int r18, org.telegram.tgnet.TLObject r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nk3.b(int, org.telegram.tgnet.TLObject):void");
    }

    @Override
    public final void d(float f, float f2, int i, View view) {
        boolean z;
        boolean[] zArr;
        tk3 tk3Var = this.b;
        lce G = tk3Var.R1.G(i - 1);
        if (G != null) {
            sk3 sk3Var = tk3Var.e2;
            sk3 sk3Var2 = tk3Var.d2;
            sk3 sk3Var3 = tk3Var.c2;
            sk3 sk3Var4 = tk3Var.f2;
            TLRPC.TL_chatBannedRights tL_chatBannedRights = tk3Var.q2;
            int i2 = G.d;
            if (i2 == 103) {
                boolean z2 = !tk3Var.j2;
                tk3Var.j2 = z2;
                ((kod) view).setChecked(z2);
                return;
            }
            int i3 = G.a;
            if (i3 == 37) {
                int i4 = i2 >>> 24;
                int i5 = 16777215 & i2;
                if (i4 == 0) {
                    sk3Var3.g(i5);
                } else if (i4 == 1) {
                    sk3Var2.g(i5);
                    tk3Var.X0();
                } else if (i2 == 3) {
                    sk3Var.g(i5);
                    tk3Var.X0();
                } else if (i4 == 2) {
                    sk3Var4.g(i5);
                }
            } else if (i3 != 36 && i3 != 35) {
                if (i3 == 39) {
                    if (G.u) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(tk3Var.getContext());
                        String M0 = qo6.M0(2131743168, null);
                        df dfVar = alertDialog$Builder.a;
                        dfVar.V = M0;
                        dfVar.X = qo6.M0(2131743167, null);
                        alertDialog$Builder.j(qo6.M0(2131747396, null), null);
                        dfVar.show();
                        return;
                    }
                    if (i2 == 2) {
                        tL_chatBannedRights.invite_users = !tL_chatBannedRights.invite_users;
                        tk3Var.Y0();
                    } else if (i2 == 3) {
                        tL_chatBannedRights.pin_messages = !tL_chatBannedRights.pin_messages;
                        tk3Var.Y0();
                    } else if (i2 == 4) {
                        tL_chatBannedRights.change_info = !tL_chatBannedRights.change_info;
                        tk3Var.Y0();
                    } else if (i2 == 5) {
                        tL_chatBannedRights.manage_topics = !tL_chatBannedRights.manage_topics;
                        tk3Var.Y0();
                    } else if (i2 == 0) {
                        tL_chatBannedRights.send_plain = !tL_chatBannedRights.send_plain;
                        tk3Var.Y0();
                    }
                    tk3Var.R1.O(true);
                } else if (i3 == 40) {
                    tk3Var.s2 = !tk3Var.s2;
                    tk3Var.O0();
                    tk3Var.R1.O(true);
                    tk3Var.z0();
                } else if (i2 == 100) {
                    tk3Var.v2 = false;
                    boolean z3 = !tk3Var.w2;
                    tk3Var.w2 = z3;
                    tk3Var.x2 = z3;
                    tk3Var.O0();
                    tk3Var.R1.O(true);
                    tk3Var.z0();
                    tk3Var.X0();
                } else if (i3 == 38) {
                    boolean z4 = tk3Var.a2;
                    tk3Var.a2 = !z4;
                    if (!z4) {
                        zArr = tk3Var.h2;
                    } else {
                        zArr = tk3Var.g2;
                    }
                    if (sk3Var4.g != 0) {
                        sk3Var4.e = zArr;
                        sk3Var4.h();
                        sk3Var4.i();
                    }
                    tk3Var.R1.O(true);
                    tk3Var.Y0();
                }
            } else if (i2 == 0) {
                sk3Var3.f();
            } else if (i2 == 1) {
                sk3Var2.f();
                tk3Var.X0();
            } else if (i2 == 3) {
                sk3Var.f();
                tk3Var.X0();
            } else if (i2 == 2) {
                sk3Var4.f();
            } else if (i3 == 35) {
                if (G.u) {
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(tk3Var.getContext());
                    String M02 = qo6.M0(2131743168, null);
                    df dfVar2 = alertDialog$Builder2.a;
                    dfVar2.V = M02;
                    dfVar2.X = qo6.M0(2131743167, null);
                    alertDialog$Builder2.j(qo6.M0(2131747396, null), null);
                    dfVar2.show();
                    return;
                }
                if (i2 == 6) {
                    z = true;
                    tL_chatBannedRights.send_photos = !tL_chatBannedRights.send_photos;
                    tk3Var.Y0();
                } else {
                    z = true;
                    if (i2 == 7) {
                        tL_chatBannedRights.send_videos = !tL_chatBannedRights.send_videos;
                        tk3Var.Y0();
                    } else if (i2 == 9) {
                        tL_chatBannedRights.send_audios = !tL_chatBannedRights.send_audios;
                        tk3Var.Y0();
                    } else if (i2 == 8) {
                        tL_chatBannedRights.send_docs = !tL_chatBannedRights.send_docs;
                        tk3Var.Y0();
                    } else if (i2 == 11) {
                        tL_chatBannedRights.send_roundvideos = !tL_chatBannedRights.send_roundvideos;
                        tk3Var.Y0();
                    } else if (i2 == 10) {
                        tL_chatBannedRights.send_voices = !tL_chatBannedRights.send_voices;
                        tk3Var.Y0();
                    } else if (i2 == 15) {
                        tL_chatBannedRights.send_reactions = !tL_chatBannedRights.send_reactions;
                        tk3Var.Y0();
                    } else {
                        if (i2 == 12) {
                            boolean z5 = !tL_chatBannedRights.send_stickers;
                            tL_chatBannedRights.send_inline = z5;
                            tL_chatBannedRights.send_gifs = z5;
                            tL_chatBannedRights.send_games = z5;
                            tL_chatBannedRights.send_stickers = z5;
                            tk3Var.Y0();
                        } else if (i2 == 14) {
                            if (!tL_chatBannedRights.send_plain && !tk3Var.p2.send_plain) {
                                tL_chatBannedRights.embed_links = !tL_chatBannedRights.embed_links;
                                tk3Var.Y0();
                            } else {
                                int i6 = 0;
                                while (true) {
                                    if (i6 >= tk3Var.R1.H.size()) {
                                        break;
                                    }
                                    lce G2 = tk3Var.R1.G(i6);
                                    if (G2.a == 39 && G2.d == 0) {
                                        pp9 N = tk3Var.m1.N(i6 + 1);
                                        if (N != null) {
                                            View view2 = N.a;
                                            float f3 = -tk3Var.z2;
                                            tk3Var.z2 = f3;
                                            an.F3(f3, view2, null);
                                        }
                                    } else {
                                        i6++;
                                    }
                                }
                                oz0.APP_ERROR.a();
                                return;
                            }
                        } else if (i2 == 13) {
                            z = true;
                            tL_chatBannedRights.send_polls = !tL_chatBannedRights.send_polls;
                            tk3Var.Y0();
                        } else {
                            z = true;
                            if (i2 == 101) {
                                tk3Var.w2 = !tk3Var.w2;
                                tk3Var.X0();
                            } else if (i2 == 102) {
                                tk3Var.x2 = !tk3Var.x2;
                                tk3Var.T0();
                            }
                        }
                        z = true;
                    }
                }
                tk3Var.R1.O(z);
            }
        }
    }

    @Override
    public final void run(long j) {
        byte b = this.a;
        tk3 tk3Var = this.b;
        switch (b) {
            case 5:
                e R = LaunchActivity.R();
                if (R != null) {
                    R.presentFragment(rx1.ra(j));
                }
                tk3Var.dismiss();
                return;
            default:
                e R2 = LaunchActivity.R();
                if (R2 != null) {
                    R2.presentFragment(rx1.ra(j));
                }
                tk3Var.dismiss();
                return;
        }
    }

    @Override
    public final boolean u(View view) {
        return false;
    }

    @Override
    public final void q(View view, float f, float f2) {
    }
}

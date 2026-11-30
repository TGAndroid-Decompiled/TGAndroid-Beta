package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class te3 implements qgc, ga9, ph7 {
    public final byte a;
    public final ye3 b;

    public te3(ye3 ye3Var, byte b) {
        this.a = b;
        this.b = ye3Var;
    }

    @Override
    public final void c(int r18, org.telegram.tgnet.TLObject r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.te3.c(int, org.telegram.tgnet.TLObject):void");
    }

    @Override
    public final void h(float f, float f2, int i, View view) {
        boolean z;
        boolean[] zArr;
        ye3 ye3Var = this.b;
        acc G = ye3Var.S1.G(i - 1);
        if (G != null) {
            xe3 xe3Var = ye3Var.f2;
            xe3 xe3Var2 = ye3Var.e2;
            xe3 xe3Var3 = ye3Var.d2;
            xe3 xe3Var4 = ye3Var.g2;
            TLRPC.TL_chatBannedRights tL_chatBannedRights = ye3Var.r2;
            int i2 = G.d;
            if (i2 == 103) {
                boolean z2 = !ye3Var.k2;
                ye3Var.k2 = z2;
                ((sob) view).setChecked(z2);
                return;
            }
            int i3 = G.a;
            if (i3 == 37) {
                int i4 = i2 >>> 24;
                int i5 = 16777215 & i2;
                if (i4 == 0) {
                    xe3Var3.g(i5);
                } else if (i4 == 1) {
                    xe3Var2.g(i5);
                    ye3Var.c1();
                } else if (i2 == 3) {
                    xe3Var.g(i5);
                    ye3Var.c1();
                } else if (i4 == 2) {
                    xe3Var4.g(i5);
                }
            } else if (i3 != 36 && i3 != 35) {
                if (i3 == 39) {
                    if (G.u) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(ye3Var.getContext());
                        String M0 = xd6.M0(2131743366, null);
                        id idVar = alertDialog$Builder.a;
                        idVar.S = M0;
                        idVar.U = xd6.M0(2131743365, null);
                        alertDialog$Builder.j(xd6.M0(2131747550, null), null);
                        idVar.show();
                        return;
                    }
                    if (i2 == 2) {
                        tL_chatBannedRights.invite_users = !tL_chatBannedRights.invite_users;
                        ye3Var.d1();
                    } else if (i2 == 3) {
                        tL_chatBannedRights.pin_messages = !tL_chatBannedRights.pin_messages;
                        ye3Var.d1();
                    } else if (i2 == 4) {
                        tL_chatBannedRights.change_info = !tL_chatBannedRights.change_info;
                        ye3Var.d1();
                    } else if (i2 == 5) {
                        tL_chatBannedRights.manage_topics = !tL_chatBannedRights.manage_topics;
                        ye3Var.d1();
                    } else if (i2 == 0) {
                        tL_chatBannedRights.send_plain = !tL_chatBannedRights.send_plain;
                        ye3Var.d1();
                    }
                    ye3Var.S1.O(true);
                } else if (i3 == 40) {
                    ye3Var.t2 = !ye3Var.t2;
                    ye3Var.T0();
                    ye3Var.S1.O(true);
                    ye3Var.E0();
                } else if (i2 == 100) {
                    ye3Var.w2 = false;
                    boolean z3 = !ye3Var.x2;
                    ye3Var.x2 = z3;
                    ye3Var.y2 = z3;
                    ye3Var.T0();
                    ye3Var.S1.O(true);
                    ye3Var.E0();
                    ye3Var.c1();
                } else if (i3 == 38) {
                    boolean z4 = ye3Var.b2;
                    ye3Var.b2 = !z4;
                    if (!z4) {
                        zArr = ye3Var.i2;
                    } else {
                        zArr = ye3Var.h2;
                    }
                    if (xe3Var4.g != 0) {
                        xe3Var4.e = zArr;
                        xe3Var4.h();
                        xe3Var4.i();
                    }
                    ye3Var.S1.O(true);
                    ye3Var.d1();
                }
            } else if (i2 == 0) {
                xe3Var3.f();
            } else if (i2 == 1) {
                xe3Var2.f();
                ye3Var.c1();
            } else if (i2 == 3) {
                xe3Var.f();
                ye3Var.c1();
            } else if (i2 == 2) {
                xe3Var4.f();
            } else if (i3 == 35) {
                if (G.u) {
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(ye3Var.getContext());
                    String M02 = xd6.M0(2131743366, null);
                    id idVar2 = alertDialog$Builder2.a;
                    idVar2.S = M02;
                    idVar2.U = xd6.M0(2131743365, null);
                    alertDialog$Builder2.j(xd6.M0(2131747550, null), null);
                    idVar2.show();
                    return;
                }
                if (i2 == 6) {
                    z = true;
                    tL_chatBannedRights.send_photos = !tL_chatBannedRights.send_photos;
                    ye3Var.d1();
                } else {
                    z = true;
                    if (i2 == 7) {
                        tL_chatBannedRights.send_videos = !tL_chatBannedRights.send_videos;
                        ye3Var.d1();
                    } else if (i2 == 9) {
                        tL_chatBannedRights.send_audios = !tL_chatBannedRights.send_audios;
                        ye3Var.d1();
                    } else if (i2 == 8) {
                        tL_chatBannedRights.send_docs = !tL_chatBannedRights.send_docs;
                        ye3Var.d1();
                    } else if (i2 == 11) {
                        tL_chatBannedRights.send_roundvideos = !tL_chatBannedRights.send_roundvideos;
                        ye3Var.d1();
                    } else if (i2 == 10) {
                        tL_chatBannedRights.send_voices = !tL_chatBannedRights.send_voices;
                        ye3Var.d1();
                    } else if (i2 == 15) {
                        tL_chatBannedRights.send_reactions = !tL_chatBannedRights.send_reactions;
                        ye3Var.d1();
                    } else {
                        if (i2 == 12) {
                            boolean z5 = !tL_chatBannedRights.send_stickers;
                            tL_chatBannedRights.send_inline = z5;
                            tL_chatBannedRights.send_gifs = z5;
                            tL_chatBannedRights.send_games = z5;
                            tL_chatBannedRights.send_stickers = z5;
                            ye3Var.d1();
                        } else if (i2 == 14) {
                            if (!tL_chatBannedRights.send_plain && !ye3Var.q2.send_plain) {
                                tL_chatBannedRights.embed_links = !tL_chatBannedRights.embed_links;
                                ye3Var.d1();
                            } else {
                                int i6 = 0;
                                while (true) {
                                    if (i6 >= ye3Var.S1.E.size()) {
                                        break;
                                    }
                                    acc G2 = ye3Var.S1.G(i6);
                                    if (G2.a == 39 && G2.d == 0) {
                                        ub9 L = ye3Var.n1.L(i6 + 1);
                                        if (L != null) {
                                            View view2 = L.a;
                                            float f3 = -ye3Var.A2;
                                            ye3Var.A2 = f3;
                                            hl.B3(f3, view2, null);
                                        }
                                    } else {
                                        i6++;
                                    }
                                }
                                yw0.APP_ERROR.a();
                                return;
                            }
                        } else if (i2 == 13) {
                            z = true;
                            tL_chatBannedRights.send_polls = !tL_chatBannedRights.send_polls;
                            ye3Var.d1();
                        } else {
                            z = true;
                            if (i2 == 101) {
                                ye3Var.x2 = !ye3Var.x2;
                                ye3Var.c1();
                            } else if (i2 == 102) {
                                ye3Var.y2 = !ye3Var.y2;
                                ye3Var.Y0();
                            }
                        }
                        z = true;
                    }
                }
                ye3Var.S1.O(z);
            }
        }
    }

    @Override
    public final boolean r(View view) {
        return false;
    }

    @Override
    public final void run(long j) {
        byte b = this.a;
        ye3 ye3Var = this.b;
        switch (b) {
            case 5:
                e Q = LaunchActivity.Q();
                if (Q != null) {
                    Q.presentFragment(cv1.fa(j));
                }
                ye3Var.dismiss();
                return;
            default:
                e Q2 = LaunchActivity.Q();
                if (Q2 != null) {
                    Q2.presentFragment(cv1.fa(j));
                }
                ye3Var.dismiss();
                return;
        }
    }

    @Override
    public final void m(View view, float f, float f2) {
    }
}
